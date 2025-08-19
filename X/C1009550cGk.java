package X;

import android.text.TextUtils;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0cGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009550cGk {
    public static Disposable LIZ;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playlet_tab_red_badge_store");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static boolean LIZIZ() {
        return TextUtils.equals(LIZ().getString("playlet_tab_red_badge_toast_store", ""), new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ() {
        /*
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r11 = "playlet_tab_red_badge_store"
            java.lang.String r0 = ""
            java.lang.String r3 = r1.getString(r11, r0)
            java.lang.String r7 = ", content="
            java.lang.String r9 = "can not read or parse data to "
            java.lang.String r6 = "KevaStoreGsonObjectError"
            java.lang.String r10 = "1"
            java.lang.String r8 = "java/lang/Exception"
            java.lang.String r5 = "sto1entab"
            java.lang.String r4 = "c.s.a.u.aw.f.pla1.bu.con6.pla2.pla22"
            if (r3 == 0) goto L53
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)     // Catch: java.lang.Exception -> L34
            if (r0 != 0) goto L53
            X.0cGl r0 = new X.0cGl     // Catch: java.lang.Exception -> L34
            r0.<init>()     // Catch: java.lang.Exception -> L34
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L34
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L34
            java.lang.Object r3 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> L34
            goto L54
        L34:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<X.0cGn> r0 = X.C1009580cGn.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
        L53:
            r3 = 0
        L54:
            X.0cGn r3 = (X.C1009580cGn) r3
            if (r3 != 0) goto L5d
            X.0cGn r3 = new X.0cGn
            r3.<init>()
        L5d:
            r3.LIZ()
            r3.LJII()
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)     // Catch: java.lang.Exception -> L6f
            r1.storeString(r11, r0)     // Catch: java.lang.Exception -> L6f
            return
        L6f:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r8, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            java.lang.Class<X.0cGn> r0 = X.C1009580cGn.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            r1.append(r7)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.w(r6, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1009550cGk.LIZJ():void");
    }

    public static void LIZLLL(FragmentActivity fragmentActivity) {
        boolean z;
        boolean z2;
        if (fragmentActivity == null) {
            return;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String componentId = null;
        if (topTabAbility != null) {
            componentId = topTabAbility.getComponentId("homepage_playlet_stream", 2);
        }
        if (componentId != null) {
            z = true;
        } else {
            z = false;
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null && topTabAbility2.getComponentId("homepage_playlet_stream", 1) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z || z2) && !LIZIZ()) {
            DuxToast.showText(fragmentActivity, "免广告权益明日失效", 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, 0);
            LIZ().storeString("playlet_tab_red_badge_toast_store", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Bh1("homepage_playlet_stream");
        }
        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
        if (topTabAbility3 != null) {
            topTabAbility3.hideRedPointOrBadge("homepage_playlet_stream", 1, false);
        }
        ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
        if (topTabAbility4 != null) {
            topTabAbility4.hideRedPointOrBadge("homepage_playlet_stream", 3, false);
        }
    }
}
