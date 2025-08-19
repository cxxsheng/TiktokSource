package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C06RT;
import X.C06RW;
import X.C078W;
import X.C1621020sAz;
import X.C1673506aA;
import X.C1792506tM;
import X.C1793306tU;
import X.InterfaceC1792606tN;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayQualityOptLoader extends C06RW {
    public final Context h;
    public final CompositeDisposable i;
    public final Lazy j;

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.PLAY_QUALITY_OPT);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        super.onUnLoad();
        this.i.clear();
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final boolean LIZIZ() {
        if (DataCenterExtensionsKt.isAnchor(this.a.LIZ, false) || !PlatformExpUtils.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.PLAY_QUALITY_OPT.extended();
        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
        c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, (C078W) this.j.getValue());
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1793306tU.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(this, 95), 388), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(403), 388)), this.i);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1621020sAz.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 627), 388), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(404), 388)), this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayQualityOptLoader(Context context, C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = context;
        this.i = new CompositeDisposable();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(219));
    }
}
