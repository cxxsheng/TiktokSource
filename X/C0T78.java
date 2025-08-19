package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T78, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T78 {
    public static final void LIZ(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isSimpleRedPacketVideo()) {
            if (model.redPacketInfo.isCouponRp()) {
                eventMapBuilder.appendParam("redpacket_type", "regular_packet");
            } else if (model.redPacketInfo.c2cHasPaid()) {
                eventMapBuilder.appendParam("redpacket_type", "lucky");
            }
        }
        MobUtilsKt.LJJI(eventMapBuilder, model.getEditReportModel().getShootWay(), model.redPacketInfo);
    }
}
