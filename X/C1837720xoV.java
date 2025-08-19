package X;

import X.AbstractC21647719h2;
import X.C03OI;
import X.C0M1D;
import X.C2247881Crn;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1181330gjo;
import X.InterfaceC2209471BSs;
import X.InterfaceC2247901Crp;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.host.IXrtcHostInquireService;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.model.XrFlowerTaskParam;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrsdk.api.sdk.XrtcSdkServiceEmptyImpl;
import com.bytedance.android.xrtc.ab.FixSubThreadCallbackCrash;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.bytedance.android.xrtc.init.XRtcInitializer;
import com.bytedance.android.xrtc.js.OpenAvCallBridgeMethod;
import com.bytedance.android.xrtc.proxy.XrSettingsService;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.android.xrtc.utils.XrtcAppEnvUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xrtc.XrtcMainProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837720xoV implements IXrtcProxyService {
    public static final C1837720xoV LIZ = new C1837720xoV();
    public static final CopyOnWriteArrayList<InterfaceC1837770xoa> LIZIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<InterfaceC1827560xY7> LIZJ = new CopyOnWriteArrayList<>();
    public static final C1837760xoZ LIZLLL = new InterfaceC1811220x7l() { // from class: X.0xoZ
        @Override // X.InterfaceC1811220x7l
        public final void LIZ() {
            Iterator<InterfaceC1837770xoa> it = C1837720xoV.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }

        @Override // X.InterfaceC1811220x7l
        public final void LIZIZ() {
            Iterator<InterfaceC1837770xoa> it = C1837720xoV.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(false);
            }
        }

        @Override // X.InterfaceC1811220x7l
        public final void LIZJ() {
            Iterator<InterfaceC1837770xoa> it = C1837720xoV.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(false);
            }
        }

        @Override // X.InterfaceC1811220x7l
        public final void onCallEnd() {
            Iterator<InterfaceC1837770xoa> it = C1837720xoV.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().onCallEnd();
            }
        }
    };
    public static final C1827550xY6 LJ = new InterfaceC1813180xAv() { // from class: X.0xY6
        @Override // X.InterfaceC1813180xAv
        public final void LIZ(Bundle bundle, String roomId) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Iterator<InterfaceC1827560xY7> it = C1837720xoV.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }

        @Override // X.InterfaceC1813180xAv
        public final void LIZIZ(Bundle bundle, String roomId) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Iterator<InterfaceC1827560xY7> it = C1837720xoV.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onCallEnd();
            }
        }

        @Override // X.InterfaceC1813180xAv
        public final void LIZJ(Bundle bundle, String roomId) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Iterator<InterfaceC1827560xY7> it = C1837720xoV.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
    };

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIJJ() {
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIIZILJ() {
        XrSettingsService xrSettingsService = XrSettingsService.LIZ;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIL() {
        XRtcInitializer.forceInit();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJIIZ() {
        XRtcInitializer.initFirst();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final C1837710xoU LJJIIJ() {
        return new C1837710xoU();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final C1302430jt8 LJJIIZI() {
        return new C1302430jt8();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZ() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LIZ();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZIZ() {
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            return iXrtcSdkServiceLJ.LIZIZ();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZLLL() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null && iXrtcSdkInquireServiceLIZLLL.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final String LJ() {
        String strLJ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL == null || (strLJ = iXrtcSdkInquireServiceLIZLLL.LJ()) == null) {
            return "";
        }
        return strLJ;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIIIZZ() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJIIIIZZ();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIIZ() {
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            iXrtcSdkServiceLJ.LJIIIZ();
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIJJI() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJIIJJI();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIIL() {
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            return iXrtcSdkServiceLJ.LJIIL();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJJIIJZLJL() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.LJJIIJZLJL();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean isInAvCall() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            return iXrtcSdkInquireServiceLIZLLL.isInAvCall();
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJII() {
        IXrtcSdkService iXrtcSdkServiceLJ;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
        IXrtcHostInquireService iXrtcHostInquireService = (IXrtcHostInquireService) ServiceManager.getService(IXrtcHostInquireService.class);
        if ((iXrtcHostInquireService == null || (!iXrtcHostInquireService.LJIILIIL() && !iXrtcHostInquireService.LJIILLIIL())) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !isInAvCall() && (iXrtcSdkServiceLJ = XrtcSdkProxy.LJ()) != null && (!(iXrtcSdkServiceLJ instanceof XrtcSdkServiceEmptyImpl)) && ((iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) == null || !iXrtcSdkInquireServiceLIZLLL.LJII())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIILIIL() {
        XrtcMainProxy mainProxy = XrtcMainProxy.LIZ;
        Intrinsics.checkNotNullParameter(mainProxy, "mainProxy");
        InterfaceC1813140xAr interfaceC1813140xAr = new InterfaceC1813140xAr() { // from class: com.bytedance.android.xrtc.proxy.XrtcProxyServiceImplGlobal$inject$1
            public final /* synthetic */ InterfaceC2247901Crp LIZ = XrtcMainProxy.LIZ;

            @Override // X.InterfaceC1813140xAr
            public final boolean LIZ(Activity activity) {
                this.LIZ.getClass();
                return activity instanceof DetailActivity;
            }

            @Override // X.InterfaceC1813140xAr
            public final boolean LIZIZ(Activity activity) {
                this.LIZ.getClass();
                return activity instanceof InterfaceC1181330gjo;
            }

            @Override // X.InterfaceC1813140xAr
            public final void LJ(Function1<? super Context, Boolean> function1) {
                this.LIZ.getClass();
                XrtcMainProxy.LIZJ = function1;
            }

            @Override // X.InterfaceC1813140xAr
            public final boolean isMainActivity(Activity activity) {
                this.LIZ.getClass();
                return activity instanceof MainActivity;
            }

            @Override // X.InterfaceC1813140xAr
            public final boolean LJIIIIZZ(Activity activity) {
                this.LIZ.getClass();
                return CommentServiceImpl.LLLL().LLJZ(activity);
            }

            @Override // X.InterfaceC1813140xAr
            public final void LIZJ(Function2<? super Aweme, ? super String, Unit> function2) {
                InterfaceC2247901Crp interfaceC2247901Crp = this.LIZ;
                ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(function2, (Function2<? super Aweme, ? super String, Unit>) 21);
                interfaceC2247901Crp.getClass();
                EventBusWrapper.register(interfaceC2247901Crp);
                XrtcMainProxy.LIZIZ = aLambdaS893S0100000_9;
            }

            @Override // X.InterfaceC1813140xAr
            public final boolean LJI(Activity activity) {
                this.LIZ.getClass();
                if (activity instanceof DetailActivity) {
                    AbstractC21647719h2.w.getClass();
                    if (C565630M0g.LIZ((FragmentActivity) activity).isCurrentPager("page_feed") && ((DetailActivity) activity).N4()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1813140xAr
            public final boolean LJII(Activity activity) {
                this.LIZ.getClass();
                if (activity != null && (activity instanceof FragmentActivity) && (activity instanceof MainActivity)) {
                    AbstractC21647719h2.w.getClass();
                    return C565630M0g.LIZ((FragmentActivity) activity).isCurrentPager("page_profile");
                }
                return false;
            }

            @Override // X.InterfaceC1813140xAr
            public final boolean LJIIIZ(Activity activity) {
                this.LIZ.getClass();
                if (activity != null && (activity instanceof FragmentActivity) && (activity instanceof MainActivity)) {
                    AbstractC21647719h2.w.getClass();
                    return C565630M0g.LIZ((FragmentActivity) activity).isCurrentPager("page_feed");
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1813140xAr
            public final boolean LIZLLL(Activity activity, boolean z) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LIZ.getClass();
                if (activity instanceof MainActivity) {
                    C788130Up6.LIZ.getClass();
                    C03OI c03oi = (C03OI) C788130Up6.LJFF(C03OI.class, (LifecycleOwner) activity);
                    if (c03oi != null) {
                        return c03oi.N61(z);
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1813140xAr
            public final void LJFF(Activity activity, boolean z) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LIZ.getClass();
                if (activity instanceof MainActivity) {
                    if (z) {
                        FragmentActivity fragmentActivity = (FragmentActivity) activity;
                        C0M1D.LIZ(fragmentActivity).x7((InterfaceC2209471BSs) XrtcMainProxy.LIZLLL.getValue());
                        AbstractC21647719h2.w.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                        LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
                        C2247881Crn c2247881Crn = XrtcMainProxy.LJFF;
                        abstractC21647719h2LIZ.ul1(lifecycleOwner, c2247881Crn);
                        C565630M0g.LIZ(fragmentActivity).Cl1(lifecycleOwner, c2247881Crn);
                    } else {
                        C0M1D.LIZ((FragmentActivity) activity).Wh((InterfaceC2209471BSs) XrtcMainProxy.LIZLLL.getValue());
                    }
                }
                if (activity instanceof DetailActivity) {
                    if (z) {
                        FragmentActivity fragmentActivity2 = (FragmentActivity) activity;
                        C0M1D.LIZ(fragmentActivity2).x7((InterfaceC2209471BSs) XrtcMainProxy.LIZLLL.getValue());
                        AbstractC21647719h2.w.getClass();
                        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) activity;
                        C565630M0g.LIZ(fragmentActivity2).ul1(lifecycleOwner2, XrtcMainProxy.LJII);
                        C565630M0g.LIZ(fragmentActivity2).Cl1(lifecycleOwner2, XrtcMainProxy.LJFF);
                        return;
                    }
                    C0M1D.LIZ((FragmentActivity) activity).Wh((InterfaceC2209471BSs) XrtcMainProxy.LIZLLL.getValue());
                }
            }
        };
        XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
        xrALogGlobal.LJ("XrtcEntrance", "XrtcSdkProxy # inject", true);
        if (XrtcAppEnvUtils.LIZ() && !XrtcSdkProxy.LIZIZ) {
            XrtcSdkProxy.LIZ(2, false, null, new ALambdaS912S0100000_28(interfaceC1813140xAr, 6), AFLambdaS334S0000000_36.get$arr$(222), null);
            return;
        }
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            xrALogGlobal.LJ("XrtcEntrance", "XrtcSdkProxy # do inject", true);
            iXrtcSdkServiceLJ.inject(interfaceC1813140xAr);
        } else {
            Logger.throwException(new RuntimeException("inject, but service not found"));
        }
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJIILJJIL(String str) {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LIZJ();
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIILL(C1751720vZn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.remove(listener);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJ(InterfaceC1837770xoa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ.addIfAbsent(listener);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null && iXrtcSdkInquireServiceLIZLLL.LIZJ(activity)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIJ(List uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        if (uidList.size() == 1) {
            Pair pair = (Pair) uidList.get(0);
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                iXrtcSdkServiceLJ.LJJJJ((Long) pair.getFirst(), null, 1, 1, new AwemeCallExtraParam(null, null, null, "douyidou_game", "douyidou_game", null, 1, 0, "", null, null, false, new AwemeCallExtraParam.GameCallParams(true, false), false, null, null, null, null, true, "feed", 0, null, 0, false, false, null, null, null, null, null, new XrMobParams("", "", null, null)), AFLambdaS326S0000000_28.get$arr$(19));
                return;
            }
            return;
        }
        IXrtcSdkService iXrtcSdkServiceLJ2 = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ2 == null) {
            return;
        }
        iXrtcSdkServiceLJ2.LJJJ(null, uidList, new AwemeCallExtraParam(null, null, null, "douyidou_game", "douyidou_game", null, 1, 0, "", null, null, false, new AwemeCallExtraParam.GameCallParams(true, false), false, null, null, null, null, true, "feed", 0, null, 0, false, false, null, null, null, null, null, new XrMobParams("", "", null, null)), AFLambdaS334S0000000_36.get$arr$(213));
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final boolean LJJII(int i) {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL2;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL3;
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL4;
        if (!IMProxy.get().getExperimentService().LIZJ()) {
            return false;
        }
        if (i == IXrtcProxyService.GameCallType.INVITE_ONE.getValue()) {
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL5 = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL5 == null || !iXrtcSdkInquireServiceLIZLLL5.LJIJJLI(false) || (iXrtcSdkInquireServiceLIZLLL4 = XrtcSdkProxy.LIZLLL()) == null || !Intrinsics.areEqual(iXrtcSdkInquireServiceLIZLLL4.LJI(), Boolean.TRUE)) {
                return false;
            }
        } else if (i == IXrtcProxyService.GameCallType.INVITE_GROUP.getValue()) {
            IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL6 = XrtcSdkProxy.LIZLLL();
            if (iXrtcSdkInquireServiceLIZLLL6 == null || !iXrtcSdkInquireServiceLIZLLL6.LJIJJLI(true) || (iXrtcSdkInquireServiceLIZLLL3 = XrtcSdkProxy.LIZLLL()) == null || !Intrinsics.areEqual(iXrtcSdkInquireServiceLIZLLL3.LJI(), Boolean.TRUE)) {
                return false;
            }
        } else if (i != IXrtcProxyService.GameCallType.WITHOUT_INVITE.getValue() || (iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL()) == null || !iXrtcSdkInquireServiceLIZLLL.LJIJJLI(true) || (iXrtcSdkInquireServiceLIZLLL2 = XrtcSdkProxy.LIZLLL()) == null || !Intrinsics.areEqual(iXrtcSdkInquireServiceLIZLLL2.LJI(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJI(Aweme aweme, boolean z) {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            iXrtcSdkInquireServiceLIZLLL.LJJIJIIJI();
        }
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJIFFI(final Function0 function0, final Function0 function02) {
        XrtcSdkProxy.LJFF(InitScene.PUSH, 3, null, new InterfaceC1302190jsk() { // from class: X.0xob
            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i) {
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        }, false, 20);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJFF(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            iXrtcSdkServiceLJ.LJFF(activity, uri);
        }
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIIJ(HashMap<String, String> dict, Function1<Object, Unit> onResult) {
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            iXrtcSdkServiceLJ.LJIIJ(dict, onResult);
        }
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final List<Pair<String, IJavaMethod>> LJIJI(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        OpenAvCallBridgeMethod openAvCallBridgeMethod = new OpenAvCallBridgeMethod(iESJsBridge);
        openAvCallBridgeMethod.attach(weakReference);
        TransmitHandler transmitHandler = C1294180jfp.a;
        C1294180jfp c1294180jfp = new C1294180jfp(iESJsBridge);
        c1294180jfp.attach(weakReference);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("voipCall", openAvCallBridgeMethod), new Pair("showSecurityVoipAlert", c1294180jfp)});
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIILLIIL(String str, Long l, boolean z) {
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            iXrtcSdkServiceLJ.LJJJI(str, z);
        }
    }

    public final boolean LJJIJ(long j, Long l, String str) {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null && !iXrtcSdkInquireServiceLIZLLL.LJIJJLI(false)) {
            return false;
        }
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL2 = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL2 == null) {
            return true;
        }
        return iXrtcSdkInquireServiceLIZLLL2.LJJII(j, l, str);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJI(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
            XrALogGlobal xrALogGlobal = XrALogGlobal.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XrtcSdkProxy # openAvCallForPush uri=");
            sb.append(uri);
            sb.append(", isGroupCall=");
            sb.append(z);
            xrALogGlobal.LJ("XrtcEntrance", StringBuilderCache.release(sb), true);
            IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
            if (iXrtcSdkServiceLJ != null) {
                xrALogGlobal.LJ("XrtcEntrance", "XrtcSdkProxy # do openAvCallForPush", true);
                iXrtcSdkServiceLJ.LJI(context, uri, z);
            } else {
                Logger.throwException(new RuntimeException("openAvCallForPush, but service not found"));
            }
        }
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJJIII(long j, String enterFrom, String clickFrom, String str, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ != null) {
            iXrtcSdkServiceLJ.LJJJJJ(String.valueOf(j), enterFrom);
        }
        IXrtcSdkService iXrtcSdkServiceLJ2 = XrtcSdkProxy.LJ();
        if (iXrtcSdkServiceLJ2 != null) {
            iXrtcSdkServiceLJ2.LJIJ(j, enterFrom, clickFrom, false, true, str, null, xrMobParams);
        }
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcProxyService
    public final void LJIJJLI(final Long l, final List<Pair<Long, String>> uidList, final String xrFromPage, final String enterFrom, final String clickFrom, final String str, final String editText, final String subEventPage, C1837750xoY c1837750xoY, final C1827130xXQ c1827130xXQ, final int i, final String str2, final Integer num, final boolean z, final boolean z2, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(xrFromPage, "xrFromPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(subEventPage, "subEventPage");
        final XrFlowerTaskParam xrFlowerTaskParam = new XrFlowerTaskParam(c1837750xoY.LIZIZ, enterFrom, c1837750xoY.LIZJ, c1837750xoY.LIZ, c1837750xoY.LIZLLL, c1837750xoY.LJ);
        XrALogGlobal.LIZ.LJ("XrtcEntrance", "XrtcSdkProxy # startCallFeedShare.", true);
        XrtcSdkProxy.LJFF(InitScene.USER_ACTION, 3, null, new InterfaceC1302190jsk() { // from class: X.0xXP
            @Override // X.InterfaceC1302190jsk
            public final void onFailed(int i2) {
            }

            @Override // X.InterfaceC1302190jsk
            public final void onSuccess() {
                AwemeCallExtraParam.XrFeedShareLiveParams xrFeedShareLiveParams;
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    Long l2 = l;
                    List<Pair<Long, String>> list = uidList;
                    String str3 = enterFrom;
                    String str4 = clickFrom;
                    String str5 = str;
                    String str6 = subEventPage;
                    XrFlowerTaskParam xrFlowerTaskParam2 = xrFlowerTaskParam;
                    C1827130xXQ c1827130xXQ2 = c1827130xXQ;
                    int i2 = i;
                    String str7 = str2;
                    Integer num2 = num;
                    boolean z3 = z;
                    boolean z4 = z2;
                    String str8 = xrFromPage;
                    String str9 = editText;
                    Function1<Boolean, Unit> function12 = function1;
                    XrALogGlobal.LIZ.LJ("XrtcEntrance", "XrtcSdkProxy # do startCallFeedShare.", true);
                    if (c1827130xXQ2 == null) {
                        xrFeedShareLiveParams = null;
                    } else {
                        xrFeedShareLiveParams = new AwemeCallExtraParam.XrFeedShareLiveParams(c1827130xXQ2.LIZ, c1827130xXQ2.LIZIZ, c1827130xXQ2.LIZJ, c1827130xXQ2.LIZLLL, c1827130xXQ2.LJ);
                    }
                    iXrtcSdkServiceLJ.LJJIJLIJ(l2, list, new AwemeCallExtraParam(null, null, null, str3, str4, str5, null, 0, str6, null, xrFlowerTaskParam2, false, null, false, null, xrFeedShareLiveParams, null, null, true, null, i2, str7, num2, z3, z4, null, null, C1818520xJX.LIZ(str8), null, null, new XrMobParams("", "", null, null)), str9, function12);
                    return;
                }
                Logger.throwException(new RuntimeException("startCallFeedShare, but service not found"));
            }
        }, ((Boolean) FixSubThreadCallbackCrash.LIZ.getValue()).booleanValue(), 4);
    }
}
