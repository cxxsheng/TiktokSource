package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ug.bus.IUgBusService;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HBU, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C0HBU extends IUgBusService {
    boolean LJIIIIZZ();

    void LJIILL();

    void LJJIJ();

    void LJJJJJL();

    void LJJLIIIJLJLI(Bundle bundle);

    boolean LJJLJLI();

    Map<String, String> getHttpCommonParams();

    void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    void onEventV3(String str, JSONObject jSONObject);
}
