package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.aigc.AIGCSyncEffectProcessorImpl;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RKM extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final C0RKN b;
    public Effect c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
        this.b.LIZ();
    }

    public C0RKM(AIGCSyncEffectProcessorImpl processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.b = processor;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (C0RQX.LJJIJLIJ(session.LIZ) && !C0RQX.LJJIII(session.LIZ) && !C0RQX.LJJJ(session.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.c = effect;
        if (C0RQX.LJJIJLIJ(effect) && !C0RQX.LJJIII(session.LIZ) && !C0RQX.LJJJ(session.LIZ)) {
            this.b.LIZJ(session);
        }
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        Effect effect;
        String effectId;
        if (!C0RQX.LJJIJLIJ(this.c)) {
            return;
        }
        if (i == 17) {
            if (i2 == 9 && i3 == 3) {
                this.b.LIZLLL();
                return;
            }
            return;
        }
        if (i == 69) {
            if (i2 != 0 || i3 != 1 || (effect = this.c) == null || (effectId = effect.getEffectId()) == null || str == null) {
                return;
            }
            this.b.LJ(effectId, str);
            return;
        }
        if (i != 41 || str == null || str.length() == 0) {
            return;
        }
        this.b.LIZIZ(str);
    }
}
