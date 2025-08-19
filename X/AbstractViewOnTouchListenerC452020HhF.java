package X;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HhF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractViewOnTouchListenerC452020HhF extends BaseJson implements InterfaceC451530HgS, View.OnTouchListener {
    public final Context a;
    public final Intent b;
    public final PushNotificationExtra c;
    public final NotificationBody d;
    public final View e;
    public String f;
    public int g;
    public int h;
    public float i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final HandlerC452010HhE f1594m;

    public abstract void LJJ(int i, boolean z);

    public abstract void LJJI(Message message);

    public abstract void LJJIII(int i, String str);

    public final void LJJIIJ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTargetActivityWithBannerNotificationResult: startSuccess is ");
        sb.append(z);
        sb.append(" errMsg is ");
        sb.append(str);
        C451470HgM.LIZ("IBannerNotification", StringBuilderCache.release(sb));
        this.c.getClass();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
        String str;
        int i;
        if (motionEvent.getAction() == 0) {
            this.i = motionEvent.getX();
            this.k = motionEvent.getY();
        }
        if (motionEvent.getAction() == 1) {
            this.j = motionEvent.getX();
            if (this.k - motionEvent.getY() > 50.0f) {
                C0HZA.LIZIZ("IBannerNotification", "监听到上划");
                this.l = true;
                str = "up";
                i = R.anim.__res_0x7f01006d;
            } else {
                float f = this.i;
                float f2 = this.j;
                if (f - f2 > 50.0f) {
                    C0HZA.LIZIZ("IBannerNotification", "监听到左划");
                    this.l = true;
                    str = "left";
                    i = R.anim.__res_0x7f01006b;
                } else if (f2 - f > 50.0f) {
                    C0HZA.LIZIZ("IBannerNotification", "监听到右划");
                    this.l = true;
                    str = "right";
                    i = R.anim.__res_0x7f01006c;
                } else {
                    str = "";
                    i = -1;
                }
            }
            if (this.l) {
                C0HZA.LIZIZ("IBannerNotification", "监听到滑动，消除弹窗");
                LJJ(i, true);
                JSONObject jSONObject = new JSONObject();
                add(jSONObject, "clear_position", "banner");
                add(jSONObject, "clear_type", "slide");
                add(jSONObject, "slide_direction", str);
                PushServiceManager.get().getPushExternalService().onNotificationDelete(this.d.id, jSONObject);
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJJII(int i, int i2, View view) {
        try {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            if (textView != null) {
                textView.setTextColor(i2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.ban.AbsBannerNotification", "setTextViewColor", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractViewOnTouchListenerC452020HhF(android.content.Context r20, android.app.Notification.Builder r21, android.content.Intent r22, com.bytedance.notification.extra.PushNotificationExtra r23, com.bytedance.android.service.manager.push.notification.NotificationBody r24) {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnTouchListenerC452020HhF.<init>(android.content.Context, android.app.Notification$Builder, android.content.Intent, com.bytedance.notification.extra.PushNotificationExtra, com.bytedance.android.service.manager.push.notification.NotificationBody):void");
    }
}
