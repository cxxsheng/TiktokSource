package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246420iQn implements C0ITF {
    public final String a;
    public final int b;
    public final String c;
    public final Set<String> d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final Set<Map<String, ?>> j;

    public final Object[] LIZJ() {
        return new Object[]{this.a, Integer.valueOf(this.b), this.c, this.d, Boolean.valueOf(this.e), Boolean.valueOf(this.f), this.g, this.h, this.i, this.j};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1246420iQn) {
            return CheckNpe.checkEqual(((C1246420iQn) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RuleValidateParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final Map<String, ?> LIZ() {
        Map<String, ?> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("source", this.a), TuplesKt.to("api_id", Integer.valueOf(this.b)), TuplesKt.to("data_types", this.d), TuplesKt.to("permission_type", this.c), TuplesKt.to("is_pair_not_close", Boolean.valueOf(this.e)), TuplesKt.to("is_pair_delay_close", Boolean.valueOf(this.f)));
        String str = this.g;
        if (str != null) {
            mapMutableMapOf.put("cert_token", str);
        }
        String str2 = this.h;
        if (str2 != null) {
            mapMutableMapOf.put("context_page", str2);
        }
        return mapMutableMapOf;
    }

    public static C1246420iQn LIZIZ(C1246420iQn c1246420iQn, String str) {
        int i = c1246420iQn.b;
        String str2 = c1246420iQn.c;
        Set<String> set = c1246420iQn.d;
        boolean z = c1246420iQn.e;
        boolean z2 = c1246420iQn.f;
        String str3 = c1246420iQn.g;
        String str4 = c1246420iQn.h;
        String str5 = c1246420iQn.i;
        Set<Map<String, ?>> set2 = c1246420iQn.j;
        c1246420iQn.getClass();
        return new C1246420iQn(str, i, str2, set, z, z2, str3, str4, str5, set2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1246420iQn(String str, int i, String str2, Set<String> set, boolean z, boolean z2, String str3, String str4, String str5, Set<? extends Map<String, ?>> set2) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = set;
        this.e = z;
        this.f = z2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = set2;
    }
}
