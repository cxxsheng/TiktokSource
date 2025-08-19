package X;

import android.util.LongSparseArray;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use IGiftListPanelRepository")
/* renamed from: X.0shr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641400shr implements C07VH {
    public final LongSparseArray<IGift> a = new LongSparseArray<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZ(LongSparseArray<IGift> incrementalGiftList) {
        Intrinsics.checkNotNullParameter(incrementalGiftList, "incrementalGiftList");
        try {
            LongSparseArray<IGift> longSparseArray = this.a;
            int size = incrementalGiftList.size();
            for (int i = 0; i < size; i++) {
                longSparseArray.put(incrementalGiftList.keyAt(i), incrementalGiftList.valueAt(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.rep3.gif9", "inc6ugili", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "exception is null";
            }
            C21223317um.LIZJ(4, "GiftPanelListTempRepo", message, null);
        }
    }
}
