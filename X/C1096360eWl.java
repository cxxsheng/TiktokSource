package X;

import com.bytedance.ies.nle.editor_jni.INLEFilterRuntime;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEComposerFilterParam;
import java.util.ArrayList;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096360eWl extends C1096370eWm implements INLEFilterRuntime {
    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final int LJJIJ() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.doLensOneKeyHdrDetect();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final float LIZ(String str) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301.0f;
        }
        return vEEditorLJLJL.getColorFilterIntensity(str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final int LJLLILLLL(String nleSlotUUID, ArrayList nodePaths, ArrayList nodeKeys, ArrayList nodeValues) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        Intrinsics.checkNotNullParameter(nodeValues, "nodeValues");
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIIIZZ = LJJJJZ().LJIIIIZZ(NLEResType.COMPOSER.swigValue());
        if (numLJIIIIZZ == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIIIZZ.intValue();
        }
        VEComposerFilterParam vEComposerFilterParam = new VEComposerFilterParam();
        vEComposerFilterParam.autoDump = true;
        Object[] array = nodePaths.toArray(new String[0]);
        if (array != null) {
            String[] strArr = (String[]) array;
            Object[] array2 = nodeKeys.toArray(new String[0]);
            if (array2 != null) {
                vEComposerFilterParam.updateMultiComposerNodes(strArr, (String[]) array2, CollectionsKt___CollectionsKt.toFloatArray(nodeValues));
                VEEditor vEEditorLJLJL = LJLJL();
                if (vEEditorLJLJL == null) {
                    return -301;
                }
                return vEEditorLJLJL.updateTrackFilterParam(iIntValue, vEComposerFilterParam);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEFilterRuntime
    public final int LJLJJL(String str, double d, double d2, double d3, double d4, double d5) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }
}
