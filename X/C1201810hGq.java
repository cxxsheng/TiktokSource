package X;

import android.view.MotionEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceBoxPresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201810hGq extends AbstractViewOnTouchListenerC1201650hGa {
    public boolean d;
    public final long e;
    public final RunnableC1201830hGs f;
    public final /* synthetic */ AiInputVoiceBoxPresenter g;

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LJ() {
        super.LJ();
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hGs] */
    public C1201810hGq(final AiInputVoiceBoxPresenter aiInputVoiceBoxPresenter) {
        long pressInputboxInterval;
        this.g = aiInputVoiceBoxPresenter;
        SearchAiVoiceInputExperiment.Config config = aiInputVoiceBoxPresenter.f12085m;
        if (config != null) {
            pressInputboxInterval = config.getPressInputboxInterval();
        } else {
            pressInputboxInterval = 450;
        }
        this.e = pressInputboxInterval;
        this.f = new Runnable() { // from class: X.0hGs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NextLiveData<Unit> nextLiveData;
                this.a.d = true;
                C1201820hGr c1201820hGrA0 = aiInputVoiceBoxPresenter.a0();
                if (c1201820hGrA0 != null && (nextLiveData = c1201820hGrA0.c) != null) {
                    nextLiveData.setValue(Unit.INSTANCE);
                }
            }
        };
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SearchTool.LJII().postDelayed(this.f, this.e);
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZ(MotionEvent event) {
        C1201820hGr c1201820hGrA0;
        NextLiveData<VoiceInputEndEvent> nextLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        if (this.d && (c1201820hGrA0 = this.g.a0()) != null && (nextLiveData = c1201820hGrA0.d) != null) {
            nextLiveData.setValue(VoiceInputEndEvent.TOUCH_CANCEL);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZJ(MotionEvent event) {
        boolean z;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<Unit> nextLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getY() >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            this.b = z;
            if (this.d) {
                if (z) {
                    C1201820hGr c1201820hGrA0 = this.g.a0();
                    if (c1201820hGrA0 != null && (nextLiveData2 = c1201820hGrA0.e) != null) {
                        nextLiveData2.setValue(Unit.INSTANCE);
                        return;
                    }
                    return;
                }
                C1201820hGr c1201820hGrA02 = this.g.a0();
                if (c1201820hGrA02 == null || (nextLiveData = c1201820hGrA02.f) == null) {
                    return;
                }
                nextLiveData.setValue(Unit.INSTANCE);
            }
        }
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZLLL(MotionEvent event) {
        C1201820hGr c1201820hGrA0;
        NextLiveData<Unit> nextLiveData;
        NextLiveData<VoiceInputEndEvent> nextLiveData2;
        NextLiveData<VoiceInputEndEvent> nextLiveData3;
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        if (System.currentTimeMillis() - this.a > this.e && this.d) {
            if (this.b) {
                C1201820hGr c1201820hGrA02 = this.g.a0();
                if (c1201820hGrA02 != null && (nextLiveData3 = c1201820hGrA02.d) != null) {
                    nextLiveData3.setValue(VoiceInputEndEvent.NORMAL);
                    return;
                }
                return;
            }
            C1201820hGr c1201820hGrA03 = this.g.a0();
            if (c1201820hGrA03 == null || (nextLiveData2 = c1201820hGrA03.d) == null) {
                return;
            }
            nextLiveData2.setValue(VoiceInputEndEvent.TOUCH_OUTSIDE);
            return;
        }
        if (!this.b || (c1201820hGrA0 = this.g.a0()) == null || (nextLiveData = c1201820hGrA0.b) == null) {
            return;
        }
        nextLiveData.setValue(Unit.INSTANCE);
    }
}
