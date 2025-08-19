package X;

import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Teg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756190Teg implements InterfaceC752280TWd {
    public C0GU1 LIZ;

    @Override // X.InterfaceC752280TWd
    public final void LIZ(IFetchEffectChannelListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ == null) {
            this.LIZ = EffectPlatformExtension.LIZIZ(CukaieManifest.LIZ(), true, null);
        }
        C0GU1 c0gu1 = this.LIZ;
        if (c0gu1 != null) {
            c0gu1.LJIILL("editingeffect", false, listener);
        }
    }
}
