package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0gPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168970gPs extends ViewModel {
    public int a = 2;

    public final void Yk1(final SmartImageView bgHeaderImage, TextView textView, ImageView imageView, C1170640gSZ cacheSkin, C1170640gSZ c1170640gSZ, FragmentActivity fragmentActivity, int i, InterfaceC1164140gI5 interfaceC1164140gI5) {
        boolean z;
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(bgHeaderImage, "bgHeaderImage");
        Intrinsics.checkNotNullParameter(cacheSkin, "cacheSkin");
        if (fragmentActivity == null) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        String strLIZIZ = cacheSkin.LIZIZ();
        int iLJ = cacheSkin.LJ();
        if (c1170640gSZ != null && !Intrinsics.areEqual(c1170640gSZ.LIZLLL(), cacheSkin.LIZLLL())) {
            strLIZIZ = c1170640gSZ.LIZIZ();
            iLJ = c1170640gSZ.LJ();
            cacheSkin = c1170640gSZ;
        }
        if (interfaceC1164140gI5 != null) {
            interfaceC1164140gI5.LIZIZ(cacheSkin.LIZLLL(), cacheSkin.LIZLLL);
        }
        this.a = iLJ;
        if (iLJ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (textView != null) {
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.white);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.TextPrimary);
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        if (imageView != null) {
            if (z) {
                drawable = C1170870gSw.LIZLLL(fragmentActivity, R.drawable.__res_0x7f085615);
            } else {
                drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f085615);
            }
            imageView.setImageDrawable(drawable);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivity);
        immersionBarWith.statusBarDarkFont(!z);
        immersionBarWith.init();
        final int screenWidth = UIUtils.getScreenWidth(fragmentActivity);
        final ViewGroup.LayoutParams layoutParams = bgHeaderImage.getLayoutParams();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
        lightenImageRequestBuilderLoad.LIZLLL = fragmentActivity;
        lightenImageRequestBuilderLoad.into(bgHeaderImage);
        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F4F4"));
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.08bt
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.height = intRef.element;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bgHeaderImage, layoutParams2);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (imageInfo != null) {
                    float height = imageInfo.getHeight();
                    float width = imageInfo.getWidth();
                    if (height > 0.0f && width > 0.0f) {
                        intRef.element = (int) RangesKt___RangesKt.coerceAtLeast((height / width) * screenWidth, r1.element);
                    }
                }
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.height = intRef.element;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bgHeaderImage, layoutParams2);
            }
        });
    }
}
