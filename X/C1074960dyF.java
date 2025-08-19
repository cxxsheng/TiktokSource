package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.BasePhotosVH;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074960dyF {
    public final /* synthetic */ BasePhotosVH LIZ;

    public final View LIZ() {
        return LIZLLL(R.id.iv_avatar);
    }

    public final View LIZIZ() {
        return LIZLLL(R.id.ch8);
    }

    public final View LIZJ() {
        return LIZLLL(R.id._39u_res_0x7f0ac401);
    }

    public C1074960dyF(BasePhotosVH basePhotosVH) {
        this.LIZ = basePhotosVH;
    }

    public final <T extends View> T LIZLLL(int i) {
        T t2 = (T) this.LIZ.h2(i);
        if (t2 == null) {
            LifecycleOwner lifecycleOwner = this.LIZ.i;
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((Fragment) lifecycleOwner).requireView(), i);
        }
        return t2;
    }
}
