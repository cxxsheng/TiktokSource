package X;

import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.ScrollMode;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OBasePhysicalPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684970tq8 extends OBasePhysicalPresenter {
    public final C1683950toU e;
    public final C1684980tq9 f;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tq9] */
    public C1684970tq8(C1683950toU param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.e = param;
        this.f = new InterfaceC2363391HWs() { // from class: X.0tq9
            @Override // X.InterfaceC2363391HWs
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LIZJ() {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLJ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJLL(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLIIZ(MotionEvent motionEvent) {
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
            public final void onUp(MotionEvent motionEvent) {
                float f;
                QArchLiveData<C2330908y0> qArchLiveData;
                float x;
                int width = this.a.getView().getWidth();
                float y = 0.0f;
                if (width > 0) {
                    if (motionEvent != null) {
                        x = motionEvent.getX();
                    } else {
                        x = 0.0f;
                    }
                    f = x / width;
                } else {
                    f = 0.0f;
                }
                int height = this.a.getView().getHeight();
                if (height > 0) {
                    if (motionEvent != null) {
                        y = motionEvent.getY();
                    }
                    y /= height;
                }
                C23529093s c23529093sT = this.a.T();
                if (c23529093sT != null && (qArchLiveData = c23529093sT.q) != null) {
                    qArchLiveData.setValue(new C2330908y0(OPhysicalEvent.UP, f, y, 24));
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLJJIJIIJIL(MotionEvent motionEvent, TouchSide touchSide) {
                float f;
                C23529093s c23529093sT;
                QArchLiveData<C2330908y0> qArchLiveData;
                QArchLiveData<C2330908y0> qArchLiveData2;
                float x;
                Intrinsics.checkNotNullParameter(touchSide, "touchSide");
                int width = this.a.getView().getWidth();
                float y = 0.0f;
                if (width > 0) {
                    if (motionEvent != null) {
                        x = motionEvent.getX();
                    } else {
                        x = 0.0f;
                    }
                    f = x / width;
                } else {
                    f = 0.0f;
                }
                int height = this.a.getView().getHeight();
                if (height > 0) {
                    if (motionEvent != null) {
                        y = motionEvent.getY();
                    }
                    y /= height;
                }
                if (TouchSide.LEFT == touchSide) {
                    C23529093s c23529093sT2 = this.a.T();
                    if (c23529093sT2 != null && (qArchLiveData2 = c23529093sT2.q) != null) {
                        qArchLiveData2.setValue(new C2330908y0(OPhysicalEvent.LEFT_DOWN, f, y, 24));
                        return;
                    }
                    return;
                }
                if (TouchSide.RIGHT != touchSide || (c23529093sT = this.a.T()) == null || (qArchLiveData = c23529093sT.q) == null) {
                    return;
                }
                qArchLiveData.setValue(new C2330908y0(OPhysicalEvent.RIGHT_DOWN, f, y, 24));
            }

            @Override // X.InterfaceC2363391HWs
            public final void LJJIJIIJI(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                QArchLiveData<C2330908y0> qArchLiveData;
                MutableLiveData<C281550Aty> mutableLiveData;
                C23529093s c23529093sT = this.a.T();
                if (c23529093sT != null && (mutableLiveData = c23529093sT.w) != null) {
                    mutableLiveData.setValue(new C281550Aty(OPhysicalEvent.LEFT_SWIPING, motionEvent, motionEvent2, f));
                }
                C1684970tq8 c1684970tq8 = this.a;
                int i = c1684970tq8.e.LJFF;
                if (i > 0) {
                    float f2 = f / i;
                    C23529093s c23529093sT2 = c1684970tq8.T();
                    if (c23529093sT2 != null && (qArchLiveData = c23529093sT2.q) != null) {
                        qArchLiveData.setValue(new C2330908y0(OPhysicalEvent.LEFT_SWIPING, f2, 0.0f, 28));
                    }
                }
            }

            @Override // X.InterfaceC2363391HWs
            public final void LLILIL(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
                QArchLiveData<C2330908y0> qArchLiveData;
                MutableLiveData<C281550Aty> mutableLiveData;
                C23529093s c23529093sT = this.a.T();
                if (c23529093sT != null && (mutableLiveData = c23529093sT.w) != null) {
                    mutableLiveData.setValue(new C281550Aty(OPhysicalEvent.RIGHT_SWIPING, motionEvent, motionEvent2, f));
                }
                C1684970tq8 c1684970tq8 = this.a;
                int i = c1684970tq8.e.LJFF;
                if (i > 0) {
                    float f2 = f / i;
                    C23529093s c23529093sT2 = c1684970tq8.T();
                    if (c23529093sT2 != null && (qArchLiveData = c23529093sT2.q) != null) {
                        qArchLiveData.setValue(new C2330908y0(OPhysicalEvent.RIGHT_SWIPING, f2, 0.0f, 28));
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.physical.OBasePhysicalPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        InterfaceC2334408yZ gesture;
        super.onBind(qModel);
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (gesture = interfaceC1684230tow.getGesture()) != null) {
            gesture.LL(this.f);
        }
    }
}
