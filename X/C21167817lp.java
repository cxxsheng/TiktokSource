package X;

import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167817lp {
    public final C21166217lZ LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final int LJII;
    public final JSONObject LJIIIIZZ;
    public final NoPasswordPayType LJIIIZ;
    public final Map<String, String> LJIIJ;
    public final Map<String, String> LJIIJJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C21167817lp() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        this((C21166217lZ) null, (String) objArr, false, (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (JSONObject) objArr2, (NoPasswordPayType) objArr3, (Map) objArr4, 4095);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21167817lp) {
            return CheckNpe.checkEqual(((C21167817lp) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargeOrderOptions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public static C21167817lp LIZ(C21167817lp c21167817lp, C21166217lZ c21166217lZ, String str, JSONObject jSONObject, NoPasswordPayType noPasswordPayType, int i) {
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        Map<String, String> queriesMap;
        NoPasswordPayType noPasswordPayType2 = noPasswordPayType;
        JSONObject bizExtra = jSONObject;
        String oneStepPayScene = str;
        C21166217lZ eventProperties = c21166217lZ;
        if ((i & 1) != 0) {
            eventProperties = c21167817lp.LIZ;
        }
        if ((i & 2) != 0) {
            oneStepPayScene = c21167817lp.LIZIZ;
        }
        if ((i & 4) != 0) {
            z = c21167817lp.LIZJ;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            i2 = c21167817lp.LIZLLL;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            z2 = c21167817lp.LJ;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z3 = c21167817lp.LJFF;
        } else {
            z3 = false;
        }
        if ((i & 64) != 0) {
            i3 = c21167817lp.LJI;
        } else {
            i3 = 0;
        }
        if ((i & 128) != 0) {
            i4 = c21167817lp.LJII;
        } else {
            i4 = 0;
        }
        if ((i & 256) != 0) {
            bizExtra = c21167817lp.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            noPasswordPayType2 = c21167817lp.LJIIIZ;
        }
        Map<String, String> extraMap = null;
        if ((i & 1024) != 0) {
            queriesMap = c21167817lp.LJIIJ;
        } else {
            queriesMap = null;
        }
        if ((i & 2048) != 0) {
            extraMap = c21167817lp.LJIIJJI;
        }
        c21167817lp.getClass();
        Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
        Intrinsics.checkNotNullParameter(oneStepPayScene, "oneStepPayScene");
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
        Intrinsics.checkNotNullParameter(noPasswordPayType2, "noPasswordPayType");
        Intrinsics.checkNotNullParameter(queriesMap, "queriesMap");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        return new C21167817lp(eventProperties, oneStepPayScene, z, i2, z2, z3, i3, i4, bizExtra, noPasswordPayType2, queriesMap, extraMap);
    }

    public C21167817lp(C21166217lZ eventProperties, String oneStepPayScene, boolean z, int i, boolean z2, boolean z3, int i2, int i3, JSONObject bizExtra, NoPasswordPayType noPasswordPayType, Map<String, String> queriesMap, Map<String, String> extraMap) {
        Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
        Intrinsics.checkNotNullParameter(oneStepPayScene, "oneStepPayScene");
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
        Intrinsics.checkNotNullParameter(noPasswordPayType, "noPasswordPayType");
        Intrinsics.checkNotNullParameter(queriesMap, "queriesMap");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        this.LIZ = eventProperties;
        this.LIZIZ = oneStepPayScene;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = bizExtra;
        this.LJIIIZ = noPasswordPayType;
        this.LJIIJ = queriesMap;
        this.LJIIJJI = extraMap;
    }

    public /* synthetic */ C21167817lp(C21166217lZ c21166217lZ, String str, boolean z, int i, boolean z2, boolean z3, int i2, int i3, JSONObject jSONObject, NoPasswordPayType noPasswordPayType, Map map, int i4) {
        LinkedHashMap linkedHashMap;
        c21166217lZ = (i4 & 1) != 0 ? new C21166217lZ() : c21166217lZ;
        str = (i4 & 2) != 0 ? "" : str;
        z = (i4 & 4) != 0 ? false : z;
        i = (i4 & 8) != 0 ? 0 : i;
        z2 = (i4 & 16) != 0 ? false : z2;
        z3 = (i4 & 32) != 0 ? false : z3;
        i2 = (i4 & 64) != 0 ? -1 : i2;
        i3 = (i4 & 128) != 0 ? -1 : i3;
        jSONObject = (i4 & 256) != 0 ? new JSONObject() : jSONObject;
        noPasswordPayType = (i4 & 512) != 0 ? NoPasswordPayType.NOT_USE_NO_PASSWORD : noPasswordPayType;
        map = (i4 & 1024) != 0 ? new LinkedHashMap() : map;
        if ((i4 & 2048) != 0) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = null;
        }
        this(c21166217lZ, str, z, i, z2, z3, i2, i3, jSONObject, noPasswordPayType, (Map<String, String>) map, linkedHashMap);
    }
}
