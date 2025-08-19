package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1359430lN4<DATA> extends RecyclerView.ViewHolder {
    public final EffectResourceStickerView a;
    public final Function3<DATA, Integer, CommonDataState, Unit> b;
    public DATA c;
    public CommonDataState d;
    public int e;

    public abstract void LJJJI(DATA data);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1359430lN4(View itemView, EffectResourceStickerView view, Function3<? super DATA, ? super Integer, ? super CommonDataState, Unit> clickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = view;
        this.b = clickListener;
        this.d = CommonDataState.NOT_DOWNLOAD;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new AbstractViewOnClickListenerC693200R0x(this) { // from class: X.0lN5
            public final /* synthetic */ AbstractC1359430lN4<DATA> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(800L);
                this.d = this;
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                AbstractC1359430lN4<DATA> abstractC1359430lN4;
                DATA data;
                if (this.d.getAdapterPosition() != -1 && (data = (abstractC1359430lN4 = this.d).c) != 0) {
                    abstractC1359430lN4.b.invoke(data, Integer.valueOf(abstractC1359430lN4.e), abstractC1359430lN4.d);
                }
            }
        });
    }

    public final void h2(DATA data, int i, CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.c = data;
        this.d = state;
        this.e = i;
        LJJJI(data);
        int i2 = C1354360lEt.LIZ[state.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
            if (i2 == 5) {
                if (num == null) {
                    this.a.LJIILL(2, 0);
                    return;
                } else {
                    this.a.LJIILL(5, num.intValue());
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        this.a.LJIILL(1, 0);
    }
}
