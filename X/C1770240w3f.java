package X;

import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0w3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770240w3f {
    public static final /* synthetic */ int LIZJ = 0;
    public C1761130voy LIZ;
    public final C1770340w3p LIZIZ = new InterfaceC1761170vp2() { // from class: X.0w3p
        @Override // X.InterfaceC1761170vp2
        public final void LIZ() {
            this.LIZ.getClass();
            this.LIZ.getClass();
            this.LIZ.getClass();
        }
    };

    public final boolean LIZ() {
        C1761130voy c1761130voy = this.LIZ;
        if (c1761130voy != null) {
            return c1761130voy.LIZJ;
        }
        return false;
    }

    public final void LIZIZ(final Function1 callback) {
        C1761130voy c1761130voy;
        VEEditor vEEditor;
        VEEditor vEEditor2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZ() && (c1761130voy = this.LIZ) != null && c1761130voy.LIZJ) {
            final Ref.IntRef intRef = new Ref.IntRef();
            int duration = 0;
            intRef.element = 0;
            if (c1761130voy.LIZJ && (vEEditor = c1761130voy.LIZ) != null && vEEditor.getDuration() < 0) {
                if (c1761130voy.LIZJ && (vEEditor2 = c1761130voy.LIZ) != null) {
                    duration = vEEditor2.getDuration();
                }
                intRef.element = duration;
            }
            InterfaceC730860Sev interfaceC730860Sev = new InterfaceC730860Sev() { // from class: X.0JhC
                @Override // X.InterfaceC730860Sev
                public final void LIZ(int i) {
                    callback.invoke(Integer.valueOf(intRef.element));
                }
            };
            VEEditor vEEditor3 = c1761130voy.LIZ;
            if (vEEditor3 != null) {
                vEEditor3.seek(intRef.element, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LAST_Accurate_Clear, interfaceC730860Sev);
            }
        }
    }

    public final void LIZJ(float f, float f2) throws JSONException {
        VEEditor vEEditor;
        C1761130voy c1761130voy = this.LIZ;
        if (c1761130voy != null && c1761130voy.LIZJ && (vEEditor = c1761130voy.LIZ) != null) {
            vEEditor.setDisplayState(f, f2, 0.0f, 0, 0);
        }
    }
}
