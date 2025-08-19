package X;

import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGF, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FGF {
    public final PopCardViewModel LIZ;

    public abstract List<String> LIZ();

    public abstract Object LIZIZ(String str, String str2, Continuation<? super Unit> continuation);

    public C0FGF(PopCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }
}
