package X;

import Y.AObjectS63S0110000_4;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282360AvH {
    public static final MediatorLiveData LIZ(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new AObjectS63S0110000_4(mediatorLiveData, 1));
        return mediatorLiveData;
    }

    public static final MediatorLiveData LIZJ(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Observer<Object>() { // from class: X.0AsO
            public boolean a = true;

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (this.a) {
                    mediatorLiveData.setValue(obj);
                    this.a = false;
                }
            }
        });
        return mediatorLiveData;
    }

    public static final MediatorLiveData LIZIZ(MutableLiveData mutableLiveData, MutableLiveData other) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(other, new C284630Ayw(new ALambdaS890S0100000_6(mediatorLiveData, (MediatorLiveData<Boolean>) 671)));
        mediatorLiveData.addSource(mutableLiveData, new C284630Ayw(new ALambdaS890S0100000_6(mediatorLiveData, (MediatorLiveData<Boolean>) 672)));
        return mediatorLiveData;
    }
}
