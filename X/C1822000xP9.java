package X;

import com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;

/* renamed from: X.0xP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822000xP9 implements InterfaceC1819140xKX {
    public final /* synthetic */ SingleMemberDisplayDelegate LIZ;

    public C1822000xP9(SingleMemberDisplayDelegate singleMemberDisplayDelegate) {
        this.LIZ = singleMemberDisplayDelegate;
    }

    public final String LIZ(IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle) {
        if (iAvCallViewController$AvCallPreviewStyle != null) {
            int i = C1821980xP7.LIZ[iAvCallViewController$AvCallPreviewStyle.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (this.LIZ.i) {
                        return "friend";
                    }
                    return "me";
                }
                return null;
            }
            return "half";
        }
        return null;
    }
}
