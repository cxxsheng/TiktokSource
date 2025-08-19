package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PkTagsContainerView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveAnchorLinkInfoView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17KB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17KB extends RecyclerView.ViewHolder implements Observer<KVData>, InterfaceC619260OAn {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4426t = 0;
    public final VHeadView a;
    public final VHeadView b;
    public final VHeadView c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public final HSImageView i;
    public final TextView j;
    public final TextView k;
    public final C17KX l;

    /* renamed from: m, reason: collision with root package name */
    public int f4427m;
    public final DataCenter n;
    public final PkTagsContainerView o;
    public final ScreenLiveAnchorLinkInfoView p;
    public final Context q;
    public final InterfaceC1456630ntq r;
    public RivalsSearchAnchorInfo s;

    @Override // X.InterfaceC619260OAn
    public final String LJIILLIIL() {
        String str = this.s.secUserId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final AnchorLinkUserCenter h2() {
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            return C1456640ntr.LIZ().getLinkUserCenter();
        }
        DataCenter dataCenter = this.n;
        InterfaceC21056017Lf interfaceC21056017Lf = new InterfaceC21056017Lf() { // from class: X.17Kt
            @Override // X.InterfaceC21056017Lf
            public final long getChannelId() {
                int i = C17KB.f4426t;
                return 0L;
            }
        };
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ALogger.e("ttlive_anchor_link_users", "create empty AnchorLinkUserCenter");
        return new AnchorLinkUserCenter(dataCenter, interfaceC21056017Lf, 0);
    }

    @Override // X.InterfaceC619260OAn
    public final void LJIJI(String str) {
        RivalsSearchAnchorInfo rivalsSearchAnchorInfo = this.s;
        if (rivalsSearchAnchorInfo != null && rivalsSearchAnchorInfo.getRoom() != null) {
            this.s.getRoomId();
        }
    }

    public final boolean i2(IBaseUser iBaseUser) {
        AnchorLinkUserCenter anchorLinkUserCenterH2 = h2();
        if (anchorLinkUserCenterH2 != null && iBaseUser != null) {
            Iterator<User> it = anchorLinkUserCenterH2.f.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), C1639270seQ.LIZ(iBaseUser))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean j2(IBaseUser iBaseUser) {
        AnchorLinkUserCenter anchorLinkUserCenterH2 = h2();
        if (anchorLinkUserCenterH2 != null && iBaseUser != null) {
            Iterator<User> it = anchorLinkUserCenterH2.e.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), C1639270seQ.LIZ(iBaseUser))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getData() != null) {
            if ("data_pk_match_state".equals(kVData.getKey())) {
                if (kVData.getData().equals(1)) {
                    this.i.setImageResource(R.drawable.__res_0x7f0861f1);
                    this.j.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119152));
                    this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b0b0b0"));
                    return;
                } else {
                    this.i.setImageResource(R.drawable.__res_0x7f08633b);
                    this.j.setText(R.string.__res_0x7f11914d);
                    this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                    return;
                }
            }
            "cmd_pk_rival_list_panel_unload".equals(kVData.getKey());
        }
    }

    public final String k2(int i, String str) {
        if (str.length() > i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, i - 1));
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public C17KB(View view, C17KX c17kx, DataCenter dataCenter) {
        super(view);
        InterfaceC1456630ntq.f2.getClass();
        this.r = C1456640ntr.LIZ();
        this.a = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.head_view);
        this.b = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_d_res_0x7f0ac491);
        this.c = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m3s);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbm);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2r__res_0x7f0abaea);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_0_res_0x7f0abe08);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_r_res_0x7f0ab7af);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l68);
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m7m);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2h9_res_0x7f0ab954);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3hr_res_0x7f0abf8f);
        this.o = (PkTagsContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zz5);
        this.p = (ScreenLiveAnchorLinkInfoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4o2_res_0x7f0ac705);
        this.l = c17kx;
        this.n = dataCenter;
        this.q = view.getContext();
    }
}
