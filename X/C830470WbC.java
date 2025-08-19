package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830470WbC extends ViewModel implements InterfaceC2311808uv {
    public static final /* synthetic */ int d = 0;
    public final QLiveData<Boolean> a = new QLiveData<>();
    public final QLiveData<Boolean> b = new QLiveData<>();
    public final QLiveData<Boolean> c = new QLiveData<>();

    @Override // X.InterfaceC2311808uv
    public final boolean OK() {
        Boolean value = this.a.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(this.b.getValue(), bool) && !Intrinsics.areEqual(this.c.getValue(), bool)) {
            return false;
        }
        return true;
    }
}
