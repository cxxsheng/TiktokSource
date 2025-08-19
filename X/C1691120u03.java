package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u03, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691120u03 extends C03O2 {
    public final Aweme LIZJ;
    public final FeedParam LIZLLL;

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        String eventType;
        String previousPage;
        String eventType2;
        String playSlideMethod;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FeedParam feedParam = this.LIZLLL;
        String str = "";
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        FeedParam feedParam2 = this.LIZLLL;
        String eventType3 = null;
        if (feedParam2 == null || (previousPage = feedParam2.getPreviousPage()) == null) {
            previousPage = "";
        }
        linkedHashMap.put("previous_page", previousPage);
        Aweme aweme = this.LIZJ;
        if (aweme != null && (playSlideMethod = aweme.getPlaySlideMethod()) != null) {
            str = playSlideMethod;
        }
        linkedHashMap.put("play_video_method", str);
        linkedHashMap.put("is_landscape_status", "0");
        if (PlayletPerfExp.LIZ().LJII()) {
            FeedParam feedParam3 = this.LIZLLL;
            if (feedParam3 != null) {
                eventType2 = feedParam3.getEventType();
            } else {
                eventType2 = null;
            }
            String strLJIIIZ = C1697090u9g.LJIIIZ(eventType2, "from_ce_item_id");
            if (strLJIIIZ != null) {
                linkedHashMap.put("from_ce_item_id", strLJIIIZ);
            }
            FeedParam feedParam4 = this.LIZLLL;
            if (feedParam4 != null) {
                eventType3 = feedParam4.getEventType();
            }
            String strLJIIIZ2 = C1697090u9g.LJIIIZ(eventType3, "from_group_type");
            if (strLJIIIZ2 != null) {
                linkedHashMap.put("from_group_type", strLJIIIZ2);
            }
        } else {
            MobTracker mobTracker = MobTracker.INSTANCE;
            FeedParam feedParam5 = this.LIZLLL;
            if (feedParam5 != null) {
                eventType3 = feedParam5.getEventType();
            }
            Aweme aweme2 = this.LIZJ;
            mobTracker.getClass();
            Map mapLJII = MobTracker.LJII(aweme2, eventType3, false);
            if (mapLJII != null) {
                Object obj = mapLJII.get("from_ce_item_id");
                if (obj != null) {
                    linkedHashMap.put("from_ce_item_id", obj);
                }
                Object obj2 = mapLJII.get("from_group_type");
                if (obj2 != null) {
                    linkedHashMap.put("from_group_type", obj2);
                    return linkedHashMap;
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691120u03(String scene, FeedParam feedParam, Aweme aweme) {
        super(scene, CollectionsKt__CollectionsKt.listOf((Object[]) new C03O3[]{new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_from", "previous_page", "from_group_id", "is_landscape_status"})), new C03O4("is_landscape_status", SetsKt__SetsKt.setOf((Object[]) new String[]{ProfileManager.VERSION, "0"}))}));
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = aweme;
        this.LIZLLL = feedParam;
    }
}
