package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1755260vfV extends AbstractC1832310xfm<C1755260vfV, LinearLayout.LayoutParams> {
    public final int u = 1;

    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832310xfm
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public LinearLayout.LayoutParams LJJIJL() {
        if (this.u == 1) {
            return new LinearLayout.LayoutParams(-1, -2);
        }
        return new LinearLayout.LayoutParams(-2, -2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(this.u);
        return linearLayout;
    }
}
