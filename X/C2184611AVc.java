package X;

import X.C0XNL;
import X.C2184711AVm;
import X.C2184721AVn;
import X.C2184741AVp;
import X.C2184761AVr;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder;
import com.ss.android.ugc.incentive_social.sendgold.ui.GoldInteractionFragment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184611AVc extends AbstractC19301710Wm<C2184761AVr> {
    public final Lazy A;
    public int B;
    public final Fragment y;
    public final String z;

    public C2184611AVc(GoldInteractionFragment fragment, String mNoticeAccountType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mNoticeAccountType, "mNoticeAccountType");
        this.y = fragment;
        this.z = mNoticeAccountType;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1017));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d147a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new GoldInteractionViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.z, this.B);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        UrlModel avatarThumb;
        Aweme aweme;
        String strLIZJ;
        String str;
        String str2;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder");
        final GoldInteractionViewHolder goldInteractionViewHolder = (GoldInteractionViewHolder) viewHolder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final C2184761AVr item = (C2184761AVr) obj;
        goldInteractionViewHolder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindUser, sendGoldState = ");
        sb.append(item.LJ());
        sb.append(", followStatus = ");
        sb.append(item.LIZIZ());
        sb.append(", repayType = ");
        sb.append(goldInteractionViewHolder.c);
        sb.append(", msgStatus = ");
        sb.append(item.LIZJ());
        ALog.i("InteractionViewHolder", StringBuilderCache.release(sb));
        User userLJFF = item.LJFF();
        goldInteractionViewHolder.h = userLJFF;
        goldInteractionViewHolder.j = item;
        AvatarImageView avatarImageView = goldInteractionViewHolder.f;
        String str3 = null;
        if (userLJFF != null) {
            avatarThumb = userLJFF.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        FrescoHelper.LJIIJJI(avatarThumb, avatarImageView);
        User user = goldInteractionViewHolder.h;
        if (user != null) {
            RelationUserNameBlock relationUserNameBlock = (RelationUserNameBlock) goldInteractionViewHolder.r.getValue();
            goldInteractionViewHolder.getAdapterPosition();
            relationUserNameBlock.LIZ(user);
            C19442610vF c19442610vF = goldInteractionViewHolder.q;
            if (c19442610vF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followUserBlock");
            } else {
                c19442610vF.LJ(user);
            }
        }
        TextView textView = goldInteractionViewHolder.g;
        String strLIZ = item.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        textView.setText(strLIZ);
        int iLIZ = C2184741AVp.LIZ(item.LJ(), item.LIZIZ(), goldInteractionViewHolder.c);
        if (goldInteractionViewHolder.j2()) {
            int iLIZLLL = C2184741AVp.LIZLLL(item.LIZIZ(), item.LIZJ(), goldInteractionViewHolder.c, item.LJ());
            goldInteractionViewHolder.m2(iLIZ);
            goldInteractionViewHolder.o2(iLIZLLL);
        } else {
            goldInteractionViewHolder.l2(item.LJ());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(goldInteractionViewHolder.l, new View.OnClickListener() { // from class: com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder$onBindUser$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, GoldInteractionViewHolder$onBindUser$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(GoldInteractionViewHolder$onBindUser$2 goldInteractionViewHolder$onBindUser$2, View view) {
                FragmentActivity activity;
                GoldInteractionViewHolder goldInteractionViewHolder2 = goldInteractionViewHolder;
                String simpleName = null;
                if (goldInteractionViewHolder2.h != null) {
                    C2184761AVr c2184761AVr = item;
                    int iLIZ2 = C2184741AVp.LIZ(c2184761AVr.LJ(), c2184761AVr.LIZIZ(), goldInteractionViewHolder2.c);
                    if (goldInteractionViewHolder2.j2()) {
                        if (iLIZ2 <= 4) {
                            goldInteractionViewHolder2.k2();
                            C2184721AVn c2184721AVnI2 = goldInteractionViewHolder2.i2();
                            if (c2184721AVnI2 != null) {
                                Fragment fragment = goldInteractionViewHolder2.a;
                                if (fragment != null) {
                                    activity = fragment.getActivity();
                                } else {
                                    activity = null;
                                }
                                c2184721AVnI2.dl1(goldInteractionViewHolder2.c, activity, c2184761AVr, (C2184711AVm) goldInteractionViewHolder2.e.getValue(), new ALambdaS518S0200000_46(goldInteractionViewHolder2, c2184761AVr, 162));
                            }
                        }
                    } else if (c2184761AVr.LJ() == 3) {
                        goldInteractionViewHolder2.k2();
                        C2184721AVn c2184721AVnI22 = goldInteractionViewHolder2.i2();
                        if (c2184721AVnI22 != null) {
                            c2184721AVnI22.Zk1(c2184761AVr, new ALambdaS930S0100000_46(goldInteractionViewHolder2, 800));
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(goldInteractionViewHolder$onBindUser$2.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ada.GoldInteractionViewHolder$onBindUser$2", "com_ss_android_ugc_incentive_social_sendgold_adapter_GoldInteractionViewHolder$onBindUser$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(goldInteractionViewHolder.n, new View.OnClickListener() { // from class: com.ss.android.ugc.incentive_social.sendgold.adapter.GoldInteractionViewHolder$onBindUser$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, GoldInteractionViewHolder$onBindUser$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(GoldInteractionViewHolder$onBindUser$3 goldInteractionViewHolder$onBindUser$3, View view) {
                FragmentActivity activity;
                GoldInteractionViewHolder goldInteractionViewHolder2 = goldInteractionViewHolder;
                String simpleName = null;
                if (goldInteractionViewHolder2.h != null) {
                    C2184761AVr c2184761AVr = item;
                    if (goldInteractionViewHolder2.j2()) {
                        if (goldInteractionViewHolder2.j != null) {
                            goldInteractionViewHolder2.n.setClickable(false);
                            goldInteractionViewHolder2.o.setText("");
                            goldInteractionViewHolder2.p.setImageResource(R.drawable.__res_0x7f082377);
                            goldInteractionViewHolder2.p.setVisibility(0);
                            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                            goldInteractionViewHolder2.i = rotateAnimation;
                            rotateAnimation.setDuration(800L);
                            rotateAnimation.setFillAfter(true);
                            rotateAnimation.setInterpolator(new LinearInterpolator());
                            rotateAnimation.setRepeatMode(1);
                            rotateAnimation.setRepeatCount(-1);
                            goldInteractionViewHolder2.p.startAnimation(goldInteractionViewHolder2.i);
                        }
                        C2184721AVn c2184721AVnI2 = goldInteractionViewHolder2.i2();
                        if (c2184721AVnI2 != null) {
                            Fragment fragment = goldInteractionViewHolder2.a;
                            if (fragment != null) {
                                activity = fragment.getActivity();
                            } else {
                                activity = null;
                            }
                            c2184721AVnI2.gl1(goldInteractionViewHolder2.c, activity, c2184761AVr, (C2184711AVm) goldInteractionViewHolder2.e.getValue(), new ALambdaS930S0100000_46(goldInteractionViewHolder2, 801));
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(goldInteractionViewHolder$onBindUser$3.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.sen7.ada.GoldInteractionViewHolder$onBindUser$3", "com_ss_android_ugc_incentive_social_sendgold_adapter_GoldInteractionViewHolder$onBindUser$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C2184721AVn c2184721AVnI2 = goldInteractionViewHolder.i2();
        if (c2184721AVnI2 != null && (aweme = c2184721AVnI2.g) != null) {
            boolean zJ2 = goldInteractionViewHolder.j2();
            int iLIZ2 = C2184741AVp.LIZ(item.LJ(), item.LIZIZ(), goldInteractionViewHolder.c);
            String strLIZIZ = C2184741AVp.LIZIZ(iLIZ2, goldInteractionViewHolder.c, C2184741AVp.LIZLLL(item.LIZIZ(), item.LIZJ(), goldInteractionViewHolder.c, item.LJ()), zJ2);
            if (goldInteractionViewHolder.c == 2) {
                strLIZJ = C2184741AVp.LIZJ(item.LIZIZ(), item.LIZJ());
            } else {
                strLIZJ = "null";
            }
            String str4 = "red_packet";
            if (zJ2) {
                C2184721AVn c2184721AVnI22 = goldInteractionViewHolder.i2();
                if (c2184721AVnI22 != null) {
                    str2 = c2184721AVnI22.h;
                } else {
                    str2 = null;
                }
                C2184721AVn c2184721AVnI23 = goldInteractionViewHolder.i2();
                if (c2184721AVnI23 != null) {
                    str3 = c2184721AVnI23.i;
                }
                if (iLIZ2 != 7) {
                    str4 = "gold";
                }
                C1AWD.LJIIIZ(aweme, item, zJ2, str2, strLIZIZ, str3, str4, strLIZJ);
                return;
            }
            C2184721AVn c2184721AVnI24 = goldInteractionViewHolder.i2();
            if (c2184721AVnI24 != null) {
                str = c2184721AVnI24.h;
            } else {
                str = null;
            }
            String strLIZIZ2 = C2184741AVp.LIZIZ(iLIZ2, goldInteractionViewHolder.c, 0, zJ2);
            C2184721AVn c2184721AVnI25 = goldInteractionViewHolder.i2();
            if (c2184721AVnI25 != null) {
                str3 = c2184721AVnI25.i;
            }
            if (iLIZ2 != 7) {
                str4 = "gold";
            }
            C1AWD.LJIIIZ(aweme, item, zJ2, str, strLIZIZ2, str3, str4, "null");
        }
    }
}
