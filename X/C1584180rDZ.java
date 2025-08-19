package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.Audio2TextSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioComposePageViewPager;
import com.mammon.audiosdk.SAMICore;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584180rDZ implements InterfaceC1582650rB6<Audio2TextSectionController, Object> {
    public static final C1582500rAr LJFF = new Object() { // from class: X.0rAr
    };
    public AbstractC1582200rAN LIZIZ;
    public Audio2TextSectionController LIZJ;
    public View LJ;
    public final InputSectionType LIZ = InputSectionType.AUDIO2TEXT;
    public final C1582550rAw LIZLLL = new Object() { // from class: X.0rAw
    };

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
        C1618310s6c c1618310s6c;
        if (C1575750qzy.LIZ.getValue().LIZ()) {
            C944170aZI.LIZJ("on Audio2text Section Switch off");
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            if (abstractC1582200rAN != null && (c1618310s6c = abstractC1582200rAN.LJIIJJI) != null) {
                c1618310s6c.o.set(0);
                SAMICore andSet = c1618310s6c.d.getAndSet(null);
                if (andSet != null) {
                    andSet.setListener(null);
                    C1618310s6c.LIZJ(andSet);
                }
            }
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        Audio2TextSectionController audio2TextSectionController = this.LIZJ;
        if (audio2TextSectionController != null) {
            MainThreadPostUtils.LIZLLL((Runnable) audio2TextSectionController.k.getValue());
            MainThreadPostUtils.LIZLLL((Runnable) audio2TextSectionController.l.getValue());
            AudioComposePageViewPager audioComposePageViewPager = audio2TextSectionController.c;
            if (audioComposePageViewPager != null) {
                audioComposePageViewPager.setCanScroll(true);
            }
            audio2TextSectionController.f = false;
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        C1618310s6c c1618310s6c;
        View view = this.LJ;
        if (view != null) {
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            int iLJJJIL = 0;
            if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJIL() == 0) {
                iLJJJIL = InputPanelSectionContainer.f6609m;
            } else {
                AbstractC1582200rAN abstractC1582200rAN2 = this.LIZIZ;
                if (abstractC1582200rAN2 != null) {
                    iLJJJIL = abstractC1582200rAN2.LJJJIL();
                }
            }
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        AbstractC1582200rAN abstractC1582200rAN3 = this.LIZIZ;
        if (abstractC1582200rAN3 != null && (c1618310s6c = abstractC1582200rAN3.LJIIJJI) != null) {
            Audio2TextSectionController listener = this.LIZJ;
            Intrinsics.checkNotNull(listener, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.comment.audio.BaseAudioKernel.OnRecordListener");
            Intrinsics.checkNotNullParameter(listener, "listener");
            c1618310s6c.p = listener;
            if (C1575750qzy.LIZ.getValue().LIZ()) {
                C944170aZI.LIZJ("on Audio2text Section Switch on");
                c1618310s6c.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZIZ = panelBridge;
        if (panelBridge.LJJLI()) {
            viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d424c, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d424d, (ViewGroup) null);
        }
        this.LJ = viewInflate;
        if (viewInflate == null) {
            return null;
        }
        Audio2TextSectionController audio2TextSectionController = new Audio2TextSectionController(viewInflate, panelBridge, null);
        audio2TextSectionController.LJII();
        this.LIZJ = audio2TextSectionController;
        int iLJJJIL = InputPanelSectionContainer.f6609m;
        if (panelBridge.LJJJIL() != 0) {
            iLJJJIL = panelBridge.LJJJIL();
        }
        View view = this.LJ;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        return this.LJ;
    }
}
