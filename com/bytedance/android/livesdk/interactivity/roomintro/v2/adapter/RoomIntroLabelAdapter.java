package com.bytedance.android.livesdk.interactivity.roomintro.v2.adapter;

import X.C0PBC;
import X.C291370BNk;
import Y.AConsumerS94S0100000_6;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomIntroLabelAdapter {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final RoomIntroDataSource LIZ;
    public final ViewGroup LIZIZ;
    public final CompositeDisposable LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public final List<C291370BNk> LJII;

    public final void LIZ(Function0<Integer> getRoomIntroDialogHeightAction) {
        Intrinsics.checkNotNullParameter(getRoomIntroDialogHeightAction, "getRoomIntroDialogHeightAction");
        Disposable disposableSubscribe = C0PBC.LIZJ(this.LIZ.LJIJ).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, (RoomIntroLabelAdapter) getRoomIntroDialogHeightAction, (Function0<Integer>) 61), 343));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZJ.add(disposableSubscribe);
    }

    public RoomIntroLabelAdapter(RoomIntroDataSource dataSource, WrapLineFlowLayout container, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(cd, "cd");
        this.LIZ = dataSource;
        this.LIZIZ = container;
        this.LIZJ = cd;
        this.LJII = new ArrayList();
    }
}
