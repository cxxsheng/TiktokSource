package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.04Iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1117704Iq {
    public static void LIZ(C1116204Ib c1116204Ib, C04IW c04iw, Room room, int i) {
        if (((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isEnablePersonalRecommend()) {
            ToastUtil.centerToast(i);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119557);
        }
        InterfaceC1117404In interfaceC1117404In = c04iw.LJII;
        if (interfaceC1117404In != null) {
            interfaceC1117404In.gK(room, c1116204Ib.LJIILJJIL, Long.valueOf(c1116204Ib.LIZLLL.getLong("enter_preview_time", 0L)));
        }
    }
}
