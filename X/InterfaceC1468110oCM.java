package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0oCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1468110oCM extends InterfaceC1467700oBh {
    void LIZJ(String str);

    boolean LIZLLL();

    C15964066t getAnchorMiniGameWidgetDescriptor();

    Map<String, String> getMiniGameAppCommonLogMap();

    C1467650oBc getPreviewMiniGameWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam);

    void handleCommonJSBInvoke(String str, JsonObject jsonObject, Function1<? super JsonObject, Unit> function1);

    void mount(Context context, C1463530o4y c1463530o4y);

    void openBottomFeaturePanel(Context context, JSONObject jSONObject);

    void previewItemClick(Context context);

    void previewSwitchTask(String str, String str2);

    void reportMiniGameAppLog(String str, HashMap<String, String> map);

    void setMountStatus(boolean z);

    void unmount();
}
