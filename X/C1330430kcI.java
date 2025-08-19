package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330430kcI extends AbstractC1329820kbJ {
    public final ViewGroup c;
    public final FragmentActivity d;
    public LinearLayout e;
    public final int f;
    public String g;

    @Override // X.AbstractC1329820kbJ
    public final void LIZ() {
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJI() {
    }

    @Override // X.AbstractC1329820kbJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1329820kbJ
    public final void LIZIZ() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            AbstractC1329820kbJ.LJ(linearLayout, new ALambdaS912S0100000_28(this, 611));
        }
    }

    public final boolean LJIIIIZZ() {
        String enterFrom;
        ChallengeDetailParam challengeDetailParamLIZLLL = LIZLLL();
        if (challengeDetailParamLIZLLL != null) {
            enterFrom = challengeDetailParamLIZLLL.getEnterFrom();
        } else {
            enterFrom = null;
        }
        return Intrinsics.areEqual(enterFrom, "live");
    }

    public final String LJII() {
        String enterFrom;
        ChallengeExtraAttrStruct challengeExtraAttrStruct;
        ChallengeExtraAttrStruct challengeExtraAttrStruct2;
        Challenge challengeLIZJ = LIZJ();
        if (challengeLIZJ != null && (challengeExtraAttrStruct2 = challengeLIZJ.extraAttrStruct) != null && challengeExtraAttrStruct2.isNearby()) {
            return "nearby_challenge";
        }
        if (LJIIIIZZ()) {
            return "live_challenge";
        }
        ChallengeDetailParam challengeDetailParamLIZLLL = LIZLLL();
        if (challengeDetailParamLIZLLL != null) {
            enterFrom = challengeDetailParamLIZLLL.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "vs_player_challenge")) {
            return "vs_player_challenge";
        }
        Challenge challengeLIZJ2 = LIZJ();
        if (challengeLIZJ2 != null && (challengeExtraAttrStruct = challengeLIZJ2.extraAttrStruct) != null && challengeExtraAttrStruct.isImages()) {
            return "mutli_photo_challenge";
        }
        return "challenge";
    }

    @Override // X.AbstractC1329820kbJ
    public final void LJFF(ViewGroup viewGroup) {
        LinearLayout linearLayout;
        if (viewGroup != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.vnl);
        } else {
            linearLayout = null;
        }
        this.e = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1330430kcI(ViewGroup parent, FragmentActivity activity) {
        super(parent, activity);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = parent;
        this.d = activity;
        this.f = 3;
    }
}
