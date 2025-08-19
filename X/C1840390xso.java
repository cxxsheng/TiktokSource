package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840390xso {
    public static void LIZ(FragmentActivity activity, ContactParams contactParams) {
        Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contactParams, "contactParams");
        ContactSelectPanelMonitor.LJ(contactParams.LJIIJJI, ContactSelectPanelMonitor.PANEL.ContactSelectFragment);
        HashMap<String, String> map = C1840520xt1.LIZLLL;
        map.clear();
        C1840520xt1.LIZ = System.currentTimeMillis();
        map.put("is_new_panel", ProfileManager.VERSION);
        HashMap<String, String> map2 = contactParams.LJIIJJI;
        if (map2 != null) {
            map.putAll(map2);
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.isDestroyed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start failed, cause: activity:");
            sb.append(activity);
            sb.append(", isStateSaved:");
            sb.append(supportFragmentManager.isStateSaved());
            sb.append(", isDestroyed:");
            sb.append(supportFragmentManager.isDestroyed());
            IMLog.e("ContactSelectFragment", StringBuilderCache.release(sb));
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        ContactSelectFragment contactSelectFragment = new ContactSelectFragment();
        contactSelectFragment.r = contactParams;
        C1839430xrG c1839430xrG = contactParams.LJIILL;
        Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> function22 = null;
        if (c1839430xrG != null) {
            function2 = c1839430xrG.LIZJ;
        } else {
            function2 = null;
        }
        contactSelectFragment.e = function2;
        if (c1839430xrG != null) {
            function22 = c1839430xrG.LIZLLL;
        }
        contactSelectFragment.f = function22;
        contactSelectFragment.g = contactParams.LJIJ;
        fragmentTransactionBeginTransaction.add(contactSelectFragment, "ContactSelectFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
