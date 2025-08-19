package Y;

import X.C0SEB;
import X.C0SVY;
import X.C0SVZ;
import X.C715310Ruw;
import X.C726550SVe;
import X.C726590SVi;
import X.C730180Sdp;
import android.animation.ValueAnimator;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AUListenerS217S0200000_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS217S0200000_17 aUListenerS217S0200000_17, ValueAnimator valueAnimator) {
        C715310Ruw.LIZLLL("InfoStickerHelper#onRebound#alpha", ((C726550SVe) aUListenerS217S0200000_17.l1).LIZ.u, new AObjectS12S0100001_17((C0SVY) aUListenerS217S0200000_17.l0, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1));
    }

    public static final void onAnimationUpdate$3(AUListenerS217S0200000_17 aUListenerS217S0200000_17, ValueAnimator valueAnimator) {
        C0SEB.LIZ("InfoStickerHelper#onRebound#alpha", ((C726590SVi) aUListenerS217S0200000_17.l1).LIZ.k, new AObjectS12S0100001_17((C0SVZ) aUListenerS217S0200000_17.l0, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 3));
    }

    public static final void onAnimationUpdate$0(AUListenerS217S0200000_17 aUListenerS217S0200000_17, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        NLEEditorContext nLEEditorContext = null;
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            C730180Sdp c730180Sdp = (C730180Sdp) aUListenerS217S0200000_17.l0;
            AdvancedEditorActivity advancedEditorActivity = (AdvancedEditorActivity) aUListenerS217S0200000_17.l1;
            float fFloatValue = f.floatValue();
            Intrinsics.checkNotNull(c730180Sdp.LJIIIZ);
            float height = 1 - (fFloatValue / r0.getHeight());
            NLEEditorContext nLEEditorContext2 = advancedEditorActivity.k;
            if (nLEEditorContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            } else {
                nLEEditorContext = nLEEditorContext2;
            }
            INLEMediaRuntime iNLEMediaRuntimeLJI = nLEEditorContext.getNleSession().LJI();
            if (iNLEMediaRuntimeLJI != null) {
                iNLEMediaRuntimeLJI.LJJIIZ(height, height, 0.0f, 0, ((int) fFloatValue) / 2);
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS217S0200000_17 aUListenerS217S0200000_17, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        NLEEditorContext nLEEditorContext = null;
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            C730180Sdp c730180Sdp = (C730180Sdp) aUListenerS217S0200000_17.l0;
            AdvancedEditorActivity advancedEditorActivity = (AdvancedEditorActivity) aUListenerS217S0200000_17.l1;
            float fFloatValue = f.floatValue();
            Intrinsics.checkNotNull(c730180Sdp.LJIIIZ);
            float height = 1 - (fFloatValue / r0.getHeight());
            NLEEditorContext nLEEditorContext2 = advancedEditorActivity.k;
            if (nLEEditorContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            } else {
                nLEEditorContext = nLEEditorContext2;
            }
            INLEMediaRuntime iNLEMediaRuntimeLJI = nLEEditorContext.getNleSession().LJI();
            if (iNLEMediaRuntimeLJI != null) {
                iNLEMediaRuntimeLJI.LJJIIZ(height, height, 0.0f, 0, ((int) fFloatValue) / 2);
            }
        }
    }

    public AUListenerS217S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
