package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.pendant_base.normalize.component.INormalizedNetApi;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.0aY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943430aY6 {
    public static final INormalizedNetApi LIZ = (INormalizedNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(C1138670fd0.LIZIZ).build().create(INormalizedNetApi.class);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static RequestBody LIZ(String str) {
        JsonObject jsonObject;
        ALog.i("NormalizedNet", "generateRequestBody is called, extra = " + str + '.');
        try {
            jsonObject = (JsonObject) GsonHolder.LIZIZ().getGson().fromJson(str, JsonObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.nor3.com3.nor16", "gerebo", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("NormalizedNet", "JsonObject error msg = " + th.getMessage());
            jsonObject = new JsonObject();
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), jsonObject.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        return requestBodyCreate;
    }
}
