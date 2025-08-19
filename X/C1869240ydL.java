package X;

import com.bytedance.locallife.tempo2.debug.module.log.Level;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ydL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869240ydL implements InterfaceC1869210ydI {
    public final C1869250ydM a;
    public boolean b;
    public String c;

    public C1869240ydL(C1869250ydM c1869250ydM) {
        this.a = c1869250ydM;
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZ(String tag, String msg, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1869250ydM c1869250ydM = this.a;
        if (c1869250ydM != null) {
            c1869250ydM.LIZIZ(tempoLogContext.LIZJ, Level.Debug, tag, msg, tempoLogContext.LIZ, String.valueOf(tempoLogContext.LIZIZ));
        }
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1869250ydM c1869250ydM = this.a;
        if (c1869250ydM != null) {
            c1869250ydM.LIZIZ(tempoLogContext.LIZJ, Level.Info, tag, msg, tempoLogContext.LIZ, String.valueOf(tempoLogContext.LIZIZ));
        }
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZLLL(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        if (Intrinsics.areEqual(tag, TrackLoadSettingsAtom.TYPE)) {
            this.b = true;
            this.c = msg;
        }
        C1869250ydM c1869250ydM = this.a;
        if (c1869250ydM != null) {
            c1869250ydM.LIZIZ(tempoLogContext.LIZJ, Level.Error, tag, msg, tempoLogContext.LIZ, String.valueOf(tempoLogContext.LIZIZ));
        }
    }

    @Override // X.InterfaceC1869210ydI
    public final void LJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
        C1869250ydM c1869250ydM = this.a;
        if (c1869250ydM != null) {
            c1869250ydM.LIZIZ(tempoLogContext.LIZJ, Level.Warn, tag, msg, tempoLogContext.LIZ, String.valueOf(tempoLogContext.LIZIZ));
        }
    }
}
