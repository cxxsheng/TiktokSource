package X;

import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.ss.android.ugc.aweme.im.ChooseFeature;
import com.ss.android.ugc.aweme.im.SenseEnum;
import com.ss.android.ugc.aweme.im.setting.FacialGuessGameData;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS172S1200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1Cu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class RunnableC2249321Cu7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IMGuessFacialFragment a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String overTimeAudioUrl;
        IMGuessFacialFragment iMGuessFacialFragment = this.a;
        float f = iMGuessFacialFragment.G3;
        if (f < 3.0f && f > 0.0f) {
            iMGuessFacialFragment.cW(true);
            return;
        }
        if (f > 0.0f) {
            iMGuessFacialFragment.cW(false);
            return;
        }
        if (iMGuessFacialFragment.v2.containsKey(IMGuessFacialFragment.JV(iMGuessFacialFragment.P2))) {
            return;
        }
        IMGuessFacialFragment iMGuessFacialFragment2 = this.a;
        iMGuessFacialFragment2.getClass();
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null && (overTimeAudioUrl = facialGuessGameData.getOverTimeAudioUrl()) != null && !iMGuessFacialFragment2.IV().LJIIIZ()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "facial_over_audio";
            C693502gU.LIZ("playOverAudio", new ALambdaS172S1200000_48(objectRef, (Ref.ObjectRef<String>) iMGuessFacialFragment2, (IMGuessFacialFragment) overTimeAudioUrl, (String) 1));
            iMGuessFacialFragment2.IV().LJIJ((String) objectRef.element, overTimeAudioUrl);
            iMGuessFacialFragment2.IV().LJJ(false);
            iMGuessFacialFragment2.IV().LJIIJJI();
        }
        IMGuessFacialFragment iMGuessFacialFragment3 = this.a;
        iMGuessFacialFragment3.G2 += iMGuessFacialFragment3.C3 - iMGuessFacialFragment3.G3;
        if (Intrinsics.areEqual(IMGuessFacialFragment.JV(iMGuessFacialFragment3.P2), String.valueOf(SenseEnum.SenseFaceFeature.getValue()))) {
            int iLIZ = C527900KgL.LIZ(2, 4);
            IMGuessFacialFragment iMGuessFacialFragment4 = this.a;
            ((ArrayList) iMGuessFacialFragment4.x2).add(new ChooseFeature(IMGuessFacialFragment.KV(IMGuessFacialFragment.JV(iMGuessFacialFragment4.P2)), Integer.valueOf(iLIZ)));
        }
        this.a.ZV();
    }

    public RunnableC2249321Cu7(IMGuessFacialFragment iMGuessFacialFragment) {
        this.a = iMGuessFacialFragment;
    }
}
