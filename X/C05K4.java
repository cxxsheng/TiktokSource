package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05K4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05K4 extends C05KA {
    public final Function1<C292520BRv, Unit> b;

    @Override // X.C05KA, X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C292520BRv c292520BRv) {
        LIZIZ((C05KB) viewHolder, c292520BRv);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C05K4(Context context, Function1<? super C292520BRv, Unit> callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
    }

    @Override // X.C05KA
    /* renamed from: LJII */
    public final void LIZIZ(C05KB p0, C292520BRv p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        super.LIZIZ(p0, p1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(p0.itemView, new ACListenerS16S0200000_2(this, p1, 1269));
    }
}
