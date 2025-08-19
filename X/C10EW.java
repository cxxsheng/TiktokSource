package X;

import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJI(BookDetailParams bookDetailParams) {
        String enterMethod;
        String enterFrom;
        if (bookDetailParams != null) {
            enterMethod = bookDetailParams.getEnterMethod();
        } else {
            enterMethod = null;
        }
        if (Intrinsics.areEqual(enterMethod, "bottom_bar")) {
            String previousEnterFrom = bookDetailParams.getPreviousEnterFrom();
            if (previousEnterFrom != null) {
                return previousEnterFrom;
            }
        } else if (bookDetailParams != null && (enterFrom = bookDetailParams.getEnterFrom()) != null) {
            return enterFrom;
        }
        return "";
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, BookDetailParams bookDetailParams) {
        Map<String, String> logExtraMap;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (bookDetailParams != null && (logExtraMap = bookDetailParams.getLogExtraMap()) != null) {
            for (Map.Entry<String, String> entry : logExtraMap.entrySet()) {
                eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r10, java.lang.String r11) {
        /*
            r4 = 0
            if (r10 == 0) goto L7a
            java.lang.String r0 = r10.getPreviousEnterFrom()
        L7:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L71
            if (r10 == 0) goto L78
            java.lang.String r3 = r10.getPreviousEnterFrom()
        L13:
            java.lang.String r5 = "book_detail_page_tab_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "book_detail"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "previous_enter_from"
            r2.appendParam(r0, r3)
            if (r10 == 0) goto L6f
            java.lang.String r1 = r10.getFromGroupId()
        L2b:
            java.lang.String r0 = "from_group_id"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto L6d
            java.lang.String r1 = r10.getFromAuthorId()
        L36:
            java.lang.String r0 = "from_author_id"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto L6b
            java.lang.String r1 = r10.getEnterMethod()
        L41:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto L4c
            java.lang.String r4 = r10.getBookId()
        L4c:
            java.lang.String r0 = "book_id"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "tab_name"
            r2.appendParam(r0, r11)
            LIZ(r2, r10)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r8 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r9 = "bookTabShow"
            java.lang.String r10 = "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Ljava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L6b:
            r1 = r4
            goto L41
        L6d:
            r1 = r4
            goto L36
        L6f:
            r1 = r4
            goto L2b
        L71:
            if (r10 == 0) goto L78
            java.lang.String r3 = r10.getEnterFrom()
            goto L13
        L78:
            r3 = r4
            goto L13
        L7a:
            r0 = r4
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10EW.LJ(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams, java.lang.String):void");
    }

    public static void LJII(BookDetailParams bookDetailParams, String platform) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(platform, "platform");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "book_detail");
        String bookId = null;
        if (bookDetailParams != null) {
            enterFrom = bookDetailParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", enterFrom);
        if (bookDetailParams != null) {
            bookId = bookDetailParams.getBookId();
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId);
        eventMapBuilderNewBuilder.appendParam("platform", platform);
        LIZ(eventMapBuilderNewBuilder, bookDetailParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_book", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "shareBook", "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(HashMap map, long j, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("is_inner_play", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "bookStayTime", "(Ljava/util/HashMap;JLjava/lang/String;I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r8, java.lang.String r9, long r10) {
        /*
            r3 = 0
            if (r8 == 0) goto L85
            java.lang.String r0 = r8.getPreviousEnterFrom()
        L7:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L7c
            if (r8 == 0) goto L83
            java.lang.String r4 = r8.getPreviousEnterFrom()
        L13:
            java.lang.String r5 = "stay_time"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "book_detail"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "previous_enter_from"
            r2.appendParam(r0, r4)
            if (r8 == 0) goto L7a
            java.lang.String r1 = r8.getFromGroupId()
        L2b:
            java.lang.String r0 = "from_group_id"
            r2.appendParam(r0, r1)
            if (r8 == 0) goto L78
            java.lang.String r1 = r8.getFromAuthorId()
        L36:
            java.lang.String r0 = "from_author_id"
            r2.appendParam(r0, r1)
            if (r8 == 0) goto L76
            java.lang.String r1 = r8.getEnterMethod()
        L41:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            if (r8 == 0) goto L4c
            java.lang.String r3 = r8.getBookId()
        L4c:
            java.lang.String r0 = "book_id"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "tab_name"
            r2.appendParam(r0, r9)
            java.lang.String r0 = "duration"
            r2.appendParam(r0, r10)
            LIZ(r2, r8)
            java.lang.String r1 = "is_inner_play"
            r0 = 0
            r2.appendParam(r1, r0)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r8 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r9 = "bookStayTIme"
            java.lang.String r10 = "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Ljava/lang/String;JI)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L76:
            r1 = r3
            goto L41
        L78:
            r1 = r3
            goto L36
        L7a:
            r1 = r3
            goto L2b
        L7c:
            if (r8 == 0) goto L83
            java.lang.String r4 = r8.getEnterFrom()
            goto L13
        L83:
            r4 = r3
            goto L13
        L85:
            r0 = r3
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10EW.LIZJ(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams, java.lang.String, long):void");
    }

    public static void LJIIIIZZ(int i, BookDetailParams bookDetailParams, String platform, String clickPosition) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "book_detail");
        String bookId = null;
        if (bookDetailParams != null) {
            enterFrom = bookDetailParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", enterFrom);
        if (bookDetailParams != null) {
            bookId = bookDetailParams.getBookId();
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId);
        eventMapBuilderNewBuilder.appendParam("platform", platform);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        LIZ(eventMapBuilderNewBuilder, bookDetailParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "shareTokenClick", "(ILcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r11, X.C10EA r12, java.lang.String r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10EW.LJFF(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams, X.10EA, java.lang.String, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r6, long r7, java.lang.String r9, boolean r10, boolean r11, boolean r12, boolean r13) {
        /*
            java.lang.String r1 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            r4 = 0
            if (r6 == 0) goto La6
            java.lang.String r0 = r6.getPreviousEnterFrom()
        Lc:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L9b
            if (r6 == 0) goto La3
            java.lang.String r3 = r6.getPreviousEnterFrom()
        L18:
            java.lang.String r5 = "book_detail_page_close"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r3)
            if (r6 == 0) goto L99
            java.lang.String r3 = r6.getFromGroupId()
        L29:
            java.lang.String r0 = "from_group_id"
            r2.appendParam(r0, r3)
            if (r6 == 0) goto L97
            java.lang.String r3 = r6.getFromAuthorId()
        L34:
            java.lang.String r0 = "from_author_id"
            r2.appendParam(r0, r3)
            if (r6 == 0) goto L95
            java.lang.String r3 = r6.getEnterMethod()
        L3f:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r3)
            if (r6 == 0) goto L93
            java.lang.String r3 = r6.getBookId()
        L4a:
            java.lang.String r0 = "book_id"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "create_duration"
            r2.appendParam(r0, r7)
            java.lang.String r0 = "network_ready"
            r2.appendParam(r0, r10)
            java.lang.String r0 = "lynx_show"
            r2.appendParam(r0, r11)
            java.lang.String r0 = "tab_show"
            r2.appendParam(r0, r12)
            r2.appendParam(r1, r9)
            java.lang.String r0 = "network_success"
            r2.appendParam(r0, r13)
            LIZ(r2, r6)
            if (r6 == 0) goto L74
            java.lang.Boolean r4 = r6.getShowBookDetail()
        L74:
            boolean r0 = X.C098S.LIZIZ(r4)
            if (r0 == 0) goto L81
            java.lang.String r1 = "show_type"
            java.lang.String r0 = "auto"
            r2.appendParam(r1, r0)
        L81:
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r8 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r9 = "bookDetailPageClose"
            java.lang.String r10 = "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;JLjava/lang/String;ZZZZ)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L93:
            r3 = r4
            goto L4a
        L95:
            r3 = r4
            goto L3f
        L97:
            r3 = r4
            goto L34
        L99:
            r3 = r4
            goto L29
        L9b:
            if (r6 == 0) goto La3
            java.lang.String r3 = r6.getEnterFrom()
            goto L18
        La3:
            r3 = r4
            goto L18
        La6:
            r0 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10EW.LIZIZ(com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams, long, java.lang.String, boolean, boolean, boolean, boolean):void");
    }
}
