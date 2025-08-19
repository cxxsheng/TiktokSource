package X;

import com.bytedance.scx.core.SCXMgr;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19797012Qz {
    public final SCXMgr.EngineType engineType;

    public final SCXMgr.EngineType getEngineType() {
        return this.engineType;
    }

    public AbstractC19797012Qz(SCXMgr.EngineType engineType) {
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        this.engineType = engineType;
    }
}
