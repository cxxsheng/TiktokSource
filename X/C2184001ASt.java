package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184001ASt extends ViewModel {
    public final C2183991ASs a;
    public final C568720MCd b;
    public final MutableLiveData<List<AbstractC2184041ASx>> c;

    public C2184001ASt(C2183991ASs categoryDataRepository, C568720MCd materialDataRepository) {
        Intrinsics.checkNotNullParameter(categoryDataRepository, "categoryDataRepository");
        Intrinsics.checkNotNullParameter(materialDataRepository, "materialDataRepository");
        this.a = categoryDataRepository;
        this.b = materialDataRepository;
        this.c = new MutableLiveData<>();
    }
}
