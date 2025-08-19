package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.0vNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744290vNo implements C0BC3 {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ C0MPG LIZIZ;

    @Override // X.C0BC3
    public final void LIZ(final String str) {
        new C2348771Gq8(this.LIZ, new InterfaceC2348781Gq9() { // from class: X.0vNn
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(CommentContent.obtain(this.LIZIZ.LIZIZ));
                arrayList.add(TextContent.obtain(str));
                C1724620us5 c1724620us5 = new C1724620us5();
                HashMap map = new HashMap();
                map.put("send_from_share", ProfileManager.VERSION);
                c1724620us5.LJJIFFI = map;
                c1724620us5.LIZIZ = "comment_send_msg";
                String uid = this.LIZIZ.LIZIZ.LJII.getUid();
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(C1717280ugF.LIZLLL(uid));
                c1743650vMmLIZIZ.LIZJ(uid);
                c1743650vMmLIZIZ.LIZ.LIZJ = arrayList;
                c1743650vMmLIZIZ.LJI(c1724620us5);
                c1743650vMmLIZIZ.LJII();
                DmtToast.makeNeutralToast(this.LIZIZ.LIZ, R.string.__res_0x7f114964, 1).show();
            }
        }).sendMsg();
    }

    public C1744290vNo(Context context, C0MPG c0mpg) {
        this.LIZ = context;
        this.LIZIZ = c0mpg;
    }
}
