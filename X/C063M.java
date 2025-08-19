package X;

import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import t.TimonTransmit;

/* renamed from: X.063M, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C063M extends LiveRecyclableWidget implements InterfaceC1529805s5 {
    public Integer[] a;
    public ImageView b;
    public TextView c;
    public long d;
    public Room e;
    public View f;
    public final C063N g = new Runnable() { // from class: X.063N
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            String string;
            if (this.a.isViewValid()) {
                C063M c063m = this.a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - c063m.d;
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
                TextView textView = c063m.c;
                int i = (int) (jElapsedRealtime / 1000);
                SimpleDateFormat simpleDateFormat = TimeUtil.LIZ;
                StringBuilder sb = new StringBuilder();
                if (i <= 0) {
                    string = "";
                } else {
                    long j = i / 3600;
                    long j2 = i - (3600 * j);
                    long j3 = j2 / 60;
                    long j4 = j2 - (60 * j3);
                    if (j < 10) {
                        sb.append("0");
                    }
                    sb.append(j);
                    sb.append(".");
                    if (j3 < 10) {
                        sb.append("0");
                    }
                    sb.append(j3);
                    sb.append(".");
                    if (j4 < 10) {
                        sb.append("0");
                    }
                    sb.append(j4);
                    string = sb.toString();
                }
                textView.setText(string);
                C063M c063m2 = this.a;
                TimonTransmit.android_view_View_postDelayed(c063m2.c, c063m2.g, 1000L);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        this.e = (Room) this.dataCenter.get("data_room");
        this.a = new SSettingKey<Integer[]>() { // from class: X.063O
            {
                Integer[] numArr = {Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 600, 300, 1, 0};
            }
        }.getValue();
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m9a);
        this.b = imageView;
        imageView.setImageLevel(4);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o2o);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.u2q);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object... r8) {
        /*
            r7 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r7.dataCenter
            java.lang.String r0 = "data_room"
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            r7.e = r0
            long r3 = r0.getId()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r6 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.CURRENT_ROOM_ID
            java.lang.Object r0 = r6.LIZ()
            java.lang.Long r0 = (java.lang.Long) r0
            long r1 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L48
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r5 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.CURRENT_ROOM_START_TIME
            java.lang.Object r0 = r5.LIZ()
            java.lang.Long r0 = (java.lang.Long) r0
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L48
            java.lang.Object r0 = r5.LIZ()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r7.d = r0
        L3e:
            android.widget.TextView r3 = r7.c
            X.063N r2 = r7.g
            r0 = 1000(0x3e8, double:4.94E-321)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
            return
        L48:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r7.d = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.e
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.C289910BHu.LJ(r6, r0)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r2 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.CURRENT_ROOM_START_TIME
            long r0 = r7.d
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.getClass()
            X.C289910BHu.LJ(r2, r0)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C063M.onLoad(java.lang.Object[]):void");
    }
}
