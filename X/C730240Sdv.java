package X;

import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730240Sdv {
    public final NLEEditor LIZ;
    public final boolean LIZIZ;
    public final ViewModelStoreOwner LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final float LJFF;
    public final float LJI;
    public final boolean LJII;
    public final float LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Boolean.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C730240Sdv) {
            return CheckNpe.checkEqual(((C730240Sdv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C730240Sdv(NLEEditor editor, boolean z, ADVEditorLegacyApi viewModelStoreOwner, boolean z2, float f, float f2, boolean z3, float f3, int i, int i2) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.LIZ = editor;
        this.LIZIZ = z;
        this.LIZJ = viewModelStoreOwner;
        this.LIZLLL = false;
        this.LJ = z2;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = z3;
        this.LJIIIIZZ = f3;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
    }
}
