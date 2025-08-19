package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857780yKr extends ExViewStub {
    public LinearLayout a;
    public ImageView b;
    public TextView c;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1c14;
    }

    public final void LJ() {
        ImageView imageView = this.b;
        if (imageView != null) {
            C1707880uR5.LIZLLL(imageView);
        }
        TextView textView = this.c;
        if (textView != null) {
            C1707880uR5.LIZLLL(textView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857780yKr(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final View getReuseView(Context context) {
        String strLJII;
        Activity activity;
        if (context == null || (strLJII = C1857940yL7.LJ.LJII(R.layout.__res_0x7f0d1c14)) == null || !(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return C1865870yXu.LIZ(activity, R.layout.__res_0x7f0d1c14, strLJII);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.m_0_res_0x7f0a5900);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.h4__res_0x7f0a382f);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.h4_);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [X.0yKs] */
    public final void LJI(Context context, FastMediaState fastMediaState) {
        LJ();
        LIZLLL(context, C1853240yDX.LIZ(48, context), C1853240yDX.LIZ(40, context), C1853240yDX.LIZ(8, context), 0);
        LIZJ(this, C1853240yDX.LIZ(40, context), C1853240yDX.LIZ(40, context), C1853240yDX.LIZ(8, context), fastMediaState.LIZJ, 0, null, new BaseControllerListener<ImageInfo>() { // from class: X.0yKs
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                ImageView imageView = this.LIZ.b;
                if (imageView != null) {
                    imageView.setBackgroundResource(R.drawable.im_session_list_play_btn_bg);
                }
            }
        }, 80);
    }

    public final void LJFF(Context context, FastMediaState fastMediaState, String description) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fastMediaState, "fastMediaState");
        Intrinsics.checkNotNullParameter(description, "description");
        LJ();
        LJI(context, fastMediaState);
        ImageView imageView = this.b;
        if (imageView != null) {
            C1435805cv.LIZIZ(imageView, C1857740yKn.LIZ(description));
        }
    }

    public final void LIZLLL(Context context, int i, int i2, int i3, int i4) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        if (IMMsgTabUIOptExp.LIZ()) {
            i3 = 0;
        }
        layoutParams.setMarginEnd(i3);
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        }
        if (i4 != 0) {
            LinearLayout linearLayout2 = this.a;
            if (linearLayout2 != null) {
                linearLayout2.setBackground(ContextCompat.getDrawable(context, i4));
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.a;
        if (linearLayout3 == null) {
            return;
        }
        linearLayout3.setBackground(null);
    }

    public static void LIZJ(C1857780yKr c1857780yKr, int i, int i2, int i3, String str, int i4, String str2, C1857790yKs c1857790yKs, int i5) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if ((i5 & 1) != 0) {
            i = -2;
        }
        if ((i5 & 2) != 0) {
            i2 = -2;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            str = null;
        }
        if ((i5 & 16) != 0) {
            i4 = 0;
        }
        if ((i5 & 64) != 0) {
            str2 = null;
        }
        if ((i5 & 128) != 0) {
            c1857790yKs = null;
        }
        ImageView imageView = c1857780yKr.b;
        if (imageView != null) {
            C1707880uR5.LJFF(imageView);
        }
        ImageView imageView2 = c1857780yKr.b;
        if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
            layoutParams2.width = i;
        }
        ImageView imageView3 = c1857780yKr.b;
        if (imageView3 != null && (layoutParams = imageView3.getLayoutParams()) != null) {
            layoutParams.height = i2;
        }
        ImageView imageView4 = c1857780yKr.b;
        if (imageView4 != null) {
            imageView4.setPadding(i3, i3, i3, i3);
        }
        ImageView imageView5 = c1857780yKr.b;
        if (imageView5 != null) {
            imageView5.setBackgroundResource(0);
        }
        if (str != null) {
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(c1857780yKr.b);
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setCallerId("interactive_vh");
            frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
            frescoLoadParams.setFrescoDisplayListener(c1857790yKs);
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else if (i4 != 0) {
            ImageView imageView6 = c1857780yKr.b;
            if (imageView6 != null) {
                imageView6.setImageResource(i4);
            }
        } else {
            ImageView imageView7 = c1857780yKr.b;
            if (imageView7 != null) {
                imageView7.setImageResource(0);
            }
        }
        if (str2 != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                ImageView imageView8 = c1857780yKr.b;
                if (imageView8 != null) {
                    imageView8.setFocusable(1);
                }
                ImageView imageView9 = c1857780yKr.b;
                if (imageView9 != null) {
                    imageView9.setFocusableInTouchMode(true);
                }
            }
            C1435805cv.LIZJ(c1857780yKr.b, str2);
        }
    }
}
