package X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.widget.WidgetServiceImpl;
import com.bytedance.widget.template.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3H extends C0I3L {
    public static final C0I3H LIZJ = new C0I3H();
    public static final C0I3I LIZLLL;

    @Override // X.C0I3K, com.bytedance.widget.template.BaseAppWidgetAction
    public final C0I3V LIZ() {
        return LIZLLL;
    }

    @Override // X.C0I3K
    public final AppWidgetKey LJFF() {
        return AppWidgetKey.DESKTOP_ICON_SHOPPING;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0I3I] */
    static {
        SystemClock.elapsedRealtime();
        LIZLLL = new C0I3J() { // from class: X.0I3I
            {
                C0I3H c0i3h = C0I3H.LIZJ;
            }

            @Override // X.C0I3J, X.C0I3V
            public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                super.LIZIZ(context, bundle, widgetIds);
                C0I3N.LIZ.LIZJ("ecom_shopping_icon_install_time", System.currentTimeMillis());
            }

            @Override // X.C0I3J, X.C0I3V
            public final void LIZJ(Context context, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.LIZJ(context, i, bundle);
                C0I3N.LIZ.LIZJ("icon_red_badge_last_click_time", 0L);
            }
        };
    }

    @Override // X.C0I3L, com.bytedance.widget.template.BaseAppWidgetAction
    public final long LIZJ() {
        long jLIZ;
        C783980UiP c783980UiPLIZ = C783970UiO.LIZ();
        if (c783980UiPLIZ == null) {
            jLIZ = 5;
        } else {
            jLIZ = c783980UiPLIZ.LIZ();
        }
        return jLIZ * 60 * 1000;
    }

    @Override // com.bytedance.widget.template.BaseAppWidgetAction
    public final RemoteViews LIZIZ(Context context, AppWidgetKey key, int i) {
        String str;
        Integer num;
        String string;
        Integer num2;
        BitmapDrawable bitmapDrawable;
        boolean z;
        String string2;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        String msg = Intrinsics.stringPlus("getNewRefreshView start isMainThread = ", Boolean.valueOf(Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())));
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object objLIZ = C0H7G.LIZ(context, "ec_widget_jump_schema");
        Bitmap bitmapLIZ = null;
        if (objLIZ instanceof String) {
            str = (String) objLIZ;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        Object objLIZ2 = C0H7G.LIZ(context, "ec_widget_name_res");
        if (objLIZ2 instanceof Integer) {
            num = (Integer) objLIZ2;
        } else {
            num = null;
        }
        if (num == null || (string = context.getString(num.intValue())) == null) {
            string = "商城";
        }
        Object objLIZ3 = C0H7G.LIZ(context, "ec_widget_icon_res");
        if (objLIZ3 instanceof Integer) {
            num2 = (Integer) objLIZ3;
        } else {
            num2 = null;
        }
        if (num2 == null) {
            return null;
        }
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), num2.intValue(), null);
        if (drawable instanceof BitmapDrawable) {
            bitmapDrawable = (BitmapDrawable) drawable;
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable == null) {
            return null;
        }
        Bitmap bitmap = bitmapDrawable.getBitmap();
        SystemClock.elapsedRealtime();
        C0I3M c0i3m = C0I3N.LIZ;
        c0i3m.getClass();
        SharedPreferences sharedPreferencesLIZ = c0i3m.LIZ();
        long j = 0;
        if (sharedPreferencesLIZ != null) {
            j = sharedPreferencesLIZ.getLong("icon_red_badge_last_click_time", 0L);
        }
        System.currentTimeMillis();
        String msg2 = Intrinsics.stringPlus("lastClickTime=", Long.valueOf(j));
        Intrinsics.checkNotNullParameter(msg2, "msg");
        C783970UiO.LIZ();
        C783970UiO.LIZ();
        AppWidgetKey key2 = AppWidgetKey.DESKTOP_ICON_SHOPPING;
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(key2, "key");
        Intrinsics.areEqual("", "0");
        boolean z3 = true;
        if ("".length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                string2 = Uri.parse(str).buildUpon().appendQueryParameter("desktop_app_red_badge", "").build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "parse(realSchema).buildU…              .toString()");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.w.des.BaseIconWidgetAction", "buildRemoteViewWidthDot", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            string2 = str;
        }
        PendingIntent pendingIntentLJII = LJII(i, context, key2, string2, "", "widget");
        WidgetServiceImpl widgetServiceImpl = WidgetServiceImpl.INSTANCE;
        if ("".length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            bitmapLIZ = C463090Hz6.LIZ("");
        }
        RemoteViews remoteViews = widgetServiceImpl.buildIconWidget(bitmap, string, pendingIntentLJII, new C462990Hyw(bitmapLIZ, 2), null).LIZ;
        if (remoteViews == null) {
            remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d000f);
            remoteViews.setImageViewBitmap(R.id.iv_icon, bitmap);
            if ("".length() <= 0) {
                z3 = false;
            }
            if (z3) {
                remoteViews.setViewVisibility(R.id.b9, 0);
                remoteViews.setImageViewBitmap(R.id.b9, C463090Hz6.LIZ(""));
            } else {
                remoteViews.setViewVisibility(R.id.b9, 8);
            }
            remoteViews.setTextViewText(R.id.tv_name, string);
            remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJII);
        }
        remoteViews.setImageViewBitmap(R.id.iv_icon, bitmap);
        return remoteViews;
    }
}
