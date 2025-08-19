package Y;

import android.content.DialogInterface;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.album.flow.AwemeFaceDetectFlowControlNextService;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.services.composer.tools.FaceImageCheckResult;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;

/* loaded from: classes44.dex */
public class ACListenerS114S0300000_48 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS114S0300000_48 aCListenerS114S0300000_48, DialogInterface dialogInterface, int i) {
        AwemeFaceDetectFlowControlNextService awemeFaceDetectFlowControlNextService = (AwemeFaceDetectFlowControlNextService) aCListenerS114S0300000_48.l0;
        FaceImageCheckResult faceImageCheckResult = (FaceImageCheckResult) aCListenerS114S0300000_48.l1;
        IMRecognizeSenseEntryData iMRecognizeSenseEntryData = (IMRecognizeSenseEntryData) aCListenerS114S0300000_48.l2;
        awemeFaceDetectFlowControlNextService.getClass();
        ThreadExtensionKt.LIZIZ(new ALambdaS573S0200000_48(faceImageCheckResult, iMRecognizeSenseEntryData, 6));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS114S0300000_48 r13, android.content.DialogInterface r14, int r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS114S0300000_48.onClick$1(Y.ACListenerS114S0300000_48, android.content.DialogInterface, int):void");
    }

    public ACListenerS114S0300000_48(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
