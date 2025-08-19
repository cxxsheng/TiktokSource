package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054U, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C054U extends RecyclerView.ViewHolder {
    public C05M4 a;
    public final C1403605Up b;
    public final ExcludeListViewModel c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C054U(Fragment fragment, ViewGroup viewGroup, Function3<? super Integer, ? super Integer, ? super Boolean, Unit> function3) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d1df9, viewGroup, false));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context context = fragment.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.b = (C1403605Up) ViewModelProviders.of((FragmentActivity) context).get(C1403605Up.class);
        this.c = (ExcludeListViewModel) ViewModelProviders.of(fragment).get(ExcludeListViewModel.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mqg), new ACListenerS16S0200000_2(function3, this, 1055));
    }
}
