package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.DecimalFormat;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.068T, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C068T {
    public static float LJIIIZ = 1.0f;
    public final ViewGroup LIZ;
    public final String LIZIZ;
    public final InterfaceC1635106Lq LIZJ;
    public final RunnableC15872063f LIZLLL;
    public boolean LJ;
    public final DecimalFormat LJFF;
    public boolean LJI;
    public C068V LJII;
    public float LJIIIIZZ;

    public final void LIZ(float f) {
        HashMap map = new HashMap();
        map.put("event_page", this.LIZIZ);
        map.put("focal_length_before", String.valueOf(this.LJIIIIZZ));
        map.put("focal_length_after", String.valueOf(f));
        C2359291HGy.LIZLLL().sendLog("livesdk_focal_length_switch", map, Room.class);
    }

    public final void LIZIZ(float f) {
        String strRelease;
        String strRelease2;
        TextView textView;
        if (C15870063d.LIZ.getValue().booleanValue() && !this.LJ) {
            return;
        }
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        boolean z = true;
        if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
            return;
        }
        this.LJIIIIZZ = f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateText:");
        sb.append(f);
        ALogger.i("ZoomHelper", StringBuilderCache.release(sb));
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNull(num);
        C068V c068vLIZLLL = C068X.LIZLLL(num.intValue());
        if (c068vLIZLLL != null) {
            this.LJII = c068vLIZLLL;
            if (c068vLIZLLL.LIZIZ >= 1.0f) {
                this.LJI = false;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gm_res_0x7f0acc04).setVisibility(8);
                strRelease = "";
            } else {
                this.LJI = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJFF.format(Float.valueOf(c068vLIZLLL.LIZIZ)));
                sb2.append('x');
                strRelease = StringBuilderCache.release(sb2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gm_res_0x7f0acc04).setVisibility(0);
            }
        } else {
            strRelease = "";
        }
        if (f != 1.0f) {
            z = false;
        }
        if (z) {
            strRelease2 = "1x";
        } else if (f >= 10.0f) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(MathKt__MathJVMKt.roundToInt(f));
            sb3.append('x');
            strRelease2 = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LJFF.format(Float.valueOf(f)));
            sb4.append('x');
            strRelease2 = StringBuilderCache.release(sb4);
        }
        this.LIZ.setVisibility(0);
        if (f >= 1.0f) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gn_res_0x7f0acc05);
            if (textView2 != null) {
                textView2.setText(strRelease2);
            }
            if (this.LJI && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gm_res_0x7f0acc04)) != null) {
                textView.setText(strRelease);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gn_res_0x7f0acc05);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EEFACE15"));
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gm_res_0x7f0acc04);
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            }
        } else {
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gn_res_0x7f0acc05);
            if (textView5 != null) {
                textView5.setText("1x");
            }
            TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gm_res_0x7f0acc04);
            if (textView6 != null) {
                textView6.setText(strRelease2);
            }
            TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gn_res_0x7f0acc05);
            if (textView7 != null) {
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            }
            TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._5gm_res_0x7f0acc04);
            if (textView8 != null) {
                textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EEFACE15"));
            }
        }
        MainThreadPostUtils.LIZLLL(this.LIZLLL);
        MainThreadPostUtils.LIZJ(this.LIZLLL, 5000L);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.063f] */
    public C068T(ViewGroup containerView, String eventPage, InterfaceC1635106Lq onSelectRatioListener) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(onSelectRatioListener, "onSelectRatioListener");
        this.LIZ = containerView;
        this.LIZIZ = eventPage;
        this.LIZJ = onSelectRatioListener;
        this.LIZLLL = new Runnable() { // from class: X.063f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.setVisibility(8);
            }
        };
        this.LJ = true;
        this.LJFF = new DecimalFormat("0.0");
        this.LJIIIIZZ = 1.0f;
        containerView.setVisibility(8);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNull(num);
        C068V c068vLIZLLL = C068X.LIZLLL(num.intValue());
        if (c068vLIZLLL != null) {
            this.LJII = c068vLIZLLL;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id._5gn_res_0x7f0acc05);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 455));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id._5gm_res_0x7f0acc04);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(this, 456));
            }
        }
    }
}
