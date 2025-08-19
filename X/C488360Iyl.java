package X;

import android.app.Application;
import android.content.Context;
import com.byted.mgl.merge.ext.engine.krypton.LynxKryptonEngineAbility;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.engine.MglGameEngineServiceImpl;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488360Iyl extends MglGameEngineServiceImpl {
    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.engine.MglGameEngineServiceImpl, com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineService
    public final IMglGameEngineAbility createGameEngine(Context context, GameEngineType engineType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        return new LynxKryptonEngineAbility((Application) context);
    }
}
