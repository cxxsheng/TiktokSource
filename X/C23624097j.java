package X;

import Y.AObjectS63S0110000_4;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.097j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23624097j {
    public static final MediatorLiveData LIZ(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new AObjectS63S0110000_4(mediatorLiveData, 2));
        return mediatorLiveData;
    }
}
