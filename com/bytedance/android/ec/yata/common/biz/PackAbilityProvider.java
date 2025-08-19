package com.bytedance.android.ec.yata.common.biz;

import X.AnonymousClass0563;
import X.C0E61;
import X.C0E6E;
import X.C0E6I;
import X.C0E6Y;
import X.C0E72;
import X.C352290Dkm;
import X.C352370Dku;
import X.C353200DmF;
import X.C357800Dtf;
import X.C358600Dux;
import X.C363140E5l;
import X.InterfaceC357660DtR;
import X.InterfaceC359680Dwh;
import X.InterfaceC363160E5n;
import X.InterfaceC363180E5p;
import X.InterfaceC363200E5r;
import X.InterfaceC363440E6p;
import X.InterfaceC363500E6v;
import X.InterfaceC363520E6x;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class PackAbilityProvider implements InterfaceC363200E5r {
    public final IYaTaInstance LIZ;
    public final InterfaceC363200E5r LIZIZ;

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return new InterfaceC363520E6x() { // from class: com.bytedance.android.ec.yata.common.biz.PackAbilityProvider$getProcessCallback$1
            @Override // X.C0E70
            public final void LIZ() {
                this.LIZ.LIZIZ.LIZIZ().LIZ();
            }

            @Override // X.C0E70
            @Deprecated(message = "老版的临时过渡的接口方法，SDK不再深度维护，最好不要使用")
            public final void LIZLLL(RenderNode renderNode) {
                this.LIZ.LIZIZ.LIZIZ().LIZLLL(renderNode);
            }

            @Override // X.C0E7F
            public final void LJII(YataStoreData yataStoreData) {
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(yataStoreData.LIZJ, 69));
                this.LIZ.LIZIZ.LIZIZ().LJII(yataStoreData);
                AbsPerfMonitor absPerfMonitor = yataStoreData.LJI;
                if (absPerfMonitor != null) {
                    AbsPerfMonitor.recodeStart$default(absPerfMonitor, YataPerfNode.LJIILL, 0L, 2, null);
                }
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJII(yataStoreData);
                }
            }

            @Override // X.InterfaceC363150E5m
            public final void LJIILIIL(C358600Dux c358600Dux) {
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7((Strategy) C0E6E.LIZIZ, 64));
                this.LIZ.LIZIZ.LIZIZ().LJIILIIL(c358600Dux);
                this.LIZ.LIZ.LJFF().LIZ.LIZ++;
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJIILIIL(c358600Dux);
                }
            }

            @Override // X.C0E7B
            public final void LJI(C357800Dtf c357800Dtf) {
                this.LIZ.LIZIZ.LIZIZ().LJI(c357800Dtf);
                String strValueOf = String.valueOf(c357800Dtf.LIZIZ.LIZLLL);
                C0E6I c0e6iLJFF = this.LIZ.LIZ.LJFF();
                if (!c0e6iLJFF.LIZIZ.containsKey(strValueOf)) {
                    c0e6iLJFF.LIZIZ.put(strValueOf, new C0E72(0));
                }
                C0E72 c0e72 = c0e6iLJFF.LIZIZ.get(strValueOf);
                if (c0e72 != null) {
                    c0e72.LIZ++;
                }
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJI(c357800Dtf);
                }
            }

            @Override // X.C0E7F
            public final void LJIIIZ(YataStoreData yataStoreData, Object obj) {
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(yataStoreData.LIZJ, 70));
                this.LIZ.LIZIZ.LIZIZ().LJIIIZ(yataStoreData, obj);
                AbsPerfMonitor absPerfMonitor = yataStoreData.LJI;
                if (absPerfMonitor != null) {
                    AbsPerfMonitor.recodeEnd$default(absPerfMonitor, YataPerfNode.LJIILL, 0L, 2, null);
                }
                AbsPerfMonitor absPerfMonitor2 = yataStoreData.LJI;
                if (absPerfMonitor2 != null) {
                    absPerfMonitor2.report(yataStoreData.LIZ);
                }
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJIIIZ(yataStoreData, obj);
                }
            }

            @Override // X.C0E6N
            public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig iPopupConfig) {
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(iPopupConfig, 68));
                this.LIZ.LIZIZ.LIZIZ().LJIIJJI(c0e6y, iPopupConfig);
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJIIJJI(c0e6y, iPopupConfig);
                }
            }

            @Override // X.C0E7B
            public final void LJIIL(C357800Dtf c357800Dtf, C352290Dkm c352290Dkm) {
                this.LIZ.LIZIZ.LIZIZ().LJIIL(c357800Dtf, c352290Dkm);
                String str = c357800Dtf.LIZIZ.LIZLLL;
                if (str == null) {
                    str = "";
                }
                C0E6I c0e6iLJFF = this.LIZ.LIZ.LJFF();
                boolean z = c352290Dkm.LIZ;
                C0E72 c0e72 = c0e6iLJFF.LIZIZ.get(str);
                if (c0e72 != null) {
                    if (z) {
                        c0e72.LIZJ++;
                    } else {
                        c0e72.LIZIZ++;
                    }
                }
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJIIL(c357800Dtf, c352290Dkm);
                }
            }

            @Override // X.C0E6N
            public final void LJIIIIZZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(c0e6y, 67));
                this.LIZ.LIZIZ.LIZIZ().LJIIIIZZ(c0e6y, iPopupConfig, map);
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJIIIIZZ(c0e6y, iPopupConfig, map);
                }
            }

            @Override // X.C0E6N
            public final void LIZIZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
                Object obj;
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(c0e6y, 66));
                this.LIZ.LIZIZ.LIZIZ().LIZIZ(c0e6y, iPopupConfig, map);
                Map<String, Object> mapLJIILLIIL = c0e6y.LJIILLIIL();
                if (mapLJIILLIIL != null) {
                    obj = mapLJIILLIIL.get("popup_code");
                } else {
                    obj = null;
                }
                String strValueOf = String.valueOf(obj);
                C0E6I c0e6iLJFF = this.LIZ.LIZ.LJFF();
                c0e6iLJFF.LIZJ.put(strValueOf, Long.valueOf(System.currentTimeMillis()));
                c0e6iLJFF.LIZ("showPopup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup_code", strValueOf)));
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LIZIZ(c0e6y, iPopupConfig, map);
                }
            }

            @Override // X.C0E6N
            public final void LJFF(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
                Object obj;
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(c0e6y, 63));
                this.LIZ.LIZIZ.LIZIZ().LJFF(c0e6y, iPopupConfig, map);
                Map<String, Object> mapLJIILLIIL = c0e6y.LJIILLIIL();
                if (mapLJIILLIIL != null) {
                    obj = mapLJIILLIIL.get("popup_code");
                } else {
                    obj = null;
                }
                String strValueOf = String.valueOf(obj);
                C0E6I c0e6iLJFF = this.LIZ.LIZ.LJFF();
                if (!c0e6iLJFF.LIZLLL.containsKey(strValueOf)) {
                    c0e6iLJFF.LIZLLL.put(strValueOf, new AtomicInteger(0));
                }
                AtomicInteger atomicInteger = (AtomicInteger) ((LinkedHashMap) c0e6iLJFF.LIZLLL).get(strValueOf);
                if (atomicInteger != null) {
                    atomicInteger.addAndGet(1);
                }
            }

            @Override // X.C0E6N
            public final void LIZJ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
                Object obj;
                int i;
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS838S0100000_7(c0e6y, 65));
                this.LIZ.LIZIZ.LIZIZ().LIZJ(c0e6y, iPopupConfig, map);
                Map<String, Object> mapLJIILLIIL = c0e6y.LJIILLIIL();
                if (mapLJIILLIIL != null) {
                    obj = mapLJIILLIIL.get("popup_code");
                } else {
                    obj = null;
                }
                String strValueOf = String.valueOf(obj);
                C0E6I c0e6iLJFF = this.LIZ.LIZ.LJFF();
                Long lRemove = c0e6iLJFF.LIZJ.remove(strValueOf);
                if (lRemove != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
                    AtomicInteger atomicIntegerRemove = c0e6iLJFF.LIZLLL.remove(strValueOf);
                    if (atomicIntegerRemove != null) {
                        i = atomicIntegerRemove.get();
                    } else {
                        i = 0;
                    }
                    c0e6iLJFF.LIZ("dismissPopup", MapsKt__MapsKt.mapOf(TuplesKt.to("popup_code", strValueOf), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis)), TuplesKt.to("click_mask_count", Integer.valueOf(i))));
                }
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LIZJ(c0e6y, iPopupConfig, map);
                }
            }

            @Override // X.InterfaceC363150E5m
            public final void LJIILL(Strategy strategy, Object obj, C358600Dux c358600Dux, C363140E5l c363140E5l, C352370Dku c352370Dku, C353200DmF c353200DmF) {
                YaTaLog.INSTANCE.d("PackAbilityProvider", new ALambdaS281S0300000_7(strategy, obj, c353200DmF, 0));
                this.LIZ.LIZIZ.LIZIZ().LJIILL(strategy, obj, c358600Dux, c363140E5l, c352370Dku, c353200DmF);
                C0E6I c0e6iLJFF = this.LIZ.LIZ.LJFF();
                if (Result.m1873isSuccessimpl(obj)) {
                    c0e6iLJFF.LIZ.LIZJ++;
                } else {
                    c0e6iLJFF.LIZ.LIZIZ++;
                }
                InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LIZ.LJII;
                if (interfaceC363500E6v != null) {
                    interfaceC363500E6v.LJIILL(strategy, obj, c358600Dux, c363140E5l, c352370Dku, c353200DmF);
                }
            }
        };
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        return this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return this.LIZIZ.LJFF();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return this.LIZIZ.LJI();
    }

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        return this.LIZIZ.getContext();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return this.LIZIZ.getErrorHandler();
    }

    public PackAbilityProvider(IYaTaInstance iYaTaInstance, InterfaceC363200E5r interfaceC363200E5r) {
        this.LIZ = iYaTaInstance;
        this.LIZIZ = interfaceC363200E5r;
    }
}
