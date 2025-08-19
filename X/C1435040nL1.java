package X;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.LiveBeautifyFragmentNew;
import com.bytedance.android.live.effect.template.BeautifyTemplate;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nL1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435040nL1 {
    public static String LIZ(BeautifyTemplate.BeautifyContentType beautifyContentType, boolean z) {
        Intrinsics.checkNotNullParameter(beautifyContentType, "beautifyContentType");
        int i = C1434280nJn.LIZ[beautifyContentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "livebody";
                }
                return C1431860nFt.LJIIJJI;
            }
            return C1431860nFt.LJIIJ;
        }
        if (z) {
            return "beautyclassify";
        }
        return C1431860nFt.LJIIIIZZ;
    }

    @JvmStatic
    public static LiveBeautifyFragmentNew LIZIZ(BeautifyTemplate template, String eventPage, LiveEffectContextFactoryDelegate$Type type, Integer num, String stickerPanel, long j, boolean z) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stickerPanel, "stickerPanel");
        LiveBeautifyFragmentNew liveBeautifyFragmentNew = new LiveBeautifyFragmentNew();
        liveBeautifyFragmentNew.s = template;
        liveBeautifyFragmentNew.d = eventPage;
        liveBeautifyFragmentNew.f = type;
        liveBeautifyFragmentNew.g = num;
        liveBeautifyFragmentNew.u = stickerPanel;
        liveBeautifyFragmentNew.j = j;
        liveBeautifyFragmentNew.k = z;
        return liveBeautifyFragmentNew;
    }
}
