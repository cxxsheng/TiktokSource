package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19908412oB {
    public ExitReason LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final C19908312oA LIZ() {
        AbstractC2194381Anh abstractC2194381AnhLIZIZ = C2191621AjF.LIZIZ();
        ExitReason exitReason = null;
        Object[] objArr = 0;
        if (abstractC2194381AnhLIZIZ != null) {
            MiniLunaPlayParams miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLIZIZ.LJIIJJI();
            if (miniLunaPlayParamsLJIIJJI == null) {
                miniLunaPlayParamsLJIIJJI = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
            }
            ExitReason exitReason2 = this.LIZ;
            if (exitReason2 instanceof C19902112nA) {
                return new C19908312oA(exitReason, miniLunaPlayParamsLJIIJJI, 1);
            }
            return new C19908312oA(exitReason2, miniLunaPlayParamsLJIIJJI);
        }
        return new C19908312oA(this.LIZ, objArr == true ? 1 : 0, 2);
    }

    public final void LIZIZ(final C19902512nE data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = new ExitReason(data) { // from class: X.12nD
            public final C19902512nE LIZIZ;
            public final ExitReason.Reason LIZJ;

            @Override // com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason
            public final ExitReason.Reason LIZIZ() {
                return this.LIZJ;
            }

            {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZIZ = data;
                this.LIZJ = ExitReason.Reason.POP_SHOW;
            }

            @Override // com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason
            public final void LIZ(EventMapBuilder eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                if (LIZJ()) {
                    return;
                }
                super.LIZ(eventMapBuilder);
                eventMapBuilder.appendParam("pop_from_action", this.LIZIZ.LIZ.getFrom());
                String str = this.LIZIZ.LIZIZ;
                if (str != null) {
                    eventMapBuilder.appendParam("mini_page", str);
                }
            }
        };
    }

    public final void LIZJ(AbstractC2194381Anh playerController) {
        Intrinsics.checkNotNullParameter(playerController, "playerController");
        final MiniLunaPlayParams miniLunaPlayParamsLJIIJJI = playerController.LJIIJJI();
        if (miniLunaPlayParamsLJIIJJI == null) {
            miniLunaPlayParamsLJIIJJI = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
        }
        this.LIZ = new ExitReason(miniLunaPlayParamsLJIIJJI) { // from class: X.12nA
            public final MiniLunaPlayParams LIZIZ;
            public final ExitReason.Reason LIZJ;

            @Override // com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason
            public final ExitReason.Reason LIZIZ() {
                return this.LIZJ;
            }

            {
                Intrinsics.checkNotNullParameter(miniLunaPlayParamsLJIIJJI, "playParams");
                this.LIZIZ = miniLunaPlayParamsLJIIJJI;
                this.LIZJ = ExitReason.Reason.AUDIO_PLAY;
            }

            @Override // com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason
            public final void LIZ(EventMapBuilder eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                if (LIZJ()) {
                    return;
                }
                super.LIZ(eventMapBuilder);
                MiniLunaLoggerUtil.LJFF(eventMapBuilder, this.LIZIZ);
            }
        };
    }
}
