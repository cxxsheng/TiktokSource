package Y;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes26.dex */
public class ACallableS2S1201000_31 implements Callable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS2S1201000_31 aCallableS2S1201000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterable<Class<?>> iterableKeys = ((ContextProviderFactory) aCallableS2S1201000_31.l1).keys();
        String string2 = null;
        if (iterableKeys != null) {
            string = iterableKeys.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("contextProviderFactory#keys", string);
        IBulletContainer iBulletContainer = (IBulletContainer) aCallableS2S1201000_31.l2;
        if (iBulletContainer != null) {
            string2 = iBulletContainer.toString();
        }
        eventMapBuilderNewBuilder.appendParam("kitContainerApi", string2);
        eventMapBuilderNewBuilder.appendParam("isLynxLandingPage", aCallableS2S1201000_31.i3);
        eventMapBuilderNewBuilder.appendParam("channelName", aCallableS2S1201000_31.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_extra_params_ad_id_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor", "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor$mobExtraParamsAdIdError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS2S1201000_31 aCallableS2S1201000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterable<Class<?>> iterableKeys = ((ContextProviderFactory) aCallableS2S1201000_31.l1).keys();
        String string2 = null;
        if (iterableKeys != null) {
            string = iterableKeys.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("contextProviderFactory#keys", string);
        IBulletContainer iBulletContainer = (IBulletContainer) aCallableS2S1201000_31.l2;
        if (iBulletContainer != null) {
            string2 = iBulletContainer.toString();
        }
        eventMapBuilderNewBuilder.appendParam("kitContainerApi", string2);
        eventMapBuilderNewBuilder.appendParam("isLynxLandingPage", aCallableS2S1201000_31.i3);
        eventMapBuilderNewBuilder.appendParam("channelName", aCallableS2S1201000_31.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_extra_params_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor", "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor$mobExtraParamsError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS2S1201000_31 aCallableS2S1201000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterable<Class<?>> iterableKeys = ((ContextProviderFactory) aCallableS2S1201000_31.l1).keys();
        String string2 = null;
        if (iterableKeys != null) {
            string = iterableKeys.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("contextProviderFactory#keys", string);
        IBulletContainer iBulletContainer = (IBulletContainer) aCallableS2S1201000_31.l2;
        if (iBulletContainer != null) {
            string2 = iBulletContainer.toString();
        }
        eventMapBuilderNewBuilder.appendParam("kitContainerApi", string2);
        eventMapBuilderNewBuilder.appendParam("isLynxLandingPage", aCallableS2S1201000_31.i3);
        eventMapBuilderNewBuilder.appendParam("channelName", aCallableS2S1201000_31.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_extra_params_ad_id_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor", "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor$mobExtraParamsAdIdError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS2S1201000_31 aCallableS2S1201000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterable<Class<?>> iterableKeys = ((ContextProviderFactory) aCallableS2S1201000_31.l1).keys();
        String string2 = null;
        if (iterableKeys != null) {
            string = iterableKeys.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("contextProviderFactory#keys", string);
        IBulletContainer iBulletContainer = (IBulletContainer) aCallableS2S1201000_31.l2;
        if (iBulletContainer != null) {
            string2 = iBulletContainer.toString();
        }
        eventMapBuilderNewBuilder.appendParam("kitContainerApi", string2);
        eventMapBuilderNewBuilder.appendParam("isLynxLandingPage", aCallableS2S1201000_31.i3);
        eventMapBuilderNewBuilder.appendParam("channelName", aCallableS2S1201000_31.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_extra_params_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor", "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor$mobExtraParamsError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS2S1201000_31(ContextProviderFactory contextProviderFactory, IBulletContainer iBulletContainer, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = contextProviderFactory;
        this.l2 = iBulletContainer;
        this.i3 = i;
        this.s0 = str;
    }
}
