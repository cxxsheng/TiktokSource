package X;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BEA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BEA extends AndroidViewModel {
    public static final /* synthetic */ int d = 0;
    public final MediatorLiveData<Bundle> a;
    public final MediatorLiveData<Bundle> b;
    public final MediatorLiveData<String> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BEA(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.a = new MediatorLiveData<>();
        this.b = new MediatorLiveData<>();
        this.c = new MediatorLiveData<>();
    }
}
