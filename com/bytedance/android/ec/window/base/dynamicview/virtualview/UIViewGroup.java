package com.bytedance.android.ec.window.base.dynamicview.virtualview;

import X.AbstractC616920O1n;
import X.C0O1C;
import X.C0O1Z;
import X.InterfaceC616940O1p;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class UIViewGroup<VG extends ViewGroup, LP extends ViewGroup.LayoutParams, SELFLP extends ViewGroup.LayoutParams, GROUPOPTION> extends AbstractC616920O1n<VG, LP> {
    public final C0O1C<VG> LJI;
    public final JsonObject LJII;
    public final List<AbstractC616920O1n<? extends View, SELFLP>> LJIIIIZZ;
    public final Lazy LJIIIZ;

    public GROUPOPTION LJFF() {
        return null;
    }

    @Override // X.InterfaceC616950O1q
    public final Object LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LJI.LIZ(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UIViewGroup(String uniqueId, int i, C0O1Z uiParam, C0O1C<VG> groupMaker, JsonObject jsonObject, String viewType, InterfaceC616940O1p<LP, Object> filler, List<? extends AbstractC616920O1n<? extends View, SELFLP>> uiViewElements) {
        super(uniqueId, i, uiParam, viewType, filler);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(groupMaker, "groupMaker");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(filler, "filler");
        Intrinsics.checkNotNullParameter(uiViewElements, "uiViewElements");
        this.LJI = groupMaker;
        this.LJII = jsonObject;
        this.LJIIIIZZ = uiViewElements;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 77));
    }
}
