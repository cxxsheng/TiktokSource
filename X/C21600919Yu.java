package X;

import Y.ARunnableS54S1100000_44;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.festival.common.FestivalResHandler;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.19Yu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21600919Yu extends AbstractC21601019Yv {
    public TextSwitcher r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f4518t;
    public View u;

    @Override // X.AbstractC21601019Yv
    public final void LJIILJJIL() {
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIJJI() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZ(VideoItemParams videoItemParams) {
        LJ(videoItemParams);
    }

    public C21600919Yu(View view) {
        super(view);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC21601019Yv
    public final boolean LJIIIIZZ(C09BC c09bc) {
        View view;
        if (c09bc.LIZ.equals("video_open_comment_dialog")) {
            if (this.d != null && this.k != null && (view = this.u) != null) {
                view.callOnClick();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("show_festival_activity_icon", this.b, false);
        c1318760kJT.al1("video_open_comment_like_list", this.b, false);
        c1318760kJT.al1("video_open_comment_dialog", this.b, false);
        c1318760kJT.al1("key_story_event", this.b, false);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIL(C09BC c09bc) {
        if (c09bc == null) {
            return;
        }
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS54S1100000_44(this, c09bc.LIZ, 3), false));
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        if (c21629419e5 != null && 14 == c21629419e5.LIZ) {
            String str = (String) c21629419e5.LIZIZ;
            Aweme aweme = this.d;
            if (aweme != null && StringUtils.equal(aweme.getAid(), str)) {
                LJIJJ(null);
            }
        }
    }

    public final void LJIJ(String str) {
        this.u.setContentDescription(this.i.getString(R.string.__res_0x7f11162d, str));
        this.f4518t.setContentDescription(this.i.getString(R.string.__res_0x7f11162d, str));
    }

    public final void LJIJI(Map<String, Object> map) {
        Object obj = map.get("isInActivityState");
        if (obj != null && !((Boolean) obj).booleanValue()) {
            return;
        }
        LruCache<String, Drawable> lruCache = FestivalResHandler.LIZ;
        this.f4518t.setImageDrawable(ContextCompat.getDrawable(this.i, R.drawable.__res_0x7f084216));
    }

    @Subscribe
    public void onCommentEvent(C1051100dLl c1051100dLl) {
        Object[] objArr;
        String str;
        int i = c1051100dLl.LIZ;
        if (i == 3 || i == 4 || i == 8) {
            Object obj = c1051100dLl.LIZIZ;
            if ((obj instanceof Object[]) && (objArr = (Object[]) obj) != null && objArr.length == 2) {
                Object obj2 = objArr[0];
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Aweme aweme = this.d;
                if (aweme != null && str != null && TextUtils.equals(aweme.getAid(), str)) {
                    LJIJJ(null);
                }
            }
        }
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZLLL(C09BC c09bc) {
        TextSwitcher textSwitcher;
        TextSwitcher textSwitcher2;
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
        Aweme aweme = (Aweme) map.get("aweme_state");
        if (aweme == null) {
            return;
        }
        C1012950cME.LIZJ(this.j);
        LJIJI(map);
        LJIJJ(map);
        if (map.get("adViewControllerState") != null) {
            map.get("adViewControllerState");
            C1077570e2S.LIZ.getClass();
            if ((C1077570e2S.LIZ(aweme) || !CommonAdDataBaseUtils.LJLILLLLZI(aweme)) && (textSwitcher = this.r) != null) {
                int i = 0;
                if (aweme.isCmtSwt() || CommonAdDataBaseUtils.LJJIL(aweme)) {
                    i = 4;
                }
                textSwitcher.setVisibility(i);
            }
            if (aweme.isDelete() && (textSwitcher2 = this.r) != null) {
                textSwitcher2.setVisibility(4);
            }
        }
    }

    @Override // X.AbstractC21601019Yv
    public final C09BC LJIILLIIL(C09BC c09bc) {
        Object obj = null;
        if (c09bc == null) {
            return null;
        }
        super.LJIILLIIL(c09bc);
        if (!c09bc.LIZ.equals("video_params")) {
            return null;
        }
        HashMap map = new HashMap();
        C09BC c09bc2 = new C09BC("ui_state", map);
        map.put("aweme_state", this.d);
        map.put("isInActivityState", Boolean.valueOf(C0W45.LIZLLL()));
        Object obj2 = c09bc.LIZIZ;
        if (obj2 != null) {
            obj = obj2;
        }
        map.put("adViewControllerState", ((VideoItemParams) obj).LJ());
        return c09bc2;
    }

    @Override // X.AbstractC21601019Yv
    public final void LJFF(View view) {
        synchronized (this) {
            View viewLIZ = C14L0.LIZ(this.i, R.layout.__res_0x7f0d08f8);
            this.k = viewLIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.eez);
            this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                viewLIZ = C462270Hxm.LIZ(C21600919Yu.class.getName(), viewLIZ, this.i, R.layout.__res_0x7f0d08f8);
                this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.eez);
            }
            TextSwitcher textSwitcher = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.d_k);
            this.r = textSwitcher;
            if (textSwitcher.getChildCount() == 0) {
                this.r.setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0VvH
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        C21600919Yu c21600919Yu = this.LIZ;
                        c21600919Yu.getClass();
                        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(c21600919Yu.i, R.style.__res_0x7f1206f9));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
                        dmtTextView.setGravity(17);
                        return dmtTextView;
                    }
                });
            } else if (this.r.getDisplayedChild() != 0) {
                this.r.setDisplayedChild(0);
            }
            this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.comment_container);
            this.f4518t = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.d_j_res_0x7f0a2055);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new View.OnClickListener() { // from class: X.0dus
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1072870dus.class.getName());
                        LIZ(this, view2);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.ViewOnClickListenerC1072870dus r5, android.view.View r6) {
                    /*
                        Method dump skipped, instructions count: 466
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1072870dus.LIZ(X.0dus, android.view.View):void");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, new View.OnClickListener() { // from class: X.0dus
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1072870dus.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1072870dus v, View v2) {
                    /*
                        Method dump skipped, instructions count: 466
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1072870dus.LIZ(X.0dus, android.view.View):void");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, new View.OnClickListener() { // from class: X.0dus
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1072870dus.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1072870dus v, View v2) {
                    /*
                        Method dump skipped, instructions count: 466
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1072870dus.LIZ(X.0dus, android.view.View):void");
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.s, ViewUtils.LJIIIIZZ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L19
            java.lang.String r0 = "aweme_state"
            java.lang.Object r6 = r10.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
            if (r6 == 0) goto L4a
        Lc:
            boolean r0 = r6.isDelete()
            if (r0 == 0) goto L47
            android.widget.TextSwitcher r1 = r9.r
            r0 = 4
            r1.setVisibility(r0)
            return
        L19:
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r9.d
            if (r6 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r6.getStatistics()
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.lang.String r0 = r6.getAid()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getAwemeById(r0)
            if (r1 == 0) goto Lc
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r2 = r6.getStatistics()
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            long r0 = r0.getCommentCount()
            r2.setCommentCount(r0)
            goto Lc
        L47:
            r6.isAd()
        L4a:
            android.widget.TextSwitcher r0 = r9.r
            r5 = 0
            r0.setVisibility(r5)
            android.view.View r0 = r9.s
            r0.setVisibility(r5)
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            boolean r0 = r0.LLII(r6)
            r7 = 0
            if (r0 != 0) goto Laa
            boolean r0 = X.C2026907q4.LIZIZ(r6)
            if (r0 != 0) goto Laa
            if (r6 == 0) goto Laa
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r6.getStatistics()
            if (r0 == 0) goto Laa
            long r2 = r0.getCommentCount()
            com.ss.android.ugc.aweme.commercialize.model.CommentStruct r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.getAdCommentStruct(r6)
            if (r0 == 0) goto L85
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto L85
            r0 = 1
            long r2 = r2 + r0
        L85:
            com.ss.android.ugc.aweme.comment.services.CommentService r4 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r9.d
            java.lang.String r0 = r9.e
            com.ss.android.ugc.aweme.commercialize.model.CommentStruct r0 = r4.LJIIIZ(r1, r0)
            if (r0 == 0) goto La1
            if (r6 == 0) goto Lb2
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r6.getStatistics()
            if (r0 == 0) goto Lb2
            long r2 = r0.getCommentCount()
            long r0 = (long) r5
            long r2 = r2 + r0
        La1:
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 < 0) goto Lb2
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto Lb2
            goto Lad
        Laa:
            r2 = 0
            goto L85
        Lad:
            java.lang.String r1 = X.C1HGI.LIZ(r2)     // Catch: java.lang.Exception -> Lbd
            goto Lb4
        Lb2:
            java.lang.String r1 = "评论"
        Lb4:
            android.widget.TextSwitcher r0 = r9.r     // Catch: java.lang.Exception -> Lbd
            r0.setCurrentText(r1)     // Catch: java.lang.Exception -> Lbd
            r9.LJIJ(r1)     // Catch: java.lang.Exception -> Lbd
            return
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.ui.vid225"
            java.lang.String r2 = "ucom1v"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
            android.widget.TextSwitcher r1 = r9.r
            java.lang.String r0 = "0"
            r1.setCurrentText(r0)
            r9.LJIJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21600919Yu.LJIJJ(java.util.Map):void");
    }
}
