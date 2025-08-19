package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1219750hjm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1219730hjk a;
    public final /* synthetic */ C1219760hjn b;

    public RunnableC1219750hjm(C1219730hjk c1219730hjk, C1219760hjn c1219760hjn) {
        this.a = c1219730hjk;
        this.b = c1219760hjn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf;
        int i;
        C1219730hjk c1219730hjk = this.a;
        C1219760hjn c1219760hjn = this.b;
        c1219730hjk.getClass();
        try {
            int i2 = c1219760hjn.LIZJ;
            int i3 = c1219760hjn.LIZ;
            if (i2 >= i3) {
                if (i2 == i3 && c1219760hjn.LIZIZ > 1) {
                    int i4 = (int) (c1219760hjn.LJII * c1219760hjn.LJIIIIZZ);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c1219760hjn.LJI, i4, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    if (c1219730hjk.LIZ.LIZJ) {
                        c1219730hjk.LIZ(canvas, c1219760hjn.LJIIIIZZ);
                    } else {
                        BulletContainerView bulletContainerView = c1219730hjk.LJFF;
                        if (bulletContainerView != null) {
                            bulletContainerView.draw(canvas);
                        }
                    }
                    long j = c1219760hjn.LJIIIZ;
                    if (j > 0) {
                        if (c1219760hjn.LIZIZ + j >= i4) {
                            i = 0;
                        } else {
                            i = (int) ((i4 - r14) - j);
                        }
                    } else {
                        i = i4 - c1219760hjn.LIZIZ;
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, i + 1, c1219760hjn.LJI, c1219760hjn.LIZIZ - 1);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                    c1219760hjn.LJ.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 0.0f, (c1219760hjn.LIZLLL * c1219760hjn.LJIIIIZZ) + 0.05f, (Paint) null);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.recycle();
                }
            } else {
                int i5 = (int) (c1219760hjn.LJII * c1219760hjn.LJIIIIZZ);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c1219760hjn.LJI, i5, Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" drawBitmap:containerViewHeight=");
                BulletContainerView bulletContainerView2 = c1219730hjk.LJFF;
                if (bulletContainerView2 != null) {
                    numValueOf = Integer.valueOf(bulletContainerView2.getHeight());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" bitMapHeight = ");
                sb.append(i5);
                StringBuilderCache.release(sb);
                if (c1219730hjk.LIZ.LIZJ) {
                    c1219730hjk.LIZ(canvas2, c1219760hjn.LJIIIIZZ);
                } else {
                    BulletContainerView bulletContainerView3 = c1219730hjk.LJFF;
                    if (bulletContainerView3 != null) {
                        bulletContainerView3.draw(canvas2);
                    }
                }
                c1219760hjn.LJ.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3, 0.0f, c1219760hjn.LIZLLL * c1219760hjn.LJIIIIZZ, (Paint) null);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap3.recycle();
            }
            int i6 = c1219760hjn.LIZJ;
            int i7 = c1219760hjn.LIZ;
            if (i6 >= i7) {
                c1219730hjk.LIZLLL(0, c1219760hjn.LJFF);
                return;
            }
            if (i6 == i7 - 1 && c1219760hjn.LIZIZ == 0) {
                c1219730hjk.LIZLLL(0, c1219760hjn.LJFF);
                return;
            }
            int i8 = c1219760hjn.LIZLLL;
            int i9 = c1219760hjn.LJII;
            C1219760hjn c1219760hjn2 = new C1219760hjn(i7, c1219760hjn.LIZIZ, i6 + 1, i8 + i9, c1219760hjn.LJ, c1219760hjn.LJFF, c1219760hjn.LJI, i9, c1219760hjn.LJIIIIZZ, c1219760hjn.LJIIIZ);
            SSWebView sSWebView = c1219730hjk.LJIIIIZZ;
            if (sSWebView != null) {
                sSWebView.scrollTo(0, c1219760hjn2.LIZLLL);
            }
            ThreadUtils.LIZJ(C206500k8.LIZ, new RunnableC1219750hjm(c1219730hjk, c1219760hjn2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.scr.sea81", "drabit", "java/lang/Exception", ProfileManager.VERSION);
            c1219730hjk.LIZLLL(10, null);
        }
    }
}
