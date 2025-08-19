package Y;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.AudioBubbleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS0S0116003_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f10;
    public float f8;
    public float f9;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
    public int i6;
    public int i7;
    public Object l0;
    public boolean z1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0116003_49 aUListenerS0S0116003_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = ((AudioUI) aUListenerS0S0116003_49.l0).audioRecordAnimView;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.setPanelHeight(aUListenerS0S0116003_49.f8 * (1 - fFloatValue));
        }
        AudioRecordAnimView audioRecordAnimView2 = ((AudioUI) aUListenerS0S0116003_49.l0).audioRecordAnimView;
        if (audioRecordAnimView2 != null) {
            float f = aUListenerS0S0116003_49.f9;
            audioRecordAnimView2.LJIILL(f + ((aUListenerS0S0116003_49.f10 - f) * fFloatValue), true);
        }
        ViewGroup viewGroup = ((AudioUI) aUListenerS0S0116003_49.l0).audioBubbleRoot;
        if (viewGroup != null) {
            IMViewExtKt.setBottomMargin(viewGroup, (int) (aUListenerS0S0116003_49.i2 + ((aUListenerS0S0116003_49.i3 - r2) * fFloatValue)));
        }
        if (aUListenerS0S0116003_49.z1) {
            AudioUI audioUI = (AudioUI) aUListenerS0S0116003_49.l0;
            audioUI.maxTextHeight = (int) (aUListenerS0S0116003_49.i4 + ((aUListenerS0S0116003_49.i5 - r2) * fFloatValue));
            int i = (int) (aUListenerS0S0116003_49.i6 + (fFloatValue * (aUListenerS0S0116003_49.i7 - r2)));
            AudioBubbleView audioBubbleView = audioUI.audioBubbleView;
            if (audioBubbleView != null) {
                IMViewExtKt.LIZIZ(audioBubbleView, i);
            }
            AudioUI audioUI2 = (AudioUI) aUListenerS0S0116003_49.l0;
            DmtEditText dmtEditText = audioUI2.audioBubbleText;
            if (dmtEditText != null) {
                dmtEditText.setMaxHeight(audioUI2.maxTextHeight);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update bubble height ");
            sb.append(i);
            sb.append(", text maxHeight ");
            sb.append(((AudioUI) aUListenerS0S0116003_49.l0).maxTextHeight);
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0116003_49 aUListenerS0S0116003_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AudioRecordAnimView audioRecordAnimView = ((AudioUI) aUListenerS0S0116003_49.l0).audioRecordAnimView;
        if (audioRecordAnimView != null) {
            audioRecordAnimView.setPanelHeight(aUListenerS0S0116003_49.f8 * fFloatValue);
        }
        AudioRecordAnimView audioRecordAnimView2 = ((AudioUI) aUListenerS0S0116003_49.l0).audioRecordAnimView;
        if (audioRecordAnimView2 != null) {
            float f = aUListenerS0S0116003_49.f9;
            audioRecordAnimView2.LJIILL(f + ((aUListenerS0S0116003_49.f10 - f) * fFloatValue), false);
        }
        ViewGroup viewGroup = ((AudioUI) aUListenerS0S0116003_49.l0).audioBubbleRoot;
        if (viewGroup != null) {
            IMViewExtKt.setBottomMargin(viewGroup, (int) (aUListenerS0S0116003_49.i2 + ((aUListenerS0S0116003_49.i3 - r2) * fFloatValue)));
        }
        if (aUListenerS0S0116003_49.z1) {
            AudioUI audioUI = (AudioUI) aUListenerS0S0116003_49.l0;
            audioUI.maxTextHeight = (int) (aUListenerS0S0116003_49.i4 + ((aUListenerS0S0116003_49.i5 - r2) * fFloatValue));
            int i = (int) (aUListenerS0S0116003_49.i6 + (fFloatValue * (aUListenerS0S0116003_49.i7 - r2)));
            AudioBubbleView audioBubbleView = audioUI.audioBubbleView;
            if (audioBubbleView != null) {
                IMViewExtKt.LIZIZ(audioBubbleView, i);
            }
            AudioUI audioUI2 = (AudioUI) aUListenerS0S0116003_49.l0;
            DmtEditText dmtEditText = audioUI2.audioBubbleText;
            if (dmtEditText != null) {
                dmtEditText.setMaxHeight(audioUI2.maxTextHeight);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update bubble height ");
            sb.append(i);
            sb.append(", text maxHeight ");
            sb.append(((AudioUI) aUListenerS0S0116003_49.l0).maxTextHeight);
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
    }

    public AUListenerS0S0116003_49(AudioUI audioUI, float f, float f2, float f3, int i, int i2, boolean z, int i3, int i4, int i5, int i6, int i7) {
        this.$t = i7;
        this.l0 = audioUI;
        this.f8 = f;
        this.f9 = f2;
        this.f10 = f3;
        this.i2 = i;
        this.i3 = i2;
        this.z1 = z;
        this.i4 = i3;
        this.i5 = i4;
        this.i6 = i5;
        this.i7 = i6;
    }
}
