package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileMyViewPreloadExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMY extends C1BUP implements IEnterTabPredict {
    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
    }

    @Override // X.C1BUP
    public final void LJJIL() {
        super.LJJIL();
    }

    @Override // X.C1BUP
    public final void LJJJJI() {
        super.LJJJJI();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN};
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        if (TiktokSkinHelper.isNightMode() && ProfileServiceImpl.LIZ().supportDarkMode()) {
            return true;
        }
        return false;
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BMY(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.C1BUP
    public final void LJJJJLL(C2210251BVs tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        super.LJJJJLL(tab);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        if (C2178951A9i.LIZ[predictScene.ordinal()] == 1) {
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
            if (mainActivityLifecycleOwner instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner;
            } else {
                fragmentActivity = null;
            }
            iProfileServiceLIZ.preloadMyProfile(fragmentActivity);
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final Map<String, String> LJJIJIIJI(C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (Map) callScope.getCallResult().value;
    }

    @Override // X.C1BUP
    public final void LJJJJJ(C1BMZ c1bmz) {
        FragmentActivity fragmentActivity;
        Fragment fragmentYk1;
        Bundle arguments;
        if (IPadUIService.LIZ.getInstance().LJIILJJIL() && (fragmentActivity = c1bmz.LJFF) != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            if (abstractC21647719h2LIZ != null && (fragmentYk1 = abstractC21647719h2LIZ.Yk1()) != null && (arguments = fragmentYk1.getArguments()) != null) {
                arguments.putString("enter_from", c1bmz.LJ);
            }
        }
        C20175513qA.LIZ().LIZIZ(4);
    }

    @Override // X.C1BUP
    public final void LJJJJLI(MotionEvent motionEvent, View view) {
        Integer numValueOf;
        Context context = null;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 0 && ProfileMyViewPreloadExp.LIZ()) {
            Object mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner instanceof FragmentActivity) {
                context = (Context) mainActivityLifecycleOwner;
            }
            C19406710pS.LIZ(context);
        }
        super.LJJJJLI(motionEvent, view);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.Map] */
    @Override // X.C1BUP, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = C1BKX.LIZ(event, publicMobParams);
        }
        return (Map) callScope.getCallResult().value;
    }
}
