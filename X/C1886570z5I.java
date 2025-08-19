package X;

import com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886570z5I {
    public final ECImageXUrlEditorImpl.ECImageXTmplParamsEditor LIZ;
    public final InterfaceC404300FmT LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1886570z5I) {
            return CheckNpe.checkEqual(((C1886570z5I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECImageXUrlEditorImpl$ReplaceModel:%s,%s", LIZ());
    }

    public C1886570z5I(ECImageXUrlEditorImpl.ECImageXTmplParamsEditor prepareParamsEditor, C404190FmI replaceTmplModel) {
        Intrinsics.checkNotNullParameter(prepareParamsEditor, "prepareParamsEditor");
        Intrinsics.checkNotNullParameter(replaceTmplModel, "replaceTmplModel");
        this.LIZ = prepareParamsEditor;
        this.LIZIZ = replaceTmplModel;
    }
}
