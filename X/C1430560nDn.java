package X;

import com.bytedance.android.live.broadcast.api.interacttools.InteractTool;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430560nDn implements InteractTool {
    public final Sticker LIZ;
    public final String LIZIZ;
    public final C1424860n4b LIZJ;

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final InteractTool.InteractionPluginType LIZJ() {
        return InteractTool.InteractionPluginType.Effect;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final C1424860n4b LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.InteractTool
    public final String LIZ() {
        return this.LIZ.getEffectId();
    }

    public C1430560nDn(Sticker sticker, String str, C1424860n4b debugConfig) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(debugConfig, "debugConfig");
        this.LIZ = sticker;
        this.LIZIZ = str;
        this.LIZJ = debugConfig;
    }
}
