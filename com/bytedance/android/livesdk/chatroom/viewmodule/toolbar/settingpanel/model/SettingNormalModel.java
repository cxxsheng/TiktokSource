package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.model;

import X.InterfaceC1621200sBH;
import X.InterfaceC1621240sBL;
import X.InterfaceC1621410sBc;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SettingNormalModel implements InterfaceC1621410sBc {
    public final InterfaceC1621200sBH LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public final List<InterfaceC1621240sBL> LJ;
    public boolean LJFF;
    public final CompositeDisposable LJI;
    public final PropertyOwner<Optional<View>> LJII;
    public final PropertyOwner LJIIIIZZ;
    public final PropertyOwner<Optional<View>> LJIIIZ;

    @Override // X.InterfaceC1621410sBc
    public final int getType() {
        return this.LIZJ;
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LIZ(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        RxUtilKt.LIZIZ(this.LJIIIIZZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((Function1) block, 238), 151)), this.LJI);
    }

    public SettingNormalModel(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.LIZIZ = panelContext;
        this.LIZJ = 1;
        this.LIZLLL = "";
        this.LJ = new ArrayList();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJI = compositeDisposable;
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        PropertyOwner<Optional<View>> propertyOwner = new PropertyOwner<>(optional);
        this.LJII = propertyOwner;
        this.LJIIIIZZ = propertyOwner;
        this.LJIIIZ = new PropertyOwner<>(optional);
        panelContext.Tg().add(compositeDisposable);
    }
}
