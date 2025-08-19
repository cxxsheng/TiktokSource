package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0SpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737340SpN {
    public ImageView LIZ;

    public final void LIZ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        ImageView imageView = new ImageView(viewGroup.getContext());
        this.LIZ = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f08264a);
        ImageView imageView2 = this.LIZ;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        viewGroup.addView(this.LIZ, new FrameLayout.LayoutParams(-2, -2));
    }
}
