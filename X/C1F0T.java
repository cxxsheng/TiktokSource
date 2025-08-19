package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.cache.ISavable;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.ActivityResumeOrigin;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F0T, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0T implements ISavable<C1F0T> {
    public String a;
    public final ConcurrentHashMap<String, C1F0U> b;
    public final InterfaceC2303931F0a c;
    public boolean d;
    public String e;
    public boolean f;
    public ActivityResumeOrigin g;
    public final C2303981F0f h;
    public final List<C438700H2b<Object>> i;
    public final List<C438700H2b<Object>> j;
    public final Map<C438700H2b<Object>, ResumeFuncOrigin> k;

    public final Collection<? extends InterfaceC2303931F0a> LJIILJJIL() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIJ() == 1) {
            Collection<C1F0U> collectionValues = this.b.values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "nodes.values");
            return collectionValues;
        }
        InterfaceC2303931F0a interfaceC2303931F0a = this.c;
        if (interfaceC2303931F0a != null) {
            return ((C1F0W) interfaceC2303931F0a).LJIIJ();
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.btm.impl.page.model.Node");
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public final String save() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tree_id", this.a);
            jSONObject.put("top_node_id", this.e);
            jSONObject.put("root_node", this.c.save());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PageTree", "sa", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…e())\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tree_id", this.a);
            jSONObject.put("root_node_id", this.c.LJIIIIZZ());
            jSONObject.put("top_node_id", this.e);
            jSONObject.put("mResumed", this.d);
            jSONObject.put("activityResumeOrigin", this.g);
            jSONObject.put("activityResumeOriginV2", this.h);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, C1F0U> entry : this.b.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue().toString());
            }
            jSONObject.put("nodes", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PageTree", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…SON)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public final /* bridge */ /* synthetic */ C1F0T parse(String str) {
        LJIILIIL(str);
        return this;
    }

    public final InterfaceC2303931F0a LJIIJJI(Object obj) {
        for (InterfaceC2303931F0a interfaceC2303931F0a : LJIILJJIL()) {
            if (Intrinsics.areEqual(interfaceC2303931F0a.LIZ(), obj)) {
                return interfaceC2303931F0a;
            }
        }
        return null;
    }

    public final void LJIILIIL(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("tree_id");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "json.optString(\"tree_id\")");
            this.a = strOptString;
            this.e = jSONObject.optString("top_node_id");
            InterfaceC2303931F0a interfaceC2303931F0a = this.c;
            String strOptString2 = jSONObject.optString("root_node");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "json.optString(\"root_node\")");
            interfaceC2303931F0a.parse(strOptString2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.pag.mo.PageTree", "pa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final InterfaceC2303931F0a LJIIL(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIJ() == 1) {
            return this.b.get(str);
        }
        for (InterfaceC2303931F0a interfaceC2303931F0a : LJIILJJIL()) {
            if (Intrinsics.areEqual(interfaceC2303931F0a.LJIIIIZZ(), str)) {
                return interfaceC2303931F0a;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1F0T(Activity activity) {
        C1F0U c1f0u;
        AtomicLong atomicLong = C1F0X.LIZ;
        AtomicLong atomicLong2 = C1F0X.LIZIZ;
        long jIncrementAndGet = atomicLong2.incrementAndGet();
        if (jIncrementAndGet > 10000) {
            atomicLong2.set(0L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(jIncrementAndGet);
        this.a = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, C1F0U> concurrentHashMap = new ConcurrentHashMap<>();
        this.b = concurrentHashMap;
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIJ() == 1) {
            C1F0U c1f0u2 = new C1F0U(activity);
            c1f0u2.b = this.a;
            concurrentHashMap.put(c1f0u2.a, c1f0u2);
            c1f0u = c1f0u2;
        } else {
            C1F0W c1f0w = new C1F0W(activity);
            c1f0w.b = this;
            c1f0u = c1f0w;
        }
        this.c = c1f0u;
        this.d = true;
        this.h = new C2303981F0f();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
    }

    public final void LJIIJ(InterfaceC2303931F0a interfaceC2303931F0a, InterfaceC2303931F0a interfaceC2303931F0a2) {
        interfaceC2303931F0a.LIZJ(interfaceC2303931F0a2);
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIJ() == 1) {
            if (!(interfaceC2303931F0a instanceof C1F0U)) {
                interfaceC2303931F0a = null;
            }
            C1F0U c1f0u = (C1F0U) interfaceC2303931F0a;
            if (c1f0u != null) {
                this.b.put(c1f0u.a, c1f0u);
            }
        }
    }
}
