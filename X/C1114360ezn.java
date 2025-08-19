package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.marketing.impl.utils.ImageShape;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114360ezn {
    public static final C1114360ezn LIZ = new C1114360ezn();

    public static void LJ(int i, int i2, Context context, RemoteViews remoteViews, int[] iArr) {
        try {
            AppWidgetManager.getInstance(context);
            remoteViews.setImageViewResource(i, i2);
            if (iArr != null) {
                for (int i3 : iArr) {
                    C464620I3t.LJ(i3, remoteViews, null);
                    CrashlyticsWrapper.log(4, "hcx", "下载失败，设置默认图片成功");
                }
            }
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.ut.ima15", "set18dra1", "java/lang/Error", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(final Context context, final int[] iArr, String str, final int i, final int i2, final RemoteViews remoteViews) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        Lighten.load((Object) str).loadBitmap(new ImageLoadListener() { // from class: X.0eyC
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                C1114360ezn c1114360ezn = C1114360ezn.LIZ;
                Context context2 = context;
                int[] iArr2 = iArr;
                int i3 = i;
                int i4 = i2;
                RemoteViews remoteViews2 = remoteViews;
                c1114360ezn.getClass();
                C1114360ezn.LJ(i3, i4, context2, remoteViews2, iArr2);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null) {
                    C1114360ezn c1114360ezn = C1114360ezn.LIZ;
                    Context context2 = context;
                    int[] iArr2 = iArr;
                    int i3 = i;
                    RemoteViews remoteViews2 = remoteViews;
                    c1114360ezn.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(remoteViews2, "remoteViews");
                    try {
                        AppWidgetManager.getInstance(context2);
                        remoteViews2.setImageViewBitmap(i3, bitmap);
                        if (iArr2 != null) {
                            for (int i4 : iArr2) {
                                C464620I3t.LJ(i4, remoteViews2, null);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.ut.ima15", "refsinbitv", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public static Bitmap LIZ(Context context, Bitmap originalBitmap, ImageShape imageShape, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originalBitmap, "originalBitmap");
        Intrinsics.checkNotNullParameter(imageShape, "imageShape");
        float fDip2Px = UIUtils.dip2Px(ApplicationHolder.getApplication(), i);
        float fDip2Px2 = UIUtils.dip2Px(ApplicationHolder.getApplication(), i2);
        try {
            originalBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(originalBitmap, (int) fDip2Px, (int) fDip2Px2, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.ut.ima15", "dracirbit", "java/lang/Exception", ProfileManager.VERSION);
            fDip2Px = originalBitmap.getWidth();
            fDip2Px2 = originalBitmap.getHeight();
        }
        Intrinsics.checkNotNull(originalBitmap);
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fDip2Px, (int) fDip2Px2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(originalBitmap, tileMode, tileMode));
        if (imageShape == ImageShape.CIRCLE) {
            float f = fDip2Px / 2;
            canvas.drawCircle(f, f, f, paint);
        } else if (imageShape == ImageShape.ROUNDRECTANGLE) {
            RectF rectF = new RectF(0.0f, 0.0f, fDip2Px, fDip2Px2);
            float f2 = i3;
            canvas.drawRoundRect(rectF, UIUtils.dip2Px(ApplicationHolder.getApplication(), f2), UIUtils.dip2Px(ApplicationHolder.getApplication(), f2), paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static void LIZJ(Context context, int[] iArr, String str, int i, int i2, int i3, int i4, RemoteViews remoteViews) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        LIZIZ(context, iArr, str, i, i2, i2, i3, i4, remoteViews);
    }

    public static void LIZIZ(final Context context, final int[] iArr, String str, final int i, final int i2, final int i3, final int i4, final int i5, final RemoteViews remoteViews) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteViews, "remoteViews");
        Lighten.load((Object) str).loadBitmap(new ImageLoadListener() { // from class: X.0eyB
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("下载失败 ");
                sb.append(th);
                CrashlyticsWrapper.log(4, "hcx", StringBuilderCache.release(sb));
                C1114360ezn c1114360ezn = C1114360ezn.LIZ;
                Context context2 = context;
                int[] iArr2 = iArr;
                int i6 = i;
                int i7 = i5;
                RemoteViews remoteViews2 = remoteViews;
                c1114360ezn.getClass();
                C1114360ezn.LJ(i6, i7, context2, remoteViews2, iArr2);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                if (bitmap != null) {
                    C1114360ezn c1114360ezn = C1114360ezn.LIZ;
                    Context context2 = context;
                    int[] iArr2 = iArr;
                    int i6 = i;
                    int i7 = i2;
                    int i8 = i3;
                    int i9 = i4;
                    RemoteViews remoteViews2 = remoteViews;
                    c1114360ezn.getClass();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(remoteViews2, "remoteViews");
                    try {
                        AppWidgetManager.getInstance(context2);
                        remoteViews2.setImageViewBitmap(i6, C1114360ezn.LIZ(context2, bitmap, ImageShape.ROUNDRECTANGLE, i7, i8, i9));
                        if (iArr2 != null) {
                            for (int i10 : iArr2) {
                                C464620I3t.LJ(i10, remoteViews2, null);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.ut.ima15", "refsinbitv", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
