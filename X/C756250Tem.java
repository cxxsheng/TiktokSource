package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756250Tem {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String stickerType, Integer num) {
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("log_pb", str4);
        eventMapBuilderNewBuilder.appendParam("reply_comment_id", str6);
        eventMapBuilderNewBuilder.appendParam("reply_user_id", str7);
        eventMapBuilderNewBuilder.appendParam("sticker_type", stickerType);
        eventMapBuilderNewBuilder.appendParam("click_position", str8);
        eventMapBuilderNewBuilder.appendParam("wenda_id", str5);
        eventMapBuilderNewBuilder.appendParam("wenda_type", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sticker_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.reply.comment.QaCommentMobHelper", "com.ss.android.ugc.aweme.sticker.reply.comment.QaCommentMobHelper", "mobQaStickerClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
