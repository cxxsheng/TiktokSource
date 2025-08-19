package Y;

import X.C492770JEa;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.activity.OpenSchemaHostStackRelayActivity;
import com.minigame.merge.miniapp.activity.OpenSchemaRelayActivity;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class AObjectS736S0100000_11 implements Function2 {
    public final int $t;
    public Object l0;

    public static final Object invoke$2(AObjectS736S0100000_11 aObjectS736S0100000_11, Object obj, Object obj2) {
        return ((MiniGameActivityProxyHelper) aObjectS736S0100000_11.l0).lambda$doOnCreateForUnity$4((Throwable) obj, (TimeMeter) obj2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS736S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS736S0100000_11 aObjectS736S0100000_11, Object obj, Object obj2) {
        OpenSchemaHostStackRelayActivity openSchemaHostStackRelayActivity = (OpenSchemaHostStackRelayActivity) aObjectS736S0100000_11.l0;
        openSchemaHostStackRelayActivity.getClass();
        if (!((Boolean) obj).booleanValue()) {
            openSchemaHostStackRelayActivity.tryShowMiniAppActivity();
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS736S0100000_11 aObjectS736S0100000_11, Object obj, Object obj2) {
        Runnable runnable = (Runnable) aObjectS736S0100000_11.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Miniapp plugin env load failed: ");
        sb.append(obj2);
        BdpLogger.w("BdpCustomPluginServiceImpl", StringBuilderCache.release(sb));
        runnable.run();
        return null;
    }

    public static final Object invoke$1(AObjectS736S0100000_11 aObjectS736S0100000_11, Object obj, Object obj2) {
        OpenSchemaRelayActivity openSchemaRelayActivity = (OpenSchemaRelayActivity) aObjectS736S0100000_11.l0;
        Boolean bool = (Boolean) obj;
        if (openSchemaRelayActivity.c && bool.booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(openSchemaRelayActivity);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(openSchemaRelayActivity, frameLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS48S0100000_11(openSchemaRelayActivity, 9));
            if (openSchemaRelayActivity.d && openSchemaRelayActivity.e) {
                frameLayout.addView(new C492770JEa(openSchemaRelayActivity, openSchemaRelayActivity.getIntent().getStringExtra("from_app_name"), openSchemaRelayActivity.getIntent().getStringExtra("from_app_icon")));
            }
            BdpPool.postMain(PageSessionHandleDelay.DEFAULT, openSchemaRelayActivity.f);
            return null;
        }
        openSchemaRelayActivity.finish();
        return null;
    }
}
