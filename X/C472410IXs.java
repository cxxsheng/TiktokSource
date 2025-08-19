package X;

import android.content.Context;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.tt.miniapp.report.timeline.TLPoint;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472410IXs {
    @JvmStatic
    public static TMGRuntime LIZ(Context context, BaseBundleModel baseBundle, GameEngineType engineType, boolean z, boolean z2, boolean z3, String gameEngineType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(gameEngineType, "gameEngineType");
        TLPoint tLPoint = new TLPoint("create_jsEngine_begin");
        TMGRuntime tMGRuntime = new TMGRuntime(context, baseBundle, engineType, z, z2, z3, gameEngineType);
        TLPoint tLPoint2 = new TLPoint("create_jsEngine_end");
        tMGRuntime.LJIJJLI.addNoClearPoint(tLPoint);
        tMGRuntime.LJIJJLI.addNoClearPoint(tLPoint2);
        return tMGRuntime;
    }
}
