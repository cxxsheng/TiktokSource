package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1245204nH extends LinearLayout {
    public final Function0<Unit> a;
    public final int b;
    public int c;
    public final TransmitHandler d;
    public final RunnableC1245304nI e;
    public final String f;
    public final TextView g;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    public final void LIZ() {
        TextView textView = this.g;
        if (textView == null) {
            return;
        }
        if (this.c < this.b) {
            textView.setEnabled(false);
            textView.setAlpha(0.5f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.f);
            sb.append((char) 65288);
            sb.append(this.b - this.c);
            sb.append("s）");
            textView.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
            return;
        }
        textView.setEnabled(true);
        textView.setAlpha(1.0f);
        textView.setText(this.f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4015));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.sch18.SchemaValidCheckDialog", "com_ss_android_ugc_aweme_social_schemacheck_SchemaValidCheckDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.04nI, java.lang.Runnable] */
    public C1245204nH(Context context, String str, String str2, Function0<Unit> onClick) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = onClick;
        this.b = 5;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SchemaValidCheckDialog_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.d = transmitHandler2;
        ?? r2 = new Runnable() { // from class: X.04nI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1245204nH c1245204nH = this.a;
                int i = c1245204nH.c;
                if (i < c1245204nH.b) {
                    c1245204nH.c = i + 1;
                    c1245204nH.d.postDelayed(c1245204nH.e, 1000L);
                } else {
                    QmiHandler.removeCallbacksAndMessages2(c1245204nH.d, null);
                }
                this.a.LIZ();
            }
        };
        this.e = r2;
        this.f = "我已知晓";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context.getApplicationContext()), R.layout.__res_0x7f0d376f, this, true);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title)).setText(str);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc)).setText(str2);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k33);
        LIZ();
        transmitHandler2.postDelayed(r2, 1000L);
    }
}
