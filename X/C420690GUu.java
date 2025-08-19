package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.message.aigc.UnifyAIGCEffectProcessorImpl;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420690GUu extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int d = 0;
    public final InterfaceC418360GLv b;
    public Effect c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
        this.b.LIZ();
    }

    public C420690GUu(UnifyAIGCEffectProcessorImpl processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.b = processor;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.c = effect;
        return C0RQX.LJJIII(effect);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.c = effect;
        if (C0RQX.LJJIII(effect)) {
            this.b.LIZJ(this.c);
        }
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (!C0RQX.LJJIII(this.c)) {
            return;
        }
        if ((i == 41 || i == 69) && str != null && str.length() != 0) {
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessageReceived::interfaceName=");
            sb.append(this);
            sb.append(", json=");
            sb.append(str);
            C1G59.LJII(aIGCSyncEffect, "aigc_unify", StringBuilderCache.release(sb));
            Integer numValueOf = Integer.valueOf(i3);
            if (str != null && str.length() != 0) {
                this.b.LIZIZ(numValueOf, str);
            }
        }
    }
}
