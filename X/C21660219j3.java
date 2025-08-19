package X;

import com.GlobalProxyLancet;
import com.bytedance.applog.filter.NativeFilterJNI;
import com.bytedance.applog.log.NativeLogWrapper;
import com.bytedance.applog.priority.PriorityWrapper;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19j3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21660219j3 extends AbstractC20463614vX {
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public boolean LJFF;

    @Override // X.AbstractC20463614vX
    public final boolean LIZIZ(String str) {
        return false;
    }

    @Override // X.AbstractC20463614vX
    public final boolean LIZJ(HashSet<String> hashSet, String str) {
        return false;
    }

    @Override // X.AbstractC20463614vX
    public final boolean LIZ(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.LJFF) {
            return true;
        }
        return NativeFilterJNI.nativeIsEventAllowed(this.LIZJ, eventName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21660219j3(String appId, String configDir, boolean z, final JSONObject jSONObject) {
        super(null, null);
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(configDir, "configDir");
        this.LIZJ = appId;
        this.LIZLLL = configDir;
        this.LJ = z;
        new C0H2N<Boolean>() { // from class: X.19j4
            @Override // X.C0H2N
            public final Boolean LIZ(Object[] params) {
                Intrinsics.checkNotNullParameter(params, "params");
                PriorityWrapper.LJIILIIL.LIZIZ(new Object[0]);
                if (this.LIZIZ.LJ) {
                    NativeLogWrapper.LIZ();
                }
                C21660219j3 c21660219j3 = this.LIZIZ;
                if (NativeFilterJNI.nativeInitServerFilter(c21660219j3.LIZJ, c21660219j3.LIZLLL) == 0) {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        NativeFilterJNI.nativeSetServerFilterConfig(this.LIZIZ.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                    this.LIZIZ.LJFF = !NativeFilterJNI.nativeIsServerFilterEmpty(r1.LIZJ);
                }
                return Boolean.TRUE;
            }
        }.LIZIZ(new Object[0]);
    }
}
