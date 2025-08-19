package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFeedAllScreenExperimentV3;
import com.ss.ugc.aweme.GalileoPadTextcropStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921110zz0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, float f) {
        GalileoPadTextcropStruct galileoPadTextcropStruct;
        C1920310zxi c1920310zxi = (C1920310zxi) PadFeedAllScreenExperimentV3.LIZIZ.getValue();
        if (c1920310zxi != null && c1920310zxi.LIZLLL() && (galileoPadTextcropStruct = aweme.galileoPadTextcrop) != null) {
            if (f > 1.0f) {
                Intrinsics.checkNotNull(galileoPadTextcropStruct);
                List<Long> list = galileoPadTextcropStruct.androidDHCutRatio;
                if (list != null && !list.isEmpty()) {
                    GalileoPadTextcropStruct galileoPadTextcropStruct2 = aweme.galileoPadTextcrop;
                    Intrinsics.checkNotNull(galileoPadTextcropStruct2);
                    List<Long> list2 = galileoPadTextcropStruct2.androidDHCutRatio;
                    Intrinsics.checkNotNull(list2);
                    if (list2.get(0).longValue() > 0) {
                        return false;
                    }
                }
            } else {
                Intrinsics.checkNotNull(galileoPadTextcropStruct);
                List<Long> list3 = galileoPadTextcropStruct.androidDVCutRatio;
                if (list3 != null && !list3.isEmpty()) {
                    GalileoPadTextcropStruct galileoPadTextcropStruct3 = aweme.galileoPadTextcrop;
                    Intrinsics.checkNotNull(galileoPadTextcropStruct3);
                    List<Long> list4 = galileoPadTextcropStruct3.androidDVCutRatio;
                    Intrinsics.checkNotNull(list4);
                    if (list4.get(0).longValue() > 0) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
