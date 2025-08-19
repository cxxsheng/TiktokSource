package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21540819Br {
    public final Context LIZ;
    public final C21540719Bq LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21540819Br)) {
            return false;
        }
        C21540819Br c21540819Br = (C21540819Br) obj;
        return Intrinsics.areEqual(this.LIZ, c21540819Br.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21540819Br.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21540819Br.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21540819Br.LIZLLL) && Intrinsics.areEqual(this.LJ, c21540819Br.LJ) && Intrinsics.areEqual(this.LJFF, c21540819Br.LJFF) && Intrinsics.areEqual(this.LJI, c21540819Br.LJI);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportParams(context=");
        sb.append(this.LIZ);
        sb.append(", item=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", reportFrom=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", reportEntrance=");
        sb.append(this.LJFF);
        sb.append(", reportPosition=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21540819Br(Context context, C21540719Bq item, Aweme aweme, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = context;
        this.LIZIZ = item;
        this.LIZJ = aweme;
        this.LIZLLL = "double_column";
        this.LJ = jSONObject;
        this.LJFF = "long_press";
        this.LJI = "outflow";
    }
}
