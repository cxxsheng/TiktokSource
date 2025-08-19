package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SA1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SA1 extends RecyclerView.Adapter<C0SA2> {
    public final InterfaceC714820Ru9 a;
    public List<C714780Ru5> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C714780Ru5> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C0SA1(C714800Ru7 itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = itemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1eb9, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0SA2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C714780Ru5 c714780Ru5;
        C0SA2 holder = (C0SA2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C714780Ru5> list = this.b;
        if (list != null && (c714780Ru5 = list.get(i)) != null) {
            holder.getClass();
            Effect effect = c714780Ru5.LIZ;
            if (effect != null) {
                holder.b.setText(effect.getName());
                List<String> url_list = effect.getIcon_url().getUrl_list();
                if (url_list != null && !url_list.isEmpty()) {
                    AVFrescoHelper.bindImage(holder.a, url_list.get(0));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(holder, 4333));
                int i2 = C714840RuB.LIZ[c714780Ru5.LIZIZ.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                holder.h2();
                                RoundingParams roundingParams = holder.a.getHierarchy().getRoundingParams();
                                if (roundingParams != null) {
                                    Context context = holder.itemView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    roundingParams.setBorderWidth(UIUtils.dip2Px(context, 1.0f));
                                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f061c03));
                                } else {
                                    roundingParams = null;
                                }
                                holder.a.getHierarchy().setRoundingParams(roundingParams);
                                holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f061c03));
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            holder.h2();
                            holder.i2();
                        }
                    } else {
                        holder.i2();
                        holder.c.setImageResource(R.drawable.__res_0x7f080658);
                        holder.c.setVisibility(0);
                        holder.e.setDuration(800L);
                        holder.e.setRepeatMode(1);
                        holder.e.setRepeatCount(-1);
                        holder.e.start();
                    }
                } else {
                    holder.h2();
                    holder.i2();
                    holder.c.setImageResource(R.drawable.__res_0x7f083182);
                    holder.c.setVisibility(0);
                }
            }
            holder.d = new C05C1() { // from class: X.0S2B
                @Override // X.C05C1
                public final void onClick() {
                    this.LIZ.a.LIZ(c714780Ru5);
                }
            };
        }
    }
}
