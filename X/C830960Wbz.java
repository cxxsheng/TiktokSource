package X;

import android.widget.TextView;
import com.bytedance.live.photoviewer.game.PhotoViewerDialogActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830960Wbz {
    public final /* synthetic */ PhotoViewerDialogActivity LIZ;

    public C830960Wbz(PhotoViewerDialogActivity photoViewerDialogActivity) {
        this.LIZ = photoViewerDialogActivity;
    }

    public final void LIZ(int i) {
        if (i != -1) {
            PhotoViewerDialogActivity photoViewerDialogActivity = this.LIZ;
            if (i <= photoViewerDialogActivity.k - 1) {
                photoViewerDialogActivity.setPosition(i);
                AbstractC831000Wc3<?> abstractC831000Wc3 = this.LIZ.f7894m;
                if (abstractC831000Wc3 != null && abstractC831000Wc3.getItemViewType(i) == 2) {
                    TextView textView = this.LIZ.f;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                    }
                    textView.setVisibility(0);
                    TextView textView2 = this.LIZ.g;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTvPosition");
                    }
                    textView2.setVisibility(8);
                    return;
                }
                TextView textView3 = this.LIZ.f;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                }
                textView3.setVisibility(8);
                TextView textView4 = this.LIZ.g;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPosition");
                }
                textView4.setVisibility(0);
            }
        }
    }
}
