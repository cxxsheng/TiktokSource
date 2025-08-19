package X;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17K9, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17K9 extends RecyclerView.ViewHolder implements InterfaceC619260OAn {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4425m = 0;
    public final VHeadView a;
    public final VHeadView b;
    public final TextView c;
    public final TextView d;
    public final Button e;
    public final InterfaceC21056717Lm f;
    public final DataCenter g;
    public int h;
    public final Context i;
    public final InterfaceC1456630ntq j;
    public Room k;
    public final HashMap<String, String> l;

    @Override // X.InterfaceC619260OAn
    public final String LJIILLIIL() {
        Room room = this.k;
        if (room != null) {
            return room.getIdStr();
        }
        return "";
    }

    public final AnchorLinkUserCenter h2() {
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            return C1456640ntr.LIZ().getLinkUserCenter();
        }
        DataCenter dataCenter = this.g;
        InterfaceC21056017Lf interfaceC21056017Lf = new InterfaceC21056017Lf() { // from class: X.17Ks
            @Override // X.InterfaceC21056017Lf
            public final long getChannelId() {
                int i = C17K9.f4425m;
                return 0L;
            }
        };
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ALogger.e("ttlive_anchor_link_users", "create empty AnchorLinkUserCenter");
        return new AnchorLinkUserCenter(dataCenter, interfaceC21056017Lf, 0);
    }

    @Override // X.InterfaceC619260OAn
    public final void LJIJI(String str) {
        this.l.put("enter_from", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_connectioninvite_anchoricon_show", this.l, Room.class);
    }

    public final boolean i2(User user) {
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            Iterator<User> it = h2().f.iterator();
            while (it.hasNext()) {
                if (UserIdCompat.CC.compareEqual(it.next().getIdStr(), user.getIdStr())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j2(User user) {
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            Iterator<User> it = h2().e.iterator();
            while (it.hasNext()) {
                if (UserIdCompat.CC.compareEqual(it.next().getIdStr(), user.getIdStr())) {
                    return true;
                }
            }
        }
        return false;
    }

    public C17K9(View view, InterfaceC21056717Lm interfaceC21056717Lm, DataCenter dataCenter) {
        super(view);
        InterfaceC1456630ntq.f2.getClass();
        this.j = C1456640ntr.LIZ();
        this.l = new HashMap<>();
        this.a = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.b = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m3s);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2r__res_0x7f0abaea);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xh6);
        this.e = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccr);
        this.f = interfaceC21056717Lm;
        this.g = dataCenter;
        this.i = view.getContext();
    }
}
