package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09DX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09DX extends OBasePlayerPresenter {
    public final Function1<Integer, Unit> b;
    public int c;
    public final C09DW d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.09DW] */
    public C09DX(Function1<? super Integer, Unit> doubleClickAction) {
        Intrinsics.checkNotNullParameter(doubleClickAction, "doubleClickAction");
        this.b = doubleClickAction;
        this.d = new InterfaceC2363391HWs() { // from class: X.09DW
            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void onUp(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public void onTouchEvent(MotionEvent motionEvent) {
                C2334508ya.onTouchEvent(this, motionEvent);
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIZ(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJLJJL(ScrollMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILLL(C09F6 scaleParams) {
                Intrinsics.checkNotNullParameter(scaleParams, "scaleParams");
            }

            @Override // X.InterfaceC2363391HWs
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
                QArchLiveData<Pair<Float, Float>> qArchLiveData;
                C09DX c09dx = this.a;
                Function1<Integer, Unit> function1 = c09dx.b;
                int i = c09dx.c + 1;
                c09dx.c = i;
                function1.invoke(Integer.valueOf(i));
                C09DT c09dt = (C09DT) this.a.getQContext().vmOfManager(C09DT.class);
                if (c09dt != null && (qArchLiveData = c09dt.b) != null) {
                    qArchLiveData.setValue(TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f)));
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC2334408yZ gesture;
        super.onBind(qModel);
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (gesture = interfaceC1684230tow.getGesture()) != null) {
            gesture.LL(this.d);
        }
        this.b.invoke(Integer.valueOf(this.c));
    }
}
