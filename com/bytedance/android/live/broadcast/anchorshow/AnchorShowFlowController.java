package com.bytedance.android.live.broadcast.anchorshow;

import android.view.View;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdk.widget.MaxHeightScrollView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AnchorShowFlowController {
    public final View LIZ;
    public final FlowLayout LIZIZ;
    public Function1<? super Integer, Unit> LIZJ;
    public final List<AnchorShowFlowItem> LIZLLL;

    public static final class AnchorShowFlowItem {
        public final View LIZ;
        public int LIZIZ;
        public String LIZJ;
        public final Lazy LIZLLL;
        public final Lazy LJ;
        public final Lazy LJFF;

        public AnchorShowFlowItem(View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.LIZ = itemView;
            this.LIZJ = "";
            this.LIZLLL = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 24));
            this.LJ = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 25));
            this.LJFF = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 23));
        }
    }

    public AnchorShowFlowController(MaxHeightScrollView maxHeightScrollView, FlowLayout flowLayout, Function1 function1) {
        this.LIZ = maxHeightScrollView;
        this.LIZIZ = flowLayout;
        this.LIZJ = function1;
        ArrayList arrayList = new ArrayList();
        this.LIZLLL = arrayList;
        arrayList.clear();
    }
}
