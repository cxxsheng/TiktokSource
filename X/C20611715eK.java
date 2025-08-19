package X;

import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.EntranceExtensionsItemConfigExtensionsKt;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.ExtensionEntrance;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20611715eK implements InterfaceC21338618Vx {
    public static final C20611715eK LIZ = new C20611715eK();
    public static final int LIZIZ = ViewCompat.generateViewId();

    @Override // X.InterfaceC21338618Vx
    public final Class<?> LIZJ() {
        return ExtensionEntrance.class;
    }

    @Override // X.InterfaceC21338618Vx
    public final boolean LJ() {
        return C20611815eL.LIZJ();
    }

    @Override // X.InterfaceC21338618Vx
    public final boolean LIZ() {
        Keva keva = C20611815eL.LIZ;
        C20611915eM.LIZ.getClass();
        if (C20611915eM.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21338618Vx
    public final void LIZIZ(ViewGroup parent) {
        CornerExtensionsView cornerExtensionsView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!LIZ()) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, LIZIZ);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof CornerExtensionsView) && (cornerExtensionsView = (CornerExtensionsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null && cornerExtensionsView.d && cornerExtensionsView.getPopupWindow().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(cornerExtensionsView.getPopupWindow());
        }
    }

    @Override // X.InterfaceC21338618Vx
    public final void LIZLLL(FragmentActivity fragmentActivity, ViewGroup parentView) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (!LIZ() || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, LIZIZ)) == null || !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof CornerExtensionsView)) {
            return;
        }
        List listLIZ = C20611815eL.LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            C19512011Fj c19512011Fj = (C19512011Fj) it.next();
            if (c19512011Fj.LJ()) {
                String strLIZIZ = c19512011Fj.LIZIZ();
                ComponentCallbacks2 componentCallbacks2LIZIZ = C1280360jJX.LIZIZ(fragmentActivity);
                String enterFrom = "";
                if (componentCallbacks2LIZIZ instanceof IMainActivity) {
                    ActivityResultCaller curFragment = ((IMainActivity) componentCallbacks2LIZIZ).getCurFragment();
                    if (curFragment instanceof InterfaceC2209291BSa) {
                        InterfaceC2209291BSa interfaceC2209291BSa = (InterfaceC2209291BSa) curFragment;
                        if (C1146530fpg.LIZ(interfaceC2209291BSa.getEnterFrom(), "")) {
                            enterFrom = "homepage_hot";
                        } else {
                            enterFrom = interfaceC2209291BSa.getEnterFrom();
                            Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
                        }
                    }
                }
                if (strLIZIZ != null) {
                    try {
                        Uri uri = Uri.parse(strLIZIZ);
                        Intrinsics.checkNotNull(uri);
                        strLIZIZ = C5792027n.LIZ(uri, "enter_from", enterFrom).toString();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.lef1.se.mai30", "chaq", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                c19512011Fj.LIZ = strLIZIZ;
            }
            arrayList.add(EntranceExtensionsItemConfigExtensionsKt.LIZ(c19512011Fj));
        }
        ((CornerExtensionsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setExtensionsOperationsList(arrayList);
    }
}
