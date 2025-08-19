package Y;

import X.C0RWC;
import X.C1361520lQR;
import X.C1377120lpb;
import X.C679370Qe4;
import X.C702950Rb0;
import X.InterfaceC1825220xUL;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.face2face.F2fAvatarTextHelper;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCEffectComponent;
import com.ss.android.ugc.gamora.recorder.aigc.UnifyRecordAIGCSyncEffectComponent;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class AObserverS387S0200000_16 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$4(AObserverS387S0200000_16 aObserverS387S0200000_16, Object obj) {
        C0RWC c0rwc = (C0RWC) aObserverS387S0200000_16.l0;
        InterfaceC1825220xUL interfaceC1825220xUL = (InterfaceC1825220xUL) aObserverS387S0200000_16.l1;
        c0rwc.getClass();
        Object obj2 = ((C702950Rb0) obj).LIZ;
        int iZg = interfaceC1825220xUL.Zg(obj2);
        if (iZg >= 0) {
            c0rwc.LIZIZ.notifyItemChanged(iZg, obj2);
        }
    }

    public static final void onChanged$0(AObserverS387S0200000_16 aObserverS387S0200000_16, Object obj) {
        C1377120lpb c1377120lpb = (C1377120lpb) aObserverS387S0200000_16.l0;
        C679370Qe4 c679370Qe4 = (C679370Qe4) aObserverS387S0200000_16.l1;
        c1377120lpb.getClass();
        F2fAvatarTextHelper f2fAvatarTextHelper = c679370Qe4.a;
        if (f2fAvatarTextHelper != null) {
            f2fAvatarTextHelper.i = "";
        }
        F2fAvatarTextHelper f2fAvatarTextHelper2 = c679370Qe4.a;
        if (f2fAvatarTextHelper2 != null) {
            f2fAvatarTextHelper2.LIZ();
        }
        C1361520lQR c1361520lQR = c1377120lpb.c;
        if (c1361520lQR != null && c1361520lQR.c != null) {
            c1361520lQR.LIZIZ(null);
        }
    }

    public static final void onChanged$1(AObserverS387S0200000_16 aObserverS387S0200000_16, Object obj) {
        if (((Boolean) obj).booleanValue() && !((UnifyRecordAIGCSyncEffectComponent) aObserverS387S0200000_16.l0).OW()) {
            ((UnifyRecordAIGCSyncEffectComponent) aObserverS387S0200000_16.l0).fC("use sticker");
            ((Function0) aObserverS387S0200000_16.l1).invoke();
            ((UnifyRecordAIGCSyncEffectComponent) aObserverS387S0200000_16.l0).getCameraApiComponent().l0().getCameraController().getOpenGLCreate().removeObserver(aObserverS387S0200000_16);
        }
    }

    public static final void onChanged$2(AObserverS387S0200000_16 aObserverS387S0200000_16, Object obj) {
        if (((Boolean) obj).booleanValue() && !((UnifyRecordAIGCEffectComponent) aObserverS387S0200000_16.l0).OW()) {
            ((Function0) aObserverS387S0200000_16.l1).invoke();
            ((UnifyRecordAIGCEffectComponent) aObserverS387S0200000_16.l0).getCameraApiComponent().l0().getCameraController().getOpenGLCreate().removeObserver(aObserverS387S0200000_16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObserverS387S0200000_16 r8, java.lang.Object r9) {
        /*
            java.lang.Object r7 = r8.l0
            X.0REz r7 = (X.C696860REz) r7
            java.lang.Object r4 = r8.l1
            X.0Qz7 r4 = (X.InterfaceC692420Qz7) r4
            android.util.Pair r9 = (android.util.Pair) r9
            r7.getClass()
            if (r9 == 0) goto L89
            java.lang.Object r0 = r9.first
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r7.LIZJ()
            java.lang.String r0 = com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig.LJJIIZI
            r8 = 1
            if (r1 == 0) goto L8a
            boolean r0 = r1.LJLLLL()
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r1 = r1.b
            int r0 = r1.y
            if (r0 == r8) goto L8a
            long r5 = r1.b
        L30:
            com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService r0 = r7.LIZLLL
            com.ss.android.ugc.asve.recorder.media.IMediaController r0 = r0.getMediaController()
            long r2 = r0.LJJIZ()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r0
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            long r2 = com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension.calculateRealTime(r2, r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.LIZJ()
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.b
            long r0 = r0.i
            long r2 = r2 + r0
        L4e:
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r1 = 0
            if (r0 < 0) goto L89
            boolean r0 = r7.LJIIIIZZ
            if (r0 == 0) goto L89
            r7.LJIIIIZZ = r1
            r7.LJIIJJI = r8
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel r1 = new com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel
            r1.<init>()
            java.lang.Object r0 = r9.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.setScore(r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r7.LIZJ()
            if (r0 == 0) goto L73
            r0.P3 = r1
        L73:
            X.0Qz6 r4 = (X.C692410Qz6) r4
            r4.getClass()
            X.0R50 r1 = new X.0R50
            java.lang.String r0 = "on game result"
            r1.<init>(r0)
            r0 = 2
            r1.LIZ = r0
            X.0Qzs r0 = r4.LIZ()
            r0.a81(r1)
        L89:
            return
        L8a:
            r5 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS387S0200000_16.onChanged$3(Y.AObserverS387S0200000_16, java.lang.Object):void");
    }

    public AObserverS387S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
