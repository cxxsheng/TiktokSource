package com.bytedance.android.livesdk.castscreen.padandpc.adapter;

import X.AbstractC1673106a6;
import X.C07HB;
import X.C07HC;
import X.C07HD;
import X.C07HE;
import Y.ACListenerS41S0100000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PadAndPcDeviceListAdapter extends ListAdapter<C07HE, AbstractC1673106a6> {
    public final DataCenter b;
    public C07HB c;
    public final Lazy d;
    public final Lazy e;
    public final CompositeDisposable f;

    public final boolean LLLLIL() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C07HE item = getItem(i);
        Integer num = item.LIZJ;
        if (num != null) {
            return num.intValue();
        }
        if (item.LIZ != null) {
            return 1;
        }
        return 2;
    }

    public PadAndPcDeviceListAdapter(DataCenter dataCenter) {
        super(new DiffUtil.ItemCallback<C07HE>() { // from class: X.07HF
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C07HE p0, C07HE p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C07HE p0, C07HE p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }
        });
        this.b = dataCenter;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 66));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 67));
        this.f = new CompositeDisposable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1673106a6 holderPad = (AbstractC1673106a6) viewHolder;
        Intrinsics.checkNotNullParameter(holderPad, "holderPad");
        C07HE item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holderPad.h2(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d5b, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return new C07HD(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d5a, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new AbstractC1673106a6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.06a5
                        @Override // X.AbstractC1673106a6
                        public final void h2(C07HE model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS41S0100000_3(this, 102));
                            LivePadAndPcPlayUtil.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.LLLLIL());
                        }
                    };
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d5c, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new AbstractC1673106a6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.06a4
                    @Override // X.AbstractC1673106a6
                    public final void h2(C07HE model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, new ACListenerS41S0100000_3(this, 104));
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id._1kv_res_0x7f0ab374);
                        if (textView != null) {
                            LivePadAndPcPlayUtil.LIZJ(textView, this.LLLLIL());
                        }
                        LivePadAndPcPlayUtil.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.LLLLIL());
                    }
                };
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d5b, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
            return new C07HD(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d5d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
        return new C07HC(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
    }
}
