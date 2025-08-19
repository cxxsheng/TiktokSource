package Y;

import X.C0XF7;
import X.C0XP2;
import X.C0XP6;
import X.C0XPC;
import X.C112Y;
import X.C1BQX;
import X.C827110WPy;
import X.C828200WUd;
import X.C829490WZc;
import android.content.Context;
import android.util.ArrayMap;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.gamecp.business.imagechoose.ImageChooseDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.bubble.OrderSideBarEntranceComponent;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell.OrderSideBarCellComponent;
import com.ss.android.ugc.aweme.following.group.FollowGroupSelectFragment;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.business.activity.ActivitySideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.DefaultSideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarCustomerCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarNotificationCellComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AOSubscribeS769S0100000_20 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<ArrayList<C828200WUd>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
            case 10:
                subscribe$10(this, observableEmitter);
                break;
            case 11:
                subscribe$11(this, observableEmitter);
                break;
            case 12:
                subscribe$12(this, observableEmitter);
                break;
            case 13:
                subscribe$13(this, observableEmitter);
                break;
            case 14:
                subscribe$14(this, observableEmitter);
                break;
            case 15:
                subscribe$15(this, observableEmitter);
                break;
            case 16:
                subscribe$16(this, observableEmitter);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                subscribe$17(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS769S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        ((ImageChooseDialog) aOSubscribeS769S0100000_20.l0).mIsLoading = true;
        ImageChooseDialog imageChooseDialog = (ImageChooseDialog) aOSubscribeS769S0100000_20.l0;
        Context mContext = imageChooseDialog.getMContext();
        ImageChooseDialog imageChooseDialog2 = (ImageChooseDialog) aOSubscribeS769S0100000_20.l0;
        ((ImageChooseDialog) aOSubscribeS769S0100000_20.l0).mMediaModels.addAll(imageChooseDialog.getImages(mContext, false, imageChooseDialog2.mPageSize, imageChooseDialog2.mPageCount, null));
        subscriber.onNext(((ImageChooseDialog) aOSubscribeS769S0100000_20.l0).mMediaModels);
    }

    public static final void subscribe$3(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FollowGroupSelectFragment followGroupSelectFragment = (FollowGroupSelectFragment) aOSubscribeS769S0100000_20.l0;
        C112Y c112y = followGroupSelectFragment.l;
        String str = followGroupSelectFragment.f10216m;
        c112y.getClass();
        Collection collectionLIZIZ = C112Y.LIZIZ(str);
        if (collectionLIZIZ == null) {
            collectionLIZIZ = new ArrayList();
        }
        it.onNext(collectionLIZIZ);
        it.onComplete();
    }

    public static final void subscribe$6(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        ProfileSideBarViewModel profileSideBarViewModel = ((ProfileSideBarFragment) aOSubscribeS769S0100000_20.l0).l;
        if (profileSideBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            profileSideBarViewModel = null;
        }
        Pair<C0XP2, C0XP2> pairYk1 = profileSideBarViewModel.Yk1();
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initComponentsManager from onCreate. dataEmpty:");
        if (pairYk1 == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c0xp6.LIZJ("ProfileSideBarFragment", StringBuilderCache.release(sb));
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$1(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((OrderSideBarEntranceComponent) aOSubscribeS769S0100000_20.l0).a.LIZLLL), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.si.bub.OrderSideBarEntranceComponent$onCreate$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ECALogService.INSTANCE.logERROR("OrderSideBarEntranceComponent", "error: " + e);
        }
    }

    public static final void subscribe$10(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((DefaultSideBarEntryComponent) aOSubscribeS769S0100000_20.l0).h = (C0XF7) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((DefaultSideBarEntryComponent) aOSubscribeS769S0100000_20.l0).a.LIZLLL), C0XF7.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.DefaultSideBarEntryComponent$onComponentUpdate$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("DefaultSideBarEntryComponent", "error: " + e);
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$11(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((DefaultSideBarEntryComponent) aOSubscribeS769S0100000_20.l0).h = (C0XF7) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((DefaultSideBarEntryComponent) aOSubscribeS769S0100000_20.l0).a.LIZLLL), C0XF7.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.DefaultSideBarEntryComponent$onCreate$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("DefaultSideBarEntryComponent", "error: " + e);
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$12(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson((Map) aOSubscribeS769S0100000_20.l0), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.DefaultDiffViewCellComponent$parseData$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("DefaultDiffViewCellComponent", "error: " + e);
        }
        it.onError(new Throwable("DefaultCellData is null"));
    }

    public static final void subscribe$13(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson((Map) aOSubscribeS769S0100000_20.l0), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.DefaultDiffViewCellComponent$parseDataInDiff$1$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("DefaultDiffViewCellComponent", "error: " + e);
        }
        it.onError(new Throwable("DefaultCellData is null"));
    }

    public static final void subscribe$14(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((SideBarCustomerCellComponent) aOSubscribeS769S0100000_20.l0).a.LJ), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.otherbusiness.ms.SideBarCustomerCellComponent$onViewCreated$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("SideBarCustomerCellComponent", "error: " + e);
        }
    }

    public static final void subscribe$15(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((SideBarNotificationCellComponent) aOSubscribeS769S0100000_20.l0).a.LJ), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.otherbusiness.ms.SideBarNotificationCellComponent$onViewCreated$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("Home-SideBar-NotificationCell", "error: " + e);
        }
    }

    public static final void subscribe$16(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((C827110WPy) aOSubscribeS769S0100000_20.l0).a.LJ), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.wal.WalletSideBarCellComponent$onViewCreated$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("WalletCellComponent", "error: " + e);
        }
    }

    public static final void subscribe$17(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        C0XPC c0xpcBl1;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayMap arrayMap = new ArrayMap();
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = ((HomeSideBarEntranceLogicManager) aOSubscribeS769S0100000_20.l0).s;
        if (homeSideBarContainerViewModel != null && (c0xpcBl1 = homeSideBarContainerViewModel.bl1()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll(arrayMap, (ArrayMap) ((HomeSideBarEntranceLogicManager) aOSubscribeS769S0100000_20.l0).LJIILJJIL(c0xpcBl1));
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerLoadComponents, init components size:");
        sb.append(arrayMap.size());
        c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        it.onNext(arrayMap);
    }

    public static final void subscribe$2(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C829490WZc c829490WZc = (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((OrderSideBarCellComponent) aOSubscribeS769S0100000_20.l0).a.LJ), C829490WZc.class);
            if (c829490WZc != null) {
                it.onNext(c829490WZc);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.si.ce.OrderSideBarCellComponent$onViewCreated$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ECALogService.INSTANCE.logERROR("OrderSideBarCellComponent", "error: " + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$4(Y.AOSubscribeS769S0100000_20 r4, io.reactivex.ObservableEmitter r5) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity r0 = (com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity) r0
            X.112Y r1 = r0.l
            java.lang.String r0 = r0.n
            r1.getClass()
            java.util.List r0 = X.C112Y.LIZIZ(r0)
            if (r0 == 0) goto L48
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r1 = r0.getUid()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L1f
            r4.add(r2)
            goto L1f
        L42:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r0 != 0) goto L4d
        L48:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L4d:
            r5.onNext(r0)
            r5.onComplete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS769S0100000_20.subscribe$4(Y.AOSubscribeS769S0100000_20, io.reactivex.ObservableEmitter):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$5(Y.AOSubscribeS769S0100000_20 r4, io.reactivex.ObservableEmitter r5) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment r0 = (com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment) r0
            X.112Y r1 = r0.u
            java.lang.String r0 = r0.w
            r1.getClass()
            java.util.List r0 = X.C112Y.LIZIZ(r0)
            if (r0 == 0) goto L48
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r1 = r0.getUid()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L1f
            r4.add(r2)
            goto L1f
        L42:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r0 != 0) goto L4d
        L48:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L4d:
            r5.onNext(r0)
            r5.onComplete()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS769S0100000_20.subscribe$5(Y.AOSubscribeS769S0100000_20, io.reactivex.ObservableEmitter):void");
    }

    public static final void subscribe$7(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((ActivitySideBarEntryComponent) aOSubscribeS769S0100000_20.l0).h = (C0XF7) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((ActivitySideBarEntryComponent) aOSubscribeS769S0100000_20.l0).a.LIZLLL), C0XF7.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.bu.act.ActivitySideBarEntryComponent$onComponentUpdate$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("ActivitySideBarEntryComponent", "error: " + e);
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$8(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((ActivitySideBarEntryComponent) aOSubscribeS769S0100000_20.l0).h = (C0XF7) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(((ActivitySideBarEntryComponent) aOSubscribeS769S0100000_20.l0).a.LIZLLL), C0XF7.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.bu.act.ActivitySideBarEntryComponent$onCreate$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("ActivitySideBarEntryComponent", "error: " + e);
        }
        it.onNext(Boolean.TRUE);
    }

    public static final void subscribe$9(AOSubscribeS769S0100000_20 aOSubscribeS769S0100000_20, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            C0XF7 c0xf7 = (C0XF7) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson((Map) aOSubscribeS769S0100000_20.l0), C0XF7.class);
            if (c0xf7 != null) {
                it.onNext(c0xf7);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.BaseListCellComponentProxy$parseData$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("BaseListCellComponent", "error: " + e);
        }
        it.onError(new Throwable("TipsCellData is null"));
    }
}
