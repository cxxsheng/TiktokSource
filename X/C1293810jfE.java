package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi_anchor_card.MapTypeAdapter;
import com.ss.android.ugc.aweme.poi.api.PoiAnchorCardApi;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293810jfE {
    public static final /* synthetic */ C1293810jfE LIZ = new C1293810jfE();
    public static final Gson LIZIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeHierarchyAdapter(Map.class, new MapTypeAdapter());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LIZIZ = gsonCreate;
    }

    public static PoiAnchorCardApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addConverterFactory(GsonConverterFactory.create(LIZIZ)).build().create(PoiAnchorCardApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiAnchorCardApi) objCreate;
    }
}
