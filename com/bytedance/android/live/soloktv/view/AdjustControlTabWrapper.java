package com.bytedance.android.live.soloktv.view;

import X.AbstractC659900Pnl;
import X.C307640Bux;
import X.C660160PoB;
import X.C660340PoT;
import Y.AObjectS153S0100000_15;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.live.soloktv.viewmodel.SoloTemplateViewModel;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.widget.SeekBarWithProgress;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class AdjustControlTabWrapper extends AbstractC659900Pnl {
    public final SoloKtvEditViewModel LJFF;
    public View LJI;
    public View LJII;
    public SoloKtvAlignVoiceView LJIIIIZZ;
    public SeekBarWithProgress LJIIIZ;
    public SeekBarWithProgress LJIIJ;
    public TextView LJIIJJI;
    public FrameLayout LJIIL;
    public LiveDoubleColorBallAnimationView LJIILIIL;
    public RecyclerView LJIILJJIL;
    public C660340PoT LJIILL;
    public TuningEffectItem LJIILLIIL;

    @Override // X.AbstractC659900Pnl
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d3792;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC659900Pnl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper.LIZJ():void");
    }

    public final void LIZLLL(TuningEffectItem tuningEffectItem, Boolean bool) {
        C660340PoT c660340PoT;
        int iLLLLIL;
        RecyclerView recyclerView;
        if (tuningEffectItem != null && (c660340PoT = this.LJIILL) != null && (iLLLLIL = c660340PoT.LLLLIL(tuningEffectItem)) >= 0) {
            if (tuningEffectItem.isSelected() && ((iLLLLIL > 0 || Intrinsics.areEqual(bool, Boolean.TRUE)) && (recyclerView = this.LJIILJJIL) != null)) {
                recyclerView.smoothScrollToPosition(iLLLLIL);
            }
            C660340PoT c660340PoT2 = this.LJIILL;
            if (c660340PoT2 != null) {
                c660340PoT2.notifyItemRangeChanged(iLLLLIL, 1);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustControlTabWrapper(SoloKtvEditViewModel viewModel, SoloKtvTemplateActivity ac, ViewGroup container, SoloTemplateViewModel vm) {
        super(ac, container, vm);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LJFF = viewModel;
        C307640Bux.LIZ(viewModel.a, this.LIZ, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper$initEditViewModel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C660160PoB) obj).LJIIIIZZ;
            }
        }, new AObjectS153S0100000_15(this, 86));
        C307640Bux.LIZ(viewModel.a, this.LIZ, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper$initEditViewModel$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C660160PoB) obj).LIZ);
            }
        }, new AObjectS153S0100000_15(this, 87));
        C307640Bux.LIZ(viewModel.a, this.LIZ, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper$initEditViewModel$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C660160PoB) obj).LIZIZ);
            }
        }, new AObjectS153S0100000_15(this, 88));
        C307640Bux.LIZ(viewModel.a, this.LIZ, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper$initEditViewModel$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C660160PoB) obj).LIZJ);
            }
        }, new AObjectS153S0100000_15(this, 89));
        C307640Bux.LIZ(viewModel.a, this.LIZ, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper$initEditViewModel$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C660160PoB) obj).LJII;
            }
        }, new AObjectS153S0100000_15(this, 84));
        C307640Bux.LIZ(viewModel.a, this.LIZ, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper$initEditViewModel$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C660160PoB) obj).LJI);
            }
        }, new AObjectS153S0100000_15(this, 85));
    }
}
