package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621800OKh extends ECEventV3 {
    public C621800OKh() {
        super("livesdk_ec_room_enter", 0);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.event.ECEventV3
    public final void LJII() {
        String strLJFF;
        C622160OLr c622160OLr = this.LIZJ;
        String strLJFF2 = "";
        if (c622160OLr == null) {
            strLJFF = "";
        } else {
            strLJFF = c622160OLr.LJFF("enter_from_merge");
        }
        C622160OLr c622160OLr2 = this.LIZJ;
        if (c622160OLr2 != null) {
            strLJFF2 = c622160OLr2.LJFF("enter_method");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJFF);
        sb.append("_temai_");
        sb.append(strLJFF2);
        LIZLLL("source_page", StringBuilderCache.release(sb));
        super.LJII();
    }
}
