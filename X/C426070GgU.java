package X;

import Y.AComparatorS63S0000000_9;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxPrompt;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxPromptShowConfig;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$processDraft$1;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$showPrompt$1;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftPromptPublishProcessor$showReleasePrompt$1;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0GgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426070GgU {
    public static final ConcurrentHashMap<String, Long> LJFF = new ConcurrentHashMap<>();
    public static boolean LJI;
    public DuxPopupNotice LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LJ;
    public final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    public String LIZLLL = "personal_homepage";

    public final void LIZIZ(FragmentActivity fragmentActivity, List list) {
        if (fragmentActivity == null || list == null) {
            return;
        }
        Lazy lazy = DraftBoxPromptShowConfig.LIZIZ;
        float fLIZ = ((C426100GgX) lazy.getValue()).LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_has_closed_draft_prompt_time");
        long jLIZJ = 0;
        float f = 86400000;
        if (jCurrentTimeMillis - keva.getLong(StringBuilderCache.release(sb), 0L) >= fLIZ * f) {
            float fLIZIZ = ((C426100GgX) lazy.getValue()).LIZIZ();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C426080GgV.LIZIZ());
            sb2.append("_no_click_hide_time");
            if (jCurrentTimeMillis2 - keva.getLong(StringBuilderCache.release(sb2), 0L) >= fLIZIZ * f) {
                float fLJI = DeviceInfo.LJI(fragmentActivity) / 1.07374182E9f;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jLIZJ += ((BriefAwemeDraft) it.next()).LIZJ();
                }
                float f2 = jLIZJ / 1048576.0f;
                C0GFS c0gfs = C0GFS.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DraftPromptPublishProcessor showDraftBoxPrompt draftSpace=");
                sb3.append(f2);
                sb3.append(" deviceFreeSpace=");
                sb3.append(fLJI);
                C1G59.LJIILIIL(c0gfs, StringBuilderCache.release(sb3));
                int size = list.size();
                for (C411780FyX c411780FyX : CollectionsKt___CollectionsKt.sortedWith((List) DraftBoxPrompt.LIZIZ.getValue(), new AComparatorS63S0000000_9(19))) {
                    if (c411780FyX.LIZLLL() == 1 && fLJI < c411780FyX.LIZ() && f2 > c411780FyX.LIZIZ()) {
                        LIZJ(fragmentActivity, c411780FyX.LIZLLL(), c411780FyX.LIZ(), f2, size);
                        return;
                    } else if (c411780FyX.LIZLLL() == 2 && f2 > c411780FyX.LIZIZ()) {
                        LIZJ(fragmentActivity, c411780FyX.LIZLLL(), c411780FyX.LIZ(), f2, size);
                        return;
                    }
                }
            }
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity, boolean z, List list) {
        if (z && !LJI) {
            if (fragmentActivity == null || list == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this.LIZ, Dispatchers.getMain(), null, new DraftPromptPublishProcessor$showReleasePrompt$1(this, list, fragmentActivity, null), 2, null);
            return;
        }
        String str = C426110GgY.LIZ.format(new Date());
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C426080GgV.LIZIZ());
        sb.append("_today_has_show_prompt_notice_%s");
        String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        if (keva.getBoolean(str2, false)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new DraftPromptPublishProcessor$processDraft$1(list, this, fragmentActivity, null), 3, null);
    }

    public final void LIZJ(FragmentActivity fragmentActivity, int i, float f, float f2, int i2) {
        String str;
        String strLIZ = C19781212Kx.LIZ((long) (1.07374182E9f * f));
        String strLIZ2 = C19781212Kx.LIZ((long) (1048576.0f * f2));
        if (i != 1) {
            if (i != 2) {
                return;
            }
            String string = fragmentActivity.getString(R.string.__res_0x7f112671);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = String.format(string, Arrays.copyOf(new Object[]{strLIZ2}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String string2 = fragmentActivity.getString(R.string.__res_0x7f112670);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{strLIZ, strLIZ2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, Dispatchers.getMain(), null, new DraftPromptPublishProcessor$showPrompt$1(this, fragmentActivity, i2, f2, i, str, null), 2, null);
    }
}
