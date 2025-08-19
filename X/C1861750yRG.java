package X;

import com.bytedance.router.OpenResultCallback;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.service.EnterMessageListActivityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1861750yRG implements InterfaceC1863550yUA {
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // X.InterfaceC1863550yUA
    public final void LIZIZ() {
        PlatformAbility.LIZIZ.getGlobalPlane().LIZIZ();
    }

    @Override // X.InterfaceC1863550yUA
    public final void LIZ(EnterMessageListActivityParams params, OpenResultCallback openResultCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1863310yTm.LIZ(params, openResultCallback);
    }
}
