package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1538050q1A implements InterfaceC1538090q1E {
    public final InterfaceC1538090q1E LIZ;

    public void LIZJ(LynxViewBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // X.InterfaceC1538090q1E
    public final /* synthetic */ void LJI(boolean z) {
    }

    public void LJIIJ(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
    }

    public void LJIIJJI(LynxView lynxView, C1530490poy lynxMonitorConfig) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxMonitorConfig, "lynxMonitorConfig");
    }

    public void LJIIL(LynxView lynxView, LynxError lynxError) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
    }

    public void LJIILIIL(LynxView lynxView, LynxViewClient.ScrollInfo scrollInfo) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
    }

    public void LJIILJJIL(LynxView lynxView, LynxViewClient.ScrollInfo scrollInfo) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
    }

    public void LJIILL(int i, int i2, String type, String path) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
    }

    public C1538050q1A() {
        this(null);
    }

    @Override // X.InterfaceC1538090q1E
    public final void onBeforeGlobalPropsInitialize() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onBeforeGlobalPropsInitialize();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onBeforeInitialPropsInitialize() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onBeforeInitialPropsInitialize();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onBeforeJsbRegister() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onBeforeJsbRegister();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onCardLoadStart() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onCardLoadStart();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onEngineLoadEnd() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onEngineLoadEnd();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onEngineLoadStart() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onEngineLoadStart();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onGlobalPropsInitialized() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onGlobalPropsInitialized();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onInitialPropsInitialized() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onInitialPropsInitialized();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onJsbRegistered() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onJsbRegistered();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void onLynxEnvInitialized() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onLynxEnvInitialized();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void onRelease() {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onRelease();
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void onBeforeLynxEnvInitialize(boolean z) {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onBeforeLynxEnvInitialize(z);
        }
    }

    public C1538050q1A(InterfaceC1538090q1E interfaceC1538090q1E) {
        this.LIZ = interfaceC1538090q1E;
    }

    @Override // X.InterfaceC1538090q1E
    public final void LIZLLL(Js2JavaCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LIZLLL(call);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void LJIIIIZZ(LynxView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LJIIIIZZ(view);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onBeforeCreateRenderData(View hybridView) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onBeforeCreateRenderData(hybridView);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onPageFinished(View view, String str) {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onPageFinished(view, str);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onTemplateLoaded(View view, boolean z) {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onTemplateLoaded(view, z);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void LJII(View view, C1532030prS resourceInfo) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LJII(view, resourceInfo);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void LJIIIZ(JSONObject data, Js2JavaCall call) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LJIIIZ(data, call);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onCreateRenderData(hybridView, stateKeys);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void LIZ(LynxView lynxView, String str, String str2) {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LIZ(lynxView, str, str2);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public void LIZIZ(View view, String str, String str2) {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LIZIZ(view, str, str2);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void LJ(View view, String str, Bitmap bitmap, boolean z) {
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LJ(view, str, bitmap, z);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void LJFF(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Long> performInfo) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(performInfo, "performInfo");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.LJFF(url, resType, type, performInfo);
        }
    }

    @Override // X.InterfaceC1538090q1E
    public final void onBeforeLoadRequest(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(resType, "resType");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1538090q1E interfaceC1538090q1E = this.LIZ;
        if (interfaceC1538090q1E != null) {
            interfaceC1538090q1E.onBeforeLoadRequest(url, resType, type, map);
        }
    }
}
