package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.redpacket.api.IRedPacketRequestApi;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.0aSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940110aSk {
    public static final IRedPacketRequestApi LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (IRedPacketRequestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(IRedPacketRequestApi.class);
    }

    public static Observable LIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("token", token);
        IRedPacketRequestApi iRedPacketRequestApi = LIZ;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        return iRedPacketRequestApi.getRedPacketDetailApi(requestBodyCreate);
    }
}
