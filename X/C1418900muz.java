package X;

import android.app.Activity;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0muz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418900muz implements InterfaceC945780abt {
    public final /* synthetic */ IJSBridgeManager LIZ;

    @Override // X.InterfaceC945780abt
    public final InterfaceC1413200mln getContainer() {
        return null;
    }

    @Override // X.InterfaceC945780abt
    public final JsBridge2 LIZ() {
        return this.LIZ.getJSBridge2();
    }

    @Override // X.InterfaceC945780abt
    public final List<String> LIZIZ() {
        return new ArrayList();
    }

    @Override // X.InterfaceC945780abt
    public final Activity getActivity() {
        return this.LIZ.getActivity();
    }

    public C1418900muz(IJSBridgeManager iJSBridgeManager) {
        this.LIZ = iJSBridgeManager;
    }

    @Override // X.InterfaceC945780abt
    public final <T> void sendJsEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.sendJSEvent(name, data);
    }
}
