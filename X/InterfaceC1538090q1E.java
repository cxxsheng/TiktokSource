package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.lynx.tasm.LynxView;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import org.json.JSONObject;

/* renamed from: X.0q1E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1538090q1E {
    void LIZ(LynxView lynxView, String str, String str2);

    void LIZIZ(View view, String str, String str2);

    void LIZLLL(Js2JavaCall js2JavaCall);

    void LJ(View view, String str, Bitmap bitmap, boolean z);

    void LJFF(String str, AnnieResType annieResType, IHybridComponent.HybridType hybridType, Map<String, Long> map);

    void LJI(boolean z);

    void LJII(View view, C1532030prS c1532030prS);

    void LJIIIIZZ(LynxView lynxView);

    void LJIIIZ(JSONObject jSONObject, Js2JavaCall js2JavaCall);

    void onBeforeCreateRenderData(View view);

    void onBeforeGlobalPropsInitialize();

    void onBeforeInitialPropsInitialize();

    void onBeforeJsbRegister();

    void onBeforeLoadRequest(String str, AnnieResType annieResType, IHybridComponent.HybridType hybridType, Map<String, Object> map);

    void onBeforeLynxEnvInitialize(boolean z);

    void onCardLoadStart();

    void onCreateRenderData(View view, Set<String> set);

    void onEngineLoadEnd();

    void onEngineLoadStart();

    void onGlobalPropsInitialized();

    void onInitialPropsInitialized();

    void onJsbRegistered();

    void onLynxEnvInitialized();

    void onPageFinished(View view, String str);

    void onRelease();

    @Deprecated(message = "使用 onTemplateLoaded(view: View?, resourceInfo: ResourceInfo) 替代")
    void onTemplateLoaded(View view, boolean z);
}
