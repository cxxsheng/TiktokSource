package X;

import Y.ACListenerS250S0200000_17;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709190Rl4 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC744940T3x r3) {
        /*
            X.0Rl3 r2 = X.C721230SAs.LJII
            if (r2 == 0) goto L19
            boolean r1 = r2.LIZIZ
            r0 = 1
            if (r1 != r0) goto L19
            com.ss.android.ugc.aweme.shortvideo.AVMusic r2 = X.C709120Rkx.LIZ
        Lb:
            X.0RXo r1 = X.C701690RXo.LJ()
            X.0RXo r0 = X.C701690RXo.LJ()
            boolean r0 = r0.LIZJ
            r1.LJI(r2, r0)
            return
        L19:
            boolean r0 = r3.pp()
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel r0 = r3.LJJIFFI()
            int r0 = r0.getPresetMusicSource()
            if (r0 != 0) goto L33
            if (r2 == 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.AVMusic r2 = r2.LIZJ
            goto Lb
        L2e:
            if (r2 == 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.AVMusic r2 = r2.LIZJ
            goto Lb
        L33:
            r2 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C709190Rl4.LIZJ(X.0T3x):void");
    }

    public static void LIZ(FragmentActivity fragmentActivity) {
        Intent intent;
        C709180Rl3 c709180Rl3 = C721230SAs.LJII;
        if (c709180Rl3 != null && (intent = c709180Rl3.LJ) != null && intent.hasExtra("extra_share_context")) {
            Serializable serializableExtra = intent.getSerializableExtra("extra_share_context");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.ShareContext");
            ShareContext shareContext = (ShareContext) serializableExtra;
            if (((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_EDIT) {
                ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(fragmentActivity, shareContext);
            }
        }
    }

    public static void LIZIZ(InterfaceC744940T3x interfaceC744940T3x, ChallengeCenter challengeCenter, IChallengeCenter.Status status) {
        for (AVChallenge aVChallenge : challengeCenter.getChallenges(status)) {
            if (challengeCenter.removeChallenge(aVChallenge)) {
                Object data = interfaceC744940T3x.getData();
                if (data instanceof CreationData) {
                    CreationReviewerExtKt.a0((CreationData) data, aVChallenge);
                } else if (data instanceof VideoPublishEditModel) {
                    ((VideoPublishEditModel) data).removeTitleAndChallenge(aVChallenge);
                }
            }
        }
    }

    public static void LIZLLL(int i, int i2, FragmentActivity fragmentActivity, InterfaceC744940T3x interfaceC744940T3x) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = fragmentActivity.getString(i);
        c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f110cca), null);
        c1drd.LIZIZ(fragmentActivity.getString(i2), new ACListenerS250S0200000_17(interfaceC744940T3x, fragmentActivity, 5));
        CreativeStyleDialogFactory.LIZ(fragmentActivity, 1202, c1drd).show();
    }
}
