package Y;

import X.C2218291BlA;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS1S2100100_26 implements Callable {
    public final int $t;
    public long j3;
    public Object l2;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS1S2100100_26 aCallableS1S2100100_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS1S2100100_26.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", aCallableS1S2100100_26.j3);
        eventMapBuilderNewBuilder.appendParam("page_type", aCallableS1S2100100_26.s0);
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(aCallableS1S2100100_26.s1)) {
            eventMapBuilderNewBuilder.appendParam("url", aCallableS1S2100100_26.s1);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_dom_ready", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobDomReadyInner$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S2100100_26 aCallableS1S2100100_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS1S2100100_26.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", aCallableS1S2100100_26.j3);
        eventMapBuilderNewBuilder.appendParam("page_type", aCallableS1S2100100_26.s0);
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(aCallableS1S2100100_26.s1)) {
            eventMapBuilderNewBuilder.appendParam("url", aCallableS1S2100100_26.s1);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_fmp", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobFMPInner$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS1S2100100_26 aCallableS1S2100100_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS1S2100100_26.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", aCallableS1S2100100_26.j3);
        eventMapBuilderNewBuilder.appendParam("page_type", aCallableS1S2100100_26.s0);
        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(aCallableS1S2100100_26.s1)) {
            eventMapBuilderNewBuilder.appendParam("url", aCallableS1S2100100_26.s1);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_web_load_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobSearchWebLoadEndInner$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS1S2100100_26(long j, ISchemaData iSchemaData, String str, String str2, int i) {
        this.$t = i;
        this.l2 = iSchemaData;
        this.j3 = j;
        this.s0 = str;
        this.s1 = str2;
    }
}
