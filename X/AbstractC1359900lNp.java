package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1359900lNp<DATA> extends RecyclerView.ViewHolder {
    public final Function2<DATA, Integer, Unit> a;
    public DATA b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1359900lNp(View itemView, Function2<? super DATA, ? super Integer, Unit> clickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = clickListener;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lNq
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                AbstractC1359900lNp abstractC1359900lNp;
                DATA data;
                int adapterPosition = this.getAdapterPosition();
                if (adapterPosition != -1 && (data = (abstractC1359900lNp = this).b) != 0) {
                    abstractC1359900lNp.a.invoke(data, Integer.valueOf(adapterPosition));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(400L);
            }
        });
    }
}
