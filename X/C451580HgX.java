package X;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import org.json.JSONObject;

/* renamed from: X.0HgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451580HgX {
    public final boolean LIZ;

    public C451580HgX(boolean z) {
        this.LIZ = z;
    }

    public static void LIZJ(int i, String str, NotificationBody notificationBody) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("origin_notification_type", notificationBody.imageType);
            jSONObject.put("final_notification_type", i);
            jSONObject.put("msg", str);
            jSONObject.put("android_group", notificationBody.androidGroup);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.sty.BaseNotificationStyle", "onBuildNotificationResult", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("BaseNotificationStyle", "error when build params ", th);
        }
        C0HZ3.LJIJJLI.LJII().onEventV3(false, "notification_build_event", jSONObject);
    }

    public static Notification.Builder LIZ(Notification.Builder builder, Context context, String str, String str2) {
        Bitmap bitmapDecodeResource;
        try {
            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).applicationInfo.icon);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.no.sty.BaseNotificationStyle", "getNotificationStyle_00", "java/lang/Exception", ProfileManager.VERSION);
            bitmapDecodeResource = null;
        }
        Notification.Builder contentText = builder.setContentTitle(str).setContentText(str2);
        contentText.setStyle(new Notification.BigTextStyle().bigText(str2));
        if (bitmapDecodeResource != null && !bitmapDecodeResource.isRecycled()) {
            return contentText.setLargeIcon(bitmapDecodeResource);
        }
        return contentText;
    }

    public static void LIZIZ(Notification.Builder builder, String str, String str2, Bitmap bitmap, boolean z, NotificationBody notificationBody) {
        int i;
        String strValueOf;
        Application application = C0HAY.LIZ;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(application.getResources(), application.getApplicationInfo().icon);
        PushNotificationExtra pushNotificationExtra = new PushNotificationExtra(notificationBody.bdPushStr);
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) application.getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d1bbb, (ViewGroup) null);
        int i2 = application.getResources().getDisplayMetrics().widthPixels;
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[buildImNotificationBuilder]notification_w:");
        sb.append(viewGroup.getWidth());
        sb.append(" notification_h:");
        sb.append(viewGroup.getHeight());
        C0HZA.LIZIZ("ImNotificationHelper", StringBuilderCache.release(sb));
        if (viewGroup.getHeight() != i2) {
            RemoteViews remoteViews = new RemoteViews(application.getPackageName(), R.layout.__res_0x7f0d1bbb);
            Bitmap bitmapLIZLLL = C460020Hu9.LIZLLL(bitmap);
            if (!pushNotificationExtra.A && (i = pushNotificationExtra.G) != 0 && bitmapLIZLLL != null) {
                if (i > 0) {
                    bitmapLIZLLL = C460020Hu9.LJ(bitmapLIZLLL);
                    float fMax = Math.max(bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight());
                    float f = fMax / 10.0f;
                    Canvas canvas = new Canvas(bitmapLIZLLL);
                    canvas.drawBitmap(bitmapLIZLLL, 0.0f, 0.0f, (Paint) null);
                    Paint paint = new Paint();
                    paint.setColor(C451560HgV.LIZ());
                    paint.setStyle(Paint.Style.FILL);
                    paint.setAntiAlias(true);
                    Paint paint2 = new Paint();
                    paint2.setColor(-1);
                    paint2.setAntiAlias(true);
                    paint2.setTextAlign(Paint.Align.CENTER);
                    if (i > 99) {
                        strValueOf = "99+";
                    } else {
                        strValueOf = String.valueOf(i);
                    }
                    float length = fMax - (((strValueOf.length() + 1) * f) / 2.0f);
                    if (strValueOf.length() == 1) {
                        canvas.drawCircle(length, f, f, paint);
                    } else {
                        canvas.drawRoundRect(fMax - ((strValueOf.length() + 1) * f), f - f, fMax, f + f, f, f, paint);
                    }
                    paint2.setTextSize(1.8f * f);
                    paint2.setTypeface(Typeface.create(paint2.getTypeface(), 1));
                    Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                    canvas.drawText(strValueOf, length, f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
                } else if (i == -1) {
                    bitmapLIZLLL = C460020Hu9.LJ(bitmapLIZLLL);
                    float fMax2 = Math.max(bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight());
                    float f2 = fMax2 / 12.0f;
                    Canvas canvas2 = new Canvas(bitmapLIZLLL);
                    canvas2.drawBitmap(bitmapLIZLLL, 0.0f, 0.0f, (Paint) null);
                    Paint paint3 = new Paint();
                    paint3.setColor(C451560HgV.LIZ());
                    paint3.setStyle(Paint.Style.FILL);
                    paint3.setAntiAlias(true);
                    canvas2.drawCircle(fMax2 - f2, f2, f2, paint3);
                } else if (i == -2) {
                    bitmapLIZLLL = C460020Hu9.LJ(bitmapLIZLLL);
                    float fMax3 = Math.max(bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight());
                    float f3 = fMax3 / 10.0f;
                    Canvas canvas3 = new Canvas(bitmapLIZLLL);
                    canvas3.drawBitmap(bitmapLIZLLL, 0.0f, 0.0f, (Paint) null);
                    Paint paint4 = new Paint();
                    paint4.setColor(C451560HgV.LIZ());
                    paint4.setStyle(Paint.Style.FILL);
                    paint4.setAntiAlias(true);
                    Paint paint5 = new Paint();
                    paint5.setColor(-1);
                    paint5.setStyle(Paint.Style.FILL);
                    paint5.setAntiAlias(true);
                    float f4 = 2.0f * f3;
                    float f5 = fMax3 - f4;
                    canvas3.drawRoundRect(f5 - f4, f3 - f3, f5 + f4, f3 + f3, f3, f3, paint4);
                    float f6 = f3 / 4.0f;
                    canvas3.drawCircle(f5, f3, f6, paint5);
                    canvas3.drawCircle(f5 - f3, f3, f6, paint5);
                    canvas3.drawCircle(f5 + f3, f3, f6, paint5);
                }
            }
            remoteViews.setBitmap(R.id.e__res_0x7f0a00f6, "setImageBitmap", bitmapLIZLLL);
            remoteViews.setBitmap(R.id.u9k, "setImageBitmap", bitmapDecodeResource);
            remoteViews.setTextViewText(R.id.fb, str);
            remoteViews.setTextViewText(R.id.e__res_0x7f0a00f4, str2);
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(application.getPackageManager(), application.getPackageName(), 0);
            int i3 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.targetSdkVersion;
            int i4 = Build.VERSION.SDK_INT;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[buildImNotificationBuilder]targetSdkVersion:");
            sb2.append(i3);
            sb2.append(" deviceSdkVersion:");
            sb2.append(i4);
            C0HZA.LIZIZ("ImNotificationHelper", StringBuilderCache.release(sb2));
            if (i3 >= 31 && i4 >= 31) {
                C0HZA.LIZIZ("ImNotificationHelper", "[buildImNotificationBuilder]set showHeader to false because cur device has sys header");
                C0HZA.LIZIZ("ImNotificationHelper", "[buildImNotificationBuilder]set left padding to 0");
                remoteViews.setViewPadding(R.id.k_p_res_0x7f0a4cc6, 0, C451610Hga.LIZ(application, 5.0f), C451610Hga.LIZ(application, 15.0f), C451610Hga.LIZ(application, 5.0f));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[buildImNotificationBuilder]set app icon not visible,forceSameWithIos:");
                sb3.append(notificationBody.forceSameWithIos);
                C0HZA.LIZIZ("ImNotificationHelper", StringBuilderCache.release(sb3));
                if (!notificationBody.forceSameWithIos) {
                    remoteViews.setViewVisibility(R.id.u9k, 8);
                }
            } else if (z) {
                remoteViews.setViewVisibility(R.id.u9m, 0);
                remoteViews.setBitmap(R.id.u9o, "setImageBitmap", bitmapDecodeResource);
                remoteViews.setTextViewText(R.id.u9n, application.getPackageManager().getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo));
            }
            builder.setContentTitle(str);
            builder.setContentText(str2);
            builder.setCustomContentView(remoteViews);
            builder.setCustomBigContentView(remoteViews);
            return;
        }
        C0HZA.LJIIIZ("ImNotificationHelper", "[buildImNotificationBuilder]failed to get notification_h");
        throw new RuntimeException("failed to get notification_h");
    }
}
