package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J5Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J5Y {
    public static final Map<String, C0J5Y> LJFF;

    @SerializedName("isEnable")
    public final boolean LIZ;

    @SerializedName("schema_type")
    public final String LIZIZ;

    @SerializedName("basic_url")
    public final String LIZJ;

    @SerializedName("parse_params_key")
    public final String LIZLLL;

    @SerializedName("is_full_screen")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0J5Y)) {
            return false;
        }
        C0J5Y c0j5y = (C0J5Y) obj;
        return this.LIZ == c0j5y.LIZ && Intrinsics.areEqual(this.LIZIZ, c0j5y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0j5y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0j5y.LIZLLL) && this.LJ == c0j5y.LJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchOpenSchemaConfig(isEnable=");
        sb.append(this.LIZ);
        sb.append(", schemaType=");
        sb.append(this.LIZIZ);
        sb.append(", basicUrl=");
        sb.append(this.LIZJ);
        sb.append(", parseParamsKey=");
        sb.append(this.LIZLLL);
        sb.append(", isFullScreen=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C0J5Y() {
        this(true, null, null, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    static {
        /*
            java.lang.String r1 = "wallet"
            java.lang.String r0 = "bill_question"
            java.lang.String r2 = X.C490430J5a.LIZ(r1, r0)
            X.0J5Y r3 = new X.0J5Y
            r4 = 1
            r5 = 0
            com.minigame.merge.miniapp.settings.keys.GameSettings r0 = com.minigame.merge.miniapp.settings.keys.GameSettings.FEEDBACK_PAGE_LINK
            java.lang.String r0 = r0.toString()
            org.json.JSONObject r1 = X.C472780IZd.LIZLLL(r0)
            java.lang.String r6 = "https://minigame.zijieapi.com/micro_game_feedback/feedback?id=16408&second_id=23087"
            if (r1 == 0) goto L3b
            X.0Iqm r0 = X.C483410Iqm.LIZ()
            r0.getClass()
            java.lang.String r0 = "payment_feedback_page"
            java.lang.String r0 = r1.optString(r0, r6)
            if (r0 == 0) goto L3b
            r6 = r0
        L2b:
            r8 = 1
            r7 = r5
            r3.<init>(r4, r5, r6, r7, r8)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r3)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            X.C0J5Y.LJFF = r0
            return
        L3b:
            X.0Iqm r0 = X.C483410Iqm.LIZ()
            r0.getClass()
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J5Y.<clinit>():void");
    }

    public C0J5Y(boolean z, String str, String str2, String str3, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z2;
    }
}
