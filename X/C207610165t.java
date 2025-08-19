package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.photodraweeview.PhotoDraweeView;
import com.bytedance.photodraweeview.transition.TransitionLayout;
import com.bytedance.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.gallery.AdTransitionPhotoDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207610165t extends TransitionViewHolder {
    public final PhotoDraweeView a;
    public final DmtLoadingLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207610165t(View itemView) {
        TransitionLayout transitionLayout;
        AdTransitionPhotoDraweeView adTransitionPhotoDraweeViewH2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View view = this.itemView;
        if ((view instanceof TransitionLayout) && (transitionLayout = (TransitionLayout) view) != null && (adTransitionPhotoDraweeViewH2 = h2(transitionLayout)) != null) {
            adTransitionPhotoDraweeViewH2.setHorizontalNestedScrollEnabled(true);
            transitionLayout.setDelegateDragTransitionView(adTransitionPhotoDraweeViewH2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_j_res_0x7f0a65fd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (PhotoDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public static AdTransitionPhotoDraweeView h2(View view) {
        if (view instanceof AdTransitionPhotoDraweeView) {
            return (AdTransitionPhotoDraweeView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                AdTransitionPhotoDraweeView adTransitionPhotoDraweeViewH2 = h2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (adTransitionPhotoDraweeViewH2 != null) {
                    return adTransitionPhotoDraweeViewH2;
                }
            }
            return null;
        }
        return null;
    }
}
