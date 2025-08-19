package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298460jmj implements C0RNN {
    public static final C1298460jmj LIZ = new C1298460jmj();
    public static final ArrayList<InterfaceC1298450jmi> LIZIZ = new ArrayList<>();

    @Override // X.C0RNN
    public void onEvent(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC1298450jmi> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onEvent(eventName, params);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.teen.common.TeenMobHelper", "com.ss.android.ugc.aweme.teen.common.TeenMobHelper", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // X.C0RNN
    public void onEvent(String eventName, Function1<? super EventMapBuilder, Unit> paramsBlock) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramsBlock, "paramsBlock");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        paramsBlock.invoke(eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Iterator<InterfaceC1298450jmi> it = LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1298450jmi next = it.next();
            Intrinsics.checkNotNull(mapBuilder);
            next.onEvent(eventName, mapBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, mapBuilder, "com.ss.android.ugc.aweme.teen.common.TeenMobHelper", "com.ss.android.ugc.aweme.teen.common.TeenMobHelper", "onEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
