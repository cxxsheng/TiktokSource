package X;

import Y.ACListenerS40S0100000_2;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXI, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XXI extends AbstractC854350XWs {
    public C0XX8 d;
    public C0XXG<C0XX8> e;

    @Override // X.AbstractC854350XWs
    public final void LJFF() {
        Task.call(new ACallableS407S0100000_20(this, 39), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS669S0100000_20(this, 10), Task.UI_THREAD_EXECUTOR);
        C0XXG<C0XX8> c0xxg = this.e;
        if (c0xxg != null) {
            c0xxg.setItemOnClickListener(new ACListenerS40S0100000_2(this, 4666));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXI(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    public void LJI(View view) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        String enterMethod;
        String strLJ;
        Intrinsics.checkNotNullParameter(view, "view");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
            C0XXG<C0XX8> c0xxg = this.e;
            if (c0xxg != null) {
                C0XX8 c0xx8 = this.d;
                if (c0xx8 == null || (strLJ = c0xx8.LJ()) == null) {
                    strLJ = "";
                }
                c0xxg.LJJLIIIJJIZ(null, strLJ);
            }
            C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility == null || (enterMethod = mPFHomePageControllerAbility.getEnterMethod()) == null) {
                enterMethod = "click";
            }
            C0XFU.LIZ(enterMethod, this.a.LIZJ, "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC854350XWs
    public final View LIZLLL(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_type", "");
        C854460XXd c854460XXd = C854460XXd.LIZIZ;
        Intrinsics.checkNotNull(string);
        C0XXG<C0XX8> c0xxgLIZJ = c854460XXd.LIZJ(string, this.a);
        this.e = c0xxgLIZJ;
        if (c0xxgLIZJ instanceof View) {
            return (View) c0xxgLIZJ;
        }
        return null;
    }
}
