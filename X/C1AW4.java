package X;

import X.C0XNL;
import X.C1079740e5x;
import X.C1AW2;
import X.C1AW3;
import X.C1AW9;
import X.C1AWC;
import X.C2184711AVm;
import X.C779860Ubl;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.utils.AwemeUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeIntroductionViewHolder;
import com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder;
import com.ss.android.ugc.incentive_social.goldlike.ui.GoldLikeInteractionFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AW4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AW4 extends AbstractC19301710Wm<C1AW2> {
    public final boolean A;
    public List<String> B;
    public final Fragment y;
    public final String z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0) {
            C1AW2 c1aw2 = (C1AW2) this.mItems.get(i);
            if (c1aw2.LIZLLL != null && c1aw2.LJ != null) {
                return 1;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLZLL(List<String> highLightUserList) {
        Intrinsics.checkNotNullParameter(highLightUserList, "highLightUserList");
        this.B = highLightUserList;
        for (Object obj : highLightUserList) {
            LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
            if (obj != null) {
                C1AWY.LIZIZ.put(obj, Boolean.FALSE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1492, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new GoldLikeIntroductionViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.A);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1493, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new GoldLikeViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.y, this.z, this.A);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String uid;
        final GoldLikeViewHolder goldLikeViewHolder;
        String uid2;
        UrlModel avatarThumb;
        Aweme aweme;
        String str;
        String uid3;
        String uid4;
        String uid5;
        ViewGroup viewGroup;
        Boolean bool;
        GoldLikeIntroductionViewHolder goldLikeIntroductionViewHolder;
        String strLIZ;
        Context context;
        final C1AW2 userInfo = (C1AW2) this.mItems.get(i);
        String str2 = "";
        String str3 = null;
        if (getItemViewType(i) == 1) {
            if ((viewHolder instanceof GoldLikeIntroductionViewHolder) && (goldLikeIntroductionViewHolder = (GoldLikeIntroductionViewHolder) viewHolder) != null) {
                goldLikeIntroductionViewHolder.h = this;
                Intrinsics.checkNotNull(userInfo);
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                Fragment fragment = goldLikeIntroductionViewHolder.a;
                if (fragment != null && (context = fragment.getContext()) != null) {
                    goldLikeIntroductionViewHolder.e.setTextColor(C20853916cI.LIZ(R.color.TextPrimary, context, goldLikeIntroductionViewHolder.b));
                    if (goldLikeIntroductionViewHolder.b) {
                        goldLikeIntroductionViewHolder.f.setTextColor(C847820X7p.LIZJ(R.color.__res_0x7f060187, context));
                        goldLikeIntroductionViewHolder.g.setColorFilter(new PorterDuffColorFilter(C847820X7p.LIZJ(R.color.__res_0x7f060187, context), PorterDuff.Mode.SRC_IN));
                        goldLikeIntroductionViewHolder.d.setColorFilter(new PorterDuffColorFilter(C847820X7p.LIZJ(R.color.__res_0x7f060004, context), PorterDuff.Mode.SRC_ATOP));
                    } else {
                        goldLikeIntroductionViewHolder.f.setTextColor(C847820X7p.LIZ(R.color.__res_0x7f060d6d, context));
                        goldLikeIntroductionViewHolder.d.setColorFilter(new PorterDuffColorFilter(C847820X7p.LIZJ(R.color.__res_0x7f060d6c, context), PorterDuff.Mode.SRC_ATOP));
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GoldLikeIntroductionViewHolder onBindUser: ");
                String str4 = userInfo.LIZLLL;
                if (str4 != null) {
                    str2 = str4;
                }
                sb.append(str2);
                sb.append(' ');
                sb.append(userInfo.LJ);
                C779860Ubl.LIZJ("GoldLikeIntroductionViewHolder", StringBuilderCache.release(sb));
                String str5 = userInfo.LIZLLL;
                if (str5 != null) {
                    goldLikeIntroductionViewHolder.e.setText(str5);
                }
                String str6 = userInfo.LJ;
                if (str6 != null) {
                    goldLikeIntroductionViewHolder.f.setText(str6);
                }
                if (userInfo.LJFF) {
                    strLIZ = C1AWB.LIZ().LIZJ();
                } else {
                    strLIZ = C1AWB.LIZ().LIZ();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZ);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(goldLikeIntroductionViewHolder.d);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            return;
        }
        User userLIZIZ = userInfo.LIZIZ();
        if (userLIZIZ != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        if (!(viewHolder instanceof GoldLikeViewHolder) || (goldLikeViewHolder = (GoldLikeViewHolder) viewHolder) == null) {
            return;
        }
        Intrinsics.checkNotNull(userInfo);
        boolean zContains = CollectionsKt___CollectionsKt.contains(this.B, uid);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("goldLike list onBindUser: uid=");
        User userLIZIZ2 = userInfo.LIZIZ();
        if (userLIZIZ2 == null || (uid2 = userLIZIZ2.getUid()) == null) {
            uid2 = "";
        }
        sb2.append(uid2);
        sb2.append(" followStatus=");
        sb2.append(userInfo.LIZ());
        sb2.append(" needHighLight=");
        sb2.append(zContains);
        C779860Ubl.LIZJ("GoldLikeViewHolder", StringBuilderCache.release(sb2));
        goldLikeViewHolder.k = userInfo;
        User userLIZIZ3 = userInfo.LIZIZ();
        goldLikeViewHolder.i = userLIZIZ3;
        AvatarImageView avatarImageView = goldLikeViewHolder.d;
        if (userLIZIZ3 != null) {
            avatarThumb = userLIZIZ3.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        FrescoHelper.LJIIJJI(avatarThumb, avatarImageView);
        User user = goldLikeViewHolder.i;
        if (user != null) {
            RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) goldLikeViewHolder.o.getValue();
            goldLikeViewHolder.getAdapterPosition();
            relationUserNameBlock.LIZ(user);
            C19442610vF c19442610vF = goldLikeViewHolder.p;
            if (c19442610vF != null) {
                c19442610vF.LJ(user);
            }
        }
        if (goldLikeViewHolder.i2()) {
            int iLIZ = C1AW3.LIZ(userInfo.LIZ());
            goldLikeViewHolder.j2(iLIZ);
            boolean zBooleanValue = false;
            if (iLIZ == 3) {
                ViewGroup viewGroup2 = goldLikeViewHolder.h;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
            } else {
                ViewGroup viewGroup3 = goldLikeViewHolder.h;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
            }
            if (zContains) {
                User user2 = goldLikeViewHolder.i;
                if (user2 != null) {
                    uid5 = user2.getUid();
                } else {
                    uid5 = null;
                }
                LruCache<String, C1AWZ> lruCache = C1AWY.LIZ;
                if (uid5 != null && (bool = C1AWY.LIZIZ.get(uid5)) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                if (goldLikeViewHolder.k != null && (viewGroup = goldLikeViewHolder.c) != null && !zBooleanValue) {
                    TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0d5C
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0085  */
                        /* JADX WARN: Removed duplicated region for block: B:9:0x0063  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                r5 = this;
                                com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder r2 = r1
                                android.content.Context r0 = r2.l
                                boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
                                java.lang.String r3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
                                r4 = 0
                                if (r0 == 0) goto L63
                                X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
                                r0.getClass()
                                com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
                                android.content.Context r0 = r2.l
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                                androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
                                boolean r0 = r1.LJJII(r0)
                                if (r0 == 0) goto L63
                                r1 = 2131099712(0x7f060040, float:1.7811785E38)
                            L24:
                                com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder r0 = r1
                                android.view.ViewGroup r3 = r0.c
                                r0 = 2
                                int[] r2 = new int[r0]
                                android.content.Context r0 = r3.getContext()
                                int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
                                r2[r4] = r0
                                com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder r0 = r1
                                android.view.ViewGroup r0 = r0.c
                                android.content.Context r1 = r0.getContext()
                                r0 = 2131100006(0x7f060166, float:1.7812381E38)
                                int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                                r0 = 1
                                r2[r0] = r1
                                java.lang.String r0 = "backgroundColor"
                                android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofInt(r3, r0, r2)
                                java.lang.String r0 = "ofInt(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                                r0 = 3000(0xbb8, double:1.482E-320)
                                r2.setDuration(r0)
                                android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
                                r0.<init>()
                                r2.setEvaluator(r0)
                                r2.start()
                                return
                            L63:
                                com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder r2 = r1
                                android.content.Context r0 = r2.l
                                boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
                                if (r0 == 0) goto L85
                                X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
                                r0.getClass()
                                com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
                                android.content.Context r0 = r2.l
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                                androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
                                boolean r0 = r1.LJJIJIL(r0)
                                if (r0 == 0) goto L85
                                r1 = 2131099793(0x7f060091, float:1.781195E38)
                                goto L24
                            L85:
                                r1 = 2131099708(0x7f06003c, float:1.7811777E38)
                                goto L24
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1040830d5C.run():void");
                        }
                    }, 300L);
                    if (uid5 != null) {
                        C1AWY.LIZIZ.put(uid5, Boolean.TRUE);
                    }
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(goldLikeViewHolder.e, new View.OnClickListener() { // from class: com.ss.android.ugc.incentive_social.goldlike.adapter.GoldLikeViewHolder$onBindUser$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, GoldLikeViewHolder$onBindUser$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(GoldLikeViewHolder$onBindUser$2 goldLikeViewHolder$onBindUser$2, View view) {
                int iLIZ2;
                FragmentActivity activity;
                String str7;
                String uid6;
                String authorUid;
                int iLIZ3;
                GoldLikeViewHolder goldLikeViewHolder2 = goldLikeViewHolder;
                String simpleName = null;
                if (goldLikeViewHolder2.i != null && goldLikeViewHolder2.i2() && (iLIZ2 = C1AW3.LIZ(userInfo.LIZ())) <= 3) {
                    GoldLikeViewHolder goldLikeViewHolder3 = goldLikeViewHolder;
                    String str8 = "";
                    if (goldLikeViewHolder3.k != null) {
                        goldLikeViewHolder3.e.setClickable(false);
                        goldLikeViewHolder3.f.setText("");
                        C1AW2 c1aw2 = goldLikeViewHolder3.k;
                        if (c1aw2 != null) {
                            iLIZ3 = c1aw2.LIZ();
                        } else {
                            iLIZ3 = -1;
                        }
                        int iLIZ4 = C1AW3.LIZ(iLIZ3);
                        if (iLIZ4 != 1 && iLIZ4 != 2) {
                            goldLikeViewHolder3.g.setImageResource(R.drawable.__res_0x7f082377);
                        } else {
                            goldLikeViewHolder3.g.setImageResource(R.drawable.__res_0x7f082378);
                        }
                        goldLikeViewHolder3.g.setVisibility(0);
                        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                        goldLikeViewHolder3.j = rotateAnimation;
                        rotateAnimation.setDuration(800L);
                        rotateAnimation.setFillAfter(true);
                        rotateAnimation.setInterpolator(new LinearInterpolator());
                        rotateAnimation.setRepeatMode(1);
                        rotateAnimation.setRepeatCount(-1);
                        goldLikeViewHolder3.g.startAnimation(goldLikeViewHolder3.j);
                    }
                    C1AW9 c1aw9H2 = goldLikeViewHolder.h2();
                    if (c1aw9H2 != null) {
                        Fragment fragment2 = goldLikeViewHolder.a;
                        if (fragment2 != null) {
                            activity = fragment2.getActivity();
                        } else {
                            activity = null;
                        }
                        C1AW2 userInfo2 = userInfo;
                        C2184711AVm followBtnProxy = (C2184711AVm) goldLikeViewHolder.n.getValue();
                        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(goldLikeViewHolder, 796);
                        Intrinsics.checkNotNullParameter(userInfo2, "userInfo");
                        Intrinsics.checkNotNullParameter(followBtnProxy, "followBtnProxy");
                        if (iLIZ2 != 1 && iLIZ2 != 2) {
                            if (iLIZ2 == 3 && activity != null) {
                                try {
                                    User userLIZIZ4 = userInfo2.LIZIZ();
                                    if (userLIZIZ4 != null) {
                                        if (GoldLikeInteractionDowngradeImpl.LIZ().getCoinsLikeGiftType(c1aw9H2.c) != IGoldLikeInteraction.GoldLikeGiftType.GOLD_LIKE_DEFAULT) {
                                            str7 = "送的花";
                                        } else {
                                            str7 = "投的金币";
                                        }
                                        C1079740e5x.LIZ(activity, userLIZIZ4, c1aw9H2.c, str7, "comment_board_thanks_friends_gold_like");
                                        User curUser = AccountProxyService.userService().getCurUser();
                                        if (curUser == null || (uid6 = curUser.getUid()) == null) {
                                            uid6 = "";
                                        }
                                        Aweme aweme2 = c1aw9H2.c;
                                        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                                            str8 = authorUid;
                                        }
                                        boolean zEquals = TextUtils.equals(uid6, str8);
                                        C1AWC.LJFF(c1aw9H2.c, userInfo2.LIZIZ(), zEquals, true, c1aw9H2.f, C1AW3.LIZIZ(iLIZ2, zEquals), c1aw9H2.g);
                                    }
                                    aLambdaS930S0100000_46.invoke(3);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.gol6.vie1.gol28", "ohosbutcl", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("onHostButtonClick HOST_BTN_APPRECIATE error: ");
                                    sb3.append(e.getMessage());
                                    C779860Ubl.LIZIZ("GoldLikeViewModel", StringBuilderCache.release(sb3));
                                }
                            }
                        } else {
                            followBtnProxy.LIZ();
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(System.currentTimeMillis());
                        sb4.append(",2,");
                        sb4.append(goldLikeViewHolder$onBindUser$2.toString());
                        sb4.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb4.append(simpleName);
                        sb4.append(',');
                        sb4.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb4.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.inc1.gol6.ada.GoldLikeViewHolder$onBindUser$2", "com_ss_android_ugc_incentive_social_goldlike_adapter_GoldLikeViewHolder$onBindUser$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1AW9 c1aw9H2 = goldLikeViewHolder.h2();
        if (c1aw9H2 == null || (aweme = c1aw9H2.c) == null || !goldLikeViewHolder.i2()) {
            return;
        }
        String strLIZIZ = C1AW3.LIZIZ(C1AW3.LIZ(userInfo.LIZ()), true);
        User user3 = goldLikeViewHolder.i;
        C1AW9 c1aw9H22 = goldLikeViewHolder.h2();
        if (c1aw9H22 != null) {
            str = c1aw9H22.f;
        } else {
            str = null;
        }
        C1AW9 c1aw9H23 = goldLikeViewHolder.h2();
        if (c1aw9H23 != null) {
            str3 = c1aw9H23.g;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        StringBuilder sb3 = new StringBuilder();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        sb3.append(aid);
        sb3.append('_');
        if (user3 == null || (uid3 = user3.getUid()) == null) {
            uid3 = "";
        }
        sb3.append(uid3);
        eventMapBuilderNewBuilder.appendParam("cell_id", sb3.toString());
        AwemeUtils.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", AwemeUtils.LIZ());
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_page", str);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str3);
        eventMapBuilderNewBuilder.appendParam("is_author", 1);
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid2);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("cell_list_content", strLIZIZ);
        if (user3 != null && (uid4 = user3.getUid()) != null) {
            str2 = uid4;
        }
        eventMapBuilderNewBuilder.appendParam("cell_user_id", str2);
        eventMapBuilderNewBuilder.appendParam("left_cell_list_content", "null");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "com.ss.android.ugc.incentive_social.goldlike.GoldLikeEvent", "goldLikeCommentBoardCellShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public C1AW4(GoldLikeInteractionFragment fragment, String mNoticeAccountType, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mNoticeAccountType, "mNoticeAccountType");
        this.y = fragment;
        this.z = mNoticeAccountType;
        this.A = z;
        this.B = CollectionsKt__CollectionsKt.emptyList();
    }
}
