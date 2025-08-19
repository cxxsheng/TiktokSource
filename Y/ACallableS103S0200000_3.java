package Y;

import X.AbstractC1316980kGb;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.gesture.VolumeView;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACallableS103S0200000_3 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS103S0200000_3 aCallableS103S0200000_3) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        FragmentActivity activity = ((AbstractC1316980kGb) aCallableS103S0200000_3.l0).getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Bitmap) aCallableS103S0200000_3.l1);
            bitmapDrawable.setAlpha(0);
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackground(bitmapDrawable);
            ObjectAnimator.ofInt(bitmapDrawable, "alpha", 0, 255).start();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS103S0200000_3 aCallableS103S0200000_3) {
        VolumeView volumeView = (VolumeView) aCallableS103S0200000_3.l0;
        Object systemService = ((Context) aCallableS103S0200000_3.l1).getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        volumeView.j = (AudioManager) systemService;
        VolumeView volumeView2 = (VolumeView) aCallableS103S0200000_3.l0;
        AudioManager audioManager = volumeView2.j;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        volumeView2.k = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
        VolumeView volumeView3 = (VolumeView) aCallableS103S0200000_3.l0;
        volumeView3.setStepValue(volumeView3.k / 10);
        if (0.0f == ((VolumeView) aCallableS103S0200000_3.l0).getStepValue()) {
            ((VolumeView) aCallableS103S0200000_3.l0).setStepValue(1.0f);
        }
        VolumeView volumeView4 = (VolumeView) aCallableS103S0200000_3.l0;
        volumeView4.setCurrentValue(volumeView4.getSystemValue());
        return Boolean.TRUE;
    }

    public ACallableS103S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
