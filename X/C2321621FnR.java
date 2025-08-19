package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.locallife.live.lynx.impl.LiveLifeNativeModule;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.lynx.tasm.LynxEnv;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321621FnR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        InterfaceC2329271Fzm interfaceC2329271Fzm = (InterfaceC2329271Fzm) LiveLifeSaaSUtil.LJIILIIL.getValue();
        if (!interfaceC2329271Fzm.LIZ()) {
            Context contextLIZ = LiveLifeSaaSUtil.LIZ();
            Intrinsics.checkNotNull(contextLIZ, "null cannot be cast to non-null type android.app.Application");
            interfaceC2329271Fzm.LJ((Application) contextLIZ, AFLambdaS383S0000000_25.get$arr$(218), AFLambdaS348S0000000_50.get$arr$(270));
        } else {
            LynxEnv lynxEnvInst = LynxEnv.inst();
            if (lynxEnvInst == null) {
                return;
            }
            lynxEnvInst.registerModule("LiveLifeNativeModule", LiveLifeNativeModule.class);
        }
    }
}
