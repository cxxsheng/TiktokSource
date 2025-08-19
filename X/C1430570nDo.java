package X;

import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430570nDo implements InteractTool {
    public final String LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final InteractTool.InteractionPluginType LIZJ() {
        return InteractTool.InteractionPluginType.MiniApp;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final C1424860n4b LIZLLL() {
        return new C1424860n4b(0);
    }

    public C1430570nDo(String pluginId, String str) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        this.LIZ = pluginId;
        this.LIZIZ = str;
    }
}
