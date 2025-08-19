package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.anchorv3.compat.VideoZoomableToggleBottomSheetFragment;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.containers.ProductDetailHalfFragment;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.api.IVideoZoomController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333940CwH {
    /* JADX WARN: Multi-variable type inference failed */
    public static VideoZoomableToggleBottomSheetFragment LIZ(Activity activity, AnchorV4Param param, IVideoZoomController iVideoZoomController, Function0 function0) {
        AnchorV4Fragment anchorV4Fragment;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(param, "param");
        if (C334320Cwt.LIZ) {
            ProductDetailHalfFragment productDetailHalfFragment = new ProductDetailHalfFragment();
            productDetailHalfFragment.setWrapperActivityCallback(function0);
            anchorV4Fragment = productDetailHalfFragment;
        } else {
            AnchorV4Fragment anchorV4Fragment2 = new AnchorV4Fragment();
            anchorV4Fragment2.setWrapperActivityCallback(function0);
            anchorV4Fragment = anchorV4Fragment2;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("param_key", param);
        anchorV4Fragment.setArguments(bundle);
        anchorV4Fragment.setVideoZoomController(iVideoZoomController);
        FragmentManager supportFragmentManager = null;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        anchorV4Fragment.showFragment(activity, supportFragmentManager);
        return anchorV4Fragment;
    }
}
