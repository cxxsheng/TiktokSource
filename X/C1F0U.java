package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F0U, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0U implements InterfaceC2303931F0a {
    public String a = C1F0X.LIZIZ();
    public String b;
    public String c;
    public String d;
    public final C438700H2b<Object> e;
    public boolean f;
    public boolean g;

    @Override // X.InterfaceC2303931F0a
    public final String LJ() {
        return this.b;
    }

    @Override // X.InterfaceC2303931F0a
    public final String LJIIIIZZ() {
        return this.a;
    }

    @Override // X.InterfaceC2303931F0a
    public final boolean LJIIIZ() {
        return this.f;
    }

    @Override // X.InterfaceC2303931F0a
    public final boolean isContainer() {
        return this.g;
    }

    @Override // X.InterfaceC2303931F0a
    public final Object LIZ() {
        return this.e.get();
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public final String save() {
        return toString();
    }

    @Override // X.InterfaceC2303931F0a
    public final InterfaceC2303931F0a LIZLLL() {
        C1F0T c1f0tLIZIZ;
        ConcurrentHashMap<String, C1F0U> concurrentHashMap;
        String str = this.d;
        if (str != null && (c1f0tLIZIZ = LIZIZ()) != null && (concurrentHashMap = c1f0tLIZIZ.b) != null) {
            return concurrentHashMap.get(str);
        }
        return null;
    }

    @Override // X.InterfaceC2303931F0a
    public final InterfaceC2303931F0a getParentNode() {
        C1F0T c1f0tLIZIZ;
        ConcurrentHashMap<String, C1F0U> concurrentHashMap;
        String str = this.c;
        if (str != null && (c1f0tLIZIZ = LIZIZ()) != null && (concurrentHashMap = c1f0tLIZIZ.b) != null) {
            return concurrentHashMap.get(str);
        }
        return null;
    }

    @Override // X.InterfaceC2303931F0a
    public final C1F0T LIZIZ() {
        boolean z;
        String str = this.b;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        for (Map.Entry<C438700H2b<Activity>, C1F0T> entry : PageWoods.LIZ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().a, str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_page", this.f);
            jSONObject.put("is_container", this.g);
            jSONObject.put("node_id", this.a);
            jSONObject.put("tree_id", this.b);
            jSONObject.put("parent_node_id", this.c);
            jSONObject.put("pre_node_id", this.d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.nod1", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…eId)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC2303931F0a
    public final void LJI(String str) {
        this.a = str;
    }

    @Override // X.InterfaceC2303931F0a
    public final void LJII(InterfaceC2303931F0a interfaceC2303931F0a) {
        String strLJIIIIZZ;
        if (interfaceC2303931F0a != null) {
            strLJIIIIZZ = interfaceC2303931F0a.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        this.d = strLJIIIIZZ;
    }

    public C1F0U(Object obj) {
        this.e = new C438700H2b<>(obj);
    }

    @Override // X.InterfaceC2303931F0a
    public final void LIZJ(InterfaceC2303931F0a interfaceC2303931F0a) {
        String strLJIIIIZZ;
        String strLJ = null;
        if (interfaceC2303931F0a != null) {
            strLJIIIIZZ = interfaceC2303931F0a.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        this.c = strLJIIIIZZ;
        if (interfaceC2303931F0a != null) {
            strLJ = interfaceC2303931F0a.LJ();
        }
        this.b = strLJ;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public final InterfaceC2303931F0a parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f = jSONObject.optBoolean("is_page");
            this.g = jSONObject.optBoolean("is_container");
            String strOptString = jSONObject.optString("node_id");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "json.optString(\"node_id\")");
            this.a = strOptString;
            this.b = jSONObject.optString("tree_id");
            this.c = jSONObject.optString("parent_node_id");
            this.d = jSONObject.optString("pre_node_id");
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.pag.mo.nod1", "pa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }

    @Override // X.InterfaceC2303931F0a
    public final void LJFF(boolean z, boolean z2) {
        this.f = z;
        this.g = z2;
    }
}
