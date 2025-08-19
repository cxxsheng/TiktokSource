package X;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;

/* renamed from: X.17KD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17KD extends RecyclerView.ViewHolder implements InterfaceC619180OAf {
    public final VHeadView a;
    public final VHeadView b;
    public final TextView c;
    public final HSImageView d;
    public final TextView e;
    public final Button f;
    public final InterfaceC21057017Lp g;
    public int h;
    public final InterfaceC306520Bt9 i;
    public Room j;

    @Override // X.InterfaceC619180OAf
    public final void LJIJI(String str) {
    }

    @Override // X.InterfaceC619180OAf
    public final String LJIILLIIL() {
        Room room = this.j;
        if (room != null) {
            return room.getIdStr();
        }
        return "";
    }

    public final boolean h2(User user) {
        InterfaceC306520Bt9 interfaceC306520Bt9 = this.i;
        if (interfaceC306520Bt9 != null) {
            Iterator<User> it = interfaceC306520Bt9.getLinkUserCenter().LLILII().iterator();
            while (it.hasNext()) {
                if (UserIdCompat.CC.compareEqual(it.next().getIdStr(), user.getIdStr())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public C17KD(View view, InterfaceC21057017Lp interfaceC21057017Lp) {
        super(view);
        InterfaceC306520Bt9.Y2.getClass();
        this.i = C306510Bt8.LIZ();
        this.a = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.b = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m3s);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2r__res_0x7f0abaea);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9r);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._154_res_0x7f0ab6cb);
        this.f = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccr);
        this.g = interfaceC21057017Lp;
    }
}
