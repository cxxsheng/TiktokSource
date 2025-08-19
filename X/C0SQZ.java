package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectApplyType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SQZ {
    public static EditPageAdvanceEditEffectMobModel LIZ(C712040Rpf c712040Rpf) {
        String str;
        Intrinsics.checkNotNullParameter(c712040Rpf, "<this>");
        String str2 = c712040Rpf.LJI;
        String str3 = c712040Rpf.LIZ;
        String str4 = c712040Rpf.LJIIIZ;
        int i = c712040Rpf.LJIIJ;
        int i2 = c712040Rpf.LJIIIIZZ;
        if (i2 == ADVEditorEffectApplyType.PERSONAL_EFFECT.getType()) {
            str = "人物";
        } else if (i2 == ADVEditorEffectApplyType.GRAPHIC_EFFECT.getType()) {
            str = "画面";
        } else {
            str = "";
        }
        return new EditPageAdvanceEditEffectMobModel(str2, str3, str, str4, i);
    }
}
