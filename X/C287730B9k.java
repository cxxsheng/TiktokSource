package X;

import Y.ACListenerS10S0101000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.MicPanelType;
import com.bytedance.android.livesdk.multilink.base.model.IPositionItem;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287730B9k extends RecyclerView.Adapter<C287740B9l> {
    public final ArrayList<IPositionItem> a;
    public final int b;
    public final int c;
    public final LayoutInflater d;
    public final ArrayList<IPositionItem> e;
    public int f;
    public InterfaceC287720B9j g;
    public IPositionItem h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup container, int i) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.c == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3f2b, container, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C287740B9l(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (this.b == 30) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3f13, container, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C287740B9l(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3f12, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C287740B9l(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ConstraintLayout.LayoutParams layoutParams;
        C287740B9l vh = (C287740B9l) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        IPositionItem iPositionItem = this.e.get(i);
        Intrinsics.checkNotNullExpressionValue(iPositionItem, "get(...)");
        IPositionItem iPositionItem2 = iPositionItem;
        boolean z = false;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (!iPositionItem2.getEnable()) {
            if (this.c == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal()) {
                z = true;
            }
            if (z) {
                vh.b.setImageResource(R.drawable.__res_0x7f085f87);
                vh.a.setBackgroundResource(R.drawable.__res_0x7f085f86);
            } else {
                vh.b.setImageResource(R.drawable.__res_0x7f085f81);
            }
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null && numLJI.intValue() == 28 && i == 0) {
                vh.a.setBackgroundResource(R.drawable.__res_0x7f085f86);
                vh.b.setImageResource(R.drawable.__res_0x7f085f7e);
                ImageView imageView = vh.b;
                ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = UtilityKotlinExtentionsKt.LJIIJ(36);
                    layoutParams3.height = UtilityKotlinExtentionsKt.LJIIJ(36);
                    layoutParams2 = layoutParams3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            }
        } else {
            if (this.f == i) {
                if (this.c == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal()) {
                    vh.b.setImageResource(R.drawable.__res_0x7f085f85);
                    vh.a.setBackgroundResource(R.drawable.__res_0x7f085f84);
                } else {
                    vh.b.setImageResource(R.drawable.__res_0x7f085f80);
                }
            } else if (iPositionItem2.getEnable()) {
                if (this.c == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal()) {
                    vh.b.setImageResource(R.drawable.__res_0x7f085f83);
                    vh.a.setBackgroundResource(R.drawable.__res_0x7f085f82);
                } else {
                    vh.b.setImageResource(R.drawable.__res_0x7f085f7f);
                }
            }
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null && numLJI2.intValue() == 28) {
                ImageView imageView2 = vh.b;
                ViewGroup.LayoutParams layoutParams4 = imageView2.getLayoutParams();
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams.matchConstraintPercentWidth = 1.0f;
                    layoutParams.matchConstraintPercentHeight = 1.0f;
                    layoutParams2 = layoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.b, new ACListenerS10S0101000_6(this, i, 9));
    }

    public C287730B9k(Context context, ArrayList list, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
        this.b = i2;
        this.c = i;
        this.d = LayoutInflater.from(context);
        this.e = list;
    }
}
