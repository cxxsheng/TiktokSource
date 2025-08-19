package X;

import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.model.ImmutableRect;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.1Bh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215741Bh3 {
    public final List<IDragonLine> LIZ;
    public final ChapterInfo LIZIZ;
    public final boolean LIZJ;
    public final ImmutableRect LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2215741Bh3) {
            return CheckNpe.checkEqual(((C2215741Bh3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LineLayoutArgs:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2215741Bh3(List<? extends IDragonLine> list, ChapterInfo chapterInfo, boolean z, ImmutableRect immutableRect) {
        this.LIZ = list;
        this.LIZIZ = chapterInfo;
        this.LIZJ = z;
        this.LIZLLL = immutableRect;
    }
}
