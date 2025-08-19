package X;

import X.C590840Mzf;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588530Mvw {
    public static final void LIZ(final String eventName, final String btm, final Map params, final C590830Mze c590830Mze, final Map globalProps, final Map map) {
        Intrinsics.checkNotNullParameter(c590830Mze, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.util.ReporterKt$reportEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final String str = eventName;
                final String str2 = btm;
                final Map<String, Object> map2 = params;
                final C590840Mzf c590840Mzf = c590830Mze;
                final Map<String, Object> map3 = globalProps;
                final Map<String, String> map4 = map;
                Single.fromCallable(new Callable() { // from class: X.0MvY
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String string;
                        boolean z = C583730MoC.LIZ;
                        String eventName2 = str;
                        String btm2 = str2;
                        Map<String, Object> params2 = map2;
                        C590840Mzf mallContext = c590840Mzf;
                        Map<String, ? extends Object> globalProps2 = map3;
                        Map<String, String> map5 = map4;
                        Intrinsics.checkNotNullParameter(eventName2, "eventName");
                        Intrinsics.checkNotNullParameter(btm2, "btm");
                        Intrinsics.checkNotNullParameter(params2, "params");
                        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
                        Intrinsics.checkNotNullParameter(globalProps2, "globalProps");
                        if (eventName2.length() != 0) {
                            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName2), TuplesKt.to("btm", btm2), TuplesKt.to("params", params2));
                            if (map5 != null) {
                                mapMutableMapOf.put("filterInfo", map5);
                            }
                            Object obj = globalProps2.get("video_guide_mall");
                            if (obj != null) {
                                string = obj.toString();
                            } else {
                                string = null;
                            }
                            String strLJIIJJI = C589700Mxp.LJIIJJI(string);
                            if (strLJIIJJI != null) {
                                mapMutableMapOf.put("video_guide_mall", strLJIIJJI);
                            }
                            mallContext.b.LJJLIIIJILLIZJL.LIZ(mapMutableMapOf, globalProps2, null, C583730MoC.LIZ);
                        }
                        return Unit.INSTANCE;
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
                return Unit.INSTANCE;
            }
        });
    }
}
