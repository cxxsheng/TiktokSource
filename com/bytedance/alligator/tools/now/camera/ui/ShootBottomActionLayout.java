package com.bytedance.alligator.tools.now.camera.ui;

import X.C1772870w7u;
import X.InterfaceC968203jh;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ShootBottomActionLayout implements InterfaceC968203jh {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final List<View> LJ;

    @Override // X.InterfaceC968203jh
    public final View LIZ() {
        return (View) this.LIZLLL.getValue();
    }

    public final View LIZIZ() {
        return (View) this.LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShootBottomActionLayout(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 73));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 72));
        this.LIZJ = lazy;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 74));
        List<View> listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LIZIZ(), lazy.getValue()}), (Iterable) CollectionsKt__CollectionsJVMKt.listOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cob)));
        this.LJ = listPlus;
        for (View view2 : listPlus) {
            if (view2 != null) {
                C1772870w7u.LIZ(view2);
            }
        }
    }
}
