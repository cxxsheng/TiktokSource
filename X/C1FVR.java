package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVR, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FVR<DATA> extends RecyclerView.ViewHolder {
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> a;
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> b;
    public DATA c;
    public MaterialSelectedState d;
    public boolean e;

    public abstract void h2(InterfaceC568000M9j interfaceC568000M9j, int i, C1CYP c1cyp);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1FVR(View itemView, View selectorView, Function3<? super DATA, ? super Integer, ? super MaterialSelectedState, Unit> clickListener, Function3<? super DATA, ? super Integer, ? super MaterialSelectedState, Unit> selectorClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(selectorView, "selectorView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(selectorClickListener, "selectorClickListener");
        this.a = clickListener;
        this.b = selectorClickListener;
        this.d = MaterialSelectedState.NON_SELECTED;
        this.e = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FVT
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C1FVR c1fvr;
                DATA data;
                int adapterPosition = this.getAdapterPosition();
                if (adapterPosition != -1 && (data = (c1fvr = this).c) != 0) {
                    c1fvr.a.invoke(data, Integer.valueOf(adapterPosition), this.d);
                    C1FVR c1fvr2 = this;
                    if (!c1fvr2.e) {
                        c1fvr2.b.invoke(data, Integer.valueOf(adapterPosition), this.d);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(400L);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(selectorView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FVU
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C1FVR c1fvr;
                DATA data;
                int adapterPosition = this.getAdapterPosition();
                if (adapterPosition != -1 && (data = (c1fvr = this).c) != 0) {
                    c1fvr.b.invoke(data, Integer.valueOf(adapterPosition), this.d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(400L);
            }
        });
    }
}
