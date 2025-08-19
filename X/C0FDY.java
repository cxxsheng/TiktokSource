package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.RelationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FDY extends AbstractC1832310xfm<C0FDY, ConstraintLayout.LayoutParams> {
    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832310xfm
    public final RelationType LJJIJLIJ() {
        return RelationType.INDEPENDENT;
    }

    @Override // X.AbstractC1832310xfm
    public final ViewGroup.MarginLayoutParams LJJIJL() {
        return new ConstraintLayout.LayoutParams(-2, -2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ViewGroup.LayoutParams(-1, -1));
        return constraintLayout;
    }
}
