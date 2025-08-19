package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting;

import X.C12M5;
import X.C1471950oIY;
import X.C1474120oM3;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C1637570sbg;
import X.C2555409t7;
import X.C268930AZc;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.IOUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.GetIconBackgroundApi;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S1300000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS942S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class TextPosterHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(ProductInfo productInfo) {
        boolean z;
        String str;
        String str2;
        if (productInfo != null && (str2 = productInfo.a) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (!z || productInfo == null || (str = productInfo.b) == null || !(true ^ StringsKt__StringsKt.isBlank(str))) {
            return null;
        }
        return str;
    }

    public static void LIZLLL(TextView textView, int i, int i2, int i3, float[] fArr) {
        for (float f : fArr) {
            textView.setTextSize(f);
            textView.forceLayout();
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
            if (textView.getLineCount() <= i) {
                return;
            }
        }
    }

    public static Disposable LIZJ(Context context, String appId, String title, Function1 onSuccess, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (title.length() == 0) {
            if (function1 != null) {
                function1.invoke(new Throwable("title is empty"));
                return null;
            }
            return null;
        }
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<C2555409t7>> iconBackground = ((GetIconBackgroundApi) C1474120oM3.LIZ().LIZ(GetIconBackgroundApi.class)).getIconBackground(appId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return iconBackground.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS39S1300000_5(context, (Context) title, (String) onSuccess, (Function1<? super String, Unit>) function1, (Function1<? super Throwable, Unit>) 0), 391), new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 73), 391));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Integer] */
    public static Disposable LIZIZ(Context context, String str, String title, String str2, Function1 onSuccess, Function1 function1) {
        boolean z;
        Integer numValueOf;
        Integer num;
        Typeface duxFontSync;
        FileOutputStream fileOutputStream;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        String titleColor = str2;
        String backgroundColor = str;
        String strValueOf = "c.b.a.l.o.im.min6.exp8.tex28";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (title.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (function1 != null) {
                function1.invoke(new Throwable("title is empty"));
            }
            return null;
        }
        try {
            if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(backgroundColor) || backgroundColor == null) {
                backgroundColor = "#E4E4E4";
            }
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.tex28", "gtepos2ur", "java/lang/Exception", ProfileManager.VERSION);
            numValueOf = null;
        }
        try {
            if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(titleColor) || titleColor == null) {
                titleColor = "#262626";
            }
            strValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(titleColor));
            num = strValueOf;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, strValueOf, "gtepos2ur", "java/lang/Exception", ProfileManager.VERSION);
            num = null;
        }
        if (numValueOf != null && num != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(110);
            int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(110);
            int iIntValue = numValueOf.intValue();
            int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(98);
            int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(78);
            int iIntValue2 = num.intValue();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLJIIJ, iLJIIJ2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawColor(iIntValue);
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08436e);
            if (drawable != null) {
                drawable.setBounds(new Rect(0, 0, iLJIIJ, iLJIIJ2));
                drawable.draw(canvas);
            }
            TextView textView = new TextView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setIncludeFontPadding(false);
            textView.setMaxLines(3);
            textView.setText(title);
            textView.setLineSpacing(UtilityKotlinExtentionsKt.LJIIIZ(2), 1.0f);
            textView.setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#27000000"));
            textView.setTextColor(iIntValue2);
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ == null || (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) == null || (duxFontSync = iHostLiveOpenPlatformLJIJJ.getDuxFontSync(context)) == null) {
                duxFontSync = Typeface.DEFAULT;
            }
            textView.setTypeface(duxFontSync);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get dux font duration: ");
            sb.append(SystemClock.uptimeMillis() - jUptimeMillis2);
            C268930AZc.LIZJ("TextPosterHelper", StringBuilderCache.release(sb));
            textView.setTextSize(19.5f);
            textView.measure(View.MeasureSpec.makeMeasureSpec(iLJIIJ3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(iLJIIJ4, Integer.MIN_VALUE));
            if (textView.getLineCount() == 1) {
                LIZLLL(textView, 1, iLJIIJ3, iLJIIJ4, new float[]{49.0f, 32.5f, 24.5f, 19.5f});
            } else if (textView.getLineCount() == 2) {
                LIZLLL(textView, 2, iLJIIJ3, iLJIIJ4, new float[]{24.5f, 19.5f});
            }
            textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
            canvas.save();
            canvas.translate((iLJIIJ - r11) / 2.0f, ((iLJIIJ2 - r14) - ((iLJIIJ4 - r14) / 2.0f)) - UtilityKotlinExtentionsKt.LJIIIZ(12));
            textView.draw(canvas);
            canvas.restore();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on create text poster bitmap finished, duration: ");
            sb2.append(SystemClock.uptimeMillis() - jUptimeMillis);
            C268930AZc.LIZJ("TextPosterHelper", StringBuilderCache.release(sb2));
            ALambdaS942S0100000_5 aLambdaS942S0100000_5 = new ALambdaS942S0100000_5(onSuccess, (Function1<? super String, Unit>) 0);
            ALambdaS889S0100000_5 aLambdaS889S0100000_5 = new ALambdaS889S0100000_5(function1, (Function1<? super IBaseUser, Unit>) 74);
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists() && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
                aLambdaS889S0100000_5.invoke(new Throwable("cache dir is invalid"));
                return null;
            }
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "/miniapp_cover");
            if (!file.exists()) {
                file.mkdir();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("text_poster");
            sb3.append('_');
            sb3.append(System.currentTimeMillis());
            sb3.append(".jpeg");
            File file2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, StringBuilderCache.release(sb3));
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        IOUtils.LIZ(fileOutputStream);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("on save image to disk finished, duration: ");
                        sb4.append(SystemClock.uptimeMillis() - jUptimeMillis3);
                        C268930AZc.LIZJ("ImageUtils", StringBuilderCache.release(sb4));
                        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
                        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file2));
                        return C1471950oIY.LIZ(multipartTypedOutput, aLambdaS942S0100000_5, aLambdaS889S0100000_5);
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.ima38", "upim", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("write image file fail, error: ");
                        sb5.append(e);
                        aLambdaS889S0100000_5.invoke(new Throwable(StringBuilderCache.release(sb5)));
                        IOUtils.LIZ(fileOutputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.LIZ(fileOutputStream);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
                IOUtils.LIZ(fileOutputStream);
                throw th;
            }
        } else {
            if (function1 != null) {
                function1.invoke(new Throwable("background/text color is invalid"));
            }
            return null;
        }
    }
}
