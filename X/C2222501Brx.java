package X;

import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ttreader.tthtmlparser.dyreader.TTEpubChapter;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Brx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222501Brx {
    public final Chapter LIZ;
    public final List<C2222511Bry> LIZIZ;
    public final TTEpubChapter LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222501Brx) {
            return CheckNpe.checkEqual(((C2222501Brx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComposedChapter:%s,%s,%s", LIZ());
    }

    public C2222501Brx(Chapter raw, List<C2222511Bry> pages, TTEpubChapter ttChapter) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(ttChapter, "ttChapter");
        this.LIZ = raw;
        this.LIZIZ = pages;
        this.LIZJ = ttChapter;
    }
}
