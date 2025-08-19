package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tc21.picture.LayoutStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XDU {
    public final View LIZ;
    public ImageView LIZIZ;
    public ImageView LIZJ;
    public ImageView LIZLLL;
    public DmtTextView LJ;
    public DmtTextView LJFF;
    public LinearLayout LJI;
    public ImageView LJII;
    public DmtTextView LJIIIIZZ;
    public DmtTextView LJIIIZ;
    public DmtTextView LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public String LJIILLIIL;

    public final View LIZ() {
        View view = this.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        view.measure(View.MeasureSpec.makeMeasureSpec(C1102804Cx.LIZ(appContextManager.getApplicationContext(), 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(C1102804Cx.LIZ(appContextManager.getApplicationContext(), 667.0f), 1073741824));
        View view2 = this.LIZ;
        view2.layout(0, 0, view2.getMeasuredWidth(), this.LIZ.getMeasuredHeight());
        return this.LIZ;
    }

    public C0XDU(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        View viewInflate = LayoutInflater.from(mContext.getApplicationContext()).inflate(R.layout.__res_0x7f0d33a0, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZ = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jdt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jvt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ni0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_l_res_0x7f0abdf9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJFF = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJII = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pjo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJI = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ec_res_0x7f0ab8b9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIIIZZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ed_res_0x7f0ab8ba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIIIZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ee_res_0x7f0ab8bb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIIJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
    }

    public final void LIZIZ(C0XDT c0xdt, String str) {
        this.LJIILL = true;
        c0xdt.onFail();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePictureDialog, ");
        sb.append(str);
        sb.append(" download fail");
        CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(LayoutStyle layoutStyle, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 3;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        layoutParams2.leftMargin = C1102804Cx.LIZ(appContextManager.getApplicationContext(), layoutStyle.getLeft());
        layoutParams2.topMargin = C1102804Cx.LIZ(appContextManager.getApplicationContext(), layoutStyle.getTop());
        int i = 0;
        if (layoutStyle.getWidth() != 0.0f) {
            layoutParams2.width = C1102804Cx.LIZ(appContextManager.getApplicationContext(), layoutStyle.getWidth());
        }
        if (layoutStyle.getHeight() != 0.0f) {
            layoutParams2.height = C1102804Cx.LIZ(appContextManager.getApplicationContext(), layoutStyle.getHeight());
        }
        if (layoutStyle.getHidden()) {
            i = 4;
        }
        view.setVisibility(i);
    }

    public final void LIZJ(String str, final ImageView imageView, final String str2, final C20713415uj c20713415uj) {
        Lighten.load(str).loadBitmap(new DummyImageLoadListener() { // from class: X.0XDS
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                C0XDU c0xdu = this.a;
                if (c0xdu.LJIILL) {
                    return;
                }
                c0xdu.LIZIZ(c20713415uj, str2);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C0XDU c0xdu = this.a;
                if (c0xdu.LJIILL) {
                    return;
                }
                if (bitmap == null) {
                    c0xdu.LIZIZ(c20713415uj, str2);
                    return;
                }
                String str3 = str2;
                switch (str3.hashCode()) {
                    case -1405959847:
                        if (str3.equals("avatar")) {
                            c0xdu.LJIIL = true;
                            break;
                        }
                        break;
                    case -1332194002:
                        if (str3.equals("background")) {
                            c0xdu.LJIIJJI = true;
                            break;
                        }
                        break;
                    case -951532658:
                        if (str3.equals("qrcode")) {
                            c0xdu.LJIILIIL = true;
                            break;
                        }
                        break;
                    case 3327403:
                        str3.equals("logo");
                        break;
                }
                if (Intrinsics.areEqual(str2, "avatar")) {
                    RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(AppContextManager.INSTANCE.getApplicationContext().getResources(), bitmap);
                    roundedBitmapDrawableCreate.LJIIJ = true;
                    roundedBitmapDrawableCreate.LJIIIZ = true;
                    roundedBitmapDrawableCreate.LJI = Math.min(roundedBitmapDrawableCreate.LJIIL, roundedBitmapDrawableCreate.LJIIJJI) / 2;
                    roundedBitmapDrawableCreate.LIZLLL.setShader(roundedBitmapDrawableCreate.LJ);
                    roundedBitmapDrawableCreate.invalidateSelf();
                    Intrinsics.checkNotNull(roundedBitmapDrawableCreate);
                    Bitmap bitmapLJ = C2293861Ejl.LJ(roundedBitmapDrawableCreate);
                    if (bitmapLJ != null) {
                        ImageView imageView2 = imageView;
                        C0XDU c0xdu2 = this.a;
                        imageView2.setImageBitmap(bitmapLJ);
                        c0xdu2.LJIIL = true;
                    }
                    C0XDU c0xdu3 = this.a;
                    if (!c0xdu3.LJIIL) {
                        c0xdu3.LIZIZ(c20713415uj, str2);
                        return;
                    }
                } else {
                    imageView.setImageBitmap(bitmap);
                }
                C0XDU c0xdu4 = this.a;
                synchronized (c0xdu4) {
                    if (c0xdu4.LJIIJJI && c0xdu4.LJIIL && c0xdu4.LJIILIIL && !c0xdu4.LJIILJJIL) {
                        c0xdu4.LJIILJJIL = true;
                        c20713415uj.onSuccess();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SharePictureDialog, ");
                sb.append(str2);
                sb.append(" download success");
                CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
            }
        });
    }
}
