package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1289004uL extends RecyclerView.Adapter<C1289104uM> {
    public final UrlModel[] a;
    public Function1<? super Integer, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        UrlModel[] urlModelArr = this.a;
        if (urlModelArr != null) {
            return urlModelArr.length;
        }
        return 0;
    }

    public C1289004uL(UrlModel[] urlModelArr) {
        this.a = urlModelArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1289104uM holder = (C1289104uM) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        RemoteImageView remoteImageView = holder.a;
        UrlModel[] urlModelArr = this.a;
        Intrinsics.checkNotNull(urlModelArr);
        FrescoHelper.LJIIJJI(urlModelArr[i], remoteImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS7S0101000_2(i, this, 34));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d32f3, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1289104uM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
