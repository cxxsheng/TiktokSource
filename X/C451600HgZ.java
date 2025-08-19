package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.ss.android.message.util.ToolUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451600HgZ {
    public final Context LIZ;
    public final PushNotificationExtra LIZIZ;

    public static void LIZ(View view, List list) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    LIZ(childAt, list);
                }
            }
            return;
        }
        if (view instanceof TextView) {
            ((ArrayList) list).add(Integer.valueOf(view.getId()));
        }
    }

    public final void LIZIZ(RemoteViews remoteViews, View view) {
        int i = this.LIZIZ.i;
        if (i != 0) {
            LIZJ(remoteViews, "app_name_text", "android", i, view);
            LIZJ(remoteViews, "time_divider", "android", i, view);
            LIZJ(remoteViews, "time", "android", i, view);
            if (ToolUtils.LJJIIZI("vivo")) {
                if (this.LIZIZ.f8078m) {
                    LIZJ(remoteViews, "sub_time_divider", "vivo", 0, view);
                    LIZJ(remoteViews, "sub_time", "vivo", 0, view);
                } else {
                    LIZJ(remoteViews, "sub_time_divider", "vivo", i, view);
                    LIZJ(remoteViews, "sub_time", "vivo", i, view);
                }
            }
        }
        if (this.LIZIZ.f8078m) {
            LIZJ(remoteViews, "time", "android", 0, view);
            LIZJ(remoteViews, "time_divider", "android", 0, view);
        }
        int i2 = this.LIZIZ.j;
        if (i2 != 0) {
            LIZJ(remoteViews, MiPushMessage.KEY_TITLE, "android", i2, view);
        }
        int i3 = this.LIZIZ.k;
        if (i3 != 0) {
            LIZJ(remoteViews, "text", "android", i3, view);
        }
    }

    public C451600HgZ(Context context, PushNotificationExtra pushNotificationExtra, NotificationBody notificationBody) {
        this.LIZ = context;
        this.LIZIZ = pushNotificationExtra;
    }

    public static void LIZJ(RemoteViews remoteViews, String str, String str2, int i, View view) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), str, "id", str2);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier) instanceof TextView) {
            remoteViews.setTextColor(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, i);
        }
    }
}
