package X;

import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.LaunchMode;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1476310oPa implements InterfaceC1465410o80, C02OW<InterfaceC1466590o9u> {
    public final /* synthetic */ C1428370nAG a;
    public final /* synthetic */ C1476380oPh<InterfaceC1466590o9u> b;
    public final PluginContext c;
    public final LaunchMode d;
    public InterfaceC1476480oPr e;
    public final boolean f;
    public boolean g;
    public long h;
    public long i;

    @Override // X.InterfaceC1465410o80
    public final Long LIZLLL() {
        return Long.valueOf(this.h);
    }

    public final InterfaceC1466590o9u LJIIIZ() {
        return this.b.b;
    }

    @Override // X.C02OW
    public final List<InterfaceC1466590o9u> getListeners() {
        return this.b.a;
    }

    @Override // X.InterfaceC1465410o80
    public void onHide() {
        C1465310o7q.LJFF("LiveBasePlugin", "on lifecycle: onHide");
        this.h += System.currentTimeMillis() - this.i;
        InterfaceC1466590o9u interfaceC1466590o9uLJIIIZ = LJIIIZ();
        if (interfaceC1466590o9uLJIIIZ != null) {
            interfaceC1466590o9uLJIIIZ.hide();
        }
    }

    @Override // X.InterfaceC1465410o80
    public final void LJFF(C1474340oMP openApi) {
        Intrinsics.checkNotNullParameter(openApi, "openApi");
        this.e = openApi;
    }

    public final void LJIIJ(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.c.getRuntime().LJIIJJI(error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C02OW
    public final void bindDelegate(InterfaceC1466590o9u delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.b.b = delegate;
    }

    @Override // X.C02OW
    public void registerListener(InterfaceC1466590o9u listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.registerListener(listener);
    }

    public AbstractC1476310oPa(PluginContext pluginContext) {
        LaunchMode launchMode;
        String versionType;
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = new C1428370nAG();
        C1476380oPh<InterfaceC1466590o9u> c1476380oPh = new C1476380oPh<>();
        this.b = c1476380oPh;
        this.c = pluginContext;
        C1464590o6g pluginInfo = pluginContext.getPluginInfo();
        if (!C1431250nEu.LIZ(pluginInfo.LJI) && !OpenPlatformMiniAppDebugger.Companion.LIZIZ(pluginInfo.LJI)) {
            String str = pluginInfo.LJI;
            Intrinsics.checkNotNullParameter(str, "<this>");
            LiveSchemaInfo liveSchemaInfo = LiveSchemaInfo.Companion.parse(str);
            if (liveSchemaInfo != null) {
                versionType = liveSchemaInfo.getVersionType();
            } else {
                versionType = null;
            }
            if (Intrinsics.areEqual(versionType, "preview")) {
                launchMode = LaunchMode.FROM_PREVIEW;
            } else {
                launchMode = LaunchMode.FROM_PANEL;
            }
        } else {
            launchMode = LaunchMode.FROM_DEBUG;
        }
        this.d = launchMode;
        this.f = pluginContext.isAnchor();
        C1474860oNF c1474860oNF = PanelType.Companion;
        C02OV.LIZ(this, InterfaceC1466590o9u.class);
        c1476380oPh.registerListener(pluginContext);
        pluginContext.attachPlugin(this);
    }
}
