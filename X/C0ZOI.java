package X;

import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOI, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZOI extends LivePreviewLabelWidget {
    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.Wh();
        C0ZVG c0zvg = (C0ZVG) Nh(C0ZVG.class);
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 445), 217))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget
    public final void Ci(boolean z) {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation != 1 && rotation != 3) {
                super.Ci(z);
                return;
            }
            ViewGroup viewGroup = this.containerView;
            if (viewGroup == null) {
                return;
            }
            viewGroup.setVisibility(8);
            return;
        }
        super.Ci(z);
    }
}
