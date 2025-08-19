package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting;

import X.C0XF0;
import X.C1621630sBy;
import X.C268700AYf;
import Y.ACListenerS7S0300000_6;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeSettingViewBinder;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class KtvChallengeSettingViewBinder extends C0XF0<C268700AYf, KtvChallengeSettingHolder> {
    public final KtvChallengeSettingViewModel b;

    public KtvChallengeSettingViewBinder(KtvChallengeSettingViewModel ktvChallengeSettingViewModel) {
        this.b = ktvChallengeSettingViewModel;
    }

    public final class KtvChallengeSettingHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final /* synthetic */ KtvChallengeSettingViewBinder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KtvChallengeSettingHolder(KtvChallengeSettingViewBinder ktvChallengeSettingViewBinder, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.b = ktvChallengeSettingViewBinder;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 207));
        }
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d66, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new KtvChallengeSettingHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C268700AYf c268700AYf) {
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel;
        Pair<Integer, Integer> value;
        int i;
        String str;
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel2;
        Pair<Integer, Integer> value2;
        final KtvChallengeSettingHolder viewHolder2 = (KtvChallengeSettingHolder) viewHolder;
        final C268700AYf data = c268700AYf;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        viewHolder2.getClass();
        int adapterPosition = viewHolder2.getAdapterPosition();
        int i2 = data.LIZJ;
        boolean z = true;
        if (i2 != 1 ? !(i2 != 2 || (ktvChallengeSettingViewModel = viewHolder2.b.b) == null || (value = ktvChallengeSettingViewModel.a.getValue()) == null || adapterPosition != value.getSecond().intValue()) : !((ktvChallengeSettingViewModel2 = viewHolder2.b.b) == null || (value2 = ktvChallengeSettingViewModel2.a.getValue()) == null || adapterPosition != value2.getFirst().intValue())) {
            i = R.drawable.__res_0x7f08628b;
        } else {
            z = false;
            i = R.drawable.__res_0x7f08628c;
        }
        viewHolder2.itemView.setBackgroundResource(i);
        TimonTransmit.android_view_View_post(viewHolder2.itemView, new Runnable() { // from class: X.0BMc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                int i3;
                Object parent = viewHolder2.itemView.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    C268700AYf c268700AYf2 = data;
                    KtvChallengeSettingViewBinder.KtvChallengeSettingHolder ktvChallengeSettingHolder = viewHolder2;
                    int width = view.getWidth();
                    if (c268700AYf2.LIZJ == 1) {
                        i3 = 3;
                    } else {
                        i3 = 4;
                    }
                    int iLJIIJ = ((width - (UtilityKotlinExtentionsKt.LJIIJ(8) * (i3 - 1))) - (UtilityKotlinExtentionsKt.LJIIJ(4) * 2)) / i3;
                    ViewGroup.LayoutParams layoutParams = ktvChallengeSettingHolder.itemView.getLayoutParams();
                    layoutParams.width = iLJIIJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ktvChallengeSettingHolder.itemView, layoutParams);
                }
            }
        });
        ((TextView) viewHolder2.a.getValue()).setText(data.LIZIZ);
        if (z) {
            str = "#FE2C55";
        } else {
            str = "#161823";
        }
        ((TextView) viewHolder2.a.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        if (data.LIZJ == 2 && z && data.LIZLLL) {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086dac);
            drawableLJIIJJI.setBounds(0, 0, UtilityKotlinExtentionsKt.LJIIJ(12), UtilityKotlinExtentionsKt.LJIIJ(12));
            ((TextView) viewHolder2.a.getValue()).setCompoundDrawables(null, null, drawableLJIIJJI, null);
        } else {
            ((TextView) viewHolder2.a.getValue()).setCompoundDrawables(null, null, null, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.itemView, new ACListenerS7S0300000_6(viewHolder2, data, viewHolder2.b, 19));
    }
}
