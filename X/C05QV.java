package X;

import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05QV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05QV {
    public final String LIZ;
    public final List<GalleryMediaModel> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05QV)) {
            return false;
        }
        C05QV c05qv = (C05QV) obj;
        return Intrinsics.areEqual(this.LIZ, c05qv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c05qv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c05qv.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GalleryMediaModelGroup(type=");
        sb.append(this.LIZ);
        sb.append(", models=");
        sb.append(this.LIZIZ);
        sb.append(", tabTypeName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05QV(String type, List<? extends GalleryMediaModel> models, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(models, "models");
        this.LIZ = type;
        this.LIZIZ = models;
        this.LIZJ = str;
    }
}
