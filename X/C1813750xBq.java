package X;

import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.fusion.FeatureFunctionMask;
import com.bytedance.android.xr.fusion.FusionFeatureManager;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.rocket.android.rtc.ui.component.ComponentFeatureHelper$xrConfigFetcher$2;
import com.rocket.android.rtc.ui.component.XrComponentController$3;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1813750xBq {
    public final Function0<List<InterfaceC1812000x91>> LIZ;
    public final String LIZIZ;
    public final LifecycleOwner LIZJ;
    public XrRoomInfo LIZLLL;
    public FusionFeatureManager LJ;
    public final Lazy LJFF;

    static {
        new Object() { // from class: X.0xBv
        };
    }

    public final void LIZIZ() {
        FusionFeatureManager fusionFeatureManagerLJIIJJI;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentFeatureHelper", "start. ", 1);
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.LIZIZ);
        this.LIZLLL = xrRoomInfoLIZJ;
        if (xrRoomInfoLIZJ != null) {
            fusionFeatureManagerLJIIJJI = xrRoomInfoLIZJ.LJIIJJI();
        } else {
            fusionFeatureManagerLJIIJJI = null;
        }
        this.LJ = fusionFeatureManagerLJIIJJI;
        if (fusionFeatureManagerLJIIJJI != null) {
            fusionFeatureManagerLJIIJJI.LJI(FusionFeatureManager.FusionFeature.INVITE, this.LIZJ, new Observer() { // from class: X.0xBo
                /* JADX WARN: Removed duplicated region for block: B:47:0x00f5 A[PHI: r9
                  0x00f5: PHI (r9v1 boolean) = (r9v0 boolean), (r9v3 boolean) binds: [B:46:0x00f3, B:38:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r14) {
                    /*
                        Method dump skipped, instructions count: 286
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1813730xBo.onChanged(java.lang.Object):void");
                }
            });
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentFeatureHelper", "observeCameraFeature.", 1);
        FusionFeatureManager fusionFeatureManager = this.LJ;
        if (fusionFeatureManager != null) {
            fusionFeatureManager.LJI(FusionFeatureManager.FusionFeature.CAMERA_OFF, this.LIZJ, new Observer() { // from class: X.0xBp
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    boolean z;
                    Boolean boolValueOf;
                    XrRoomInfo xrRoomInfo;
                    XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
                    XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
                    Long l = (Long) obj;
                    List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                    C1813750xBq c1813750xBq = this.a;
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LIZJ;
                        if (interfaceC1811970x8y != null) {
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentFeatureHelper", "observeCameraFeature..", 1);
                            View view = interfaceC1811970x8y.getView();
                            c1813750xBq.getClass();
                            C1813750xBq.LIZ(view, l);
                        }
                    }
                    if (l != null && (FeatureFunctionMask.HIDE.getValue() & l.longValue()) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observeCameraFeature. noShowPermission:");
                    sb.append(z);
                    sb.append(", isCameraOn:");
                    XrRoomInfo xrRoomInfo2 = this.a.LIZLLL;
                    if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfo2.LJIIIZ()) != null) {
                        boolValueOf = Boolean.valueOf(xrCollectDeviceManagerLJIIIZ2.LIZLLL());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentFeatureHelper", StringBuilderCache.release(sb), 1);
                    if (z && (xrRoomInfo = this.a.LIZLLL) != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
                        xrCollectDeviceManagerLJIIIZ.LJIIIZ(5, "", false);
                    }
                }
            });
        }
        FusionFeatureManager fusionFeatureManager2 = this.LJ;
        if (fusionFeatureManager2 != null) {
            fusionFeatureManager2.LJI(FusionFeatureManager.FusionFeature.CAMERA_SWITCH, this.LIZJ, new Observer() { // from class: X.0xBu
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Long l = (Long) obj;
                    List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                    C1813750xBq c1813750xBq = this.a;
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LJII;
                        if (interfaceC1811970x8y != null) {
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentFeatureHelper", "observeReverseFeature.", 1);
                            View view = interfaceC1811970x8y.getView();
                            c1813750xBq.getClass();
                            C1813750xBq.LIZ(view, l);
                        }
                    }
                }
            });
        }
        FusionFeatureManager fusionFeatureManager3 = this.LJ;
        if (fusionFeatureManager3 != null) {
            fusionFeatureManager3.LJI(FusionFeatureManager.FusionFeature.MAKE_UP, this.LIZJ, new Observer() { // from class: X.0xBs
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Long l = (Long) obj;
                    List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                    C1813750xBq c1813750xBq = this.a;
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LJIILJJIL;
                        if (interfaceC1811970x8y != null) {
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentFeatureHelper", "observeBeautyFeature.", 1);
                            View view = interfaceC1811970x8y.getView();
                            c1813750xBq.getClass();
                            C1813750xBq.LIZ(view, l);
                        }
                    }
                }
            });
        }
        FusionFeatureManager fusionFeatureManager4 = this.LJ;
        if (fusionFeatureManager4 != null) {
            fusionFeatureManager4.LJI(FusionFeatureManager.FusionFeature.MAKE_UP, this.LIZJ, new Observer() { // from class: X.0xBt
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Long l = (Long) obj;
                    List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                    C1813750xBq c1813750xBq = this.a;
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LJIILIIL;
                        if (interfaceC1811970x8y != null) {
                            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentFeatureHelper", "observeEffectFeature.", 1);
                            View view = interfaceC1811970x8y.getView();
                            c1813750xBq.getClass();
                            C1813750xBq.LIZ(view, l);
                        }
                    }
                }
            });
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentFeatureHelper", "observeFeedShareFeature.", 1);
        FusionFeatureManager fusionFeatureManager5 = this.LJ;
        if (fusionFeatureManager5 != null) {
            fusionFeatureManager5.LJI(FusionFeatureManager.FusionFeature.RTV_FEED, this.LIZJ, new Observer() { // from class: X.0xBr
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Long l = (Long) obj;
                    List<InterfaceC1812000x91> listInvoke = this.a.LIZ.invoke();
                    C1813750xBq c1813750xBq = this.a;
                    Iterator<T> it = listInvoke.iterator();
                    while (it.hasNext()) {
                        InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LJIILL;
                        if (interfaceC1811970x8y != null) {
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("observeFeedShareFeature..data=");
                            sb.append(l);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentFeatureHelper", StringBuilderCache.release(sb), 1);
                            View view = interfaceC1811970x8y.getView();
                            c1813750xBq.getClass();
                            C1813750xBq.LIZ(view, l);
                        }
                    }
                }
            });
        }
        FusionFeatureManager fusionFeatureManager6 = this.LJ;
        if (fusionFeatureManager6 != null) {
            fusionFeatureManager6.LJI(FusionFeatureManager.FusionFeature.RTV_GAME, this.LIZJ, new AObjectS173S0100000_36(this, 8));
        }
    }

    public static void LIZ(View view, Long l) {
        boolean z;
        boolean z2 = false;
        if (l != null && (FeatureFunctionMask.FORBID.getValue() & l.longValue()) != 0) {
            z = true;
        } else {
            z = false;
            if (l != null) {
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configUIByFeatures. visible=");
            boolean z3 = !z2;
            sb.append(z3);
            sb.append(", forbid=");
            sb.append(z);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentFeatureHelper", StringBuilderCache.release(sb), 1);
            C1812410x9g.LIZ.getClass();
            C1812410x9g.LJ(view, z3);
            C1812410x9g.LIZJ(view, z);
        }
        if ((FeatureFunctionMask.HIDE.getValue() & l.longValue()) != 0) {
            z2 = true;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("configUIByFeatures. visible=");
        boolean z32 = !z2;
        sb2.append(z32);
        sb2.append(", forbid=");
        sb2.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ComponentFeatureHelper", StringBuilderCache.release(sb2), 1);
        C1812410x9g.LIZ.getClass();
        C1812410x9g.LJ(view, z32);
        C1812410x9g.LIZJ(view, z);
    }

    public C1813750xBq(XrComponentController$3 getComponent, String callId, XrAvCallActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(getComponent, "getComponent");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = getComponent;
        this.LIZIZ = callId;
        this.LIZJ = lifecycleOwner;
        this.LJFF = LazyKt__LazyJVMKt.lazy((ComponentFeatureHelper$xrConfigFetcher$2) new Function0<IXrConfigFetchApi>() { // from class: com.rocket.android.rtc.ui.component.ComponentFeatureHelper$xrConfigFetcher$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IXrConfigFetchApi invoke() {
                return XrConfigFetchImpl.LJJJJI();
            }
        });
    }
}
