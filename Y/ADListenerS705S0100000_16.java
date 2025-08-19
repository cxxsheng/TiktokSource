package Y;

import X.C14JC;
import X.C1G59;
import X.C418520GMl;
import X.InterfaceC692980R0b;
import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene;
import com.ss.android.ugc.aweme.sticker.panel.guide.VideoStickerGuide;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ADListenerS705S0100000_16 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS705S0100000_16 aDListenerS705S0100000_16, DialogInterface dialogInterface) {
        ((Activity) aDListenerS705S0100000_16.l0).finish();
    }

    public static final void onDismiss$3(ADListenerS705S0100000_16 aDListenerS705S0100000_16, DialogInterface dialogInterface) {
        ((Function0) aDListenerS705S0100000_16.l0).invoke();
    }

    public static final void onDismiss$4(ADListenerS705S0100000_16 aDListenerS705S0100000_16, DialogInterface dialogInterface) {
        ((Disposable) aDListenerS705S0100000_16.l0).dispose();
    }

    public static final void onDismiss$5(ADListenerS705S0100000_16 aDListenerS705S0100000_16, DialogInterface dialogInterface) {
        ((Activity) aDListenerS705S0100000_16.l0).finish();
    }

    public ADListenerS705S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS705S0100000_16 aDListenerS705S0100000_16, DialogInterface dialogInterface) {
        ScanGuideScene scanGuideScene = (ScanGuideScene) aDListenerS705S0100000_16.l0;
        ((InterfaceC692980R0b) scanGuideScene.j.getValue(scanGuideScene, ScanGuideScene.n[3])).uf();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static final void onDismiss$2(ADListenerS705S0100000_16 aDListenerS705S0100000_16, DialogInterface dialogInterface) {
        C1G59.LIZJ(C418520GMl.LIZIZ, "VideoStickerGuide::guideDialog.dismiss");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C14JC c14jc = ((VideoStickerGuide) aDListenerS705S0100000_16.l0).k;
        if (c14jc != null) {
            c14jc.LIZIZ();
            c14jc.LIZ.stop();
        }
        VideoStickerGuide videoStickerGuide = (VideoStickerGuide) aDListenerS705S0100000_16.l0;
        videoStickerGuide.d.LIZJ(videoStickerGuide.a, false);
    }
}
