package Y;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS8S0220000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ACListenerS6S0310000_18 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S0310000_18 aCListenerS6S0310000_18, DialogInterface dialogInterface, int i) {
        PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aCListenerS6S0310000_18.l0;
        publicationExamineController.getClass();
        PublicationExamineController.LIZLLL(baseShortVideoContext);
        ((Function0) aCListenerS6S0310000_18.l1).invoke();
        BaseShortVideoContext baseShortVideoContext2 = (BaseShortVideoContext) aCListenerS6S0310000_18.l0;
        PublicationExamineConfig config = (PublicationExamineConfig) aCListenerS6S0310000_18.l2;
        boolean z = aCListenerS6S0310000_18.z3;
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeMonitorExperiment.LJII("item_check_pop_release_click", new ALambdaS8S0220000_18(baseShortVideoContext2, config, z, true, 0));
    }

    public static final void onClick$1(ACListenerS6S0310000_18 aCListenerS6S0310000_18, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS6S0310000_18.l0).invoke();
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aCListenerS6S0310000_18.l1;
        PublicationExamineConfig config = (PublicationExamineConfig) aCListenerS6S0310000_18.l2;
        boolean z = aCListenerS6S0310000_18.z3;
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeMonitorExperiment.LJII("item_check_pop_release_click", new ALambdaS8S0220000_18(baseShortVideoContext, config, z, false, 0));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS6S0310000_18(com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig r2, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r3, kotlin.jvm.functions.Function0 r4, boolean r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l0 = r4
            r0.l1 = r3
            r0.l2 = r2
            r0.z3 = r5
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r2
            r0.z3 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS6S0310000_18.<init>(com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, kotlin.jvm.functions.Function0, boolean, int):void");
    }
}
