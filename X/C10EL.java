package X;

import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.model.FeedLearningApi;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EL, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EL {
    public static Observable LIZ(C10EA config) {
        String bookId;
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        long jCurrentTimeMillis;
        String enterFrom;
        String previousEnterFrom;
        Intrinsics.checkNotNullParameter(config, "config");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer num = null;
        BookDetailParams bookDetailParams = config.LIZ;
        if (bookDetailParams != null) {
            bookId = bookDetailParams.getBookId();
        } else {
            bookId = null;
        }
        C2076007xz.LIZJ(bookId, "book_id", linkedHashMap);
        C10EF c10ef = config.LIZJ;
        if (c10ef != null) {
            str = c10ef.LJ;
        } else {
            str = null;
        }
        C2076007xz.LIZJ(str, "text", linkedHashMap);
        C10EF c10ef2 = config.LIZJ;
        if (c10ef2 != null) {
            str2 = c10ef2.LIZIZ;
        } else {
            str2 = null;
        }
        C2076007xz.LIZJ(str2, "reply_id", linkedHashMap);
        C10EF c10ef3 = config.LIZJ;
        if (c10ef3 != null) {
            str3 = c10ef3.LIZJ;
        } else {
            str3 = null;
        }
        C2076007xz.LIZJ(str3, "reply_to_reply_id", linkedHashMap);
        C2076007xz.LIZJ(188, "channel_id", linkedHashMap);
        C10EF c10ef4 = config.LIZJ;
        if (c10ef4 != null) {
            str4 = c10ef4.LJII;
        } else {
            str4 = null;
        }
        C2076007xz.LIZJ(str4, "cid", linkedHashMap);
        C2076007xz.LIZJ(C1006140cBF.LJI(), "city", linkedHashMap);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C10EF c10ef5 = config.LIZJ;
        if (c10ef5 != null) {
            j = c10ef5.LJFF;
        } else {
            j = 0;
        }
        C2076007xz.LIZJ(Long.valueOf(jCurrentTimeMillis2 - j), "time_from_input_to_send", linkedHashMap);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        Long l = config.LJFF;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        C2076007xz.LIZJ(Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis), "time_from_video_to_cmt", linkedHashMap);
        BookDetailParams bookDetailParams2 = config.LIZ;
        if (bookDetailParams2 != null) {
            enterFrom = bookDetailParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C2076007xz.LIZJ(enterFrom, "enter_from", linkedHashMap);
        BookDetailParams bookDetailParams3 = config.LIZ;
        if (bookDetailParams3 != null) {
            previousEnterFrom = bookDetailParams3.getPreviousEnterFrom();
        } else {
            previousEnterFrom = null;
        }
        C2076007xz.LIZJ(previousEnterFrom, "previous_page", linkedHashMap);
        C10EF c10ef6 = config.LIZJ;
        if (c10ef6 != null) {
            num = c10ef6.LJI;
        }
        C2076007xz.LIZJ(num, "rating", linkedHashMap);
        FeedLearningApi.LIZ.getClass();
        return CommonUtilsKt.LJIJ(CommonUtilsKt.LJJIFFI(C412160Fz9.LIZ().publishBookComment(linkedHashMap)));
    }
}
