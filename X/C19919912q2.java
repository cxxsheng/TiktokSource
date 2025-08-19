package X;

import com.bytedance.imc.resource.model.AdjustType;

/* renamed from: X.12q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19919912q2 {
    public static final AdjustType LIZ(int i) throws Exception {
        switch (i) {
            case 1:
                return AdjustType.ShowAdjust;
            case 2:
                return AdjustType.ClickAdjust;
            case 3:
                return AdjustType.CloseAdjust;
            case 4:
                return AdjustType.ShowHide;
            case 5:
                return AdjustType.ClickHide;
            case 6:
                return AdjustType.CloseHide;
            default:
                throw new Exception("error adjust Type");
        }
    }
}
