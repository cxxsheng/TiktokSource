package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.CommandSendItem;
import com.ss.android.ugc.aweme.backflow.experiment.ShareTokenSettings;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20670115nk {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final List<FrameLayout> LIZJ = new ArrayList();

    public C20670115nk(FragmentActivity fragmentActivity, boolean z) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = z;
    }

    @Deprecated(message = "用参数为 'channelKeys: List<String>' 的方法")
    public final void LIZ(LinearLayout linearLayout, String targetChannelKey, Boolean bool, Function1<? super String, Unit> onItemClick) {
        boolean z;
        String strLIZIZ;
        C20670215nl c20670215nl;
        boolean z2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(targetChannelKey, "targetChannelKey");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        if (this.LIZ == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z3 = !this.LIZIZ;
        ArrayList arrayList2 = new ArrayList();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int i = 0;
        if (PermissionUtils.checkExternalStoragePermission(appContextManager.getApplicationContext()) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z3) {
            strLIZIZ = ShareTokenSettings.LIZ().LJFF();
        } else if (z) {
            strLIZIZ = ShareTokenSettings.LIZ().LIZLLL();
        } else {
            strLIZIZ = ShareTokenSettings.LIZ().LIZIZ();
        }
        String str = "";
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            c20670215nl = new C20670215nl("weixin", 0, "粘贴给站外朋友    ", R.drawable.__res_0x7f084126);
        } else {
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            c20670215nl = new C20670215nl("weixin", R.drawable.__res_0x7f0828b8, strLIZIZ, R.drawable.__res_0x7f084124);
        }
        arrayList2.add(c20670215nl);
        if (PermissionUtils.checkExternalStoragePermission(appContextManager.getApplicationContext()) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z3) {
            strLIZ = ShareTokenSettings.LIZ().LJ();
        } else if (z2) {
            strLIZ = ShareTokenSettings.LIZ().LIZJ();
        } else {
            strLIZ = ShareTokenSettings.LIZ().LIZ();
        }
        if (strLIZ != null) {
            str = strLIZ;
        }
        arrayList2.add(new C20670215nl("qq", R.drawable.__res_0x7f0828b7, str, R.drawable.__res_0x7f084120));
        if (!StringsKt__StringsKt.isBlank(targetChannelKey)) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((C20670215nl) next).LIZ, targetChannelKey)) {
                    arrayList3.add(next);
                }
            }
            arrayList2 = arrayList3;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C20670215nl c20670215nl2 = (C20670215nl) next2;
            CommandSendItem commandSendItemLJJIII = CommandServiceImpl.LIZJ().LJJIII(c20670215nl2.LIZJ, c20670215nl2.LIZIZ, this.LIZ, c20670215nl2.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commandSendItemLJJIII, new ACListenerS4S0300000_2(commandSendItemLJJIII, onItemClick, c20670215nl2, 41));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (i > 0) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            linearLayout.addView(commandSendItemLJJIII, marginLayoutParams);
            arrayList.add(commandSendItemLJJIII);
            i = i2;
        }
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll(arrayList);
    }
}
