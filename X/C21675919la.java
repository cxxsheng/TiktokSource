package X;

import com.ss.android.common.applog.LogReaper;
import com.ss.android.ugc.aweme.experiment.FlushHistoryDataController;
import io.reactivex.functions.Consumer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21675919la<T> implements Consumer {
    public static final C21675919la<T> a = new C21675919la<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean z = FlushHistoryDataController.LIZ;
        Intrinsics.checkNotNull(bool);
        FlushHistoryDataController.LIZ = bool.booleanValue();
        if (bool.booleanValue()) {
            Lazy lazy = FlushHistoryDataController.LIZLLL;
            if (((Number) lazy.getValue()).intValue() > 0) {
                C21654219i5.LJ = ((Number) lazy.getValue()).intValue();
            }
            Lazy lazy2 = FlushHistoryDataController.LJ;
            if (((Number) lazy2.getValue()).longValue() > 0) {
                LogReaper.K = ((Number) lazy2.getValue()).longValue();
                return;
            }
            return;
        }
        if (((Number) FlushHistoryDataController.LIZLLL.getValue()).intValue() > 0) {
            C21654219i5.LJ = ((Number) FlushHistoryDataController.LIZIZ.getValue()).intValue();
        }
        if (((Number) FlushHistoryDataController.LJ.getValue()).longValue() <= 0) {
            return;
        }
        LogReaper.K = ((Number) FlushHistoryDataController.LIZJ.getValue()).longValue();
    }
}
