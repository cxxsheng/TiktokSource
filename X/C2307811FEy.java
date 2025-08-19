package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.pad.topic.PadTopicTabDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1FEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307811FEy extends ActivityTimeManager {
    public final String LIZJ;
    public final C1FFA LIZLLL;
    public final String LJ;
    public final Lazy LJFF;
    public boolean LJI;

    @Override // com.ss.android.ugc.aweme.activitytab.title.ActivityTimeManager
    public final void LIZLLL() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.1FEv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                LinkedList<C2307771FEu> linkedListLJI = this.a.LJI();
                boolean z2 = false;
                if (linkedListLJI != null && !linkedListLJI.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tabId: ");
                    sb.append(this.a.LIZJ);
                    sb.append(", lottieConfigs is empty, return");
                    ALog.w("PadTabLottieTimeManager", StringBuilderCache.release(sb));
                    return;
                }
                LinkedList<C2307771FEu> linkedListLJI2 = this.a.LJI();
                if (linkedListLJI2 != null) {
                    final C2307811FEy c2307811FEy = this.a;
                    long jLIZJ = c2307811FEy.LIZJ();
                    C2307771FEu c2307771FEuPeek = null;
                    long jLJIIJ = 0;
                    long jLIZ = 0;
                    while (!linkedListLJI2.isEmpty()) {
                        c2307771FEuPeek = linkedListLJI2.peek();
                        if (c2307771FEuPeek != null) {
                            jLJIIJ = c2307771FEuPeek.LJIIJ();
                            jLIZ = c2307771FEuPeek.LIZ();
                        } else {
                            jLJIIJ = 0;
                            jLIZ = 0;
                        }
                        if (jLIZJ <= jLIZ) {
                            break;
                        }
                        linkedListLJI2.poll();
                        if (c2307811FEy.LJI) {
                            c2307811FEy.LJI = z2;
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null) {
                                topTabAbility.updateTitle(c2307811FEy.LIZJ, c2307811FEy.LJ, Boolean.FALSE, false);
                            }
                        }
                        z2 = false;
                    }
                    if (jLIZJ > jLIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tabId: ");
                        sb2.append(c2307811FEy.LIZJ);
                        sb2.append(", all lottieConfigs is expired, return");
                        ALog.w("PadTabLottieTimeManager", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (jLJIIJ <= jLIZJ) {
                        z2 = true;
                    }
                    if (z2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("tabId: ");
                        sb3.append(c2307811FEy.LIZJ);
                        sb3.append(", curTime: ");
                        sb3.append(jLIZJ);
                        sb3.append(" match config: ");
                        sb3.append(c2307771FEuPeek);
                        sb3.append(", try show lottie");
                        ALog.i("PadTabLottieTimeManager", StringBuilderCache.release(sb3));
                        if (c2307771FEuPeek != null) {
                            DefaultPathUtils defaultPathUtils = DefaultPathUtils.INSTANCE;
                            if (defaultPathUtils.isNotNullOrEmpty(c2307771FEuPeek.LJIIIZ()) && defaultPathUtils.isNotNullOrEmpty(c2307771FEuPeek.LJIIL())) {
                                C2307621FEf c2307621FEf = new C2307621FEf(c2307811FEy.LIZJ, null, c2307771FEuPeek.LJIIIZ(), c2307771FEuPeek.LJIIL(), c2307771FEuPeek.LJIIIIZZ(), c2307771FEuPeek.LJIIJJI(), null, 134);
                                c2307621FEf.LJIIIIZZ = new C19911112oc(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2307771FEuPeek.LJIILIIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2307771FEuPeek.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                c2307621FEf.LJIIIZ = new C20305914Qs(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2307771FEuPeek.LJFF(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2307771FEuPeek.LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2307771FEuPeek.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                                if (topTabAbility2 != null) {
                                    topTabAbility2.showAnimation(c2307621FEf.LIZ(), null);
                                }
                            }
                        }
                        c2307811FEy.LJ(jLIZ - jLIZJ, new Runnable() { // from class: X.1FEw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c2307811FEy.LIZLLL();
                            }
                        });
                        return;
                    }
                    if (jLIZJ >= jLJIIJ) {
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("tabId: ");
                    sb4.append(c2307811FEy.LIZJ);
                    sb4.append(", curTime: ");
                    sb4.append(jLIZJ);
                    sb4.append(" is pre startTime: ");
                    sb4.append(jLJIIJ);
                    sb4.append(", wait");
                    ALog.i("PadTabLottieTimeManager", StringBuilderCache.release(sb4));
                    c2307811FEy.LJ(jLJIIJ - jLIZJ, new Runnable() { // from class: X.1FEx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c2307811FEy.LIZLLL();
                        }
                    });
                }
            }
        });
    }

    public final LinkedList<C2307771FEu> LJI() {
        return (LinkedList) this.LJFF.getValue();
    }

    public final void LJFF() {
        C2307771FEu c2307771FEuPeek;
        long jLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabId: ");
        sb.append(this.LIZJ);
        sb.append(", curTime: ");
        sb.append(jLIZJ);
        sb.append(" enter tab, isShowing: ");
        sb.append(this.LJI);
        sb.append(", lottieConfigs: ");
        sb.append(LJI());
        ALog.i("PadTabLottieTimeManager", StringBuilderCache.release(sb));
        LinkedList<C2307771FEu> linkedListLJI = LJI();
        if (linkedListLJI != null && (c2307771FEuPeek = linkedListLJI.peek()) != null && jLIZJ >= c2307771FEuPeek.LJIIJ()) {
            Lazy lazy = PadTopicTabDataManager.LIZ;
            String tabId = this.LIZJ;
            String strLIZLLL = c2307771FEuPeek.LIZLLL();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Keva kevaLIZ = PadTopicTabDataManager.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tabId);
            sb2.append('_');
            sb2.append(strLIZLLL);
            sb2.append("_key_is_enter_cur_tab_when_lottie_show");
            kevaLIZ.storeBoolean(StringBuilderCache.release(sb2), true);
        }
    }

    public C2307811FEy(C1FFA c1ffa, String tabId, String tabTitle) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabTitle, "tabTitle");
        this.LIZJ = tabId;
        this.LIZLLL = c1ffa;
        this.LJ = tabTitle;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 250));
    }
}
