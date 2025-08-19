package X;

import Y.AObjectS151S0100000_13;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.banner.BannerData;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0LTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC547750LTm extends RecyclerView.ViewHolder {
    public boolean a;
    public InterfaceC547740LTl b;
    public int c;
    public CoroutineScope d;
    public final AObjectS151S0100000_13 e;

    public abstract void onBind(BannerData bannerData);

    public void onUnSelect() {
        CoroutineScope coroutineScope = this.d;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.a = false;
    }

    public void onDetach() {
        LiveData<Integer> selectedFakePosition;
        InterfaceC547740LTl interfaceC547740LTl = this.b;
        if (interfaceC547740LTl != null && (selectedFakePosition = interfaceC547740LTl.getSelectedFakePosition()) != null) {
            selectedFakePosition.removeObserver(this.e);
        }
        this.a = false;
        this.c = -1;
    }

    public void onSelect() {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        Intrinsics.checkNotNullParameter(CoroutineScope, "<set-?>");
        this.d = CoroutineScope;
        this.a = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC547750LTm(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = -1;
        this.e = new AObjectS151S0100000_13(this, 103);
    }
}
