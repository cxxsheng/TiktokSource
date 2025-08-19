package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.eldermode.ElderModeDialogController$preloadBasicDialogImage$1;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0bID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972020bID {
    public static final C972020bID LIZ = new C972020bID();
    public static AbstractC1004080c7v LIZIZ = new C972000bIB(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("字体更大看得清楚", Integer.valueOf(R.drawable.__res_0x7f081bda)), new Pair("界面简洁使用方便", Integer.valueOf(R.drawable.__res_0x7f081bdc)), new Pair("休息提醒呵护健康", Integer.valueOf(R.drawable.__res_0x7f081bd9)), new Pair("内容友好适合长辈", Integer.valueOf(R.drawable.__res_0x7f081bdb))}));
    public static boolean LIZJ;
    public static final int LIZLLL;
    public static C967050bAC LJ;

    static {
        C1317600kHb.LJJJJIZL.getClass();
        Keva keva = C1317600kHb.LJJJJJ;
        LIZLLL = keva.getInt("key_last_elder_dialog_popup_time", 0);
        if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
            keva.storeBoolean("key_is_from_install", true);
        }
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt.runBlocking(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ElderModeDialogController$preloadBasicDialogImage$1(context, null));
    }
}
