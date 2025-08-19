package com.bytedance.android.livelite.progress;

import X.C08V1;
import X.C1304904wu;
import X.InterfaceC280480AsF;
import Y.AObjectS146S0100000_6;
import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ProgressViewHolderImpl implements InterfaceC280480AsF {
    public final C08V1 LIZ;
    public final View LIZIZ;
    public final LifecycleOwner LIZJ;
    public final MediatorLiveData LIZLLL;
    public final Context LJ;
    public final ProgressBar LJFF;
    public final TextView LJI;
    public final View LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC280480AsF
    public final LiveData<Boolean> getEnterRoom() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC280480AsF
    public final void release() {
        ((Animator) this.LJIIIIZZ.getValue()).cancel();
    }

    @Override // X.InterfaceC280480AsF
    public final void init() {
        this.LJI.setText(this.LJ.getString(R.string.__res_0x7f119ff1));
        this.LIZ.getLoadState().observe(this.LIZJ, new AObjectS146S0100000_6(this, 67));
        this.LIZ.LIZ().observe(this.LIZJ, new AObjectS146S0100000_6(this, 68));
    }

    public ProgressViewHolderImpl(C08V1 pluginProgress, View container, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(pluginProgress, "pluginProgress");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = pluginProgress;
        this.LIZIZ = container;
        this.LIZJ = lifecycleOwner;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(pluginProgress.getLoadState(), new C1304904wu(new ALambdaS890S0100000_6(mediatorLiveData, (MediatorLiveData<Boolean>) 542)));
        this.LIZLLL = mediatorLiveData;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJ = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.o_r_res_0x7f0a658d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.o_u_res_0x7f0a6590);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.o_s_res_0x7f0a658e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 175));
    }
}
