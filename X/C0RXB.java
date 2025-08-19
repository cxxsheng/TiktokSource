package X;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXB {
    public static final Boolean LIZJ(ShortVideoContext shortVideoContext, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        return LIZLLL(effect.getEffectId(), effect.getParentId(), shortVideoContext.m5, shortVideoContext.o5, effect.getEffectId(), shortVideoContext);
    }

    public static final Boolean LIZIZ(ShortVideoContext shortVideoContext, FaceStickerBean faceStickerBean) {
        Intrinsics.checkNotNullParameter(faceStickerBean, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        return LIZLLL(String.valueOf(faceStickerBean.getStickerId()), faceStickerBean.getParentId(), shortVideoContext.m5, shortVideoContext.o5, faceStickerBean.getCustomizedPropId(), shortVideoContext);
    }

    public static final Boolean LIZ(ShortVideoContext shortVideoContext, ShortVideoSegments durings) {
        String mParentStickerId;
        Intrinsics.checkNotNullParameter(durings, "durings");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (!Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "prop_card") && !Intrinsics.areEqual(shortVideoContext.getEditReportModel().getTemplateType(), "prop_card")) {
            Iterator<TimeSpeedModelExtension> it = durings.iterator();
            Boolean bool = null;
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                String stickerId = next.getStickerId();
                StickerInfo stickerInfo = next.getStickerInfo();
                if (stickerInfo != null) {
                    mParentStickerId = stickerInfo.getMParentStickerId();
                } else {
                    mParentStickerId = null;
                }
                Boolean boolLIZLLL = LIZLLL(stickerId, mParentStickerId, shortVideoContext.m5, shortVideoContext.o5, next.getCustomizedPropId(), null);
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(boolLIZLLL, bool2)) {
                    return bool2;
                }
                Boolean bool3 = Boolean.FALSE;
                if (Intrinsics.areEqual(boolLIZLLL, bool3)) {
                    bool = bool3;
                }
            }
            return bool;
        }
        return Boolean.FALSE;
    }

    public static final Boolean LIZLLL(String str, String str2, String str3, String str4, String str5, ShortVideoContext shortVideoContext) {
        if (shortVideoContext != null && (Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "prop_card") || Intrinsics.areEqual(shortVideoContext.getEditReportModel().getTemplateType(), "prop_card"))) {
            return Boolean.FALSE;
        }
        boolean z = false;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "0") && str3 != null && str3.length() != 0) {
            if (Intrinsics.areEqual(str3, str) || Intrinsics.areEqual(str3, str2) || Intrinsics.areEqual(str3, str5) || Intrinsics.areEqual(str4, str) || (str4 != null && str4.length() != 0 && Intrinsics.areEqual(str4, str2))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return null;
    }
}
