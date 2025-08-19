package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.props.PropUtils;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05o4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1504905o4 extends RecyclerView.Adapter<C1505005o5> {
    public final List<C2543909rG> a;
    public final PropDetailInfo b;
    public final Map<String, Object> c;
    public final Function2<Integer, Boolean, Unit> d;
    public boolean e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1433, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1505005o5 c1505005o5 = new C1505005o5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1505005o5.itemView, new ACListenerS16S0200000_2(this, c1505005o5, 40));
        return c1505005o5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLJIIJ;
        String str;
        Integer num;
        String str2;
        String str3;
        C1505005o5 holder = (C1505005o5) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2543909rG c2543909rG = this.a.get(i);
        Long lValueOf = null;
        if (!this.e) {
            PropDetailInfo propDetailInfo = this.b;
            Object obj = this.c.get("prop_enter_from");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = this.c.get("promote_scene");
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            String str4 = c2543909rG.a;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("user_id", GamePromoteTrack.LJIIIZ());
            if (propDetailInfo != null) {
                str2 = propDetailInfo.a;
            } else {
                str2 = null;
            }
            pairArr[1] = TuplesKt.to("game_id", str2);
            if (propDetailInfo != null) {
                str3 = propDetailInfo.b;
            } else {
                str3 = null;
            }
            pairArr[2] = TuplesKt.to("game_name", str3);
            pairArr[3] = TuplesKt.to("enter_from", str);
            pairArr[4] = TuplesKt.to("coupon_id", str4);
            GamePromoteTrack.LJIJI("livesdk_gcom_coupon_card_show", MapsKt__MapsKt.mutableMapOf(pairArr), str, num);
        }
        TextView textView = holder.a;
        PropUtils propUtils = PropUtils.LIZ;
        Long l = c2543909rG.b;
        propUtils.getClass();
        textView.setText(PropUtils.LIZ(l));
        Long l2 = c2543909rG.c;
        if (l2 != null && l2.longValue() == 0) {
            holder.b.setText(C826900WPd.LJIIJ(R.string.__res_0x7f1198da));
        } else {
            holder.b.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f1198d8, PropUtils.LIZ(c2543909rG.c)));
        }
        holder.c.setText(c2543909rG.h);
        TextView textView2 = holder.d;
        Long l3 = c2543909rG.d;
        if (l3 != null && (lValueOf = Long.valueOf(l3.longValue() * 1000)) != null && lValueOf.longValue() == 0) {
            strLJIIJ = "";
        } else {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNull(lValueOf);
            calendar2.setTimeInMillis(lValueOf.longValue());
            if (calendar.get(1) == calendar2.get(1) && calendar.get(6) - calendar2.get(6) == 0) {
                strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198d7);
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            } else {
                strLJIIJ = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault()).format(calendar2.getTime());
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "format(...)");
            }
        }
        textView2.setText(strLJIIJ);
        if (Intrinsics.areEqual(c2543909rG.e, Boolean.TRUE)) {
            holder.itemView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082189));
        } else {
            holder.itemView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f08218a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1504905o4(List<C2543909rG> dataList, PropDetailInfo info, Map<String, Object> logParams, Function2<? super Integer, ? super Boolean, Unit> clickAction) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.a = dataList;
        this.b = info;
        this.c = logParams;
        this.d = clickAction;
    }
}
