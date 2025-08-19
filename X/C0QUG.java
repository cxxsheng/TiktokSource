package X;

import com.bytedance.ilasdk.jni.Face;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QUG {
    public final String LIZ;
    public final List<MyMediaModel> LIZIZ;
    public final int LIZJ;
    public final ArrayList<Face> LIZLLL;
    public final ArrayList<String> LJ;
    public final ArrayList<MyMediaModel> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QUG) {
            return CheckNpe.checkEqual(((C0QUG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlbumSearchRecData:%s,%s,%s", LIZ());
    }

    public C0QUG(String title, List<MyMediaModel> medias, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(medias, "medias");
        this.LIZ = title;
        this.LIZIZ = medias;
        this.LIZJ = i;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ArrayList<>();
        this.LJFF = new ArrayList<>();
    }
}
