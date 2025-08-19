package X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.SearchScanCameraPopEntranceConfig;
import com.ss.android.ugc.aweme.view.RoundedImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684600QmV extends RecyclerView.ViewHolder implements ByteXGenericLifecycleObserver {
    public final View a;
    public final RoundedImageView b;
    public final TextView c;
    public Bitmap d;
    public final Integer e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            clear();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void clear() {
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C684600QmV(View itemView) {
        Integer numValueOf;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kdz);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lh__res_0x7f0a4e1b);
        C684590QmU c684590QmU = (C684590QmU) SearchScanCameraPopEntranceConfig.LIZ.getValue();
        if (c684590QmU != null) {
            numValueOf = Integer.valueOf(c684590QmU.LIZLLL());
        } else {
            numValueOf = null;
        }
        this.e = numValueOf;
    }
}
