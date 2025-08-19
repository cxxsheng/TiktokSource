package X;

import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772260w6v implements InterfaceC1772680w7b {
    public final FragmentActivity LIZ;
    public final ImageView LIZIZ;
    public final ITopNavigationBarViewModel LIZJ;

    @Override // X.InterfaceC1772680w7b
    public final void LIZ() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void onAttachedToWindow() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void onDetachedFromWindow() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void hide() {
        ImageView imageView = this.LIZIZ;
        if (imageView != null) {
            C1772870w7u.LIZLLL(imageView);
        }
    }

    @Override // X.InterfaceC1772680w7b
    public final boolean LIZJ(NowSourceType nowSourceType) {
        return CollectionsKt___CollectionsKt.contains(C1772100w6f.LIZJ, nowSourceType);
    }

    @Override // X.InterfaceC1772680w7b
    public final void LIZIZ(NowSourceType nowSourceType) {
        ITopNavigationBarViewModel iTopNavigationBarViewModel;
        List<NowSourceType> list = C1772100w6f.LIZJ;
        if (CollectionsKt___CollectionsKt.contains(list, nowSourceType)) {
            ImageView imageView = this.LIZIZ;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08292f);
                imageView.setContentDescription(this.LIZ.getString(R.string.__res_0x7f112395));
                imageView.setVisibility(0);
            }
            if (CollectionsKt___CollectionsKt.contains(list, nowSourceType)) {
                ITopNavigationBarViewModel iTopNavigationBarViewModel2 = this.LIZJ;
                if ((iTopNavigationBarViewModel2 == null || iTopNavigationBarViewModel2.getOnCameraTopRightBtnClick() == null) && (iTopNavigationBarViewModel = this.LIZJ) != null) {
                    iTopNavigationBarViewModel.setOnCameraTopRightBtnClick(new ALambdaS919S0100000_35(this, 44));
                    return;
                }
                return;
            }
            return;
        }
        hide();
    }

    public C1772260w6v(FragmentActivity activity, ImageView imageView, C1771650w5w c1771650w5w) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = imageView;
        this.LIZJ = c1771650w5w;
    }
}
