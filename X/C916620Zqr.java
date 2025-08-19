package X;

import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916620Zqr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacket: ");
        sb.append(msg);
        C1EWD.LIZJ(3, "PreviewRedPacketLogger", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(int i, VHPreviewContext previewContext) {
        String str;
        C920120ZwV c920120ZwV;
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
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
        C916540Zqj.LIZJ(aweme, previewContext, i, MapsKt__MapsKt.hashMapOf(TuplesKt.to(str, "luckymoney")));
    }
}
