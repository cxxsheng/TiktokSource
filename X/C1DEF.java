package X;

import android.app.Activity;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.icon_modify.PadIconModifyExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEF, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEF {
    public static long LIZ = -1;
    public static final CopyOnWriteArrayList<WeakReference<C1DEE>> LIZIZ = new CopyOnWriteArrayList<>();

    public static boolean LIZJ() {
        String strCurrentShowTab;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity instanceof IMainActivity) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null) {
                return false;
            }
            String scene = bottomTabAbility.currentShowTab();
            C1DEG c1deg = PadIconModifyExperiment.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (PadIconModifyExperiment.LIZLLL().LJIIL().contains(scene)) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if ((topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null || PadIconModifyExperiment.LIZLLL().LJIIJJI().isEmpty() || PadIconModifyExperiment.LIZLLL().LJIIJJI().contains(strCurrentShowTab)) && !LIZ(topActivity)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (topActivity instanceof InterfaceC1181330gjo) {
            C1DEG c1deg2 = PadIconModifyExperiment.LIZ;
            if (PadIconModifyExperiment.LIZLLL().LJIIL().contains("search_result")) {
                return !LIZ(topActivity);
            }
        }
        return false;
    }

    public static boolean LIZ(Activity activity) {
        if ((activity instanceof FragmentActivity) && IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen((FragmentActivity) activity)) {
            return true;
        }
        Iterator<WeakReference<C1DEE>> it = LIZIZ.iterator();
        while (it.hasNext()) {
            C1DEE c1dee = it.next().get();
            if (c1dee != null && c1dee.isShowing() && Intrinsics.areEqual(c1dee.getOwnerActivity(), activity)) {
                return true;
            }
        }
        return false;
    }

    public static int LIZIZ(boolean z) {
        if ((!z && LIZ > 0 && SystemClock.uptimeMillis() - LIZ < PadIconModifyExperiment.LIZLLL().LJIIJ()) || C1683230tnK.LIZIZ.LJIIL() || !LIZJ()) {
            return 0;
        }
        C1DEH.a.getClass();
        if (C1DEH.LIZLLL()) {
            if (PadIconModifyExperiment.LIZIZ() || PadIconModifyExperiment.LIZJ()) {
                return 0;
            }
            return 2;
        }
        if ((!PadIconModifyExperiment.LIZIZ() && !PadIconModifyExperiment.LIZJ()) || System.currentTimeMillis() - C1DEH.LIZ() < PadIconModifyExperiment.LIZLLL().LJII() * 1000) {
            return 0;
        }
        if (!PadIconModifyExperiment.LIZIZ()) {
            if (!PadIconModifyExperiment.LIZJ() || !C1DEH.LIZJ()) {
                return 0;
            }
            return 1;
        }
        return 1;
    }
}
