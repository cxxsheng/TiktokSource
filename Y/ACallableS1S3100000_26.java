package Y;

import X.C1217350hfu;
import X.C2218291BlA;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.CaptionClickMobEvent;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS1S3100000_26 implements Callable {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S3100000_26 aCallableS1S3100000_26) {
        String aid;
        CaptionClickMobEvent captionClickMobEvent = new CaptionClickMobEvent();
        captionClickMobEvent.LJJI("caption_type", "bubble");
        captionClickMobEvent.LJJI("video_source", "movie");
        Intrinsics.checkNotNull(captionClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        captionClickMobEvent.LJJIJIIJI(aCallableS1S3100000_26.s0);
        captionClickMobEvent.LJJZ(aCallableS1S3100000_26.s1);
        Aweme aweme = (Aweme) aCallableS1S3100000_26.l3;
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        captionClickMobEvent.LJJIJIL(aid);
        Aweme aweme2 = (Aweme) aCallableS1S3100000_26.l3;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        captionClickMobEvent.LJJIFFI(authorUid);
        captionClickMobEvent.LIZLLL("disappear_reason", aCallableS1S3100000_26.s2);
        C1217350hfu c1217350hfu = C1217350hfu.LIZ;
        C1217350hfu.LIZ((Aweme) aCallableS1S3100000_26.l3, captionClickMobEvent);
        captionClickMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S3100000_26 aCallableS1S3100000_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS1S3100000_26.l3;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", aCallableS1S3100000_26.s0);
        eventMapBuilderNewBuilder.appendParam("page_name", "web_reader");
        eventMapBuilderNewBuilder.appendParam("is_preload", aCallableS1S3100000_26.s1);
        eventMapBuilderNewBuilder.appendParam("page_type", aCallableS1S3100000_26.s2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_reader_content_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobWebReaderContentShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS1S3100000_26 aCallableS1S3100000_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS1S3100000_26.l3;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, aCallableS1S3100000_26.s0);
        eventMapBuilderNewBuilder.appendParam("duration", aCallableS1S3100000_26.s1);
        eventMapBuilderNewBuilder.appendParam("page_name", "web_reader");
        eventMapBuilderNewBuilder.appendParam("code", aCallableS1S3100000_26.s2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_catalog_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebCatalogLoadResult$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS1S3100000_26(Object obj, String str, String str2, String str3, int i) {
        this.$t = i;
        this.l3 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
