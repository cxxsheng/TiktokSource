package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025V {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public boolean LJII;
    public Boolean LJIIIIZZ;
    public Throwable LJIIIZ;
    public Map<String, String> LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public String LJIILIIL;
    public RenamedArrayMap<String, String> LJIILJJIL;

    public C025V() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C025V)) {
            return false;
        }
        C025V c025v = (C025V) obj;
        return Intrinsics.areEqual(this.LIZ, c025v.LIZ) && this.LIZIZ == c025v.LIZIZ && Intrinsics.areEqual(this.LIZJ, c025v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c025v.LIZLLL) && Intrinsics.areEqual(this.LJ, c025v.LJ) && Intrinsics.areEqual(this.LJFF, c025v.LJFF) && this.LJI == c025v.LJI && this.LJII == c025v.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c025v.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c025v.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c025v.LJIIJ) && this.LJIIJJI == c025v.LJIIJJI && this.LJIIL == c025v.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c025v.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c025v.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode2 = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Throwable th = this.LJIIIZ;
        int iHashCode3 = (((((((iHashCode2 + (th == null ? 0 : th.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31;
        String str = this.LJIILIIL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        RenamedArrayMap<String, String> renamedArrayMap = this.LJIILJJIL;
        return iHashCode4 + (renamedArrayMap != null ? renamedArrayMap.hashCode() : 0);
    }

    public final String toString() {
        return "PrivacyEvent(eventType=" + this.LIZ + ", apiId=" + this.LIZIZ + ", clazzName=" + this.LIZJ + ", method=" + this.LIZLLL + ", privacyType=" + this.LJ + ", threadName=" + this.LJFF + ", invokeTime=" + this.LJI + ", isReflection=" + this.LJII + ", isDowngrade=" + this.LJIIIIZZ + ", throwable=" + this.LJIIIZ + ", envParams=" + this.LJIIJ + ", npthSampleRate=" + this.LJIIJJI + ", applogSampleRate=" + this.LJIIL + ", stackTrace=" + this.LJIILIIL + ", extraParameter=" + this.LJIILJJIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LIZIZ() {
        Object obj;
        Set<Map.Entry<String, String>> setEntrySet;
        HashMap<String, String> map = new HashMap<>(this.LJIIJ);
        map.put("rule_engine_param_privacyType", this.LJ);
        map.put("rule_engine_param_apiId", String.valueOf(this.LIZIZ));
        map.put("rule_engine_param_className", this.LIZJ);
        map.put("rule_engine_param_method", this.LIZLLL);
        RenamedArrayMap<String, String> renamedArrayMap = this.LJIILJJIL;
        if (renamedArrayMap != null && (setEntrySet = renamedArrayMap.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("extra_parameter_");
                sb.append((String) entry.getKey());
                map.put(StringBuilderCache.release(sb), entry.getValue());
            }
        }
        map.put("rule_engine_param_invokeTime", String.valueOf(this.LJI));
        boolean z = this.LJII;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("rule_engine_param_isReflection", obj);
        Boolean bool = this.LJIIIIZZ;
        if (bool != null) {
            if (!bool.booleanValue()) {
                str = "0";
            }
            map.put("rule_engine_param_isDowngrade", str);
        }
        return map;
    }

    public final void LIZ(String parameterName, String parameterValue) {
        Intrinsics.checkNotNullParameter(parameterName, "parameterName");
        Intrinsics.checkNotNullParameter(parameterValue, "parameterValue");
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = new RenamedArrayMap<>();
        }
        RenamedArrayMap<String, String> renamedArrayMap = this.LJIILJJIL;
        if (renamedArrayMap != null) {
            renamedArrayMap.put(parameterName, parameterValue);
        }
    }

    public C025V(int i, String clazzName, String method, String privacyType, String threadName, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(clazzName, "clazzName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(privacyType, "privacyType");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        this.LIZ = "Privacy-API-Call";
        this.LIZIZ = i;
        this.LIZJ = clazzName;
        this.LIZLLL = method;
        this.LJ = privacyType;
        this.LJFF = threadName;
        this.LJI = j;
        this.LJII = false;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = linkedHashMap;
        this.LJIIJJI = 0;
        this.LJIIL = 0;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
    }
}
