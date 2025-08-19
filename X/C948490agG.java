package X;

import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948490agG {
    public final Function0<Boolean> LIZ;
    public final Function0<Double> LIZIZ;
    public final Function0<? extends ArrayList<HTSLiveHistoryPrecipitationDetail>> LIZJ;

    public C948490agG(Function0<Boolean> hasRecentList, Function0<Double> height, Function0<? extends ArrayList<HTSLiveHistoryPrecipitationDetail>> historyDataArray) {
        Intrinsics.checkNotNullParameter(hasRecentList, "hasRecentList");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(historyDataArray, "historyDataArray");
        this.LIZ = hasRecentList;
        this.LIZIZ = height;
        this.LIZJ = historyDataArray;
    }
}
