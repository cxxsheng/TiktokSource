package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import org.json.JSONObject;

/* renamed from: X.0g9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1158650g9E {
    Typeface LIZ();

    boolean LIZIZ();

    void LIZJ();

    void LIZLLL(Activity activity, String str);

    JSONObject LJ();

    void execute(Runnable runnable);

    int getAppId();

    String getCurrentTelcomCarrier();

    String getDeviceId();

    String getInstallId();

    void getLanguage();

    Activity getTopActivity();

    int getUpdateVersionCode();

    boolean isBasicMode();

    boolean isFeedTabSelected();

    boolean isLynxLoaded();

    boolean isMainActivity(Activity activity);

    boolean isNightMode();

    boolean isTaskTabSelected();

    boolean isTeenMode();

    void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback);

    boolean openSchema(Context context, String str);
}
