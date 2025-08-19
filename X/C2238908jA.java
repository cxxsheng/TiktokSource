package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IPairUser;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2238908jA extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final C08SK b;
    public final ArrayList<IPairUser> c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C2238908jA(Context context, C08SK callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = context;
        this.b = callback;
        this.c = new ArrayList<>();
        this.d = 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3d54, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C08SL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IBaseUser baseUser;
        IBaseUser baseUser2;
        IBaseUser baseUser3;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C08SL) {
            C08SL c08sl = (C08SL) viewHolder;
            IPairUser iPairUser = this.c.get(i);
            Intrinsics.checkNotNullExpressionValue(iPairUser, "get(...)");
            IPairUser pairUser = iPairUser;
            int i2 = this.d;
            c08sl.getClass();
            Intrinsics.checkNotNullParameter(pairUser, "pairUser");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543), new ACListenerS18S0200000_4(c08sl, pairUser, 10));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53), new ACListenerS18S0200000_4(c08sl, pairUser, 11));
            ILinkPlayerInfoBridge guest = pairUser.getGuest();
            if (guest != null && (baseUser3 = guest.getBaseUser()) != null) {
                ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id.kav), baseUser3.getAvatarMedium());
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2r__res_0x7f0abaea)).setText(baseUser3.getNickName());
            }
            ILinkPlayerInfoBridge investor = pairUser.getInvestor();
            if (investor != null) {
                baseUser = investor.getBaseUser();
            } else {
                baseUser = null;
            }
            if (baseUser == null) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id.m_9_res_0x7f0a5982)).setVisibility(8);
                ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id.l6s)).setImageResource(R.drawable.__res_0x7f086941);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2h8_res_0x7f0ab953)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b20f));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2h8_res_0x7f0ab953)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            } else {
                ILinkPlayerInfoBridge investor2 = pairUser.getInvestor();
                if (investor2 != null && (baseUser2 = investor2.getBaseUser()) != null) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id.m_9_res_0x7f0a5982)).setVisibility(0);
                    ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id.l6s), baseUser2.getAvatarMedium());
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2h8_res_0x7f0ab953)).setText(baseUser2.getNickName());
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2h8_res_0x7f0ab953)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3161823"));
                }
                if (i2 != 2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08657c));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6000000"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543).setClickable(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08657f));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53).setClickable(true);
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08657d));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._1v__res_0x7f0ab543).setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086580));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7AFFFFFF"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08sl.itemView, R.id._2uu_res_0x7f0abb53).setClickable(false);
        }
    }
}
