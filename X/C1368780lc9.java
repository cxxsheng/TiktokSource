package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368780lc9 {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final ToolsUrlModel LJFF;
    public final List<String> LJI;
    public final String LJII;
    public final Uri LJIIIIZZ;
    public final String LJIIIZ;

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ToolsUrlModel toolsUrlModel = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (toolsUrlModel == null ? 0 : toolsUrlModel.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        String str2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Uri uri = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterMeta(id=");
        sb.append(this.LIZ);
        sb.append(", resId=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", category=");
        sb.append(this.LIZLLL);
        sb.append(", enName=");
        sb.append(this.LJ);
        sb.append(", resource=");
        sb.append(this.LJFF);
        sb.append(", tags=");
        sb.append(this.LJI);
        sb.append(", tagsUpdatedAt=");
        sb.append(this.LJII);
        sb.append(", thumbnail=");
        sb.append(this.LJIIIIZZ);
        sb.append(", extra=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1368780lc9)) {
            return false;
        }
        C1368780lc9 c1368780lc9 = (C1368780lc9) obj;
        if (this.LIZ == c1368780lc9.LIZ && TextUtils.equals(this.LIZLLL, c1368780lc9.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C1368780lc9(int i, String resId, String name, String category, String str, ToolsUrlModel toolsUrlModel, List<String> tags, String str2, Uri uri, String str3) {
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.LIZ = i;
        this.LIZIZ = resId;
        this.LIZJ = name;
        this.LIZLLL = category;
        this.LJ = str;
        this.LJFF = toolsUrlModel;
        this.LJI = tags;
        this.LJII = str2;
        this.LJIIIIZZ = uri;
        this.LJIIIZ = str3;
    }
}
