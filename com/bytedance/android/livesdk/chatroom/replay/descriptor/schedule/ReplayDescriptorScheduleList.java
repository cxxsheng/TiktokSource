package com.bytedance.android.livesdk.chatroom.replay.descriptor.schedule;

import X.C06II;
import X.C18444074d;
import X.InterfaceC1667106Xy;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;

/* loaded from: classes34.dex */
public final class ReplayDescriptorScheduleList {
    public final C06II LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final LayerDescriptorList LJI;
    public final LayerDescriptorList LJII;

    public final InterfaceC1667106Xy LIZ() {
        return (InterfaceC1667106Xy) this.LIZIZ.getValue();
    }

    public ReplayDescriptorScheduleList() {
        C06II c06ii = new C06II(Boolean.FALSE);
        this.LIZ = c06ii;
        this.LIZIZ = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(109));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, BuildConfig.VERSION_CODE));
        this.LIZJ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(110));
        this.LIZLLL = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 119));
        this.LJ = lazy3;
        Lazy lazy4 = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 120));
        this.LJFF = lazy4;
        LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
        layerDescriptorList.addAll((LayerDescriptorList) lazy.getValue());
        layerDescriptorList.addAll((LayerDescriptorList) lazy2.getValue());
        layerDescriptorList.addAll((LayerDescriptorList) lazy3.getValue());
        layerDescriptorList.addAll((LayerDescriptorList) lazy4.getValue());
        this.LJI = layerDescriptorList;
        LayerDescriptorList layerDescriptorList2 = new LayerDescriptorList();
        layerDescriptorList2.addAll((LayerDescriptorList) lazy.getValue());
        layerDescriptorList2.addAll((LayerDescriptorList) lazy2.getValue());
        layerDescriptorList2.addAll((LayerDescriptorList) lazy3.getValue());
        layerDescriptorList2.addAll((LayerDescriptorList) lazy4.getValue());
        layerDescriptorList2.remove((Object) c06ii);
        this.LJII = layerDescriptorList2;
    }
}
