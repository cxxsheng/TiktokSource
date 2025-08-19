package X;

import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649270PRy {
    public final LifecycleOwner LIZ;
    public final InterfaceC649360PSh LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public ImageView LJFF;
    public final CompositeDisposable LJI;

    public final void LIZ(boolean z) {
        int i;
        ImageView imageView = this.LJFF;
        if (imageView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119e97));
            if (z) {
                i = R.string.__res_0x7f118f5b;
            } else {
                i = R.string.__res_0x7f118f5a;
            }
            sb.append(C1621630sBy.LJJIII(i));
            LiveAccessibilityHelper.LIZ(this.LJFF, StringBuilderCache.release(sb));
            if (z) {
                if (this.LIZLLL) {
                    imageView.setBackgroundResource(R.drawable.__res_0x7f086e01);
                } else if (this.LIZJ) {
                    C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView.getContext());
                    c1615680s2NLJIIJJI.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_component_top_bar_origin_open_ic_new.png");
                    c1615680s2NLJIIJJI.LJFF(imageView);
                }
            } else if (this.LIZLLL) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f086e00);
            } else if (this.LIZJ) {
                C1615680s2N c1615680s2NLJIIJJI2 = C1615680s2N.LJIIJJI(imageView.getContext());
                c1615680s2NLJIIJJI2.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_component_top_bar_origin_close_ic_new.png");
                c1615680s2NLJIIJJI2.LJFF(imageView);
            }
        }
        ImageView imageView2 = this.LJFF;
        if (imageView2 != null) {
            imageView2.setSelected(z);
        }
    }

    public C649270PRy(LifecycleOwner lifecycleOwner, InterfaceC649360PSh interfaceC649360PSh, boolean z, boolean z2, String requestPage) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = interfaceC649360PSh;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = requestPage;
        this.LJI = new CompositeDisposable();
    }
}
