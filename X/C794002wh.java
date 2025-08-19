package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewFeedConfigExt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C794002wh {
    public static final Map<Integer, CustomViewFeedConfigExt> LIZ;
    public static boolean LIZIZ;

    static {
        new C794002wh();
        LIZ = new LinkedHashMap();
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        Integer numValueOf = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        if (numValueOf != null) {
            numValueOf.intValue();
            if (!LIZIZ && LIZ.isEmpty()) {
                ServiceManager.get();
                Set<CustomViewFeedConfigExt> setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt(false);
                if (setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt != null) {
                    for (CustomViewFeedConfigExt customViewFeedConfigExt : setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_customview_CustomViewFeedConfigExt) {
                        LIZ.put(Integer.valueOf(customViewFeedConfigExt.getAwemeType()), customViewFeedConfigExt);
                    }
                }
                LIZIZ = true;
            }
            if (((LinkedHashMap) LIZ).get(numValueOf) != null) {
                return true;
            }
        }
        return false;
    }
}
