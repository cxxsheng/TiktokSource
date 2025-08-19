package Y;

import X.C2237351Cao;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AObjectS77S0400000_30 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS77S0400000_30 aObjectS77S0400000_30) {
        TraceMonitor.LJI((C2237351Cao) aObjectS77S0400000_30.l0, (JSONObject) aObjectS77S0400000_30.l1, (JSONObject) aObjectS77S0400000_30.l2, (JSONObject) aObjectS77S0400000_30.l3);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS77S0400000_30 aObjectS77S0400000_30) {
        TextView textView = (TextView) aObjectS77S0400000_30.l0;
        ACListenerS19S0400000_30 aCListenerS19S0400000_30 = (ACListenerS19S0400000_30) aObjectS77S0400000_30.l1;
        View view = (View) aObjectS77S0400000_30.l2;
        ProgressBar progressBar = (ProgressBar) aObjectS77S0400000_30.l3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS19S0400000_30);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.white));
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public AObjectS77S0400000_30(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
