package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated(message = "use NodeV2 instead.")
/* renamed from: X.1F0W, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0W implements InterfaceC2303931F0a {
    public C1F0T b;
    public final C438700H2b<Object> c;
    public int d;
    public boolean e;
    public boolean f;
    public C1F0W g;
    public C1F0W i;
    public String a = C1F0X.LIZIZ();
    public final List<C1F0W> h = new ArrayList();

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public final InterfaceC2303931F0a parse(String str) {
        return this;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public final String save() {
        return "";
    }

    @Override // X.InterfaceC2303931F0a
    public final C1F0T LIZIZ() {
        return this.b;
    }

    @Override // X.InterfaceC2303931F0a
    public final InterfaceC2303931F0a LIZLLL() {
        return this.i;
    }

    @Override // X.InterfaceC2303931F0a
    public final String LJIIIIZZ() {
        return this.a;
    }

    @Override // X.InterfaceC2303931F0a
    public final boolean LJIIIZ() {
        return this.e;
    }

    @Override // X.InterfaceC2303931F0a
    public final InterfaceC2303931F0a getParentNode() {
        return this.g;
    }

    @Override // X.InterfaceC2303931F0a
    public final boolean isContainer() {
        return this.f;
    }

    @Override // X.InterfaceC2303931F0a
    public final Object LIZ() {
        return this.c.get();
    }

    @Override // X.InterfaceC2303931F0a
    public final String LJ() {
        C1F0T c1f0t = this.b;
        if (c1f0t != null) {
            return c1f0t.a;
        }
        return null;
    }

    public final List<C1F0W> LJIIJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        Iterator<C1F0W> it = this.h.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().LJIIJ());
        }
        return arrayList;
    }

    public final String toString() {
        String name;
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = this.c.get();
            String str2 = null;
            if (obj != null) {
                name = obj.getClass().getName();
            } else {
                name = null;
            }
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, name);
            jSONObject.put("is_page", this.e);
            jSONObject.put("is_container", this.f);
            jSONObject.put("layer", this.d);
            jSONObject.put("node_id", this.a);
            C1F0W c1f0w = this.g;
            if (c1f0w != null) {
                str = c1f0w.a;
            } else {
                str = null;
            }
            jSONObject.put("parent_node_id", str);
            C1F0W c1f0w2 = this.i;
            if (c1f0w2 != null) {
                str2 = c1f0w2.a;
            }
            jSONObject.put("pre_node_id", str2);
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) this.h).iterator();
            while (it.hasNext()) {
                jSONArray.put(((C1F0W) it.next()).toString());
            }
            jSONObject.put("children", jSONArray);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.Node", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…  })\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.InterfaceC2303931F0a
    public final void LJI(String str) {
        this.a = str;
    }

    @Override // X.InterfaceC2303931F0a
    public final void LJII(InterfaceC2303931F0a interfaceC2303931F0a) {
        if (!(interfaceC2303931F0a instanceof C1F0W)) {
            interfaceC2303931F0a = null;
        }
        this.i = (C1F0W) interfaceC2303931F0a;
    }

    public C1F0W(Object obj) {
        this.c = new C438700H2b<>(obj);
    }

    @Override // X.InterfaceC2303931F0a
    public final void LIZJ(InterfaceC2303931F0a interfaceC2303931F0a) {
        if (!(interfaceC2303931F0a instanceof C1F0W)) {
            interfaceC2303931F0a = null;
        }
        C1F0W c1f0w = (C1F0W) interfaceC2303931F0a;
        if (c1f0w != null) {
            ((ArrayList) c1f0w.h).add(this);
            this.g = c1f0w;
            this.d = c1f0w.d + 1;
            this.b = c1f0w.b;
        }
    }

    @Override // X.InterfaceC2303931F0a
    public final void LJFF(boolean z, boolean z2) {
        this.e = z;
        this.f = z2;
    }
}
