package X;

import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sa9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727900Sa9 {
    public static final /* synthetic */ int LIZ = 0;

    public static ASVEEditor LIZ(VEEditorResManager resManager, VERecordData recordData, int i, int i2, InterfaceC1755670vgA listener) {
        Intrinsics.checkNotNullParameter(resManager, "resManager");
        Intrinsics.checkNotNullParameter(recordData, "recordData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VEEditor vEEditorGenReverseVideo2 = VEEditor.genReverseVideo2(resManager, recordData, i, i2, listener);
        if (vEEditorGenReverseVideo2 != null) {
            return new ASVEEditor(vEEditorGenReverseVideo2);
        }
        return null;
    }
}
