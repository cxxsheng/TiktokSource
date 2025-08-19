package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FV3, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FV3<DATA> extends RecyclerView.ViewHolder {
    public DATA a;
    public MaterialSelectedState b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FV3(View itemView, View cancelView, final Function3<? super DATA, ? super Integer, ? super MaterialSelectedState, Unit> clickListener, final Function3<? super DATA, ? super Integer, ? super MaterialSelectedState, Unit> cancelClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cancelView, "cancelView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(cancelClickListener, "cancelClickListener");
        this.b = MaterialSelectedState.NON_SELECTED;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FV4
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                DATA data;
                int adapterPosition = this.getAdapterPosition();
                if (adapterPosition != -1 && (data = this.a) != 0) {
                    clickListener.invoke(data, Integer.valueOf(adapterPosition), this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(400L);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.1FV5
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                DATA data;
                int adapterPosition = this.getAdapterPosition();
                if (adapterPosition != -1 && (data = this.a) != 0) {
                    cancelClickListener.invoke(data, Integer.valueOf(adapterPosition), this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(400L);
            }
        });
    }
}
