package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14MW extends C1231650i2y implements InterfaceC1067450dm8 {
    public final FeedScene g;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    public C14MW() {
        super(MapsKt__MapsKt.mapOf(TuplesKt.to(C2MobEventName.LIKE_ACTION, new C20293814Mb()), TuplesKt.to(C2MobEventName.DISLIKE, new C20293714Ma()), TuplesKt.to(C2MobEventName.STAY_TIME, new AbstractC20294214Mf() { // from class: X.14MY
            {
                C2MobEventName c2MobEventName = C2MobEventName.STAY_TIME;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_outer", ProfileManager.VERSION);
                String str = C14MK.LIZIZ;
                if (str == null) {
                    str = C14MK.LIZLLL;
                }
                C14MK.LIZLLL = null;
                eventMapBuilderNewBuilder.appendParam("pre_enter_method", str);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                return mapBuilder;
            }
        })), 0, 30);
        C14MB c14mb = new C14MB(FeedScene.ID.HOMEPAGE_HANGOUT);
        String eventType = C1BKR.LIZIZ.getEventType();
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        c14mb.LIZIZ = eventType;
        c14mb.LIZJ = 39;
        c14mb.LJ = this;
        this.g = c14mb.LIZ();
        for (Object obj : this.a.values()) {
            if (obj instanceof C14MZ) {
                ((C14MZ) obj).LIZ(this.g);
            }
        }
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
        params.LIZJ("0", "is_related_sug", false, "default");
        C1068800doJ.LIZJ(params, "pre_enter_method", C14MK.LIZIZ, "default");
    }

    @Override // X.C1231650i2y
    public final Map<String, String> LIZ(C1BBI cardMobInfo) {
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        String strLJFF = C1671410tUG.LJFF(cardMobInfo.LIZ);
        String strLJI = C1671410tUG.LJI(cardMobInfo.LIZ);
        String strLJ = C1671410tUG.LJ(cardMobInfo.LIZ);
        String strLIZ = C1671410tUG.LIZ(cardMobInfo.LIZ);
        HashMap map = new HashMap();
        if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
            Intrinsics.checkNotNull(strLJFF);
            map.put("search_query_all", strLJFF);
        }
        if (StringExtKt.isNotNullOrEmpty(strLJI)) {
            Intrinsics.checkNotNull(strLJI);
            map.put("sim_score", strLJI);
        }
        if (StringExtKt.isNotNullOrEmpty(strLJ)) {
            Intrinsics.checkNotNull(strLJ);
            map.put("keyphrase_recall_type", strLJ);
        }
        if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
            Intrinsics.checkNotNull(strLIZ);
            map.put("content_understand_info", strLIZ);
        }
        return map;
    }
}
