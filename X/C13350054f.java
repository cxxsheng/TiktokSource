package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13350054f extends RecyclerView.ViewHolder {
    public final boolean a;
    public final Function1<CoSearchUser, Unit> b;
    public CoSearchUser c;

    public /* synthetic */ C13350054f(Fragment fragment, ViewGroup viewGroup, boolean z, Function1 function1, int i) {
        this(fragment, viewGroup, (i & 4) != 0 ? true : z, false, (Function1<? super CoSearchUser, Unit>) ((i & 16) != 0 ? null : function1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13350054f(Fragment fragment, ViewGroup viewGroup, boolean z, boolean z2, Function1<? super CoSearchUser, Unit> function1) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d06d9, viewGroup, false));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = z2;
        this.b = function1;
        if (!z) {
            this.itemView.setAlpha(0.34f);
        } else {
            this.itemView.setAlpha(1.0f);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 1047));
    }
}
