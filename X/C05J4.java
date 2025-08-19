package X;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05J4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05J4 implements View.OnClickListener {
    public final View.OnClickListener a;
    public final TextView b;
    public final String c;
    public int d;
    public C05J5 e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C05J4.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.05J5, android.os.CountDownTimer, java.lang.Object] */
    public static void LIZ(final C05J4 c05j4, View view) {
        String simpleName;
        c05j4.a.onClick(view);
        c05j4.b.setClickable(false);
        C05J5 c05j5 = c05j4.e;
        if (c05j5 != null) {
            c05j5.cancel();
        }
        int i = c05j4.d + 1;
        c05j4.d = i;
        final long jMin = Math.min(i * 3000, 9000);
        ?? r0 = new CountDownTimer(jMin) { // from class: X.05J5
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    this.LIZ.b.setClickable(true);
                    C05J4 c05j42 = this.LIZ;
                    c05j42.b.setText(c05j42.c);
                    this.LIZ.b.setAlpha(1.0f);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                if (!ViewCompat.isAttachedToWindow(this.LIZ.b)) {
                    return;
                }
                long j2 = (j / 1000) + 1;
                if (j2 > 0) {
                    TextView textView = this.LIZ.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.c);
                    sb.append(" (");
                    sb.append(j2);
                    sb.append(')');
                    textView.setText(StringBuilderCache.release(sb));
                }
                this.LIZ.b.setAlpha(0.75f);
            }
        };
        c05j4.e = r0;
        CallbackContextCarrier.captureAndSet(r0);
        r0.start();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c05j4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DmtButtonClickLimit", "com_bytedance_ies_dmt_ui_widget_DmtButtonClickLimit_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C05J4(View.OnClickListener innerClickListener, DmtTextView buttonText, String str) {
        Intrinsics.checkNotNullParameter(innerClickListener, "innerClickListener");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.a = innerClickListener;
        this.b = buttonText;
        this.c = str;
    }
}
