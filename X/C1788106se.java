package X;

import Y.ACListenerS17S0200000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1788106se extends C0XF0<C1788006sd, C1788206sf> {
    public DataCenter b;

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f95, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1788206sf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1788006sd c1788006sd) {
        C1788206sf holder = (C1788206sf) viewHolder;
        C1788006sd item = c1788006sd;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        DataCenter dataCenter = this.b;
        holder.getClass();
        holder.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.h33);
        holder.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.h32);
        holder.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.h35);
        ImageModel imageModel = item.LIZIZ;
        if (imageModel != null) {
            ImageLoader.LJFF(holder.a, imageModel);
        } else {
            Integer num = item.LJI;
            if (num != null) {
                int iIntValue = num.intValue();
                HSImageView hSImageView = holder.a;
                if (hSImageView != null) {
                    hSImageView.setImageResource(iIntValue);
                }
            }
        }
        if (item.LJ) {
            View view = holder.b;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        } else {
            View view2 = holder.b;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view2);
            }
        }
        TextView textView = holder.c;
        if (textView != null) {
            textView.setText(item.LIZJ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS17S0200000_3(item, dataCenter, 33));
    }
}
