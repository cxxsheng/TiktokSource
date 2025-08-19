package X;

import androidx.lifecycle.MutableLiveData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603270Nec {
    public final C603250Nea LIZ;
    public final HashMap<String, MutableLiveData<Object>> LIZIZ;

    public C603270Nec(C603250Nea viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new HashMap<>();
    }
}
