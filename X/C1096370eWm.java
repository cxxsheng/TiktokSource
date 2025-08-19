package X;

import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1096370eWm {
    public NLE2VEEditor LIZ;

    public final VEEditor LJLJL() {
        return LJLJJLL().LIZLLL;
    }

    public final InterfaceExecutorC1096430eWs LJJJIL() {
        return (InterfaceExecutorC1096430eWs) LJLJJLL().LIZJ.getValue();
    }

    public final DefaultNLEIdVEIndexMapper LJJJJZ() {
        return LJLJJLL().LJJI();
    }

    public final NLE2VEEditor LJLJJLL() {
        NLE2VEEditor nLE2VEEditor = this.LIZ;
        if (nLE2VEEditor != null) {
            return nLE2VEEditor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nle2VEEditor");
        return null;
    }

    public final void LJLZ(NLE2VEEditor nLE2VEEditor) {
        if (nLE2VEEditor instanceof NLE2VEEditor) {
            Intrinsics.checkNotNullParameter(nLE2VEEditor, "<set-?>");
            this.LIZ = nLE2VEEditor;
        }
    }
}
