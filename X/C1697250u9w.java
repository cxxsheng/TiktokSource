package X;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.exp.EntFromGroupIdOptEnable;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697250u9w extends AbstractC1697240u9v {
    public final EnterData LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final C1697300uA1 LJIILJJIL;
    public InterfaceC1697150u9m LJIILL;
    public final String LJIILLIIL;
    public final C1697290uA0 LJIIZILJ;

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final EnterData LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697200u9r
    public final InterfaceC1697150u9m LJIIIIZZ() {
        return this.LJIILL;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJIJ() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final void onBind() {
        C1697290uA0 c1697290uA0 = this.LJIIZILJ;
        EventCenter.registerJsEventSubscriber(c1697290uA0.LIZ, c1697290uA0.LIZIZ);
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final void onUnBind() {
        C1697290uA0 c1697290uA0 = this.LJIIZILJ;
        EventCenter.unregisterJsEventSubscriber(c1697290uA0.LIZ, c1697290uA0.LIZIZ);
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final String LJIIZILJ() {
        String strKey;
        boolean z;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ;
        InterfaceC1697150u9m interfaceC1697150u9m = this.LJIILL;
        String strKey2 = null;
        if (interfaceC1697150u9m != null) {
            strKey = interfaceC1697150u9m.key();
        } else {
            strKey = null;
        }
        InterfaceC1697150u9m interfaceC1697150u9m2 = this.LJIILL;
        if (interfaceC1697150u9m2 != null && (interfaceC1697150u9mLJIIIIZZ = interfaceC1697150u9m2.LJIIIIZZ()) != null) {
            strKey2 = interfaceC1697150u9mLJIIIIZZ.key();
        }
        StringBuilder sb = new StringBuilder(key());
        if (strKey != null && strKey.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(':');
            sb2.append(strKey);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (strKey2 != null && strKey2.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(':');
            sb3.append(strKey2);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697200u9r
    public final void LJIJJ(InterfaceC1697150u9m interfaceC1697150u9m) {
        this.LJIILL = interfaceC1697150u9m;
    }

    @Override // X.AbstractC1697240u9v, X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJFF(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        LJJIIJ(newContext);
        return newContext;
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJI(String str) {
        C1697250u9w c1697250u9w = new C1697250u9w(str, null);
        LJJIIJ(c1697250u9w);
        return c1697250u9w;
    }

    public final void LJJIIJ(InterfaceC1697150u9m interfaceC1697150u9m) {
        boolean z;
        String extraParams;
        LJJIII(interfaceC1697150u9m);
        String params = getParams(this.LJIILLIIL);
        LJJII(interfaceC1697150u9m, "from_content_id", true);
        LJJII(interfaceC1697150u9m, "from_content_type", true);
        LJJII(interfaceC1697150u9m, "play_video_type", true);
        LJJII(interfaceC1697150u9m, "first_page_openway", false);
        LJJII(interfaceC1697150u9m, "first_page_openway_ofday", false);
        LJJII(interfaceC1697150u9m, "install_name", false);
        if (this.LJIIIIZZ.LIZ(ActivityStack.getPreviousActivity(), null) || ((extraParams = getExtraParams(this.LJII)) != null && extraParams.length() != 0)) {
            String params2 = getParams("sub_entrance");
            String params3 = getParams("sub_enter_method");
            if (Intrinsics.areEqual(key(), "playlet_center_page_stream")) {
                if (params2 != null && params2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    interfaceC1697150u9m.LJIJI("sub_entrance", "feed");
                    interfaceC1697150u9m.LJJ(this.LJII, "feed");
                    LJJII(interfaceC1697150u9m, "sub_entrance", true);
                }
                if (params3 == null || params3.length() == 0) {
                    interfaceC1697150u9m.LJIJI("sub_enter_method", "feed");
                }
            } else {
                interfaceC1697150u9m.LJJ(this.LJII, getParams("sub_entrance"));
                LJJII(interfaceC1697150u9m, "sub_entrance", true);
            }
        }
        if (((Boolean) EntFromGroupIdOptEnable.LIZ.getValue()).booleanValue()) {
            String params4 = getParams("playlet_from_group_id");
            if (params4 == null) {
                if (params != null) {
                }
            } else {
                params = params4;
            }
            interfaceC1697150u9m.LJIJI("playlet_from_group_id", params);
            interfaceC1697150u9m.LJIJI("feed_group_id", params);
        } else if (params != null && params.length() != 0) {
            interfaceC1697150u9m.LJIJI(this.LJIILLIIL, params);
            interfaceC1697150u9m.LJIJI("feed_group_id", params);
        }
        interfaceC1697150u9m.LJIJI("play_video_method", "top1");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZJ;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                interfaceC1697150u9m.LJIIJJI(entry.getKey(), entry.getValue());
            }
        }
        String extraParams2 = getExtraParams(this.LJIILIIL);
        if (extraParams2 != null) {
            interfaceC1697150u9m.LJJ(this.LJIILIIL, extraParams2);
        }
        String extraParams3 = getExtraParams(this.LJIIL);
        if (extraParams3 != null) {
            interfaceC1697150u9m.LJJ(this.LJIIL, extraParams3);
        }
    }

    public C1697250u9w(String str, EnterData enterData) {
        boolean z;
        String strValueOf;
        super(str);
        this.LJIIL = "__temp_long_video_from_group_id";
        this.LJIILIIL = "__temp_from_playlet_id";
        this.LJIILJJIL = new C1697300uA1();
        this.LJIIJJI = enterData;
        if (enterData != null) {
            Map<String, Object> initalMap = enterData.getInitalMap();
            if (initalMap != null) {
                for (Map.Entry<String, Object> entry : initalMap.entrySet()) {
                    if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                        this.LIZIZ.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
            Iterator<T> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                this.LIZIZ.remove(it.next());
            }
            String enterId = enterData.getEnterId();
            if (enterId != null && enterId.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String enterId2 = enterData.getEnterId();
                LIZLLL("previous_page", enterId2 == null ? "" : enterId2);
            }
            if (enterData.getPreviousPage() != null) {
                String previousPage = enterData.getPreviousPage();
                LIZLLL("previous_page", previousPage == null ? "" : previousPage);
            }
            if (Intrinsics.areEqual(str, "playlet")) {
                String innerEnterMethod = enterData.getInnerEnterMethod();
                if (innerEnterMethod != null && innerEnterMethod.length() != 0) {
                    strValueOf = String.valueOf(enterData.getInnerEnterMethod());
                } else {
                    strValueOf = "click";
                }
                LIZLLL("innerplay_enter_method", strValueOf);
            }
            String subEnterMethod = enterData.getSubEnterMethod();
            if (subEnterMethod != null && subEnterMethod.length() != 0) {
                String subEnterMethod2 = enterData.getSubEnterMethod();
                LIZLLL("sub_enter_method", subEnterMethod2 == null ? "" : subEnterMethod2);
            }
            String thirdEnterMethod = enterData.getThirdEnterMethod();
            if (thirdEnterMethod != null && thirdEnterMethod.length() != 0) {
                String thirdEnterMethod2 = enterData.getThirdEnterMethod();
                LIZLLL("third_enter_method", thirdEnterMethod2 != null ? thirdEnterMethod2 : "");
            }
            Map<String, Object> extraMap = enterData.getExtraMap();
            if (extraMap != null) {
                for (Map.Entry<String, Object> entry2 : extraMap.entrySet()) {
                    if (entry2.getValue() != null) {
                        this.LJ.put(entry2.getKey(), String.valueOf(entry2.getValue()));
                    }
                }
            }
        }
        LIZLLL("enter_from", str);
        this.LJIILLIIL = "from_group_id";
        this.LJIIZILJ = new C1697290uA0(this);
    }
}
