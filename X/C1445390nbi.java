package X;

import Y.AObjectS167S0100000_30;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445390nbi extends LiveWidget {
    public final CategoryScene a;
    public DialogFragment b;
    public final Lazy c;
    public final Lazy d;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a221";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PreviewCategoryViewModel Ig() {
        return (PreviewCategoryViewModel) this.c.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Ig().bl1().observe(this, new AObjectS167S0100000_30(this, 15));
        Ig().Yk1().observe(this, new AObjectS167S0100000_30(this, 16));
        ((LiveData) Ig().p.getValue()).observe(this, new AObjectS167S0100000_30(this, 17));
        ((C1445340nbd) this.d.getValue()).LIZIZ(CategoryScene.GAME);
        ((C1445340nbd) this.d.getValue()).LJ(null);
    }

    public C1445390nbi(CategoryScene mCategoryScene, PreviewCategoryDialog previewCategoryDialog) {
        Intrinsics.checkNotNullParameter(mCategoryScene, "mCategoryScene");
        this.a = mCategoryScene;
        this.b = previewCategoryDialog;
        this.c = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 37));
        this.d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 107));
    }
}
