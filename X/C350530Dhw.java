package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.buynow.container.BuyNowHalfScreenDialogFragment;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dhw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350530Dhw {
    public static void LIZ(Context context, String sessionId, Uri uri, Float f, BuyNowOrderSchema buyNowOrderSchema, float f2, String str) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        BuyNowLog.LIZLLL("BuyNowHalfScreenDialogFragment", "launch half screen");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            BuyNowHalfScreenDialogFragment buyNowHalfScreenDialogFragment = new BuyNowHalfScreenDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("PrefetchSessionId", sessionId);
            bundle.putParcelable("Schema", uri);
            bundle.putParcelable("OrderSchema", buyNowOrderSchema);
            bundle.putFloat("HeightPercent", f2);
            bundle.putString("source_btm_token", str);
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            bundle.putFloat("MaskAlpha", fFloatValue);
            buyNowHalfScreenDialogFragment.setArguments(bundle);
            buyNowHalfScreenDialogFragment.show(supportFragmentManager, "BuyNowHalfScreenDialog");
        }
    }

    public static void LIZIZ(C350530Dhw c350530Dhw, Context context, UltimateBuyParams ultimateBuyParams, String sessionId, UltimateBuyStyleParams ultimateBuyStyleParams, C349770Dgi c349770Dgi, String str, Uri uri, BuyNowOrderSchema buyNowOrderSchema, int i, int i2) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        float heightPercent;
        float fFloatValue;
        Float maskAlpha;
        if ((i2 & 2) != 0) {
            ultimateBuyParams = null;
        }
        if ((i2 & 128) != 0) {
            buyNowOrderSchema = null;
        }
        if ((i2 & 256) != 0) {
            i = 0;
        }
        c350530Dhw.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        BuyNowLog.LIZLLL("BuyNowHalfScreenDialogFragment", "launch half screen sku_buynow");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            BuyNowHalfScreenDialogFragment buyNowHalfScreenDialogFragment = new BuyNowHalfScreenDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("PrefetchSessionId", sessionId);
            bundle.putString("source_btm_token", str);
            if (ultimateBuyStyleParams != null) {
                heightPercent = ultimateBuyStyleParams.getHeightPercent();
            } else {
                heightPercent = 73.0f;
            }
            bundle.putFloat("HeightPercent", heightPercent / 100.0f);
            if (ultimateBuyStyleParams != null && (maskAlpha = ultimateBuyStyleParams.getMaskAlpha()) != null) {
                fFloatValue = maskAlpha.floatValue();
            } else {
                fFloatValue = 0.5f;
            }
            bundle.putFloat("MaskAlpha", fFloatValue);
            bundle.putSerializable("ultimate_buy_params", ultimateBuyParams);
            bundle.putParcelable("Schema", uri);
            bundle.putParcelable("OrderSchema", buyNowOrderSchema);
            bundle.putInt("ultimate_buy_ab", i);
            buyNowHalfScreenDialogFragment.setArguments(bundle);
            buyNowHalfScreenDialogFragment.setUltimatePanelAction(c349770Dgi);
            buyNowHalfScreenDialogFragment.show(supportFragmentManager, "BuyNowHalfScreenDialog");
        }
    }
}
