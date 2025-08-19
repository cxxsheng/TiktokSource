package X;

import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1905207Rn extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public C1904307Re d;

    public final void j2() throws JSONException {
        C1904307Re c1904307Re;
        RecyclerView.LayoutManager layoutManager;
        C1904307Re c1904307Re2;
        String str;
        if (new SSettingKey<Boolean>() { // from class: X.07Rp
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (c1904307Re = this.d) != null && c1904307Re.b) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            if (itemView.getParent() instanceof RecyclerView) {
                ViewParent parent = itemView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView recyclerView = (RecyclerView) parent;
                if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (layoutManager instanceof LinearLayoutManager)) {
                    int adapterPosition = getAdapterPosition();
                    int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
                    if (adapterPosition != -1 && iFindFirstCompletelyVisibleItemPosition != -1) {
                        int i = iFindFirstCompletelyVisibleItemPosition + 8;
                        if (iFindFirstCompletelyVisibleItemPosition <= adapterPosition && adapterPosition <= i && (c1904307Re2 = this.d) != null && c1904307Re2.b && !c1904307Re2.f.isEmpty()) {
                            c1904307Re2.b = false;
                            C2359291HGy.LIZLLL().sendLog("livesdk_takepage_second_entrance_show", c1904307Re2.f, Room.class, Reflection.getOrCreateKotlinClass(C274780Aj3.class));
                            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_SHOW, null, c1904307Re2.d, null);
                            c944660aa5LIZJ.LJIILIIL(0);
                            c944660aa5LIZJ.LIZJ(c1904307Re2.c);
                            if (c1904307Re2 instanceof C1904207Rd) {
                                str = "second_entrance_switch";
                            } else {
                                str = "second_entrance";
                            }
                            c944660aa5LIZJ.LIZLLL(str);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type", c1904307Re2.e);
                            c944660aa5LIZJ.LIZIZ(jSONObject);
                            c944660aa5LIZJ.LIZ().LIZ();
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1905207Rn(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3cy_res_0x7f0abece);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3cu_res_0x7f0abeca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void h2(C1904307Re item) {
        int i;
        Intrinsics.checkNotNullParameter(item, "item");
        this.a.setText(item.h);
        this.b.setText(item.i);
        TextView textView = this.b;
        int i2 = 0;
        if (item.i.length() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        ImageView imageView = this.c;
        if (!item.k) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
    }

    public static void i2(C07RT holder, C1904207Rd item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        item.k = false;
        holder.c.setVisibility(8);
    }
}
