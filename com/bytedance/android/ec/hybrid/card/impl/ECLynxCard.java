package com.bytedance.android.ec.hybrid.card.impl;

import O.O;
import X.C0N5V;
import X.C0N5W;
import X.C0NBY;
import X.C1562610qem;
import X.C1570940qsD;
import X.C587420Mu9;
import X.C590420Myz;
import X.C591920N3j;
import X.C591970N3o;
import X.C591980N3p;
import X.C592370N5c;
import X.C593800NAp;
import X.C593820NAr;
import X.C593860NAv;
import X.C593900NAz;
import X.C593910NBa;
import X.C595790NIg;
import X.C617200O2p;
import X.InterfaceC589480MxT;
import Y.ACallableS401S0100000_14;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxSsrParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.bridge.cn.IBridgeInfoRegistry;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.LoadSession;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.ui.UIBody;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLynxCard implements IECLynxCard, InterfaceC589480MxT, ByteXGenericLifecycleObserver {
    public static final Companion Companion = new Companion();
    public static final IVerseService j = (IVerseService) ServiceManager.get().getService(IVerseService.class);
    public final C593800NAp a = new C593800NAp(this);
    public final Lazy b = LazyKt__LazyJVMKt.lazy((ECLynxCard$lynxKitService$2) new Function0<ILynxKitService>() { // from class: com.bytedance.android.ec.hybrid.card.impl.ECLynxCard$lynxKitService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ILynxKitService invoke() {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                return iHybridHostServiceObtainECHostService.geIlynxKitService();
            }
            return null;
        }
    });
    public boolean c = true;
    public ECLynxCardLoadState d = ECLynxCardLoadState.IDLE;
    public boolean e;
    public ECLynxUpdateParam f;
    public Boolean g;
    public boolean h;
    public boolean i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void load(com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r22) {
        /*
            Method dump skipped, instructions count: 2108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.card.impl.ECLynxCard.load(com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam):void");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ECLynxCardLoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ECLynxCardLoadState[] $VALUES;
        public static final ECLynxCardLoadState FAILED;
        public static final ECLynxCardLoadState IDLE;
        public static final ECLynxCardLoadState LOADING;
        public static final ECLynxCardLoadState SUCCESS;

        public static EnumEntries<ECLynxCardLoadState> getEntries() {
            return $ENTRIES;
        }

        public static ECLynxCardLoadState[] values() {
            return (ECLynxCardLoadState[]) $VALUES.clone();
        }

        static {
            ECLynxCardLoadState eCLynxCardLoadState = new ECLynxCardLoadState("IDLE", 0);
            IDLE = eCLynxCardLoadState;
            ECLynxCardLoadState eCLynxCardLoadState2 = new ECLynxCardLoadState("LOADING", 1);
            LOADING = eCLynxCardLoadState2;
            ECLynxCardLoadState eCLynxCardLoadState3 = new ECLynxCardLoadState("FAILED", 2);
            FAILED = eCLynxCardLoadState3;
            ECLynxCardLoadState eCLynxCardLoadState4 = new ECLynxCardLoadState("SUCCESS", 3);
            SUCCESS = eCLynxCardLoadState4;
            ECLynxCardLoadState[] eCLynxCardLoadStateArr = {eCLynxCardLoadState, eCLynxCardLoadState2, eCLynxCardLoadState3, eCLynxCardLoadState4};
            $VALUES = eCLynxCardLoadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eCLynxCardLoadStateArr);
        }

        public static ECLynxCardLoadState valueOf(String str) {
            return (ECLynxCardLoadState) Enum.valueOf(ECLynxCardLoadState.class, str);
        }

        public ECLynxCardLoadState(String str, int i) {
        }
    }

    public final View kitRealView() {
        if (this.h) {
            return this.a.LIZJ;
        }
        IKitView iKitView = this.a.LIZIZ;
        if (iKitView != null) {
            return iKitView.realView();
        }
        return null;
    }

    public void onHide() {
        if (this.h) {
            AnnieXLynxView annieXLynxView = this.a.LIZJ;
            if (annieXLynxView != null) {
                annieXLynxView.onHide();
                return;
            }
            return;
        }
        IKitView iKitView = this.a.LIZIZ;
        if (iKitView == null) {
            return;
        }
        iKitView.onHide();
    }

    public void onShow() throws JSONException {
        if (this.h) {
            AnnieXLynxView annieXLynxView = this.a.LIZJ;
            if (annieXLynxView != null) {
                annieXLynxView.onShow();
                return;
            }
            return;
        }
        IKitView iKitView = this.a.LIZIZ;
        if (iKitView == null) {
            return;
        }
        iKitView.onShow();
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCard
    public View optView() {
        if (this.h) {
            return this.a.LIZJ;
        }
        IKitView iKitView = this.a.LIZIZ;
        if (iKitView != null) {
            return iKitView.realView();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCard
    public final void onLoadSuccess() {
        ECLynxUpdateParam eCLynxUpdateParam;
        Boolean bool;
        ECLynxCardLoadState cardState = ECLynxCardLoadState.SUCCESS;
        Intrinsics.checkNotNullParameter(cardState, "cardState");
        this.d = cardState;
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        if (iHybridHostABServiceAbService != null && iHybridHostABServiceAbService.LJII() && (eCLynxUpdateParam = this.f) != null && (!eCLynxUpdateParam.LJ) && (bool = this.g) != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.h) {
                LJIIJ(eCLynxUpdateParam, zBooleanValue);
            } else {
                LJIIIZ(eCLynxUpdateParam, zBooleanValue);
            }
            ECLynxUpdateParam eCLynxUpdateParam2 = this.f;
            if (eCLynxUpdateParam2 != null) {
                eCLynxUpdateParam2.LJ = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() {
        /*
            r6 = this;
            X.0NAp r0 = r6.a
            com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r0 = r0.LJIIL
            r5 = 0
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.LIZLLL
            if (r0 == 0) goto L4f
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = "enable_reset_data"
            java.lang.String r0 = com.bytedance.android.ec.hybrid.card.util.UriUtilKt.safeGetQuery(r1, r0)     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2b
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L2d
            r0 = 1
            if (r1 != r0) goto L2b
        L23:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L2d
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2d
            goto L40
        L2b:
            r0 = 0
            goto L23
        L2d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.hy.car.im.ecl11"
            java.lang.String r0 = "gtemres6dena2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L40:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L47
            r1 = 0
        L47:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L4f
            boolean r5 = r1.booleanValue()
        L4f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.card.impl.ECLynxCard.LIZLLL():boolean");
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCard
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void release() {
        Lifecycle lifecycleLIZ;
        ECAppStateManager eCAppStateManager;
        C592370N5c c592370N5c;
        String str;
        if (this.i || this.e) {
            return;
        }
        if (this.h) {
            AnnieXLynxView annieXLynxView = this.a.LIZJ;
            if (annieXLynxView != null) {
                annieXLynxView.destroy();
            }
            this.a.LIZJ = null;
        } else {
            IKitView iKitView = this.a.LIZIZ;
            if (iKitView != null) {
                IKitView.DefaultImpls.destroy$default(iKitView, false, 1, null);
            }
            this.a.LIZJ(null);
        }
        ECLynxLoadParam eCLynxLoadParam = this.a.LJIIL;
        if (eCLynxLoadParam != null && (c592370N5c = eCLynxLoadParam.LJIJJLI) != null && (str = c592370N5c.LIZ) != null && str.length() != 0) {
            Map<String, Integer> map = C595790NIg.LIZIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(str) != null) {
                Object obj = linkedHashMap.get(str);
                Intrinsics.checkNotNull(obj);
                int iIntValue = ((Number) obj).intValue() - 1;
                if (iIntValue <= 0) {
                    ((ConcurrentHashMap) C595790NIg.LIZ).remove(str);
                    map.remove(str);
                } else {
                    map.put(str, Integer.valueOf(iIntValue));
                }
            }
        }
        C593800NAp c593800NAp = this.a;
        c593800NAp.LJFF = null;
        c593800NAp.LJI = null;
        c593800NAp.LJII = null;
        ECJsEventSubscriber eCJsEventSubscriber = c593800NAp.LJIILJJIL;
        if (eCJsEventSubscriber != null) {
            ECEventCenter.unregisterJsEventSubscriber("ec.updateGlobalProps", eCJsEventSubscriber);
        }
        this.a.LJIILJJIL = null;
        ECEventCenter.LIZ(new ALambdaS898S0100000_14(this, 5));
        ECLynxLoadParam eCLynxLoadParam2 = this.a.LJIIL;
        if (eCLynxLoadParam2 != null && (eCAppStateManager = eCLynxLoadParam2.LJJIJ) != null) {
            eCAppStateManager.LIZ.remove(this);
        }
        ECLynxLoadParam eCLynxLoadParam3 = this.a.LJIIL;
        if (eCLynxLoadParam3 != null && (lifecycleLIZ = eCLynxLoadParam3.LIZ()) != null) {
            lifecycleLIZ.removeObserver(this);
        }
        this.e = true;
        IVerseService iVerseService = j;
        if (iVerseService != null) {
            iVerseService.getMallDebugService();
        }
    }

    @Override // X.InterfaceC589480MxT
    public final void LJI(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCard
    public final void onLoadFailed(String str) {
        ECLynxCardLoadState cardState = ECLynxCardLoadState.FAILED;
        Intrinsics.checkNotNullParameter(cardState, "cardState");
        this.d = cardState;
    }

    public final View tryFindElementByName(String name) {
        View viewRealView;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.h) {
            AnnieXLynxView annieXLynxView = this.a.LIZJ;
            if (annieXLynxView == null) {
                return null;
            }
            return annieXLynxView.findViewByName(name);
        }
        IKitView iKitView = this.a.LIZIZ;
        if (iKitView != null) {
            viewRealView = iKitView.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView) || (lynxView = (LynxView) viewRealView) == null) {
            return null;
        }
        return lynxView.findViewByName(name);
    }

    public static void LIZ(ECLynxLoadParam eCLynxLoadParam) {
        C591920N3j c591920N3jLIZIZ;
        String str = eCLynxLoadParam.LIZLLL;
        Lazy lazy = CommonUtilKt.LIZ;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "forbid_origin_image", false, 2, (Object) null) || CommonUtilKt.LIZ(str, "forbid_origin_image")) {
            LIZJ(eCLynxLoadParam.LJJIFFI, new C1570940qsD());
        }
        String str2 = eCLynxLoadParam.LIZLLL;
        Intrinsics.checkNotNullParameter(str2, "<this>");
        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "enable_animax", false, 2, (Object) null) && CommonUtilKt.LIZ(str2, "enable_animax") && (c591920N3jLIZIZ = CommonUtilKt.LIZIZ()) != null) {
            LIZJ(eCLynxLoadParam.LJJIFFI, c591920N3jLIZIZ);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCard
    public void updateGlobalPropsByIncrement(Map<String, ? extends Object> data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.h) {
            Lazy lazy = ECLynxAnnieXCompat.LIZ;
            C593800NAp processParam = this.a;
            Intrinsics.checkNotNullParameter(processParam, "processParam");
            AnnieXLynxView annieXLynxView = processParam.LIZJ;
            if (annieXLynxView != null) {
                TemplateData templateDataFromMap = TemplateData.fromMap(data);
                Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
                annieXLynxView.updateGlobalProps(templateDataFromMap);
                annieXLynxView.sendEvent("globalPropsUpdated", null, true);
            }
        } else {
            ECLynxCardUtil eCLynxCardUtil = ECLynxCardUtil.LIZ;
            IKitView iKitView = this.a.LIZIZ;
            eCLynxCardUtil.getClass();
            if (iKitView != null) {
                iKitView.updateGlobalPropsByIncrement(data);
            }
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update global props by increment ");
        ECLynxLoadParam eCLynxLoadParam = this.a.LJIIL;
        if (eCLynxLoadParam != null) {
            str = eCLynxLoadParam.LIZLLL;
        } else {
            str = null;
        }
        sb.append(str);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    public final void LJFF(ECLynxLoadParam param) {
        String str;
        int iIntValue;
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        ECMallLogUtil.LIZLLL(c591980N3p, "load by ECLynxAnnieXDefaultLoad");
        ECLynxAnnieXDefaultLoad eCLynxAnnieXDefaultLoad = ECLynxAnnieXDefaultLoad.LIZ;
        C593800NAp processParams = this.a;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(processParams, "processParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("default load schema: ");
        sb.append(param.LIZLLL);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
        String strValueOf = String.valueOf(param.hashCode());
        processParams.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        processParams.LJ = strValueOf;
        processParams.LIZIZ(param);
        processParams.LJFF = new C593910NBa(param.LJIIJJI);
        try {
            C593900NAz c593900NAz = new C593900NAz();
            Integer num = param.LJIIZILJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            c593900NAz.LIZIZ = iIntValue;
            c593900NAz.LJFF = param.LJJII;
            c593900NAz.LJI = param.LJJIIZ;
            processParams.LJI = c593900NAz;
            processParams.LJII = eCLynxAnnieXDefaultLoad.LIZ(param, processParams);
            Lazy lazy2 = ECLynxAnnieXCompat.LIZ;
            ECLynxAnnieXCompat.LJFF(param.LIZIZ);
            C593900NAz c593900NAz2 = processParams.LJI;
            if (c593900NAz2 != null) {
                c593900NAz2.LIZLLL = Long.valueOf(System.currentTimeMillis());
            }
            Uri uriLJ = C593860NAv.LJ(param);
            String string = uriLJ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            processParams.LJIILIIL = string;
            processParams.LJIIIIZZ = C593860NAv.LIZIZ(uriLJ);
            processParams.LJIIIZ = C593860NAv.LIZJ(uriLJ);
            processParams.LJIIJJI = C593860NAv.LIZLLL(uriLJ);
            final AnnieXLynxModel annieXLynxModelLJIILIIL = ECLynxAnnieXCompat.LJIILIIL(uriLJ, param, processParams);
            processParams.LIZJ = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, param.LIZIZ, annieXLynxModelLJIILIIL);
            processParams.LIZLLL = true;
            AnnieXLynxView annieXLynxView = processParams.LIZJ;
            if (annieXLynxView != null) {
                ECLynxAnnieXCompat.LIZ(annieXLynxView, param);
                ECLynxAnnieXCompat.LJIJJ(annieXLynxView, param, processParams);
                ECLynxAnnieXCompat.LJIJI(annieXLynxView, string);
                ViewGroup viewGroup = param.LIZJ;
                ViewGroup.LayoutParams layoutParams = param.LJIILJJIL;
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, -2);
                }
                viewGroup.addView(annieXLynxView, layoutParams);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C593900NAz c593900NAz3 = processParams.LJI;
            if (c593900NAz3 != null) {
                c593900NAz3.LJ = Long.valueOf(jCurrentTimeMillis);
            }
            C593910NBa c593910NBa = processParams.LJFF;
            if (c593910NBa != null) {
                c593910NBa.createViewDuration(jCurrentTimeMillis - processParams.LJIIJ);
            }
            IECLynxCardLifeCycle iECLynxCardLifeCycle = param.LJIIJJI;
            if (iECLynxCardLifeCycle != null) {
                iECLynxCardLifeCycle.onCreateKitViewEnd(jCurrentTimeMillis);
            }
            ContextProviderFactory contextProviderFactoryLJII = ECLynxAnnieXCompat.LJII(param, processParams);
            C0NBY c0nby = new C0NBY(param.LIZLLL, param.LJFF, param.LJIIZILJ, processParams.LJI, processParams.LJII, processParams.LJFF, param.LJIIJ);
            final AnnieXLynxView annieXLynxView2 = processParams.LIZJ;
            if (annieXLynxView2 != null) {
                annieXLynxView2.load(annieXLynxModelLJIILIIL, contextProviderFactoryLJII, c0nby);
                if (annieXLynxModelLJIILIIL.isSSR()) {
                    Runnable runnable = new Runnable() { // from class: X.0NB6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            annieXLynxView2.renderSSRHydrate(annieXLynxModelLJIILIIL);
                        }
                    };
                    if (((Boolean) ECLynxAnnieXDefaultLoad.LIZIZ.getValue()).booleanValue()) {
                        Task.callInBackground(new ACallableS401S0100000_14(runnable, 0));
                    } else {
                        runnable.run();
                    }
                }
            }
            ECLynxAnnieXCompat.LJIJ(processParams);
            ECLynxCardPerfSession eCLynxCardPerfSession = processParams.LJII;
            if (eCLynxCardPerfSession != null) {
                eCLynxCardPerfSession.LJIIIZ = new ALambdaS845S0100000_14(c0nby, 13);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.im.ecl24", "deflo", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ECLynxCard load failed, e: ");
            sb2.append(th.getMessage());
            String strRelease = StringBuilderCache.release(sb2);
            C593910NBa c593910NBa2 = processParams.LJFF;
            if (c593910NBa2 != null) {
                c593910NBa2.onLoadFailed(ECLynxCardErrorType.FAILED, -1005, strRelease);
            }
            Lazy lazy3 = ECMallLogUtil.LIZ;
            C591980N3p c591980N3p2 = C591980N3p.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", schema: ");
            ECLynxLoadParam eCLynxLoadParam = processParams.LJIIL;
            if (eCLynxLoadParam != null) {
                str = eCLynxLoadParam.LIZLLL;
            } else {
                str = null;
            }
            sb3.append(str);
            ECMallLogUtil.LIZIZ(c591980N3p2, StringBuilderCache.release(sb3));
        }
    }

    public final void LJ(ECLynxLoadParam param) {
        String str;
        String string;
        int iIntValue;
        boolean z;
        boolean z2;
        LoadSession loadSession;
        IKitView iKitViewCreateKitView;
        TemplateData templateData;
        final LynxView lynxView;
        C1562610qem c1562610qem;
        C617200O2p c617200O2p;
        View viewRealView;
        ViewGroup viewGroup;
        ILynxKitService iLynxKitServiceLIZJ;
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        ECMallLogUtil.LIZLLL(c591980N3p, "load by ECLynxCardDefaultLoad");
        ECLynxCardDefaultLoad eCLynxCardDefaultLoad = ECLynxCardDefaultLoad.LIZ;
        C593800NAp processParams = this.a;
        eCLynxCardDefaultLoad.getClass();
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(processParams, "processParams");
        String strValueOf = String.valueOf(param.hashCode());
        processParams.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        processParams.LJ = strValueOf;
        Function1<Map<String, ? extends Object>, Unit> function1 = param.LJJIIZI;
        if (eCLynxCardDefaultLoad.LIZJ() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load card no cache schema2: ");
            sb.append(param.LIZLLL);
            ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
            processParams.LIZIZ(param);
            processParams.LJFF = new C593910NBa(param.LJIIJJI);
            try {
                C593900NAz c593900NAz = new C593900NAz();
                Integer num = param.LJIIZILJ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                c593900NAz.LIZIZ = iIntValue;
                c593900NAz.LJFF = param.LJJII;
                c593900NAz.LJI = param.LJJIIZ;
                processParams.LJI = c593900NAz;
                processParams.LJII = eCLynxCardDefaultLoad.LIZIZ(param, processParams);
                ILynxKitService iLynxKitServiceLIZJ2 = eCLynxCardDefaultLoad.LIZJ();
                if (iLynxKitServiceLIZJ2 != null) {
                    iLynxKitServiceLIZJ2.ensureInitializeLynxService();
                }
                C593900NAz c593900NAz2 = processParams.LJI;
                if (c593900NAz2 != null) {
                    c593900NAz2.LIZLLL = Long.valueOf(System.currentTimeMillis());
                }
                Uri element = Uri.parse(param.LIZLLL);
                C592370N5c c592370N5c = param.LJIJJLI;
                if (c592370N5c != null) {
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    element = ECLynxBuildUtilKt.LIZJ(element, c592370N5c);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("item type is ");
                    sb2.append(param.LJIIZILJ);
                    sb2.append(", share group is true");
                    ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb2));
                }
                if (param.LJIJJLI == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("item type is ");
                    sb3.append(param.LJIIZILJ);
                    sb3.append(", share group is null");
                    ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb3));
                }
                String string2 = element.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                processParams.LJIILIIL = string2;
                String queryParameter = element.getQueryParameter("enable_js_runtime");
                if (queryParameter != null) {
                    z = Boolean.parseBoolean(queryParameter);
                } else {
                    z = true;
                }
                processParams.LJIIIIZZ = z;
                String queryParameter2 = element.getQueryParameter("enable_lynx_strict_mode");
                int i = 0;
                if (queryParameter2 != null) {
                    z2 = Boolean.parseBoolean(queryParameter2);
                } else {
                    z2 = false;
                }
                processParams.LJIIIZ = z2;
                String queryParameter3 = element.getQueryParameter("thread_strategy");
                if (queryParameter3 != null) {
                    i = Integer.parseInt(queryParameter3);
                }
                processParams.LJIIJJI = i;
                HybridContext hybridContext = new HybridContext();
                hybridContext.putDependency(Uri.class, element);
                C593900NAz c593900NAz3 = processParams.LJI;
                if (c593900NAz3 != null) {
                    loadSession = c593900NAz3.LIZJ;
                } else {
                    loadSession = null;
                }
                hybridContext.putDependency(LoadSession.class, loadSession);
                String str2 = param.LJIJ;
                ECLynxCardUtil.LIZ.getClass();
                Map mapLIZ = ECLynxCardUtil.LIZ(processParams);
                Map<String, IDLXBridgeMethod> map = param.LJIILL;
                if (map != null) {
                    mapLIZ.putAll(map);
                }
                hybridContext.putDependency(IBridgeInfoRegistry.class, new ECLynxCardBridgeInfoRegistry(new ECBridgeMethodFinder(str2, mapLIZ)));
                String str3 = param.LJIL;
                if (str3 != null) {
                    hybridContext.LIZIZ = str3;
                }
                hybridContext.setHybridParams(eCLynxCardDefaultLoad.LIZ(element, param, processParams));
                HybridKitLifeCycleImpl hybridKitLifeCycleImpl = new HybridKitLifeCycleImpl(processParams.LJFF, param.LJIIJ);
                ILynxKitService iLynxKitServiceLIZJ3 = eCLynxCardDefaultLoad.LIZJ();
                if (iLynxKitServiceLIZJ3 != null) {
                    iKitViewCreateKitView = iLynxKitServiceLIZJ3.createKitView(string2, hybridContext, param.LIZIZ, hybridKitLifeCycleImpl);
                } else {
                    iKitViewCreateKitView = null;
                }
                processParams.LIZJ(iKitViewCreateKitView);
                Map<String, String> map2 = param.LJIJJ;
                if (map2 != null) {
                    Map mutableMap = MapsKt__MapsKt.toMutableMap(map2);
                    mutableMap.put("gecko_offline_version", String.valueOf(HybridForestLoader.INSTANCE.LIZ(param.LIZLLL)));
                    IKitView iKitView = processParams.LIZIZ;
                    if (iKitView != null && (iLynxKitServiceLIZJ = eCLynxCardDefaultLoad.LIZJ()) != null) {
                        C593820NAr.LIZ.getClass();
                        C593820NAr.LIZ(iLynxKitServiceLIZJ, iKitView, mutableMap);
                    }
                }
                C593820NAr c593820NAr = C593820NAr.LIZ;
                IKitView iKitView2 = processParams.LIZIZ;
                c593820NAr.getClass();
                C593820NAr.LIZIZ(iKitView2, string2);
                IKitView iKitView3 = processParams.LIZIZ;
                if (iKitView3 != null && (viewRealView = iKitView3.realView()) != null) {
                    ViewParent parent = viewRealView.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewRealView);
                    }
                    ViewGroup viewGroup2 = param.LIZJ;
                    ViewGroup.LayoutParams layoutParams = param.LJIILJJIL;
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    viewGroup2.addView(viewRealView, layoutParams);
                }
                C593900NAz c593900NAz4 = processParams.LJI;
                if (c593900NAz4 != null) {
                    c593900NAz4.LJ = Long.valueOf(System.currentTimeMillis());
                }
                C593910NBa c593910NBa = processParams.LJFF;
                if (c593910NBa != null) {
                    c593910NBa.createViewDuration(System.currentTimeMillis() - processParams.LJIIJ);
                }
                IECLynxCardLifeCycle iECLynxCardLifeCycle = param.LJIIJJI;
                if (iECLynxCardLifeCycle != null) {
                    iECLynxCardLifeCycle.onCreateKitViewEnd(System.currentTimeMillis());
                }
                String str4 = param.LIZLLL;
                IKitInitParam iKitInitParam = hybridContext.LIZLLL;
                if ((iKitInitParam instanceof C1562610qem) && (c1562610qem = (C1562610qem) iKitInitParam) != null && (c617200O2p = c1562610qem.LJIJJ) != null) {
                    templateData = c617200O2p.LIZ;
                } else {
                    templateData = null;
                }
                boolean zLIZJ = C593820NAr.LIZJ(str4, templateData, processParams.LIZIZ, param.LJIIZILJ, processParams.LJIIIZ, function1);
                ECMallLogUtil.LIZLLL(c591980N3p, "HybridKitCompat.tryLoadWithDecodeCache, enableStrictMode=" + processParams.LJIIIZ + ", itemType=" + param.LJIIZILJ + ", handled=" + zLIZJ);
                if (zLIZJ) {
                    IECLynxCardLifeCycle iECLynxCardLifeCycle2 = param.LJIIJJI;
                    if (iECLynxCardLifeCycle2 != null) {
                        iECLynxCardLifeCycle2.useCache("decode_cache");
                    }
                } else {
                    final ECLynxSsrParam eCLynxSsrParam = param.LJ;
                    if (eCLynxSsrParam != null) {
                        Object obj = processParams.LIZIZ;
                        if (obj instanceof LynxView) {
                            lynxView = (LynxView) obj;
                            if (lynxView != null) {
                                byte[] bArr = eCLynxSsrParam.a;
                                Intrinsics.checkNotNull(bArr);
                                String str5 = eCLynxSsrParam.c;
                                Intrinsics.checkNotNull(str5);
                                Map<String, Object> map3 = eCLynxSsrParam.b;
                                Intrinsics.checkNotNull(map3);
                                lynxView.renderSSR(bArr, str5, map3);
                                C590420Myz c590420Myz = C590420Myz.LIZ;
                                String str6 = param.LIZLLL;
                                Map<String, Object> map4 = param.LJIILIIL;
                                Map<String, Object> map5 = param.LJIIL;
                                c590420Myz.getClass();
                                lynxView.updateGlobalProps(C590420Myz.LIZIZ(str6, map4, map5));
                            }
                        } else {
                            lynxView = null;
                        }
                        Runnable runnable = new Runnable() { // from class: X.0NB2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LynxView lynxView2 = lynxView;
                                if (lynxView2 != null) {
                                    String str7 = eCLynxSsrParam.c;
                                    Intrinsics.checkNotNull(str7);
                                    Map<String, Object> map6 = eCLynxSsrParam.b;
                                    Intrinsics.checkNotNull(map6);
                                    lynxView2.ssrHydrateUrl(str7, map6);
                                }
                            }
                        };
                        if (((Boolean) ECLynxCardDefaultLoad.LIZLLL.getValue()).booleanValue()) {
                            Task.callInBackground(new ACallableS401S0100000_14(runnable, 1));
                        } else {
                            runnable.run();
                        }
                    } else {
                        IKitView iKitView4 = processParams.LIZIZ;
                        if (iKitView4 != null) {
                            iKitView4.load();
                        }
                    }
                }
                ECLynxCardUtil.LIZJ(processParams);
                ECLynxCardPerfSession eCLynxCardPerfSession = processParams.LJII;
                if (eCLynxCardPerfSession != null) {
                    eCLynxCardPerfSession.LJIIIZ = new ALambdaS845S0100000_14(hybridContext, 15);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.im.ecl18", "deflo", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ECLynxCard load failed, e: ");
                sb4.append(th.getMessage());
                String strRelease = StringBuilderCache.release(sb4);
                C593910NBa c593910NBa2 = processParams.LJFF;
                if (c593910NBa2 != null) {
                    ECLynxCardErrorType eCLynxCardErrorType = ECLynxCardErrorType.FAILED;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease);
                    sb5.append("LynxKitService: ");
                    ILynxKitService iLynxKitServiceLIZJ4 = eCLynxCardDefaultLoad.LIZJ();
                    if (iLynxKitServiceLIZJ4 != null) {
                        string = iLynxKitServiceLIZJ4.toString();
                    } else {
                        string = null;
                    }
                    sb5.append(string);
                    c593910NBa2.onLoadFailed(eCLynxCardErrorType, -1005, StringBuilderCache.release(sb5));
                }
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C591980N3p c591980N3p2 = C591980N3p.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease);
                sb6.append(", schema: ");
                ECLynxLoadParam eCLynxLoadParam = processParams.LJIIL;
                if (eCLynxLoadParam != null) {
                    str = eCLynxLoadParam.LIZLLL;
                } else {
                    str = null;
                }
                sb6.append(str);
                ECMallLogUtil.LIZIZ(c591980N3p2, StringBuilderCache.release(sb6));
                EnsureManager.ensureNotReachHere(th, "ECLynxCard load failed");
            }
        }
    }

    public static void LIZJ(List list, Behavior behavior) {
        String name = behavior.getName();
        for (Object obj : list) {
            if ((obj instanceof Behavior) && Intrinsics.areEqual(((Behavior) obj).getName(), name)) {
                return;
            }
        }
        ((ArrayList) list).add(behavior);
    }

    @Override // X.InterfaceC589480MxT
    public final void LIZIZ(int i, int i2) {
        UIBody.UIBodyView uIBodyView;
        LynxView lynxView;
        if (this.h) {
            AnnieXLynxView annieXLynxView = this.a.LIZJ;
            if (annieXLynxView != null) {
                annieXLynxView.updateScreenMetrics(i, i2);
                annieXLynxView.requestLayout();
                return;
            }
            return;
        }
        Object obj = this.a.LIZIZ;
        if ((obj instanceof LynxView) && (lynxView = (LynxView) obj) != null) {
            lynxView.updateScreenMetrics(i, i2);
        }
        Object obj2 = this.a.LIZIZ;
        if (!(obj2 instanceof LynxView) || (uIBodyView = (UIBody.UIBodyView) obj2) == null) {
            return;
        }
        uIBodyView.requestLayout();
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCard
    public void updateData(ECLynxUpdateParam param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
        boolean z2 = true;
        if (iHybridHostABServiceAbService != null && iHybridHostABServiceAbService.LIZLLL() && !this.c) {
            return;
        }
        if (this.d != ECLynxCardLoadState.SUCCESS) {
            z2 = false;
        }
        param.LJ = z2;
        this.f = param;
        this.g = Boolean.valueOf(z);
        if (this.h) {
            LJIIJ(param, z);
        } else {
            LJIIIZ(param, z);
        }
    }

    public void sendEventByMap(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.h) {
            Lazy lazy = ECLynxAnnieXCompat.LIZ;
            C593800NAp processParam = this.a;
            Intrinsics.checkNotNullParameter(processParam, "processParam");
            AnnieXLynxView annieXLynxView = processParam.LIZJ;
            if (annieXLynxView != null) {
                if (map != null) {
                    jSONObject = new JSONObject(map);
                } else {
                    jSONObject = null;
                }
                annieXLynxView.sendEvent(eventName, jSONObject, true);
                return;
            }
            return;
        }
        ECLynxCardUtil eCLynxCardUtil = ECLynxCardUtil.LIZ;
        final C593800NAp processParams = this.a;
        eCLynxCardUtil.getClass();
        Intrinsics.checkNotNullParameter(processParams, "processParams");
        String str = null;
        C0N5V c0n5v = new C0N5V(str, processParams.LJ, eventName, processParams.LJIIIZ, map, processParams.LJIIIIZZ, new C0N5W<IKitView>() { // from class: X.0N5T
            @Override // X.C0N5W
            public final IKitView LIZ() {
                return processParams.LIZIZ;
            }
        }, 1);
        IKitView iKitViewLIZ = c0n5v.LJI.LIZ();
        if (iKitViewLIZ == null) {
            return;
        }
        iKitViewLIZ.sendEventByMap(c0n5v.LIZJ, c0n5v.LJ);
    }

    public final void LJIIIZ(ECLynxUpdateParam param, boolean z) {
        String str;
        IKitView iKitView;
        View viewRealView;
        C593800NAp c593800NAp = this.a;
        if (c593800NAp.LJIIJJI == 3 && (iKitView = c593800NAp.LIZIZ) != null && (viewRealView = iKitView.realView()) != null) {
            viewRealView.requestLayout();
        }
        if (z && LIZLLL()) {
            C593820NAr c593820NAr = C593820NAr.LIZ;
            IKitView iKitView2 = this.a.LIZIZ;
            c593820NAr.getClass();
            Intrinsics.checkNotNullParameter(param, "param");
            String str2 = param.LIZ;
            if (str2 != null) {
                Map<String, ? extends Object> map = param.LIZLLL;
                if (map != null) {
                    if (iKitView2 != null) {
                        iKitView2.LIZJ(str2, map);
                        return;
                    }
                    return;
                } else {
                    if (iKitView2 == null) {
                        return;
                    }
                    iKitView2.LIZIZ(str2);
                    return;
                }
            }
            List<String> list = param.LIZIZ;
            if (list != null) {
                if (iKitView2 == null) {
                    return;
                }
                iKitView2.LIZLLL(list, param.LIZLLL);
                return;
            } else {
                Map<String, ? extends Object> map2 = param.LIZJ;
                if (map2 == null || iKitView2 == null) {
                    return;
                }
                iKitView2.resetData(map2);
                return;
            }
        }
        String str3 = param.LIZ;
        if (str3 != null) {
            Map<String, ? extends Object> map3 = param.LIZLLL;
            if (map3 != null) {
                IKitView iKitView3 = this.a.LIZIZ;
                if (iKitView3 != null) {
                    iKitView3.updateDataWithExtra(str3, map3);
                    return;
                }
                return;
            }
            IKitView iKitView4 = this.a.LIZIZ;
            if (iKitView4 != null) {
                iKitView4.updateDataByJson(str3);
                return;
            }
            return;
        }
        List<String> list2 = param.LIZIZ;
        if (list2 != null) {
            IKitView iKitView5 = this.a.LIZIZ;
            if (iKitView5 != null) {
                iKitView5.LJI(list2, param.LIZLLL);
                return;
            }
            return;
        }
        Map<String, ? extends Object> map4 = param.LIZJ;
        if (map4 != null) {
            IKitView iKitView6 = this.a.LIZIZ;
            if (iKitView6 != null) {
                iKitView6.updateData(map4);
                return;
            }
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start ec lynx card data schema: ");
        ECLynxLoadParam eCLynxLoadParam = this.a.LJIIL;
        if (eCLynxLoadParam != null) {
            str = eCLynxLoadParam.LIZLLL;
        } else {
            str = null;
        }
        sb.append(str);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    public final void LJIIJ(ECLynxUpdateParam param, boolean z) {
        String str;
        AnnieXLynxView annieXLynxView;
        C593800NAp c593800NAp = this.a;
        if (c593800NAp.LJIIJJI == 3 && (annieXLynxView = c593800NAp.LIZJ) != null) {
            annieXLynxView.requestLayout();
        }
        if (z && LIZLLL()) {
            Lazy lazy = ECLynxAnnieXCompat.LIZ;
            C593800NAp processParam = this.a;
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(processParam, "processParam");
            AnnieXLynxView annieXLynxView2 = processParam.LIZJ;
            if (annieXLynxView2 != null) {
                String str2 = param.LIZ;
                if (str2 != null) {
                    Map<String, ? extends Object> map = param.LIZLLL;
                    if (map != null) {
                        annieXLynxView2.resetData(ECLynxAnnieXCompat.LJIIIIZZ(str2, map));
                        return;
                    } else {
                        annieXLynxView2.resetData(TemplateData.fromString(str2));
                        return;
                    }
                }
                List<String> list = param.LIZIZ;
                if (list != null) {
                    annieXLynxView2.resetData(ECLynxAnnieXCompat.LJIIIZ(list, param.LIZLLL));
                    return;
                }
                Map<String, ? extends Object> map2 = param.LIZJ;
                if (map2 == null) {
                    return;
                }
                annieXLynxView2.resetData(TemplateData.fromMap(map2));
                return;
            }
            return;
        }
        Lazy lazy2 = ECLynxAnnieXCompat.LIZ;
        C593800NAp processParam2 = this.a;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(processParam2, "processParam");
        AnnieXLynxView annieXLynxView3 = processParam2.LIZJ;
        if (annieXLynxView3 != null) {
            String str3 = param.LIZ;
            if (str3 != null) {
                Map<String, ? extends Object> map3 = param.LIZLLL;
                if (map3 != null) {
                    TemplateData templateDataLJIIIIZZ = ECLynxAnnieXCompat.LJIIIIZZ(str3, map3);
                    templateDataLJIIIIZZ.markReadOnly();
                    annieXLynxView3.updateData(templateDataLJIIIIZZ);
                } else {
                    annieXLynxView3.updateData(str3);
                }
            } else {
                List<String> list2 = param.LIZIZ;
                if (list2 != null) {
                    TemplateData templateDataLJIIIZ = ECLynxAnnieXCompat.LJIIIZ(list2, param.LIZLLL);
                    if (templateDataLJIIIZ != null) {
                        templateDataLJIIIZ.markReadOnly();
                    }
                    annieXLynxView3.updateData(templateDataLJIIIZ);
                } else {
                    Map<String, ? extends Object> map4 = param.LIZJ;
                    if (map4 != null) {
                        annieXLynxView3.updateData(map4);
                    }
                }
            }
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start ec lynx card data schema: ");
        ECLynxLoadParam eCLynxLoadParam = this.a.LJIIL;
        if (eCLynxLoadParam != null) {
            str = eCLynxLoadParam.LIZLLL;
        } else {
            str = null;
        }
        sb.append(str);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    public void sendEventByJSON(String eventName, JSONObject jSONObject) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.h) {
            Lazy lazy = ECLynxAnnieXCompat.LIZ;
            C593800NAp processParam = this.a;
            Intrinsics.checkNotNullParameter(processParam, "processParam");
            AnnieXLynxView annieXLynxView = processParam.LIZJ;
            if (annieXLynxView != null) {
                if (processParam.LJIIIZ) {
                    ECLynxAnnieXCompat.LJJ(eventName, jSONObject, annieXLynxView);
                    return;
                } else if (processParam.LJIIIIZZ) {
                    annieXLynxView.sendEvent(eventName, jSONObject, true);
                    return;
                } else {
                    ECLynxAnnieXCompat.LJJ(eventName, jSONObject, annieXLynxView);
                    return;
                }
            }
            return;
        }
        C593800NAp c593800NAp = this.a;
        List<? extends Object> listListOf = null;
        View viewRealView = null;
        if (c593800NAp.LJIIIZ) {
            if (jSONObject != null) {
                try {
                    IKitView iKitView = c593800NAp.LIZIZ;
                    if (iKitView != null) {
                        viewRealView = iKitView.realView();
                    }
                    if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                        lynxView.triggerEventBus(eventName, CollectionsKt__CollectionsJVMKt.listOf(jSONObject));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hy.car.im.ecl11", "senebjson", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZIZ(C587420Mu9.LIZIZ, O.C("send event by json reflect error, ", e.getMessage()));
                    return;
                }
            }
            return;
        }
        if (c593800NAp.LJIIIIZZ) {
            IKitView iKitView2 = c593800NAp.LIZIZ;
            if (iKitView2 != null) {
                iKitView2.sendEventByJSON(eventName, jSONObject);
                return;
            }
            return;
        }
        IKitView iKitView3 = c593800NAp.LIZIZ;
        if (iKitView3 != null) {
            if (jSONObject != null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(jSONObject);
            }
            iKitView3.LJFF(eventName, listListOf);
        }
    }

    public static final class Companion {
        public final String getPageSource(String source, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (!Intrinsics.areEqual(source, "page")) {
                return "other";
            }
            if (z) {
                return "top_tab";
            }
            if (!z2) {
                return "other";
            }
            return "bottom_tab";
        }
    }

    public final void LJIIIIZZ(String dataString, ECHybridListItemVO eCHybridListItemVO, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (eCHybridListItemVO != null) {
            if (eCHybridListItemVO.LJII().size() == 0) {
                ECLynxUpdateParam.Companion companion = ECLynxUpdateParam.Companion;
                HashMap<String, Object> mapLJFF = eCHybridListItemVO.LJFF();
                LynxInjectData lynxInjectDataCreateLynxInjectRawData = BstSDK.createLynxInjectRawData(viewGroup, eCHybridListItemVO);
                if (lynxInjectDataCreateLynxInjectRawData != null) {
                    mapLJFF.put(lynxInjectDataCreateLynxInjectRawData.getKey(), lynxInjectDataCreateLynxInjectRawData.getData());
                }
                IECLynxCard.DefaultImpls.updateData$default(this, companion.fromStringAndAppendMap(dataString, mapLJFF), false, 2, null);
                return;
            }
            ECLynxUpdateParam.Companion companion2 = ECLynxUpdateParam.Companion;
            List<String> dataStrings = eCHybridListItemVO.LJII();
            HashMap<String, Object> mapLJFF2 = eCHybridListItemVO.LJFF();
            LynxInjectData lynxInjectDataCreateLynxInjectRawData2 = BstSDK.createLynxInjectRawData(viewGroup, eCHybridListItemVO);
            if (lynxInjectDataCreateLynxInjectRawData2 != null) {
                mapLJFF2.put(lynxInjectDataCreateLynxInjectRawData2.getKey(), lynxInjectDataCreateLynxInjectRawData2.getData());
            }
            companion2.getClass();
            Intrinsics.checkNotNullParameter(dataStrings, "dataStrings");
            ECLynxUpdateParam eCLynxUpdateParam = new ECLynxUpdateParam();
            eCLynxUpdateParam.LIZIZ = dataStrings;
            eCLynxUpdateParam.LIZLLL = mapLJFF2;
            IECLynxCard.DefaultImpls.updateData$default(this, eCLynxUpdateParam, false, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.StringBuilder] */
    public static void LJII(ECLynxCard eCLynxCard, boolean z, String source, String pageSource, boolean z2, boolean z3, boolean z4, int i, boolean z5, int i2) {
        Integer num;
        IVerseService iVerseService;
        ECLynxLoadParam eCLynxLoadParam;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            z3 = false;
        }
        ?? r11 = z4;
        if ((i2 & 32) != 0) {
            r11 = 0;
        }
        if ((i2 & 64) != 0) {
            i = -1;
        }
        ?? r13 = z5;
        if ((i2 & 128) != 0) {
            r13 = 0;
        }
        eCLynxCard.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        eCLynxCard.sendEventByMap("pageVisibilityChange", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("visible", Boolean.valueOf(z)), TuplesKt.to("source", source), TuplesKt.to("page_source", pageSource), TuplesKt.to("is_first_show", Boolean.valueOf(z2)), TuplesKt.to("is_scroll", Integer.valueOf((int) r11)), TuplesKt.to("is_cache_data", Integer.valueOf((int) r11)), TuplesKt.to("list_load_count", Integer.valueOf(i)), TuplesKt.to("close_visible_refresh", Integer.valueOf((int) r13))));
        Lazy lazy = ECMallLogUtil.LIZ;
        C591970N3o c591970N3o = C591970N3o.LIZIZ;
        ?? r2 = StringBuilderCache.get();
        r2.append("onPageVisibilityChange : cardType= ");
        C593800NAp c593800NAp = eCLynxCard.a;
        if (c593800NAp != null && (eCLynxLoadParam = c593800NAp.LJIIL) != null) {
            num = eCLynxLoadParam.LJIIZILJ;
        } else {
            num = null;
        }
        r2.append(num);
        r2.append(" visible=");
        r2.append(z);
        r2.append(" ,source =");
        r2.append(source);
        r2.append(" ,pageSource = ");
        r2.append(pageSource);
        r2.append(",  isFirstShow = ");
        r2.append(z2);
        r2.append(" ,isScroll = ");
        r2.append(z3);
        r2.append(",isCacheData = ");
        r2.append(r11);
        r2.append(" , listLoadCount = ");
        r2.append(i);
        ECMallLogUtil.LIZLLL(c591970N3o, StringBuilderCache.release(r2));
        if (z2 && (iVerseService = j) != null) {
            iVerseService.getMallDebugService();
        }
    }
}
