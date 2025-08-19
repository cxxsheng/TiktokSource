package Y;

import X.C1G59;
import X.C418520GMl;
import android.content.DialogInterface;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.channel.frame.EffectFrameDrawResolver;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class ACListenerS12S1201000_16 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS12S1201000_16 aCListenerS12S1201000_16, DialogInterface dialogInterface, int i) throws JSONException {
        ((EffectFrameDrawResolver) aCListenerS12S1201000_16.l1).LIZLLL(0, aCListenerS12S1201000_16.i3);
        if (aCListenerS12S1201000_16.s0.length() > 0) {
            Keva keva = ((EffectFrameDrawResolver) aCListenerS12S1201000_16.l1).f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sticker_privacy_dialog_");
            sb.append(aCListenerS12S1201000_16.s0);
            keva.storeBoolean(StringBuilderCache.release(sb), true);
        } else {
            ((EffectFrameDrawResolver) aCListenerS12S1201000_16.l1).f.storeBoolean("privacy_dialog", true);
        }
        C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "EffectFrameDrawResolver::click positive button");
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        EffectFrameDrawResolver effectFrameDrawResolver = (EffectFrameDrawResolver) aCListenerS12S1201000_16.l1;
        Effect effect = (Effect) aCListenerS12S1201000_16.l2;
        effectFrameDrawResolver.getClass();
        CreativeMonitorExperiment.LJII("frame_extraction_permission_result", new ALambdaS44S0210000_16(effectFrameDrawResolver, effect, true, 15));
    }

    public static final void onClick$1(ACListenerS12S1201000_16 aCListenerS12S1201000_16, DialogInterface dialogInterface, int i) throws JSONException {
        ((EffectFrameDrawResolver) aCListenerS12S1201000_16.l1).LIZLLL(1, aCListenerS12S1201000_16.i3);
        if (aCListenerS12S1201000_16.s0.length() > 0) {
            Keva keva = ((EffectFrameDrawResolver) aCListenerS12S1201000_16.l1).f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sticker_privacy_dialog_");
            sb.append(aCListenerS12S1201000_16.s0);
            keva.storeBoolean(StringBuilderCache.release(sb), false);
        } else {
            ((EffectFrameDrawResolver) aCListenerS12S1201000_16.l1).f.storeBoolean("privacy_dialog", false);
        }
        C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "EffectFrameDrawResolver::click negative button");
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        EffectFrameDrawResolver effectFrameDrawResolver = (EffectFrameDrawResolver) aCListenerS12S1201000_16.l1;
        Effect effect = (Effect) aCListenerS12S1201000_16.l2;
        effectFrameDrawResolver.getClass();
        CreativeMonitorExperiment.LJII("frame_extraction_permission_result", new ALambdaS44S0210000_16(effectFrameDrawResolver, effect, false, 15));
    }

    public ACListenerS12S1201000_16(EffectFrameDrawResolver effectFrameDrawResolver, int i, String str, Effect effect, int i2) {
        this.$t = i2;
        this.l1 = effectFrameDrawResolver;
        this.i3 = i;
        this.s0 = str;
        this.l2 = effect;
    }
}
