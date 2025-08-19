package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.retrofit2.SsResponse;
import dagger.Module;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@Module
/* renamed from: X.0OH5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OH5 {
    public static final C0OR4 LIZ = new InterfaceC620690OGa() { // from class: X.0OR4
        @Override // X.InterfaceC620690OGa
        public final Observable LIZ(FilterNullArrayList paramList, InterfaceC621870OKo interfaceC621870OKo, Class clazz, String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(paramList, "paramList");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Observable observableLIZIZ = C0OY9.LIZIZ(path, new C19887512ko(paramList, interfaceC621870OKo, clazz, path));
            Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "postUrlApi(...)");
            return observableLIZIZ;
        }

        @Override // X.InterfaceC620690OGa
        public final Observable LIZIZ(final FilterNullArrayList paramList, final InterfaceC621870OKo interfaceC621870OKo, final Class clazz, final String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(paramList, "paramList");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Observable observableLIZIZ = C0OY9.LIZIZ(path, new InterfaceC19884712kM() { // from class: X.12kp
                @Override // X.InterfaceC19884712kM
                public final C21386718g2 execute() {
                    FilterNullArrayList filterNullArrayList = paramList;
                    String str = path;
                    InterfaceC621870OKo interfaceC621870OKo2 = interfaceC621870OKo;
                    Class cls = clazz;
                    Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                    SsResponse<String> ssResponseLJ = C0OY9.LJ(str, filterNullArrayList);
                    if (interfaceC621870OKo2 != null) {
                        interfaceC621870OKo2.LIZ(ssResponseLJ);
                    }
                    return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJ, cls), mapLIZ, ssResponseLJ);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "getUrlApi(...)");
            return observableLIZIZ;
        }
    };
    public static final C620910OGw LIZIZ = new InterfaceC620900OGv() { // from class: X.0OGw
        @Override // X.InterfaceC620900OGv
        public final <T> T getLiveSettingValue(String key, T t2) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNull(t2);
            return (T) EComABUtils.getLiveSettingValue(key, t2);
        }
    };
    public static final C0OH4 LIZJ = new C0OG1() { // from class: X.0OH4
        /* JADX WARN: Type inference failed for: r0v1, types: [X.0OHA] */
        @Override // X.C0OG1
        public final C0OHA LIZ(final String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return new AbstractC621950OKw(eventName) { // from class: X.0OHA
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(eventName);
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                }
            };
        }
    };
}
