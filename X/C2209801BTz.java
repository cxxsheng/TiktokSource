package X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1BTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209801BTz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(TextView textView, String str) {
        String title;
        if (HpTabLoadingRefreshStyleExperiment.LIZLLL()) {
            String strCurrentSelectTab = null;
            if (HpTabLoadingRefreshStyleExperiment.LIZJ() == 2 && CollectionsKt___CollectionsKt.contains(HpTabLoadingRefreshStyleExperiment.LIZ(), str)) {
                if (textView != null) {
                    Context context = textView.getContext();
                    if (context != null) {
                        try {
                            Resources resources = context.getResources();
                            if (resources != null) {
                                strCurrentSelectTab = resources.getString(R.string.__res_0x7f117256);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.loa5.ref25", "gdefte", "java/lang/Throwable", ProfileManager.VERSION);
                            strCurrentSelectTab = "下拉刷新内容";
                        }
                    }
                    Intrinsics.checkNotNull(strCurrentSelectTab);
                    textView.setText(strCurrentSelectTab);
                    return;
                }
                return;
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(false);
            }
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 == null || (title = topTabAbility2.getTitle(strCurrentSelectTab)) == null) {
                title = "";
            }
            if (textView != null) {
                String strLJFF = HpTabLoadingRefreshStyleExperiment.LIZIZ().LJFF();
                if (strLJFF == null || strLJFF.length() == 0) {
                    strLJFF = "下拉刷新{tab_name}频道";
                }
                textView.setText(StringsKt__StringsJVMKt.replace$default(strLJFF, "{tab_name}", title, false, 4, (Object) null));
            }
        }
    }
}
