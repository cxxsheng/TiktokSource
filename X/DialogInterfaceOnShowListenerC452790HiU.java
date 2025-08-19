package X;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.HwTSysActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;

/* renamed from: X.0HiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnShowListenerC452790HiU implements DialogInterface.OnShowListener {
    public final /* synthetic */ Window a;
    public final /* synthetic */ HwTSysActivity b;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0HiL
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[showSysDialog]onPreDraw time cost:");
                sb.append(System.currentTimeMillis() - this.b.b.b);
                sb.append(" mNeedDismissAppDialog:");
                sb.append(this.b.b.i);
                C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb));
                View view = this.b.b.o.LJ;
                if (view != null && view.getWidth() != this.b.b.o.LIZ.getWidth()) {
                    int width = this.b.b.o.LIZ.getWidth();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[showSysDialog]adjust bottomEmptySubView to:");
                    sb2.append(width);
                    C0HZA.LIZIZ("HwTSysActivity", StringBuilderCache.release(sb2));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(this.b.b.o.LJIILLIIL);
                    gradientDrawable.setBounds(0, 0, width, this.b.b.h.getHeight());
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, this.b.b.h.getHeight(), Bitmap.Config.ARGB_8888);
                    gradientDrawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    HwTSysActivity hwTSysActivity = this.b.b;
                    hwTSysActivity.h = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    hwTSysActivity.r.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
                HwTSysActivity hwTSysActivity2 = this.b.b;
                if (hwTSysActivity2.i) {
                    hwTSysActivity2.LIZLLL();
                } else {
                    hwTSysActivity2.i = true;
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
    }

    public DialogInterfaceOnShowListenerC452790HiU(HwTSysActivity hwTSysActivity, Window window) {
        this.b = hwTSysActivity;
        this.a = window;
    }
}
