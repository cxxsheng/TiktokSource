package Y;

import X.C1490390omI;
import X.C19440910uy;
import X.C194855115e;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.contactsKit.internal.cache.UserContactRelatedStorage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.api.ProfileApi;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class ACallableS16S1000000_38 implements Callable {
    public final int $t;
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
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS16S1000000_38 aCallableS16S1000000_38) {
        return ProfileApi.LIZJ(aCallableS16S1000000_38.s0, true, null);
    }

    public static final Object call$2(ACallableS16S1000000_38 aCallableS16S1000000_38) {
        JSONObject jsonObject;
        String str = aCallableS16S1000000_38.s0;
        if (str != null) {
            jsonObject = JsonUtilKt.toJsonObject(str);
        } else {
            jsonObject = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1490390omI.LIZ(eventMapBuilderNewBuilder, jsonObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_mask_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt", "com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt$reportHalfScreenPopupClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS16S1000000_38 aCallableS16S1000000_38) {
        JSONObject jsonObject;
        String str = aCallableS16S1000000_38.s0;
        if (str != null) {
            jsonObject = JsonUtilKt.toJsonObject(str);
        } else {
            jsonObject = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1490390omI.LIZ(eventMapBuilderNewBuilder, jsonObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_mask_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt", "com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt$reportHalfScreenPopupShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS16S1000000_38 aCallableS16S1000000_38) {
        JSONObject jsonObject;
        String str = aCallableS16S1000000_38.s0;
        if (str != null) {
            jsonObject = JsonUtilKt.toJsonObject(str);
        } else {
            jsonObject = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1490390omI.LIZ(eventMapBuilderNewBuilder, jsonObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_mask_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder", "com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder$reportHalfScreenPopupClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS16S1000000_38 aCallableS16S1000000_38) {
        JSONObject jsonObject;
        String str = aCallableS16S1000000_38.s0;
        if (str != null) {
            jsonObject = JsonUtilKt.toJsonObject(str);
        } else {
            jsonObject = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1490390omI.LIZ(eventMapBuilderNewBuilder, jsonObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_mask_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder", "com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder$reportHalfScreenPopupShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS16S1000000_38 aCallableS16S1000000_38) {
        C19440910uy c19440910uy = C19440910uy.LIZIZ;
        String str = aCallableS16S1000000_38.s0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1097329270) {
                if (iHashCode == -85276973 ? str.equals("switched") : !(iHashCode != 103149417 || !str.equals("login"))) {
                    c19440910uy.LIZ();
                    c19440910uy.LIZIZ(true);
                }
            } else if (str.equals("logout")) {
                synchronized (c19440910uy) {
                    C194855115e.LIZ("clearMemoryCache");
                    UserContactRelatedStorage userContactRelatedStorage = C19440910uy.LIZ;
                    if (userContactRelatedStorage != null) {
                        userContactRelatedStorage.LIZIZ();
                    }
                    C19440910uy.LIZ = null;
                }
                c19440910uy.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS16S1000000_38(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
