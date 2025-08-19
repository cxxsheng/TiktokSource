package X;

import Y.ACallableS412S0100000_25;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0erQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109170erQ extends AbstractC806900VeH<C1025390cgI> implements InterfaceC1102640egt, ByteXGenericLifecycleObserver {
    public final CopyOnWriteArrayList<InterfaceC1109210erU> c;
    public AbstractC21647719h2 d;
    public C1BQH e;
    public String f;
    public Integer g;
    public String h;
    public final CopyOnWriteArrayList<InterfaceC1109190erS> i;
    public final String j;
    public final LinkedList<WeakReference<Activity>> k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.d = null;
        this.e = null;
    }

    @Override // X.InterfaceC1102640egt
    public final boolean LJI() {
        String strTl1;
        AbstractC21647719h2 abstractC21647719h2 = this.d;
        if (abstractC21647719h2 != null) {
            strTl1 = abstractC21647719h2.Tl1();
        } else {
            strTl1 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strTl1, "homepage_familiar");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is current Family page: ");
        sb.append(zAreEqual);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        return zAreEqual;
    }

    public final boolean LJIILJJIL() {
        String pagerNameByIndex;
        int iIntValue;
        AbstractC21647719h2 abstractC21647719h2 = this.d;
        if (abstractC21647719h2 != null) {
            Integer num = this.g;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            pagerNameByIndex = abstractC21647719h2.getPagerNameByIndex(iIntValue);
        } else {
            pagerNameByIndex = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(pagerNameByIndex, "page_feed");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is current feed page: ");
        sb.append(zAreEqual);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        return zAreEqual;
    }

    @Override // X.InterfaceC1102640egt
    public final boolean LJII() {
        String strBl1;
        AbstractC21647719h2 abstractC21647719h2;
        AbstractC21647719h2 abstractC21647719h22 = this.d;
        String strBl12 = null;
        if (abstractC21647719h22 != null) {
            strBl1 = abstractC21647719h22.bl1();
        } else {
            strBl1 = null;
        }
        boolean z = false;
        if (Intrinsics.areEqual(strBl1, "IFeedListType.FOLLOW") && (abstractC21647719h2 = this.d) != null && abstractC21647719h2.pl1("IFeedListType.FOLLOW")) {
            z = true;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is current follow page: ");
        sb.append(z);
        sb.append(", name:");
        AbstractC21647719h2 abstractC21647719h23 = this.d;
        if (abstractC21647719h23 != null) {
            strBl12 = abstractC21647719h23.bl1();
        }
        sb.append(strBl12);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.ss.android.ugc.aweme.share.ShareService] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Activity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1109170erQ.LJIILL():void");
    }

    @Override // X.InterfaceC1102640egt
    public final void LJIIJ(C1025390cgI page) {
        String str;
        Intrinsics.checkNotNullParameter(page, "page");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str2 = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set exit page : ");
        sb.append(page.LIZ);
        campaignLogger.i(str2, StringBuilderCache.release(sb));
        String str3 = page.LIZ;
        C1025390cgI value = getValue();
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        if (str3.equals(str)) {
            LJIILIIL(new C1025390cgI("others"));
        }
    }

    @Override // X.InterfaceC1102640egt
    public final void LJIIJJI(C1025390cgI page) {
        Intrinsics.checkNotNullParameter(page, "page");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set enter page : ");
        sb.append(page.LIZ);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        LJIILIIL(page);
    }

    public final void LJIILIIL(C1025390cgI c1025390cgI) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current page info is : ");
        sb.append(c1025390cgI);
        campaignLogger.i(str, StringBuilderCache.release(sb));
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            setValue(c1025390cgI);
        } else {
            LIZ(c1025390cgI);
        }
    }

    public final void LJIIZILJ(Activity activity) {
        Iterator<WeakReference<Activity>> it = this.k.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(activity, next.get())) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LJIILLIIL(InterfaceC994480bsR interfaceC994480bsR) {
        String str = this.h;
        switch (str.hashCode()) {
            case -870435373:
                if (str.equals("FeedFamiliarFragment")) {
                    return;
                }
                break;
            case -734975441:
                if (str.equals("NearByFragment")) {
                    LJIILL();
                    return;
                }
                break;
            case -346450457:
                if (str.equals("FullScreenFeedLearningFragment")) {
                    LJIILL();
                    return;
                }
                break;
            case 493890454:
                if (str.equals("FeedLearnFragment")) {
                    LJIILL();
                    return;
                }
                break;
            case 1548399886:
                if (str.equals("FeedRecommendFragment")) {
                    LJIILL();
                    return;
                }
                break;
            case 1630634623:
                if (str.equals("FeedFollowFragment")) {
                    LJIILL();
                    return;
                }
                break;
        }
        if (!(interfaceC994480bsR instanceof InterfaceC1009270cGI)) {
            LJIILIIL(new C1025390cgI("others"));
        }
    }

    public C1109170erQ(FragmentActivity fragmentActivity) {
        Integer numValueOf;
        Fragment fragmentSl1;
        String strSc;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = new CopyOnWriteArrayList<>();
        AbstractC21647719h2.w.getClass();
        this.d = C565630M0g.LIZ(fragmentActivity);
        this.e = C0M1D.LIZ(fragmentActivity);
        String str = "HOME";
        this.f = "HOME";
        AbstractC21647719h2 abstractC21647719h2 = this.d;
        if (abstractC21647719h2 != null) {
            numValueOf = Integer.valueOf(abstractC21647719h2.Zk1());
        } else {
            numValueOf = null;
        }
        this.g = numValueOf;
        this.h = "FeedRecommendFragment";
        this.i = new CopyOnWriteArrayList<>();
        this.j = "CurrentPageLiveData";
        this.k = new LinkedList<>();
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            fragmentActivity.getLifecycle().addObserver(this);
        } else {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107450eoe.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            InterfaceC1107450eoe interfaceC1107450eoe = (InterfaceC1107450eoe) (obj instanceof InterfaceC1107450eoe ? obj : null);
            if (interfaceC1107450eoe != null) {
                interfaceC1107450eoe.LIZJ(0L, new ALambdaS550S0200000_25(fragmentActivity, this, 27));
            }
        }
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) (obj2 instanceof InterfaceC1106670enO ? obj2 : null);
        if (interfaceC1106670enO != null) {
            interfaceC1106670enO.LIZ(fragmentActivity, new InterfaceC1106700enR() { // from class: X.0enS
                @Override // X.InterfaceC1106700enR
                public final void LIZ(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void LIZLLL(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC1106700enR
                public final void onPause(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.LIZ.LJIIZILJ(activity);
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    String str2 = this.LIZ.j;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Activity onPause: ");
                    sb3.append(activity);
                    campaignLogger3.i(str2, StringBuilderCache.release(sb3));
                    Iterator<InterfaceC1109190erS> it = this.LIZ.i.iterator();
                    while (it.hasNext()) {
                        it.next().onPause(activity);
                    }
                    if (this.LIZ.k.size() == 1 && (this.LIZ.k.get(0).get() instanceof IMainActivity)) {
                        CampaignLogger.INSTANCE.i(this.LIZ.j, "Activity onPause: onPageChange");
                        this.LIZ.LJIILL();
                    }
                }

                @Override // X.InterfaceC1106700enR
                public final void onResume(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.LIZ.LJIIZILJ(activity);
                    this.LIZ.k.add(new WeakReference<>(activity));
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    String str2 = this.LIZ.j;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Activity onResume1:");
                    sb3.append(activity.getClass().getName());
                    campaignLogger3.i(str2, StringBuilderCache.release(sb3));
                    String name = activity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "com.ss.android.ugc.aweme.splash", false, 2, (Object) null)) {
                        String str3 = this.LIZ.j;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Activity onResume not changePage: ");
                        sb4.append(activity);
                        campaignLogger3.i(str3, StringBuilderCache.release(sb4));
                        return;
                    }
                    this.LIZ.LJIILL();
                    Iterator<InterfaceC1109190erS> it = this.LIZ.i.iterator();
                    while (it.hasNext()) {
                        it.next().onResume(activity);
                    }
                    CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                    String str4 = this.LIZ.j;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Activity onResume: ");
                    sb5.append(activity);
                    campaignLogger4.i(str4, StringBuilderCache.release(sb5));
                }
            }, null);
        }
        C1BQH c1bqh = this.e;
        if (c1bqh != null) {
            c1bqh.x7(new InterfaceC2209471BSs() { // from class: X.0erR
                public final void LIZ(String str2, String str3, boolean z, boolean z2) {
                    String strSc2;
                    String str4;
                    C1109170erQ c1109170erQ = this.a;
                    C1BQH c1bqh2 = c1109170erQ.e;
                    if (c1bqh2 == null || (strSc2 = c1bqh2.sc()) == null) {
                        strSc2 = "HOME";
                    }
                    c1109170erQ.f = strSc2;
                    if ("FAMILIAR".equals(this.a.f)) {
                        C1025390cgI value = this.a.getValue();
                        if (value != null) {
                            str4 = value.LIZ;
                        } else {
                            str4 = null;
                        }
                        if ("friend_moment".equals(str4)) {
                            CampaignLogger.INSTANCE.i(this.a.j, "intercept bottom change in friend_moment");
                            return;
                        }
                    }
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    String str5 = this.a.j;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("called in tab change manager, current bottomTab is: ");
                    sb3.append(this.a.f);
                    campaignLogger3.i(str5, StringBuilderCache.release(sb3));
                    this.a.LJIILL();
                    Iterator<InterfaceC1109190erS> it = this.a.i.iterator();
                    while (it.hasNext()) {
                        it.next().LJ();
                    }
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str2, String str3, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str2, str3, z, z2);
                }
            });
        }
        AbstractC21647719h2 abstractC21647719h22 = this.d;
        if (abstractC21647719h22 != null) {
            abstractC21647719h22.ul1(fragmentActivity, new AObjectS163S0100000_25(this, 4));
        }
        C1BQH c1bqh2 = this.e;
        if (c1bqh2 != null && (strSc = c1bqh2.sc()) != null) {
            str = strSc;
        }
        this.f = str;
        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("set bottomTab when init:");
        sb3.append(this.f);
        campaignLogger3.i("CurrentPageLiveData", StringBuilderCache.release(sb3));
        AbstractC21647719h2 abstractC21647719h23 = this.d;
        if (abstractC21647719h23 != null && (fragmentSl1 = abstractC21647719h23.Sl1(false)) != null && (fragmentSl1 instanceof InterfaceC1109200erT)) {
            campaignLogger3.d("CurrentPageLiveData", "feed recommend container and IFragmentProperty");
            this.h = "FeedRecommendFragment";
        }
        AbstractC21647719h2 abstractC21647719h24 = this.d;
        if (abstractC21647719h24 != null) {
            abstractC21647719h24.Cl1(fragmentActivity, new AObjectS163S0100000_25(this, 5));
        }
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if (iCoinGlobalManagerLIZ != null && iCoinGlobalManagerLIZ.curPageOpt()) {
            Task.callInBackground(new ACallableS412S0100000_25(this, 7));
        }
    }
}
