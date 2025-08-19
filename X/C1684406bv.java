package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.06bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1684406bv extends RowRecyclableWidget implements InterfaceC1661706Vw {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f2f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        notifyWidgetEnableState(false);
        C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
        if (c06w1LJIIIZ == null) {
            return;
        }
        Pair<Boolean, Boolean> value = c06w1LJIIIZ.HO().b.getValue();
        if (value == null) {
            Boolean bool = Boolean.FALSE;
            value = TuplesKt.to(bool, bool);
        }
        c06w1LJIIIZ.HO().b.onNext(TuplesKt.to(value.getFirst(), Boolean.FALSE));
    }

    @Override // X.InterfaceC1661706Vw
    public final void onShowChange(boolean z) {
        C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
        if (c06w1LJIIIZ == null) {
            return;
        }
        Pair<Boolean, Boolean> value = c06w1LJIIIZ.HO().b.getValue();
        if (value == null) {
            Boolean bool = Boolean.FALSE;
            value = TuplesKt.to(bool, bool);
        }
        c06w1LJIIIZ.HO().b.onNext(TuplesKt.to(value.getFirst(), Boolean.valueOf(z)));
    }
}
