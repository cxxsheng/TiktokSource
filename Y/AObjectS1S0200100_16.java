package Y;

import X.C0R57;
import X.C1339120kqJ;
import X.C1G59;
import X.C692560QzL;
import X.C694440R5r;
import X.InterfaceC692890Qzs;
import com.bytedance.creativex.recorder.camera.api.VideoForm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class AObjectS1S0200100_16 implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$0(Y.AObjectS1S0200100_16 r5, java.lang.Object r6) {
        /*
            java.lang.Object r3 = r5.l0
            X.0R5r r3 = (X.C694440R5r) r3
            java.lang.Object r4 = r5.l1
            com.ss.android.ugc.aweme.shortvideo.AVMusic r4 = (com.ss.android.ugc.aweme.shortvideo.AVMusic) r4
            long r1 = r5.j2
            X.0QoS r6 = (X.InterfaceC685810QoS) r6
            if (r6 == 0) goto L45
            r3.getClass()
            X.0QtI r0 = r6.IH0()
            X.0Qyv r0 = r0.Hh()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L45
            X.0QtI r0 = r6.IH0()
            X.0Qyv r0 = r0.Hh()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L31:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r3 = r3.LIZ
            if (r0 == 0) goto L43
            int r0 = (int) r1
            boolean r0 = X.C0S9V.LIZIZ(r0, r4)
            if (r0 == 0) goto L43
            r0 = 1
        L3d:
            r3.LJJLIL(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            r0 = 0
            goto L3d
        L45:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r3.LIZ
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.b
            boolean r0 = r0.E
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS1S0200100_16.invoke$0(Y.AObjectS1S0200100_16, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$1(AObjectS1S0200100_16 aObjectS1S0200100_16, Object obj) {
        VideoForm videoForm;
        C694440R5r c694440R5r = (C694440R5r) aObjectS1S0200100_16.l0;
        C0R57 c0r57 = (C0R57) aObjectS1S0200100_16.l1;
        long j = aObjectS1S0200100_16.j2;
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) obj;
        c694440R5r.getClass();
        if (c0r57.LIZ) {
            videoForm = VideoForm.FORM_15S;
        } else {
            videoForm = VideoForm.FORM_60S;
        }
        interfaceC692890Qzs.Pi1(videoForm, false);
        ShortVideoContext shortVideoContext = c694440R5r.LIZ;
        shortVideoContext.b.x = !c0r57.LIZ;
        shortVideoContext.LJJLJ(j);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchDurationConfigEventHandlerFactory maxDuration:");
        sb.append(j);
        sb.append("event:");
        sb.append(c0r57.toString());
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        interfaceC692890Qzs.uv0(new C692560QzL(j));
        return Unit.INSTANCE;
    }

    public AObjectS1S0200100_16(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
    }
}
