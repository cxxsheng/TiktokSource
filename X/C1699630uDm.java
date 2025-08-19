package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699630uDm {
    public final String LIZ;
    public final MutableLiveData<MixStruct> LIZIZ;

    public final MixStruct LIZ() {
        return this.LIZIZ.getValue();
    }

    public C1699630uDm(MixStruct mixStruct, String mixId) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        this.LIZ = mixId;
        this.LIZIZ = new MutableLiveData<>(mixStruct);
    }
}
