package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001220c3J {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final TemplateData LIZJ;
    public final Map<String, Object> LIZLLL;
    public final LynxViewClient LJ;

    public C1001220c3J() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1001220c3J)) {
            return false;
        }
        C1001220c3J c1001220c3J = (C1001220c3J) obj;
        return Intrinsics.areEqual(this.LIZ, c1001220c3J.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1001220c3J.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1001220c3J.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1001220c3J.LIZLLL) && Intrinsics.areEqual(this.LJ, c1001220c3J.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        LynxViewClient lynxViewClient = this.LJ;
        return iHashCode2 + (lynxViewClient != null ? lynxViewClient.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendingLoadOrUpdateData(context=");
        sb.append(this.LIZ);
        sb.append(", uri=");
        sb.append(this.LIZIZ);
        sb.append(", initData=");
        sb.append(this.LIZJ);
        sb.append(", globalProps=");
        sb.append(this.LIZLLL);
        sb.append(", lynxViewClient=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1001220c3J(Context context, Uri uri, TemplateData initData, LynxViewClient lynxViewClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.LIZ = context;
        this.LIZIZ = uri;
        this.LIZJ = initData;
        this.LIZLLL = null;
        this.LJ = lynxViewClient;
    }
}
