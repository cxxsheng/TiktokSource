package Y;

import X.C1169640gQx;
import X.C2218291BlA;
import X.InterfaceC1169670gR0;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS6S2100000_26 implements Callable {
    public final int $t;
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
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS6S2100000_26 aCallableS6S2100000_26) {
        SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
        if (!SearchIntermediatePrefetcher.LIZJ((Map) aCallableS6S2100000_26.l2)) {
            C1169640gQx c1169640gQx = InterfaceC1169670gR0.LIZ;
            String str = aCallableS6S2100000_26.s0;
            String str2 = aCallableS6S2100000_26.s1;
            c1169640gQx.getClass();
            C1169640gQx.LIZ("cancel", str, str2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS6S2100000_26 aCallableS6S2100000_26) {
        SearchIntermediatePrefetcher searchIntermediatePrefetcher = SearchIntermediatePrefetcher.LIZIZ;
        if (SearchIntermediatePrefetcher.LIZJ((Map) aCallableS6S2100000_26.l2)) {
            C1169640gQx c1169640gQx = InterfaceC1169670gR0.LIZ;
            String str = aCallableS6S2100000_26.s0;
            String str2 = aCallableS6S2100000_26.s1;
            c1169640gQx.getClass();
            C1169640gQx.LIZ("success", str, str2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS6S2100000_26 aCallableS6S2100000_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS6S2100000_26.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", aCallableS6S2100000_26.s0);
        eventMapBuilderNewBuilder.appendParam("page_name", "web_reader");
        eventMapBuilderNewBuilder.appendParam("page_type", aCallableS6S2100000_26.s1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("web_novel_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobWebNovelPageShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS6S2100000_26 aCallableS6S2100000_26) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = (ISchemaData) aCallableS6S2100000_26.l2;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        c2218291BlA.getClass();
        C2218291BlA.LIZLLL(iSchemaData, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", "web_reader");
        eventMapBuilderNewBuilder.appendParam("module_name", aCallableS6S2100000_26.s0);
        eventMapBuilderNewBuilder.appendParam("page_name", "web_reader");
        eventMapBuilderNewBuilder.appendParam("button_type", aCallableS6S2100000_26.s1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("web_novel_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper$mobWebNovelModuleClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS6S2100000_26(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
