package X;

import Y.AObjectS143S0100000_3;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1696006dn extends LiveRecyclableWidget {
    public RecyclerView a;
    public TextView b;
    public TextView c;
    public View d;
    public View e;
    public HSImageView f;
    public ProgressBar g;
    public View h;
    public MarqueeTextView i;
    public HSImageView j;
    public Episode o;
    public C1677206al k = new C1677206al();
    public final CompositeDisposable l = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public final int f1211m = 32;
    public long n = -1;
    public final AObjectS143S0100000_3 p = new AObjectS143S0100000_3(this, 78);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40bf;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        MarqueeTextView marqueeTextView = this.i;
        if (marqueeTextView != null) {
            marqueeTextView.cancelAnimation();
        }
        this.l.clear();
    }

    public final void Ig() {
        TextView textView = this.c;
        ProgressBar progressBar = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsAnchorFollow");
            textView = null;
        }
        textView.setVisibility(0);
        ProgressBar progressBar2 = this.g;
        if (progressBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowProgress");
        } else {
            progressBar = progressBar2;
        }
        progressBar.setVisibility(8);
    }

    public final void Jg() {
        View view = this.d;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowContainer");
            view = null;
        }
        view.setVisibility(8);
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowedContainer");
        } else {
            view2 = view3;
        }
        UtilityKotlinExtentionsKt.LJIIIZ(view2);
    }

    public final void Kg() {
        View view = this.d;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowContainer");
            view = null;
        }
        view.setVisibility(0);
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowedContainer");
        } else {
            view2 = view3;
        }
        UtilityKotlinExtentionsKt.LJII(view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0254  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r14) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1696006dn.onLoad(java.lang.Object[]):void");
    }
}
