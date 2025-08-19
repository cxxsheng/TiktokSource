package X;

import android.content.Intent;
import android.net.Uri;
import com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j3U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270410j3U implements InterfaceC1270430j3W {
    public static final C1270410j3U LIZ = new C1270410j3U();

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility] */
    public static InterfaceC1270430j3W LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = MaterialAbAbility.LIZ;
        }
        return (InterfaceC1270430j3W) callScope.getCallResult().value;
    }

    @Override // X.InterfaceC1270430j3W
    public final boolean LIZ(Intent deeplinkIntent) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        return LIZLLL().LIZ(deeplinkIntent);
    }

    @Override // X.InterfaceC1270430j3W
    public final Uri LIZJ(Intent deeplinkIntent) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        return LIZLLL().LIZJ(deeplinkIntent);
    }

    @Override // X.InterfaceC1270430j3W
    public final boolean isMaterialAbSchema(Intent deeplinkIntent) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        return LIZLLL().isMaterialAbSchema(deeplinkIntent);
    }

    @Override // X.InterfaceC1270430j3W
    public final void LIZIZ(Intent deeplinkIntent, Function1<? super Uri, Unit> onFinish) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        LIZLLL().LIZIZ(deeplinkIntent, onFinish);
    }
}
