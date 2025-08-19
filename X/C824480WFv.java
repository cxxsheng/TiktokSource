package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824480WFv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<C824470WFu> LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C824480WFv) {
            return CheckNpe.checkEqual(((C824480WFv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrtcJsToastModel:%s,%s,%s,%s,%s", LIZ());
    }

    public C824480WFv() {
        this("", "", "", "", new ArrayList());
    }

    public C824480WFv(String headImageURL, String content, String title, String confirmTitle, List<C824470WFu> contentHighlights) {
        Intrinsics.checkNotNullParameter(headImageURL, "headImageURL");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(confirmTitle, "confirmTitle");
        Intrinsics.checkNotNullParameter(contentHighlights, "contentHighlights");
        this.LIZ = headImageURL;
        this.LIZIZ = content;
        this.LIZJ = title;
        this.LIZLLL = confirmTitle;
        this.LJ = contentHighlights;
        this.LJFF = "XrtcJsToastModel";
    }
}
