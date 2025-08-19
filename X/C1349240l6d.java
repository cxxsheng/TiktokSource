package X;

import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349240l6d {
    public final String LIZ;
    public C10EY LIZIZ;
    public BookDetailParams LIZJ;
    public C192270103t LIZLLL;
    public AbstractC19254010Ed LJ;
    public String LJFF;

    public final C1349230l6c LIZ() {
        String str = this.LIZ;
        C10EY c10ey = this.LIZIZ;
        return new C1349230l6c(str, c10ey, this.LIZJ, new C1349200l6Z(this.LJFF, new C1349210l6a(c10ey)), this.LIZLLL, this.LJ);
    }

    public C1349240l6d(String bookId) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        this.LIZ = bookId;
        this.LJFF = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fknowledge_reactlynx%2Fknowledge_reactlynx%2Fpages%2Fbook_share%2Ftemplate.js&channel=knowledge_reactlynx&bundle=pages/book_share/template.js&loading_bg_color=00000000&container_bg_color=00000000";
    }
}
