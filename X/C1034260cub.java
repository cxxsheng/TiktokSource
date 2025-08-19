package X;

import X.C0XNL;
import X.C1031010cpM;
import X.C1032020cqz;
import X.C1068880doR;
import X.C819590Vyk;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.visitor.impl.VisitorModeManager;
import com.ss.ugc.aweme.visitor.impl.utils.AuthorVerifyUtil;
import defpackage.v2;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0cub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034260cub extends AbstractC1331840keZ<User> {
    public LogPbBean B = null;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(C1328290kYq event) {
        int i;
        User user;
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = event.LIZ;
        int i3 = 0;
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            } else {
                i = 0;
            }
        } else {
            i = 1;
        }
        Object obj = event.LIZIZ;
        if ((obj instanceof User) && (user = (User) obj) != null) {
            Collection mItems = this.mItems;
            Intrinsics.checkNotNullExpressionValue(mItems, "mItems");
            for (Object obj2 : mItems) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                User user2 = (User) obj2;
                if (Intrinsics.areEqual(user2.getUid(), user.getUid())) {
                    user2.setFollowStatus(i);
                    notifyItemChanged(i3);
                    return;
                }
                i3 = i4;
            }
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d44db, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1031010cpM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C1031010cpM c1031010cpM;
        UserVerify userVerify = null;
        if ((viewHolder instanceof C1031010cpM) && (c1031010cpM = (C1031010cpM) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            User user = (User) obj;
            Intrinsics.checkNotNullParameter(user, "user");
            c1031010cpM.b = user;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1031010cpM.itemView, new ACListenerS16S0200000_2(c1031010cpM, user, 1219));
            AvatarImageWithVerify avatarImageWithVerify = c1031010cpM.c;
            UrlModel avatarThumb = user.avatar168x168;
            if (avatarThumb == null) {
                avatarThumb = user.getAvatarThumb();
            }
            if (avatarThumb != null) {
                userVerify = new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct());
            }
            avatarImageWithVerify.setUserData(userVerify);
            avatarImageWithVerify.LJ();
            avatarImageWithVerify.LIZJ();
            c1031010cpM.d.setText(user.getNickname());
            AuthorVerifyUtil.LIZ(c1031010cpM.itemView.getContext(), c1031010cpM.e, new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
            if (C19315810an.LIZIZ(user)) {
                c1031010cpM.f.setVisibility(0);
                c1031010cpM.g.setVisibility(8);
            } else {
                c1031010cpM.f.setVisibility(8);
                c1031010cpM.g.setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1031010cpM.f, new View.OnClickListener() { // from class: com.ss.ugc.aweme.visitor.impl.ui.view.follow.list.VisitorFollowListViewHolder$setFollowButtonClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, VisitorFollowListViewHolder$setFollowButtonClickListener$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(VisitorFollowListViewHolder$setFollowButtonClickListener$1 visitorFollowListViewHolder$setFollowButtonClickListener$1, View view) {
                    visitorFollowListViewHolder$setFollowButtonClickListener$1.getClass();
                    C1031010cpM c1031010cpM2 = c1031010cpM;
                    String str = c1031010cpM2.h;
                    User user2 = c1031010cpM2.b;
                    String simpleName = null;
                    if (user2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user2 = null;
                    }
                    C1068880doR.LIZIZ(0, str, user2, c1031010cpM.a);
                    C1031010cpM c1031010cpM3 = c1031010cpM;
                    String str2 = c1031010cpM3.h;
                    User user3 = c1031010cpM3.b;
                    if (user3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user3 = null;
                    }
                    C1032020cqz c1032020cqz = new C1032020cqz(user3, str2, "", false);
                    VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                    FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(c1031010cpM.itemView.getContext());
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function1<Throwable, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.ui.view.follow.list.VisitorFollowListViewHolder$setFollowButtonClickListener$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            C819590Vyk.LJFF(ApplicationHolder.getApplication(), th, R.string.__res_0x7f11315b);
                            return Unit.INSTANCE;
                        }
                    };
                    visitorModeManager.getClass();
                    VisitorModeManager.LIZLLL(fragmentActivityTryAsFragmentActivity, c1032020cqz, anonymousClass1);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(visitorFollowListViewHolder$setFollowButtonClickListener$1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.aw.vis5.im.ui.v.fo.lis.VisitorFollowListViewHolder$setFollowButtonClickListener$1", "com_ss_ugc_aweme_visitor_impl_ui_view_follow_list_VisitorFollowListViewHolder$setFollowButtonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1031010cpM.g, new View.OnClickListener() { // from class: com.ss.ugc.aweme.visitor.impl.ui.view.follow.list.VisitorFollowListViewHolder$setFollowButtonClickListener$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, VisitorFollowListViewHolder$setFollowButtonClickListener$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(VisitorFollowListViewHolder$setFollowButtonClickListener$2 visitorFollowListViewHolder$setFollowButtonClickListener$2, View view) {
                    visitorFollowListViewHolder$setFollowButtonClickListener$2.getClass();
                    C1031010cpM c1031010cpM2 = c1031010cpM;
                    String str = c1031010cpM2.h;
                    User user2 = c1031010cpM2.b;
                    String simpleName = null;
                    if (user2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user2 = null;
                    }
                    C1068880doR.LIZIZ(1, str, user2, c1031010cpM.a);
                    C1031010cpM c1031010cpM3 = c1031010cpM;
                    String str2 = c1031010cpM3.h;
                    User user3 = c1031010cpM3.b;
                    if (user3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user3 = null;
                    }
                    C1032020cqz c1032020cqz = new C1032020cqz(user3, str2, "", true);
                    VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                    FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(c1031010cpM.itemView.getContext());
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function1<Throwable, Unit>() { // from class: com.ss.ugc.aweme.visitor.impl.ui.view.follow.list.VisitorFollowListViewHolder$setFollowButtonClickListener$2.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            C819590Vyk.LJFF(ApplicationHolder.getApplication(), th, R.string.__res_0x7f11316d);
                            return Unit.INSTANCE;
                        }
                    };
                    visitorModeManager.getClass();
                    VisitorModeManager.LIZLLL(fragmentActivityTryAsFragmentActivity, c1032020cqz, anonymousClass1);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(visitorFollowListViewHolder$setFollowButtonClickListener$2.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.aw.vis5.im.ui.v.fo.lis.VisitorFollowListViewHolder$setFollowButtonClickListener$2", "com_ss_ugc_aweme_visitor_impl_ui_view_follow_list_VisitorFollowListViewHolder$setFollowButtonClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
