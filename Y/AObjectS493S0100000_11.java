package Y;

import X.C0J2B;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleBizPair;
import com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.tt.miniapphost.EventHelper;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class AObjectS493S0100000_11 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$2(AObjectS493S0100000_11 aObjectS493S0100000_11) {
        return ((MiniGameActivityProxyHelper) aObjectS493S0100000_11.l0).lambda$doOnCreateForUnity$2();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS493S0100000_11 aObjectS493S0100000_11) {
        return Boolean.valueOf(((BaseAppbrandGameActivity) aObjectS493S0100000_11.l0).mIsMenuBtnEnable);
    }

    public static final Object invoke$3(AObjectS493S0100000_11 aObjectS493S0100000_11) {
        return Boolean.valueOf(((C0J2B) aObjectS493S0100000_11.l0).mIsMenuBtnEnable);
    }

    public static final Object invoke$0(AObjectS493S0100000_11 aObjectS493S0100000_11) {
        LaunchScheduler launchScheduler = (LaunchScheduler) aObjectS493S0100000_11.l0;
        launchScheduler.getClass();
        HashMap map = new HashMap();
        UnisusBaseBundleBizPair[] bizLibVersion = EventHelper.getBizLibVersion(launchScheduler.getAppContext());
        if (bizLibVersion != null) {
            for (UnisusBaseBundleBizPair unisusBaseBundleBizPair : bizLibVersion) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("na_");
                sb.append(unisusBaseBundleBizPair.type.toLowerCase());
                sb.append("_version");
                map.put(StringBuilderCache.release(sb), unisusBaseBundleBizPair.versionStr);
            }
        }
        return map;
    }

    public AObjectS493S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
