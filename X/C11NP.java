package X;

import android.content.Context;
import com.bytedance.android.gamecp.business.download.GameCenterStrategy$doSubscribe$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.11NP, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C11NP {
    void LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2, GameCenterStrategy$doSubscribe$1 gameCenterStrategy$doSubscribe$1);

    void LIZIZ(Function1<Object, Unit> function1, Function2<Object, ? super String, Unit> function2);

    void action(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void cancelDownload(Context context, JSONObject jSONObject, JSONObject jSONObject2);

    void unSubscribe(Context context, JSONObject jSONObject, JSONObject jSONObject2);
}
