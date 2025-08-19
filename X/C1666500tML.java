package X;

import O.O;
import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tML, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666500tML implements InterfaceC2148408Nb {
    public static long LIZ;

    @Override // X.InterfaceC2148408Nb
    public final void LIZ(Context context, InteractStickerStruct interactStickerStruct, InteractStickerParams interactStickerParams) {
        ReplyToAwemeStruct replyToAwemeStruct;
        String str;
        String str2;
        String str3;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        C1665280tKN c1665280tKN3;
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZ < 500) {
            return;
        }
        LIZ = jCurrentTimeMillis;
        if (interactStickerStruct != null && (replyToAwemeStruct = interactStickerStruct.replyToAweme) != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, O.C("aweme://aweme/detail/", replyToAwemeStruct.awemeId));
            String str4 = null;
            if (interactStickerParams != null) {
                str = interactStickerParams.LIZLLL;
            } else {
                str = null;
            }
            smartRouteBuildRoute.withParam("aid_of_comment_reply", str);
            smartRouteBuildRoute.withParam("enter_from", "video_reply");
            smartRouteBuildRoute.withParam("refer", "video_reply");
            smartRouteBuildRoute.withParam("enter_method", "video_chain");
            smartRouteBuildRoute.open();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (interactStickerParams != null && (c1665280tKN3 = interactStickerParams.LJIJI) != null) {
                str2 = c1665280tKN3.LIZ;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            if (interactStickerParams != null && (c1665280tKN2 = interactStickerParams.LJIJI) != null) {
                str3 = c1665280tKN2.LIZJ;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
            if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                str4 = c1665280tKN.LIZIZ;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_watch_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.reply.video.ReplyVideoInteractStickerController", "com.ss.android.ugc.aweme.sticker.reply.video.ReplyVideoInteractStickerController", "handleClick", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;Lcom/ss/android/ugc/aweme/sticker/InteractStickerParams;)V", "0");
        }
    }
}
