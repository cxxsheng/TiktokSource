package Y;

import X.C1437750nPO;
import X.C1437760nPP;
import X.InterfaceC1437780nPR;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerSearchPageView;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.effect.IAudioStrangeVoice;

/* loaded from: classes25.dex */
public class ATListenerS452S0200000_30 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS452S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$1(ATListenerS452S0200000_30 aTListenerS452S0200000_30, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            ((StickerSearchPageView) aTListenerS452S0200000_30.l0).hideKeyboard();
            StickerSearchBox stickerSearchBox = (StickerSearchBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((RecyclerView) aTListenerS452S0200000_30.l1, R.id.w44);
            if (stickerSearchBox != null) {
                stickerSearchBox.E1(false);
            }
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS452S0200000_30 aTListenerS452S0200000_30, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        if (!((C1437760nPP) aTListenerS452S0200000_30.l0).j) {
            view.performClick();
            return false;
        }
        LiveSoundEffectHelper liveSoundEffectHelper = ((C1437750nPO) aTListenerS452S0200000_30.l1).c;
        if (liveSoundEffectHelper != null) {
            IAudioStrangeVoice iAudioStrangeVoice = liveSoundEffectHelper.e;
            if (iAudioStrangeVoice != null) {
                iAudioStrangeVoice.enablePlayerMode(false, true);
            }
            InterfaceC1437780nPR interfaceC1437780nPR = liveSoundEffectHelper.l;
            if (interfaceC1437780nPR != null) {
                interfaceC1437780nPR.LIZ(false);
            }
            ALogger.d("LiveSoundEffectHelper", "disable PlayMode");
        }
        C1437760nPP c1437760nPP = (C1437760nPP) aTListenerS452S0200000_30.l0;
        c1437760nPP.d.setVisibility(8);
        ViewParent parent = c1437760nPP.i.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        c1437760nPP.j = false;
        return true;
    }
}
