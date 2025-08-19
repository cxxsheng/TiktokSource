package X;

import Y.ACListenerS17S0200000_3;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1672106Zw extends RecyclerView.ViewHolder {
    public final C04DF a;
    public C270860Acj b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1672106Zw(View itemView, Function1<? super C270860Acj, Unit> function1) {
        C04DF c04df;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (itemView instanceof C04DF) {
            c04df = (C04DF) itemView;
        } else {
            c04df = null;
        }
        this.a = c04df;
        C270860Acj c270860Acj = this.b;
        if (c270860Acj != null && c270860Acj.LJII && function1 != null) {
            function1.invoke(c270860Acj);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS17S0200000_3(function1, this, 21));
    }
}
