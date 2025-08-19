package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg;

import X.AnonymousClass0701;
import X.C1603590ris;
import X.C1610530ru4;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597720rZP;
import X.InterfaceC1608120rqB;
import android.content.Context;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LikeEggTopViewManager implements InterfaceC1597720rZP {
    public final Context a;
    public final DataCenter b;
    public InterfaceC1597590rZC c;
    public Disposable d;
    public final Lazy<C1610530ru4> e;
    public final String f;

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.f;
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        LikeEggHelper.LJII.clear();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.e.isInitialized()) {
            C1610530ru4 value = this.e.getValue();
            value.LIZLLL();
            HSImageView hSImageView = value.b;
            if (hSImageView != null) {
                hSImageView.setController(null);
            }
            HSImageView hSImageView2 = value.c;
            if (hSImageView2 != null) {
                hSImageView2.setController(null);
            }
        }
        C1603590ris.LIZIZ("LikeEggTopViewManager onUnload");
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1603590ris.LIZIZ("LikeEggTopViewManager onLoad");
        this.c = container;
        InterfaceC1608120rqB interfaceC1608120rqBLJIIJ = AnonymousClass0701.LJIIJ();
        if (interfaceC1608120rqBLJIIJ != null) {
            interfaceC1608120rqBLJIIJ.LIZJ(this.b, new ALambdaS916S0100000_32(this, 881));
        }
        EasterEggAnimationDialog.Companion.getClass();
        EasterEggAnimationDialog.likeEggDialogCount.set(0);
    }

    public LikeEggTopViewManager(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 335));
        this.f = "LikeEggTopViewManager";
    }
}
