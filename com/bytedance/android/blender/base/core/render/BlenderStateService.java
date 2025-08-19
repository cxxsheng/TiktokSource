package com.bytedance.android.blender.base.core.render;

import X.AbstractC618110O6c;
import X.C029E;
import X.C1899430zQ2;
import X.C1EGP;
import X.C1EGU;
import X.C280700Asb;
import X.C397101Zm;
import X.C616602Lx;
import X.InterfaceC1899420zQ1;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcElementContainer;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class BlenderStateService extends C029E implements C1EGU {
    public final WeakReference<C1EGP> LIZIZ;
    public C397101Zm LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        this.LIZJ = null;
    }

    @Override // X.C1EGU
    public final Map<String, Object> LJJIJL() {
        C397101Zm c397101Zm = this.LIZJ;
        if (c397101Zm != null) {
            return c397101Zm.LIZIZ;
        }
        return null;
    }

    @Override // X.C1EGU
    public final JSONObject LJJJ() {
        C397101Zm c397101Zm = this.LIZJ;
        if (c397101Zm != null) {
            return c397101Zm.LIZ;
        }
        return null;
    }

    @Override // X.C1EGU
    public final void LJJIJIIJI() {
        Map<String, ? extends Object> map;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<C1899430zQ2> list;
        try {
            Logger.LJ("[state][dispatch] batch start", "DispatchOperationStart");
            C397101Zm c397101Zm = this.LIZJ;
            if (c397101Zm != null && c397101Zm.LIZIZ != null) {
                if (c397101Zm != null && (map = c397101Zm.LIZIZ) != null) {
                    Iterator<T> it = map.keySet().iterator();
                    while (it.hasNext()) {
                        Object obj = map.get((String) it.next());
                        if (obj instanceof BlenderResponse) {
                            JSONObject data = ((BlenderResponse) obj).getData();
                            if (data != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            C616602Lx c616602Lx = (C616602Lx) ((Gson) this.LIZLLL.getValue()).fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C616602Lx.class);
                            if (c616602Lx != null) {
                                List<C1899430zQ2> list2 = c616602Lx.LIZ;
                                if (list2 != null && list2.size() == 0) {
                                    Logger.LJ("[state][dispatch] new batch state is empty", "OperationEmpty");
                                    if (c616602Lx != null) {
                                    }
                                    list = null;
                                    LJJLIIIJILLIZJL(list);
                                }
                                list = c616602Lx.LIZ;
                                LJJLIIIJILLIZJL(list);
                            } else {
                                list = null;
                                LJJLIIIJILLIZJL(list);
                            }
                        }
                    }
                }
                Logger.LJ("[state][dispatch] batch end", "DispatchOperationEnd");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble", "emidis2act", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[state] emitDispatchAction", th);
        }
    }

    @Override // X.C1EGU
    public final void LJIIJ(Map<String, ? extends Object> map) {
        C397101Zm c397101Zm = this.LIZJ;
        if (c397101Zm != null) {
            c397101Zm.LIZIZ = map;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderStateService(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = blenderContext;
        this.LIZJ = new C397101Zm();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(3));
    }

    @Override // X.C1EGU
    public final void LJIILIIL(JSONObject newGlobalInfo) {
        InterfaceC1899420zQ1 interfaceC1899420zQ1;
        Map<String, SlcElementContainer> mapLJJJJZI;
        ISlcViewManager slcViewManager;
        JSONObject jSONObject;
        try {
            Logger.LJ("[state][merge] updateGlobalInfo", "MergeGlobalInfo");
            C397101Zm c397101Zm = this.LIZJ;
            if (c397101Zm != null) {
                Intrinsics.checkNotNullParameter(newGlobalInfo, "newGlobalInfo");
                c397101Zm.LIZ = newGlobalInfo;
            }
            Logger.LJ("[state][dispatch] dispatch globalProps start", "DispatchGlobalPropsStart");
            C1EGP c1egp = this.LIZIZ.get();
            if (c1egp != null && (interfaceC1899420zQ1 = (InterfaceC1899420zQ1) c1egp.getService(InterfaceC1899420zQ1.class)) != null && (mapLJJJJZI = interfaceC1899420zQ1.LJJJJZI()) != null) {
                Iterator<Map.Entry<String, SlcElementContainer>> it = mapLJJJJZI.entrySet().iterator();
                while (it.hasNext()) {
                    View contentView = it.next().getValue().getContentView();
                    JSONObject jSONObjectLIZ = null;
                    if (contentView != null) {
                        slcViewManager = SlcViewExtensionsKt.getSlcViewManager(contentView);
                    } else {
                        slcViewManager = null;
                    }
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    AbstractC618110O6c abstractC618110O6c = (AbstractC618110O6c) slcViewManager;
                    C397101Zm c397101Zm2 = this.LIZJ;
                    if (c397101Zm2 != null && (jSONObject = c397101Zm2.LIZ) != null) {
                        jSONObjectLIZ = C280700Asb.LIZ(jSONObject);
                    }
                    abstractC618110O6c.LJIILLIIL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("globalInfo", jSONObjectLIZ)));
                }
            }
            Logger.LJ("[state][dispatch] dispatch globalProps end", "DispatchGlobalPropsEnd");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble", "ugli", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[state][dispatch] updateGlobalProps error", th);
        }
    }

    public final void LJJLIIIJILLIZJL(List<C1899430zQ2> list) {
        InterfaceC1899420zQ1 interfaceC1899420zQ1;
        C1EGP c1egp;
        InterfaceC1899420zQ1 interfaceC1899420zQ12;
        AbstractC618110O6c abstractC618110O6cLJJJLZIJ;
        try {
            String str = Logger.LIZ;
            C1EGP c1egp2 = this.LIZIZ.get();
            if (c1egp2 != null && (interfaceC1899420zQ1 = (InterfaceC1899420zQ1) c1egp2.getService(InterfaceC1899420zQ1.class)) != null && interfaceC1899420zQ1.LJIIJJI() != null && list != null && list.size() != 0) {
                for (C1899430zQ2 c1899430zQ2 : list) {
                    OperationEnum operationEnumLIZIZ = c1899430zQ2.LIZIZ();
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) c1899430zQ2.LIZJ(), new char[]{'.'}, false, 0, 6, (Object) null);
                    if (operationEnumLIZIZ == OperationEnum.REPLACE && (c1egp = this.LIZIZ.get()) != null && (interfaceC1899420zQ12 = (InterfaceC1899420zQ1) c1egp.getService(InterfaceC1899420zQ1.class)) != null && (abstractC618110O6cLJJJLZIJ = interfaceC1899420zQ12.LJJJLZIJ((String) listSplit$default.get(0))) != null) {
                        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", c1899430zQ2.LIZLLL().LIZ()));
                        Intrinsics.checkNotNull(mapMapOf, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        abstractC618110O6cLJJJLZIJ.LJIILLIIL(mapMapOf);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ren.ble", "dis2act", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[state] dispatchAction", th);
        }
    }
}
