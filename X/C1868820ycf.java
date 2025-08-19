package X;

import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.log.Level;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ycf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868820ycf implements InterfaceC1869030yd0 {
    public boolean a;
    public final C1868610ycK b;

    public C1868820ycf(C1868610ycK c1868610ycK) {
        this.b = c1868610ycK;
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZIZ(String tag, String msg, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        C1868610ycK c1868610ycK = this.b;
        if (c1868610ycK != null) {
            c1868610ycK.LIZIZ(context.LIZJ, Level.Debug, tag, msg, context.LIZ, String.valueOf(context.LIZIZ));
        }
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZ(String tag, String msg, JSONObject params, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1868610ycK c1868610ycK = this.b;
        if (c1868610ycK != null) {
            c1868610ycK.LIZIZ(context.LIZJ, Level.Warn, tag, msg, context.LIZ, String.valueOf(context.LIZIZ));
        }
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZJ(String tag, String msg, JSONObject params, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(tag, TrackLoadSettingsAtom.TYPE)) {
            this.a = true;
        }
        C1868610ycK c1868610ycK = this.b;
        if (c1868610ycK != null) {
            c1868610ycK.LIZIZ(context.LIZJ, Level.Error, tag, msg, context.LIZ, String.valueOf(context.LIZIZ));
        }
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZLLL(String tag, String msg, JSONObject params, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1868610ycK c1868610ycK = this.b;
        if (c1868610ycK != null) {
            c1868610ycK.LIZIZ(context.LIZJ, Level.Info, tag, msg, context.LIZ, String.valueOf(context.LIZIZ));
        }
    }
}
