package X;

import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192257103g {
    public static final <T> T LIZIZ(C09I5<? extends T> c09i5) throws Exception {
        Intrinsics.checkNotNullParameter(c09i5, "<this>");
        if (!(c09i5 instanceof C09IA)) {
            T t2 = (T) ResultKt.LIZJ(c09i5);
            Intrinsics.checkNotNull(t2);
            return t2;
        }
        throw ((C09IA) c09i5).LIZIZ;
    }

    public static final int LIZ(BookDetailParams bookDetailParams) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(bookDetailParams, "<this>");
        int iHashCode2 = bookDetailParams.getBookId().hashCode();
        String defaultTab = bookDetailParams.getDefaultTab();
        int iHashCode3 = 0;
        if (defaultTab != null) {
            iHashCode = defaultTab.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode2 + iHashCode;
        String cid = bookDetailParams.getCid();
        if (cid != null) {
            iHashCode3 = cid.hashCode();
        }
        long createTime = bookDetailParams.getCreateTime();
        return i + iHashCode3 + ((int) (createTime ^ (createTime >>> 32)));
    }
}
