package X;

import android.content.res.Resources;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeGuideCount;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857320XdP {
    public static String LIZJ;
    public static C857350XdS LIZLLL;
    public static DuxPopupNotice LJFF;
    public static Function3<? super String, ? super Boolean, ? super String, Unit> LJI;
    public static final C857320XdP LIZ = new C857320XdP();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_feed_pause_mode", 0);
    public static final Set<String> LJ = new LinkedHashSet();

    public static boolean LIZIZ() {
        boolean z;
        String str = LIZJ;
        if (str == null) {
            return false;
        }
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_setting_switch_business_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        C857350XdS c857350XdS = LIZLLL;
        if (c857350XdS != null) {
            z = c857350XdS.LIZIZ;
        } else {
            z = true;
        }
        return keva.getBoolean(strRelease, z);
    }

    public static void LIZ(FragmentActivity fragmentActivity, String bizId, String str, C918203bd listener) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C857350XdS c857350XdS = LIZLLL;
        if (c857350XdS != null && !c857350XdS.LIZ) {
            return;
        }
        if (str != null) {
            LJ.add(str);
        }
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_snack_bar_shown_business_");
        sb.append(bizId);
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_close_times_business_");
        sb2.append(bizId);
        int i = keva.getInt(StringBuilderCache.release(sb2), 0);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_close_times_business_");
        sb3.append(bizId);
        int i2 = i + 1;
        keva.storeInt(StringBuilderCache.release(sb3), i2);
        if (i2 >= ((Number) FeedPauseModeGuideCount.LIZ.getValue()).intValue()) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivity, new NoticeBiz() { // from class: X.19DP
            });
            builder.setOutsideTouchable(true);
            builder.setLeftIcon(ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f082b93));
            C857350XdS c857350XdS2 = LIZLLL;
            if (c857350XdS2 != null) {
                Resources resources = fragmentActivity.getResources();
                if (resources == null) {
                    resources = C817760Vvn.LJ();
                }
                string = resources.getString(R.string.__res_0x7f111b7c, c857350XdS2.LIZJ);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = "";
            }
            builder.setLeftTitle(string);
            builder.setRightTextAttrs(new ALambdaS493S0200000_20(fragmentActivity, listener, 52));
            builder.setRightIconAttrs(new ALambdaS886S0100000_2(listener, 219));
            builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.05gv
                @Override // X.InterfaceC21314718Ms
                public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                    C1460505gu.LIZ(duxPopupNotice, hideReason);
                }

                @Override // X.InterfaceC21314718Ms
                public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C857320XdP.LJFF = null;
                }
            });
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            duxPopupNoticeBuild.show();
            LJFF = duxPopupNoticeBuild;
            listener.LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("key_snack_bar_shown_business_");
            sb4.append(bizId);
            keva.storeBoolean(StringBuilderCache.release(sb4), true);
        }
    }
}
