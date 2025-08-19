package X;

import Y.AUListenerS227S0100000_44;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.19Z4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19Z4 extends AbstractC21601019Yv implements View.OnClickListener {
    public boolean A;
    public boolean B;
    public String C;
    public String D;
    public final Keva E;
    public boolean F;
    public View r;
    public RemoteImageView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f4521t;
    public View u;
    public final ValueAnimator v;
    public boolean w;
    public boolean x;
    public long y;
    public String z;

    @Override // X.AbstractC21601019Yv
    public final void LJIIJJI() {
    }

    public final boolean LJIL() {
        return C14BS.LIZIZ.LJII().LLJLLIL(this.p);
    }

    public final boolean LJJ() {
        User author;
        Aweme aweme = this.d;
        if (aweme == null || (author = aweme.getAuthor()) == null) {
            return false;
        }
        return TextUtils.equals(author.getUid(), AccountProxyService.userService().getCurUserId());
    }

    public final void LJJIIJZLJL() {
        final HashMap map = new HashMap();
        map.put("isInActivityState", Boolean.valueOf(C0W45.LIZLLL()));
        map.put("isSelfAweme", Boolean.valueOf(LJJ()));
        if (this.w) {
            this.w = false;
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19Z8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJIJ(map);
                }
            }, false));
        }
    }

    public final void LJJI() {
        if (InterfaceC200600jB.LIZ) {
            this.v.setDuration(600L);
            this.v.setRepeatCount(-1);
            this.v.setRepeatMode(2);
            this.v.addUpdateListener(new AUListenerS227S0100000_44(this, 6));
            this.v.start();
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.02f, 0.95f, 1.02f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(600L);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(-1);
        this.u.startAnimation(scaleAnimation);
    }

    public final void LJJIFFI() {
        int i;
        String string;
        if (!TextUtils.isEmpty(this.D) && !LJJ()) {
            TextView textView = this.f4521t;
            if (textView != null) {
                if (textView.getText() != null) {
                    string = this.f4521t.getText().toString();
                } else {
                    string = "";
                }
                this.C = string;
            }
            this.B = true;
            TextView textView2 = this.f4521t;
            if (textView2 != null) {
                if (TextUtils.equals(this.D, "chat_merge")) {
                    i = R.string.__res_0x7f111971;
                } else {
                    i = R.string.__res_0x7f11b76a;
                }
                textView2.setText(i);
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(this.d));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(this.d));
        eventMapBuilderNewBuilder.appendParam("show_content", this.D);
        eventMapBuilderNewBuilder.appendParam("is_own_video", LJJ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_highlight", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VideoShareView", "com.ss.android.ugc.aweme.feed.ui.VideoShareView", "replaceShareText", "()V", "0");
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZ(VideoItemParams videoItemParams) {
        LJ(videoItemParams);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJ(VideoItemParams videoItemParams) {
        super.LJ(videoItemParams);
        if (videoItemParams != null) {
            this.z = videoItemParams.LJJIZ();
        }
    }

    public final void LJIJI(final Map<String, Object> map) {
        if (this.x) {
            this.x = false;
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19Z6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.s.setPadding(0, 0, 0, 0);
                    this.b.LJIJ(map);
                    C19Z4 c19z4 = this.b;
                    if (c19z4.B) {
                        TextView textView = c19z4.f4521t;
                        if (textView != null) {
                            textView.setText(c19z4.C);
                        }
                        this.b.B = false;
                    }
                }
            }, false));
        }
        LJJIIJZLJL();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIJJ(this, view);
        } else {
            OperateMonitor.onClick(view, C19Z4.class.getName());
            LJIJJ(this, view);
        }
    }

    public C19Z4(View view) {
        super(view);
        this.v = ObjectAnimator.ofFloat(1.02f, 0.95f);
        this.w = false;
        this.x = false;
        this.y = 0L;
        this.A = false;
        this.D = "";
        this.E = Keva.getRepo("CLICK_SHARE_RECORDER");
        this.F = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L2e
            java.lang.String r0 = "isInActivityState"
            java.lang.Object r2 = r4.get(r0)
            java.lang.String r0 = "isSelfAweme"
            java.lang.Object r1 = r4.get(r0)
            if (r2 == 0) goto L3b
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto L3b
            if (r1 == 0) goto L3b
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 != 0) goto L3b
        L22:
            boolean r0 = r3.LJIL()
            if (r0 != 0) goto L3b
            android.util.LruCache<java.lang.String, android.graphics.drawable.Drawable> r0 = com.ss.android.ugc.aweme.festival.common.FestivalResHandler.LIZ
            r3.LJJII(r4)
            return
        L2e:
            boolean r0 = X.C0W45.LIZLLL()
            if (r0 == 0) goto L3b
            boolean r0 = r3.LJJ()
            if (r0 != 0) goto L3b
            goto L22
        L3b:
            r3.LJJII(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19Z4.LJJIII(java.util.Map):void");
    }

    @Override // X.AbstractC21601019Yv
    public final void LJFF(View view) {
        View viewLIZ = C14L0.LIZ(this.i, R.layout.__res_0x7f0d090c);
        this.k = viewLIZ;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.x62);
        this.s = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.x37);
        this.f4521t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.x1__res_0x7f0a9cee);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.share_container);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4521t, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.u, ViewUtils.LJIIIIZZ());
        this.r.setContentDescription(this.i.getString(R.string.__res_0x7f118050, ""));
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("video_show_share_guide_animation", this.b, false);
        c1318760kJT.al1("video_show_dou_plus_guide_animation", this.b, false);
        c1318760kJT.al1("video_stop_dou_plus_guide_animation", this.b, false);
        c1318760kJT.al1("video_show_dou_plus_guid_animation_for_new_user", this.b, false);
        c1318760kJT.al1("show_dou_pop", this.b, false);
        c1318760kJT.al1("video_on_pause", this.b, false);
        c1318760kJT.al1("on_page_unselected", this.b, false);
        c1318760kJT.al1("on_page_selected", this.b, false);
        c1318760kJT.al1("image_pause", this.b, false);
        c1318760kJT.al1("on_image_page_selected", this.b, false);
        c1318760kJT.al1("show_festival_activity_icon", this.b, false);
        c1318760kJT.al1("awesome_update_backup_data", this.b, false);
        c1318760kJT.al1("video_show_flip_share_drawable", this.b, false);
        c1318760kJT.al1("key_story_event", this.b, false);
    }

    @Override // X.AbstractC21601019Yv
    public final C09BC LJIILLIIL(C09BC c09bc) {
        C09BC c09bc2 = null;
        if (c09bc == null) {
            return null;
        }
        super.LJIILLIIL(c09bc);
        if (c09bc.LIZ.equals("video_params")) {
            if (this.d == null) {
                return null;
            }
            HashMap map = new HashMap();
            c09bc2 = new C09BC("ui_state", map);
            map.put("aweme_state", this.d);
            this.d.getAuthor();
            map.put("isInActivityState", Boolean.valueOf(C0W45.LIZLLL()));
            map.put("isSelfAweme", Boolean.valueOf(LJJ()));
            boolean z = false;
            if (!LJJ() && PrivacyPermissionService.LIZIZ.LIZ(this.d)) {
                Aweme aweme = this.d;
                int i = this.g;
                if (!aweme.isCollected() || i != 2016) {
                    z = true;
                }
            }
            map.put("share_enable_state", Boolean.valueOf(z));
        }
        return c09bc2;
    }

    public final void LJIJ(Map<String, Object> map) {
        this.u.animate().cancel();
        Animation animation = this.u.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        if (this.v.isRunning()) {
            this.v.end();
        }
        if (C0W45.LIZLLL()) {
            LJJIII(map);
        } else if (this.A) {
            Aweme aweme = this.d;
            if (aweme != null) {
                aweme.isAd();
            }
            if (C192240102p.LIZ(this.d)) {
                this.s.setImageResource(R.drawable.__res_0x7f081426);
            } else {
                this.s.setImageResource(R.drawable.__res_0x7f08424b);
            }
        } else {
            LJJII(map);
        }
        this.u.setScaleX(1.0f);
        this.u.setScaleY(1.0f);
    }

    public final CharSequence LJIJJLI(long j) {
        if (ABManager.getInstance().getIntValue(true, "share_button_style", 31744, 0) == 2) {
            if (LargeFontModeService.LIZ().isLargeFontMode()) {
                TextView textView = this.f4521t;
                if (textView != null) {
                    textView.setTextSize(1, LargeFontModeService.LIZ().getCurrentFontScale() * 10.0f);
                }
            } else {
                TextView textView2 = this.f4521t;
                if (textView2 != null) {
                    textView2.setTextSize(1, 10.0f);
                }
            }
            return this.f4521t.getContext().getResources().getText(R.string.__res_0x7f11b76a);
        }
        if (ABManager.getInstance().getIntValue(true, "share_button_style", 31744, 0) == 3) {
            if (LargeFontModeService.LIZ().isLargeFontMode()) {
                TextView textView3 = this.f4521t;
                if (textView3 != null) {
                    textView3.setTextSize(1, LargeFontModeService.LIZ().getCurrentFontScale() * 12.0f);
                }
            } else {
                TextView textView4 = this.f4521t;
                if (textView4 != null) {
                    textView4.setTextSize(1, 12.0f);
                }
            }
            return C1HGI.LIZ(j);
        }
        return null;
    }

    public final void LJJIIJ(int i) {
        Aweme aweme;
        if (this.F || this.x || C10W6.LJIIIZ() || (aweme = this.d) == null || PrivacyPermissionService.LIZIZ.LIZ(aweme) || this.w || LJIL() || C817990VwA.LIZ(this.d)) {
            return;
        }
        if (i != 2) {
            C1150430fvy c1150430fvy = C0LNQ.LIZ;
            if (c1150430fvy.LIZIZ(this.d.getAid()) || !ShareUtilImpl.LJJJLIIL().LJJIJLIJ(i)) {
                return;
            }
            c1150430fvy.LIZ(this.d.getAid());
            ShareUtilImpl.LJJJLIIL().LJIIZILJ(i);
        }
        this.x = true;
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new C19ZB(this, i), false));
    }

    public final void LJJII(Map<String, Object> map) {
        Aweme aweme;
        if (map != null) {
            aweme = (Aweme) map.get("aweme_state");
        } else {
            aweme = this.d;
        }
        if (!C10W6.LJIIIZ() && !LJIL()) {
            if (aweme != null) {
                if (aweme.getAuthor() != null && TextUtils.equals(aweme.getAuthor().getUid(), AccountProxyService.userService().getCurUserId())) {
                    aweme.isAd();
                    if (C192240102p.LIZ(this.d)) {
                        this.s.setImageResource(R.drawable.__res_0x7f081426);
                        return;
                    } else {
                        this.s.setImageResource(R.drawable.__res_0x7f08424b);
                        return;
                    }
                }
                try {
                    aweme.isAd();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid43", "res6fesic", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            int iLIZ = C1348650l5g.LIZ(aweme);
            if (iLIZ > 0) {
                this.s.setImageResource(iLIZ);
                return;
            } else {
                this.s.setImageResource(R.drawable.__res_0x7f084220);
                return;
            }
        }
        if (aweme != null) {
            aweme.isAd();
        }
        this.s.setImageResource(R.drawable.__res_0x7f08424b);
        ViewUtils.LJIILIIL(this.f4521t, 8);
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZLLL(C09BC c09bc) throws Resources.NotFoundException {
        CharSequence charSequenceLJIJJLI;
        if (!this.c) {
            this.c = true;
            View view = this.j;
            if (view instanceof FrameLayout) {
                ((ViewGroup) view).addView(this.k);
            }
        }
        if (c09bc == null) {
            return;
        }
        Object obj = c09bc.LIZIZ;
        if (obj == null) {
            obj = null;
        }
        HashMap map = (HashMap) obj;
        final Aweme aweme = (Aweme) map.get("aweme_state");
        if (aweme != null) {
            if (this.c) {
                C1012950cME.LIZJ(this.j);
            } else {
                C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19Z3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1012950cME.LIZJ(this.a.j);
                    }
                }, false));
            }
            this.u.setVisibility(0);
            TextView textView = this.f4521t;
            if (textView != null) {
                textView.setVisibility(0);
            }
            LJJIII(map);
            if (((Boolean) map.get("share_enable_state")).booleanValue()) {
                this.u.setAlpha(0.5f);
                this.u.setEnabled(false);
            } else {
                this.u.setAlpha(1.0f);
                this.u.setEnabled(true);
            }
            if (C1027220cjF.LIZIZ().isHuaweiFoldableDevice()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.u, new View.OnLongClickListener() { // from class: X.19Za
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        String shareLinkDesc;
                        Aweme aweme2 = aweme;
                        ShareInfo shareInfo = aweme2.getShareInfo();
                        if (shareInfo == null) {
                            shareLinkDesc = "";
                        } else {
                            shareLinkDesc = shareInfo.getShareLinkDesc();
                        }
                        String shareUrl = aweme2.getShareUrl();
                        try {
                            shareUrl = String.format(shareLinkDesc, aweme2.getShareUrl());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid43", "lam55oui$", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("conversion errror : ");
                            sb.append(shareLinkDesc);
                            CrashlyticsWrapper.log(6, "VideoShareView", StringBuilderCache.release(sb));
                        }
                        ClipData clipDataNewPlainText = ClipData.newPlainText("drag_share", shareUrl);
                        C21561719Js c21561719Js = new C21561719Js(view2);
                        if (Build.VERSION.SDK_INT >= 24) {
                            view2.startDragAndDrop(clipDataNewPlainText, c21561719Js, null, 257);
                            return true;
                        }
                        view2.startDrag(clipDataNewPlainText, c21561719Js, null, 257);
                        return true;
                    }
                });
            }
            User author = aweme.getAuthor();
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null && author != null) {
                if (!TextUtils.equals(AccountProxyService.userService().getCurUserId(), author.getUid()) && !LJIL()) {
                    long shareCount = statistics.getShareCount();
                    int intValue = ABManager.getInstance().getIntValue(true, "show_share_text_for_new_user", 31744, 0);
                    if (intValue != 0) {
                        if (intValue == 2) {
                            if (this.E.getBoolean("HAS_CLICK_SHARE", false)) {
                                if (LargeFontModeService.LIZ().isLargeFontMode()) {
                                    TextView textView2 = this.f4521t;
                                    if (textView2 != null) {
                                        textView2.setTextSize(1, LargeFontModeService.LIZ().getCurrentFontScale() * 12.0f);
                                    }
                                } else {
                                    TextView textView3 = this.f4521t;
                                    if (textView3 != null) {
                                        textView3.setTextSize(1, 12.0f);
                                    }
                                }
                                charSequenceLJIJJLI = C1HGI.LIZ(shareCount);
                            } else {
                                charSequenceLJIJJLI = this.f4521t.getContext().getResources().getText(R.string.__res_0x7f11b76a);
                                if (LargeFontModeService.LIZ().isLargeFontMode()) {
                                    TextView textView4 = this.f4521t;
                                    if (textView4 != null) {
                                        textView4.setTextSize(1, LargeFontModeService.LIZ().getCurrentFontScale() * 10.0f);
                                    }
                                } else {
                                    TextView textView5 = this.f4521t;
                                    if (textView5 != null) {
                                        textView5.setTextSize(1, 10.0f);
                                    }
                                }
                            }
                        } else {
                            charSequenceLJIJJLI = LJIJJLI(shareCount);
                        }
                    } else if (shareCount == 0) {
                        charSequenceLJIJJLI = this.i.getString(R.string.__res_0x7f117ff1);
                        if (LargeFontModeService.LIZ().isLargeFontMode()) {
                            TextView textView6 = this.f4521t;
                            if (textView6 != null) {
                                textView6.setTextSize(1, LargeFontModeService.LIZ().getCurrentFontScale() * 12.0f);
                            }
                        } else {
                            TextView textView7 = this.f4521t;
                            if (textView7 != null) {
                                textView7.setTextSize(1, 12.0f);
                            }
                        }
                    } else {
                        charSequenceLJIJJLI = LJIJJLI(shareCount);
                    }
                    if (charSequenceLJIJJLI == null) {
                        TextView textView8 = this.f4521t;
                        if (textView8 != null) {
                            textView8.setVisibility(8);
                        }
                    } else {
                        TextView textView9 = this.f4521t;
                        if (textView9 != null) {
                            textView9.setVisibility(0);
                            this.f4521t.setText(charSequenceLJIJJLI);
                        }
                    }
                } else {
                    TextView textView10 = this.f4521t;
                    if (textView10 != null) {
                        textView10.setText("");
                    }
                }
            } else {
                TextView textView11 = this.f4521t;
                if (textView11 != null) {
                    textView11.setVisibility(8);
                }
            }
            if (C10W6.LJIIIZ()) {
                Aweme aweme2 = this.d;
                if (aweme2 != null) {
                    aweme2.isAd();
                }
                this.s.setImageResource(R.drawable.__res_0x7f08424b);
                ViewUtils.LJIILIIL(this.f4521t, 8);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // X.AbstractC21601019Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C09BC r9) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19Z4.LJIIL(X.09BC):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0397  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(X.C19Z4 r22, android.view.View r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19Z4.LJIJJ(X.19Z4, android.view.View):void");
    }
}
