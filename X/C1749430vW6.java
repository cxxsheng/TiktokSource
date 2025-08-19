package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1749430vW6 extends C1755260vfV {
    @Override // X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1749430vW6() {
    }

    @Override // X.C1755260vfV, X.AbstractC1832310xfm
    public final /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams LJJIJL() {
        return LJJIJL();
    }

    @Override // X.C1755260vfV
    /* renamed from: LJJJ */
    public final LinearLayout.LayoutParams LJJIJL() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    public C1749430vW6(int i) {
    }

    @Override // X.C1755260vfV, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d16f6, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
