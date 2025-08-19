package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526220Kdd {
    public final String LIZ;
    public final MyMediaModel LIZIZ;
    public final List<MyMediaModel> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C526220Kdd)) {
            return false;
        }
        C526220Kdd c526220Kdd = (C526220Kdd) obj;
        return Intrinsics.areEqual(this.LIZ, c526220Kdd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c526220Kdd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c526220Kdd.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        MyMediaModel myMediaModel = this.LIZIZ;
        return ((iHashCode + (myMediaModel == null ? 0 : myMediaModel.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumSearchCategory(name=");
        sb.append(this.LIZ);
        sb.append(", cover=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C526220Kdd(String name, MyMediaModel myMediaModel, List<MyMediaModel> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = name;
        this.LIZIZ = myMediaModel;
        this.LIZJ = list;
    }
}
