package X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.notification.activity.BannerActivity;
import com.bytedance.notification.activity.PushBannerActivity;
import com.bytedance.notification.activity.SmpBannerActivity;
import com.bytedance.notification.extra.PushNotificationExtra;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* renamed from: X.0HgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451500HgP implements InterfaceC451530HgS {
    public final AbstractViewOnTouchListenerC452020HhF a;

    @Override // X.InterfaceC451530HgS
    public final PendingIntent LJIIL(Context context) {
        AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF = this.a;
        if (abstractViewOnTouchListenerC452020HhF != null) {
            return abstractViewOnTouchListenerC452020HhF.LJIIL(context);
        }
        return null;
    }

    public C451500HgP(final Context context, final Notification.Builder builder, final Intent intent, final PushNotificationExtra pushNotificationExtra, final NotificationBody notificationBody) {
        int i = pushNotificationExtra.p;
        if (i != 0) {
            if (i == 1) {
                this.a = new AbstractViewOnTouchListenerC452020HhF(context, builder, intent, pushNotificationExtra, notificationBody) { // from class: X.0HgO
                    @Override // X.AbstractViewOnTouchListenerC452020HhF
                    public final void LJJI(Message message) {
                    }

                    @Override // X.InterfaceC451530HgS
                    public final PendingIntent LJIIL(Context context2) throws JSONException {
                        Class cls;
                        if (!PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
                            if (System.currentTimeMillis() - PushCommonSupport.getInstance().getPushConfigurationService().getCurProcessStartTimeStamp() < PageSessionHandleDelay.DEFAULT || !C0HBG.LIZLLL()) {
                                ((C451370HgC) C451370HgC.LJJ()).LJJIIJ(this.d.id, "background", "pre", false);
                                C0HZA.LIZIZ("WindowBannerNotification", "not show banner because cur is in foreground");
                                return null;
                            }
                        } else {
                            C0HZA.LIZIZ("WindowBannerNotification", "cur is debug mode,not filter");
                        }
                        if (((C451400HgF) ((C451370HgC) C451370HgC.LJJ()).LJJIII()).LIZJ.inKeyguardRestrictedInputMode()) {
                            ((C451370HgC) C451370HgC.LJJ()).LJJIIJ(this.d.id, "screen_off", "pre", false);
                            C0HZA.LIZIZ("WindowBannerNotification", "not show banner because cur screen is off");
                            return null;
                        }
                        if (C451520HgR.LIZ().LJFF) {
                            ((C451370HgC) C451370HgC.LJJ()).LJJIIJ(this.d.id, "is_showing", "pre", false);
                            C0HZA.LIZIZ("WindowBannerNotification", "not show banner because cur is showing");
                            return null;
                        }
                        if (ToolUtils.LJJIFFI(context2)) {
                            cls = BannerActivity.class;
                            BannerActivity.LIZ(this.e, (long) (this.c.v * 1000.0d), this.d.id, this.h);
                        } else if (ToolUtils.LJJIIZ(context2)) {
                            cls = SmpBannerActivity.class;
                            BannerActivity.LIZ(this.e, (long) (this.c.v * 1000.0d), this.d.id, this.h);
                        } else if (ToolUtils.LJJIII(context2)) {
                            cls = PushBannerActivity.class;
                            BannerActivity.LIZ(this.e, (long) (this.c.v * 1000.0d), this.d.id, this.h);
                        } else {
                            cls = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("try show banner, cur process is ");
                        sb.append(ToolUtils.LJIIJ(context2));
                        sb.append(" targetClass is ");
                        sb.append(cls);
                        C0HZA.LIZIZ("WindowBannerNotification", StringBuilderCache.release(sb));
                        if (cls == null) {
                            return null;
                        }
                        Intent intent2 = new Intent(context2, (Class<?>) cls);
                        intent2.setFlags(268435456);
                        ((C451370HgC) C451370HgC.LJJ()).LJJIIJ(this.d.id, "success", "pre", true);
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context2, 0, intent2, 201326592);
                    }

                    @Override // X.AbstractViewOnTouchListenerC452020HhF
                    public final void LJJIII(int i2, String str) {
                        this.f = str;
                        this.g = i2;
                    }

                    @Override // X.AbstractViewOnTouchListenerC452020HhF
                    public final void LJJ(int i2, boolean z) {
                        BannerActivity bannerActivity;
                        WeakReference<BannerActivity> weakReference = C451520HgR.LIZ().LIZ;
                        if (weakReference != null && (bannerActivity = weakReference.get()) != null) {
                            bannerActivity.a = z;
                            bannerActivity.b = i2;
                            if (C451520HgR.LIZ().LJFF) {
                                bannerActivity.finish();
                            }
                        }
                    }
                };
                return;
            }
            return;
        }
        this.a = new C451990HhC(context, builder, intent, pushNotificationExtra, notificationBody);
    }
}
