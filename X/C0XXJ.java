package X;

import Y.ACListenerS40S0100000_2;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0XXJ, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XXJ extends AbstractC854350XWs {
    public C0XX8 d;
    public C0XXG<C0XX8> e;

    @Override // X.AbstractC854350XWs
    public final void LJFF() {
        Task.call(new ACallableS407S0100000_20(this, 36), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS669S0100000_20(this, 8), Task.UI_THREAD_EXECUTOR);
        C0XXG<C0XX8> c0xxg = this.e;
        if (c0xxg != null) {
            c0xxg.setItemOnClickListener(new ACListenerS40S0100000_2(this, 4610));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXJ(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    public void LJI(View view) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        String strRelease;
        String enterMethod;
        String strCurrentShowTab2;
        Intrinsics.checkNotNullParameter(view, "view");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
            C0XX8 c0xx8 = this.d;
            if (c0xx8 == null || (strRelease = c0xx8.LJ()) == null) {
                strRelease = "";
            }
            if (strRelease.length() > 0 && (!StringsKt__StringsKt.isBlank(strRelease))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("&pre_page=");
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null || (strCurrentShowTab2 = topTabAbility.currentShowTab(true)) == null) {
                    strCurrentShowTab2 = "";
                }
                sb.append(strCurrentShowTab2);
                strRelease = StringBuilderCache.release(sb);
            }
            C0XXG<C0XX8> c0xxg = this.e;
            if (c0xxg != null) {
                c0xxg.LJJLIIIJJIZ(null, strRelease);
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
