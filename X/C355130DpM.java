package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355130DpM extends AbstractC355830DqU<C355260DpZ, C355230DpW> {
    public C355550Dq2<C355260DpZ, C355230DpW> LIZ;

    @Override // X.AbstractC355830DqU
    public final Map<String, Object> LIZIZ() {
        C355550Dq2<C355260DpZ, C355230DpW> c355550Dq2 = this.LIZ;
        if (c355550Dq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerContext");
            c355550Dq2 = null;
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("uplink_version", Long.valueOf(((C355260DpZ) c355550Dq2.LIZ).LJ().get())));
    }

    @Override // X.AbstractC355830DqU
    public final String LIZ() {
        C355550Dq2<C355260DpZ, C355230DpW> c355550Dq2 = this.LIZ;
        if (c355550Dq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerContext");
            c355550Dq2 = null;
        }
        String queryParam = c355550Dq2.LIZJ.LIZ.getSchemaModel().getQueryParam("shape");
        if (queryParam == null) {
            queryParam = "0";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/order/component/confirmOrderEdit/");
        sb.append("?buy_render_shape=");
        sb.append(queryParam);
        String strRelease = StringBuilderCache.release(sb);
        int i = C355660DqD.LIZ;
        if (ECAppInfoService.INSTANCE.isSaas()) {
            String strLIZIZ = C355660DqD.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("&webcast_appid=");
            sb2.append(strLIZIZ);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
