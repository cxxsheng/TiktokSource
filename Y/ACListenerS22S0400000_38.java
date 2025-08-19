package Y;

import X.AnonymousClass1006;
import X.C0XNL;
import X.C109X;
import X.C192402108v;
import X.C192426109t;
import X.C19268010Jn;
import X.C19268610Jt;
import X.C427090Gi8;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACListenerS22S0400000_38 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS22S0400000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0400000_38.class.getName());
            LIZ$0(aCListenerS22S0400000_38, view);
        }
    }

    public static final void onClick$1(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS22S0400000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0400000_38.class.getName());
            LIZ$1(aCListenerS22S0400000_38, view);
        }
    }

    public static final void onClick$2(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        C19268010Jn c19268010Jn = (C19268010Jn) aCListenerS22S0400000_38.l0;
        C19268610Jt c19268610Jt = (C19268610Jt) aCListenerS22S0400000_38.l1;
        User user = (User) aCListenerS22S0400000_38.l2;
        PersonalTagStruct personalTagStruct = (PersonalTagStruct) aCListenerS22S0400000_38.l3;
        c19268010Jn.getClass();
        C19268010Jn.LJIIIIZZ(c19268610Jt, user, personalTagStruct);
        View.OnClickListener onClickListener = c19268010Jn.LJI;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static final void onClick$3(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        C19268010Jn c19268010Jn = (C19268010Jn) aCListenerS22S0400000_38.l0;
        C19268610Jt c19268610Jt = (C19268610Jt) aCListenerS22S0400000_38.l1;
        User user = (User) aCListenerS22S0400000_38.l2;
        PersonalTagStruct personalTagStruct = (PersonalTagStruct) aCListenerS22S0400000_38.l3;
        c19268010Jn.getClass();
        C19268010Jn.LJIIIIZZ(c19268610Jt, user, personalTagStruct);
        c19268010Jn.LJFF.onClick(view);
    }

    public static final void onClick$4(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        C19268010Jn c19268010Jn = (C19268010Jn) aCListenerS22S0400000_38.l0;
        C19268610Jt c19268610Jt = (C19268610Jt) aCListenerS22S0400000_38.l1;
        User user = (User) aCListenerS22S0400000_38.l2;
        PersonalTagStruct personalTagStruct = (PersonalTagStruct) aCListenerS22S0400000_38.l3;
        c19268010Jn.getClass();
        C19268010Jn.LJIIIIZZ(c19268610Jt, user, personalTagStruct);
        c19268010Jn.LJI.onClick(view);
    }

    public static final void onClick$5(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        String str;
        C19268010Jn c19268010Jn = (C19268010Jn) aCListenerS22S0400000_38.l0;
        PersonalTagStruct personalTagStruct = (PersonalTagStruct) aCListenerS22S0400000_38.l1;
        User user = (User) aCListenerS22S0400000_38.l2;
        C19268610Jt c19268610Jt = (C19268610Jt) aCListenerS22S0400000_38.l3;
        c19268010Jn.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (personalTagStruct.getTagType() == 0) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                if (AccountProxyService.userService().isMe(user.getUid())) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                eventMapBuilder.appendParam("enter_from", str);
                eventMapBuilder.appendParam("link_type", personalTagStruct.getLinkype());
                eventMapBuilder.appendParam("label_type", "personal_info_label");
                eventMapBuilder.appendParam("author_id", user.getUid());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "com.ss.android.ugc.aweme.profile.util.ProfileTagLayoutManagerImpl", "logClickForTag", "(Lcom/ss/android/ugc/aweme/profile/model/PersonalTagStruct;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            }
            C19268010Jn.LJIIIIZZ(c19268610Jt, user, personalTagStruct);
            SmartRouter.buildRoute(view.getContext(), personalTagStruct.getAction()).open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS22S0400000_38 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0400000_38.LIZ$0(Y.ACListenerS22S0400000_38, android.view.View):void");
    }

    public static void LIZ$1(ACListenerS22S0400000_38 aCListenerS22S0400000_38, View view) {
        String string;
        String strLIZJ;
        Boolean boolLIZJ;
        String string2;
        String strLIZJ2;
        aCListenerS22S0400000_38.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (Intrinsics.areEqual(((C427090Gi8) aCListenerS22S0400000_38.l0).LIZJ(), Boolean.TRUE)) {
                Long lLIZ = ((C427090Gi8) aCListenerS22S0400000_38.l0).LIZ();
                if (lLIZ != null) {
                    string2 = lLIZ.toString();
                } else {
                    string2 = null;
                }
                int value = PadChannelCardDataType.APPOINTMENT.getValue();
                AnonymousClass1006 anonymousClass1006LIZIZ = ((C427090Gi8) aCListenerS22S0400000_38.l0).LIZIZ();
                if (anonymousClass1006LIZIZ != null) {
                    strLIZJ2 = anonymousClass1006LIZIZ.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                C192402108v.LJFF("pad_episode_order_cancel", value, string2, strLIZJ2, ((C192426109t) aCListenerS22S0400000_38.l1).LJFF, MapsKt__MapsKt.emptyMap());
            } else {
                Long lLIZ2 = ((C427090Gi8) aCListenerS22S0400000_38.l0).LIZ();
                if (lLIZ2 != null) {
                    string = lLIZ2.toString();
                } else {
                    string = null;
                }
                int value2 = PadChannelCardDataType.APPOINTMENT.getValue();
                AnonymousClass1006 anonymousClass1006LIZIZ2 = ((C427090Gi8) aCListenerS22S0400000_38.l0).LIZIZ();
                if (anonymousClass1006LIZIZ2 != null) {
                    strLIZJ = anonymousClass1006LIZIZ2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                C192402108v.LJFF("pad_episode_order_click", value2, string, strLIZJ, ((C192426109t) aCListenerS22S0400000_38.l1).LJFF, MapsKt__MapsKt.emptyMap());
            }
            boolean zIsLogin = AccountProxyService.userService().isLogin();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click appointment button, has subscribe: ");
            C427090Gi8 c427090Gi8 = (C427090Gi8) aCListenerS22S0400000_38.l0;
            if (c427090Gi8 != null) {
                boolLIZJ = c427090Gi8.LIZJ();
            } else {
                boolLIZJ = null;
            }
            sb.append(boolLIZJ);
            sb.append(", has login: ");
            sb.append(zIsLogin);
            C109X.LIZLLL("PadChannelNewYearShowVH", StringBuilderCache.release(sb));
            if (!zIsLogin) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                final PadChannelNewYearShowVH padChannelNewYearShowVH = (PadChannelNewYearShowVH) aCListenerS22S0400000_38.l2;
                final DuxButton duxButton = (DuxButton) aCListenerS22S0400000_38.l3;
                final C427090Gi8 c427090Gi82 = (C427090Gi8) aCListenerS22S0400000_38.l0;
                final C192426109t c192426109t = (C192426109t) aCListenerS22S0400000_38.l1;
                AccountProxyService.showLogin(currentActivity, "pad_episode_order", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.108p
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        PadChannelNewYearShowVH padChannelNewYearShowVH2 = padChannelNewYearShowVH;
                        DuxButton duxButton2 = duxButton;
                        Context context = duxButton2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Resources resources = duxButton.getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        padChannelNewYearShowVH2.o2(duxButton2, context, resources, c427090Gi82, c192426109t.LJFF);
                    }
                });
            } else {
                PadChannelNewYearShowVH padChannelNewYearShowVH2 = (PadChannelNewYearShowVH) aCListenerS22S0400000_38.l2;
                DuxButton duxButton2 = (DuxButton) aCListenerS22S0400000_38.l3;
                Context context = duxButton2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Resources resources = ((DuxButton) aCListenerS22S0400000_38.l3).getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                padChannelNewYearShowVH2.o2(duxButton2, context, resources, (C427090Gi8) aCListenerS22S0400000_38.l0, ((C192426109t) aCListenerS22S0400000_38.l1).LJFF);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0400000_38.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie.PadChannelNewYearShowVH$setData$6$2", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_viewholder_PadChannelNewYearShowVH$setData$6$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS22S0400000_38(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj4;
        this.l2 = obj3;
        this.l3 = obj;
    }

    public ACListenerS22S0400000_38(PersonalTagStruct personalTagStruct, User user, C19268610Jt c19268610Jt, C19268010Jn c19268010Jn, int i) {
        this.$t = i;
        switch (i) {
            case 2:
            case 3:
            case 4:
                this.l0 = c19268010Jn;
                this.l1 = c19268610Jt;
                this.l2 = user;
                this.l3 = personalTagStruct;
                break;
            default:
                this.l0 = c19268010Jn;
                this.l1 = personalTagStruct;
                this.l2 = user;
                this.l3 = c19268610Jt;
                break;
        }
    }
}
