package Y;

import X.C1002310c54;
import X.C1010620cIT;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.feed.model.poi.ExtraInfo;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS2S1100100_23 implements Callable {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS2S1100100_23 aCallableS2S1100100_23) {
        NearbyByteSyncManager nearbyByteSyncManager = NearbyByteSyncManager.LIZ;
        return Boolean.valueOf(NearbyByteSyncManager.LJ(aCallableS2S1100100_23.j2, (Context) aCallableS2S1100100_23.l1, aCallableS2S1100100_23.s0));
    }

    public static final Object call$0(ACallableS2S1100100_23 aCallableS2S1100100_23) {
        SimplePoiInfoStruct mainPoiInfo;
        String mainPoiId;
        String poiBackendType;
        String distance;
        String mainPoiId2;
        String str;
        ExtraInfo extraInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiMallCardStruct poiMallCardStruct = (PoiMallCardStruct) aCallableS2S1100100_23.l1;
        String backgroundImgUrl = null;
        if (poiMallCardStruct != null) {
            mainPoiInfo = poiMallCardStruct.getMainPoiInfo();
        } else {
            mainPoiInfo = null;
        }
        PoiMallCardStruct poiMallCardStruct2 = (PoiMallCardStruct) aCallableS2S1100100_23.l1;
        if (poiMallCardStruct2 != null) {
            mainPoiId = poiMallCardStruct2.getMainPoiId();
        } else {
            mainPoiId = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", mainPoiId);
        if (mainPoiInfo != null) {
            poiBackendType = mainPoiInfo.getPoiBackendType();
        } else {
            poiBackendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
        if (mainPoiInfo != null) {
            distance = mainPoiInfo.getDistance();
        } else {
            distance = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", distance);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("duration", aCallableS2S1100100_23.j2);
        String str2 = aCallableS2S1100100_23.s0;
        PoiMallCardStruct poiMallCardStruct3 = (PoiMallCardStruct) aCallableS2S1100100_23.l1;
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("module_type", str2);
        }
        if (poiMallCardStruct3 != null) {
            mainPoiId2 = poiMallCardStruct3.getMainPoiId();
        } else {
            mainPoiId2 = null;
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1010620cIT.LIZIZ(mainPoiId2, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("background_color", C1010620cIT.LIZJ((PoiMallCardStruct) aCallableS2S1100100_23.l1));
        PoiMallCardStruct poiMallCardStruct4 = (PoiMallCardStruct) aCallableS2S1100100_23.l1;
        if (poiMallCardStruct4 != null && (extraInfo = poiMallCardStruct4.getExtraInfo()) != null) {
            backgroundImgUrl = extraInfo.getBackgroundImgUrl();
        }
        if (StringUtilsKt.isNonNullOrEmpty(backgroundImgUrl)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("has_head_pic", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_offline_module_duration", mapBuilder);
        return Unit.INSTANCE;
    }

    public ACallableS2S1100100_23(Context context, String str, int i) {
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.j2 = 79L;
    }

    public ACallableS2S1100100_23(long j, PoiMallCardStruct poiMallCardStruct, int i) {
        this.$t = i;
        this.l1 = poiMallCardStruct;
        this.j2 = j;
        this.s0 = "mall";
    }
}
