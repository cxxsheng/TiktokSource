package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvCommonStackAvatarViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PhF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655860PhF extends RecyclerView.Adapter<KtvCommonStackAvatarViewHolder> {
    public int d;
    public int f;
    public String a = "scene_ktv_component";
    public final int b = C1621630sBy.LIZJ(3.0f);
    public final List<IImageModel> c = new ArrayList();
    public String e = "0";

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!Intrinsics.areEqual(this.a, "scene_video_chorus_top_control") && !Intrinsics.areEqual(this.a, "scene_video_chorus_ordered_list")) {
            int i2 = this.d;
            int i3 = this.f;
            if (i2 >= i3) {
                if (i == i3 - 1) {
                    return 2;
                }
                if (i == i3 - 2) {
                    return 1;
                }
                return 0;
            }
            return 0;
        }
        if (i == this.f - 1) {
            return 2;
        }
        return 0;
    }

    public static void LLLLIL(View view, int i) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i, 0, 0, 0);
            view.requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = R.layout.__res_0x7f0d3dc4;
                }
            } else {
                i2 = R.layout.__res_0x7f0d3dc3;
            }
        } else {
            i2 = R.layout.__res_0x7f0d3dc2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new KtvCommonStackAvatarViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        KtvCommonStackAvatarViewHolder holder = (KtvCommonStackAvatarViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.c).size()) {
            Object obj = ((ArrayList) this.c).get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            IImageModel model = (IImageModel) obj;
            int i3 = this.d;
            String totalCountStr = this.e;
            String scene = this.a;
            holder.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(totalCountStr, "totalCountStr");
            Intrinsics.checkNotNullParameter(scene, "scene");
            holder.c = model;
            ImageView imageView = (ImageView) holder.a.getValue();
            if (imageView != null) {
                ImageUtil.LJIIL(imageView, model);
            }
            if (!Intrinsics.areEqual(scene, "scene_video_chorus_top_control") && !Intrinsics.areEqual(scene, "scene_video_chorus_ordered_list")) {
                i2 = R.string.__res_0x7f119e69;
            } else {
                i2 = R.string.__res_0x7f119f33;
            }
            if (!Intrinsics.areEqual(scene, "scene_video_chorus_top_control") && !Intrinsics.areEqual(scene, "scene_video_chorus_ordered_list")) {
                TextView textView = (TextView) holder.b.getValue();
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(i2, Integer.valueOf(i3)));
                }
            } else {
                TextView textView2 = (TextView) holder.b.getValue();
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIIJ(i2, totalCountStr));
                }
            }
            if (Intrinsics.areEqual(scene, "scene_video_chorus_ordered_list")) {
                TextView textView3 = (TextView) holder.b.getValue();
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#898A8F"));
                }
            } else {
                TextView textView4 = (TextView) holder.b.getValue();
                if (textView4 != null) {
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
                }
            }
            if (i == 0) {
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                LLLLIL(itemView, 0);
            } else if (i == this.f - 1) {
                View itemView2 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                LLLLIL(itemView2, this.b);
            } else {
                View itemView3 = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                LLLLIL(itemView3, -this.b);
            }
        }
    }
}
