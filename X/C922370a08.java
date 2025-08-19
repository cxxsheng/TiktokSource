package X;

import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922370a08 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansRedPacket: ");
        sb.append(msg);
        C1EWD.LIZJ(3, "PreviewFansRedPacketLogger", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(int i, VHPreviewContext previewContext, String redPacketID) {
        String str;
        C920120ZwV c920120ZwV;
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        Intrinsics.checkNotNullParameter(redPacketID, "redPacketID");
        int i2 = BottomGuideWidget.B;
        if (i == 2) {
            str = "click_type";
        } else {
            str = "guide_type";
        }
        Aweme aweme = null;
        if ((previewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) previewContext) != null) {
            aweme = c920120ZwV.x2;
        }
        C916540Zqj.LIZJ(aweme, previewContext, i, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_component", "cjrp"), TuplesKt.to(str, "live_redpack"), TuplesKt.to("params_for_special", "tppp"), TuplesKt.to("envelope_order_no", redPacketID)));
    }
}
