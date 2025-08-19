package X;

import android.text.TextUtils;
import com.ss.android.ugc.playerkit.exp.model.VideoCondition;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20039313Me {
    public static final boolean LIZ(C13NO originBitrate, SimBitRate simBitRate) {
        String urlKey;
        Intrinsics.checkNotNullParameter(originBitrate, "originBitrate");
        if (originBitrate == simBitRate) {
            return true;
        }
        String urlKey2 = originBitrate.getUrlKey();
        if (simBitRate != null) {
            urlKey = simBitRate.getUrlKey();
        } else {
            urlKey = null;
        }
        return TextUtils.equals(urlKey2, urlKey);
    }

    public static final int LIZIZ(VideoCondition videoCondition, SimVideoUrlModel vm) {
        Intrinsics.checkNotNullParameter(videoCondition, "videoCondition");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Double dValueOf = Double.valueOf(vm.getDuration() / 1000);
        if (dValueOf.doubleValue() <= videoCondition.getMaxDuration() && 0 == 0) {
            Integer num = 0;
            if (num.intValue() < videoCondition.getMinBusinessValue()) {
                num.intValue();
                return 6;
            }
            return 100;
        }
        dValueOf.doubleValue();
        return 5;
    }
}
