package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager;
import com.ss.android.ugc.aweme.homepage.tab.ab.LimitVisibleTabShowBadgeExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.NotifyShowBubbleOnTabUncoverExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabShowPercentDisableCacheAB;
import com.ss.android.ugc.aweme.homepage.tab.settings.LimitVisibleTabShowBadgeSetting;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0XTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853420XTd extends BaseTabVisibilityManager implements C1BWK {
    public final C1BV7 LIZJ;
    public final InterfaceC853440XTf LIZLLL;
    public List<String> LJ;
    public final Map<String, Float> LJFF;
    public boolean LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final Map<String, Boolean> LJIIIZ;
    public final Map<String, Boolean> LJIIJ;
    public boolean LJIIJJI;
    public final C853430XTe LJIIL;

    static {
        new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BWK
    public final Map<String, Float> getTabVisiblePercentage() {
        Integer numLJI;
        int[] iArrLIZ;
        C1BWY c1bwy;
        String currentTabId;
        float f;
        int width;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC853440XTf interfaceC853440XTf = this.LIZLLL;
        Integer numValueOf = null;
        if (interfaceC853440XTf != null) {
            numLJI = interfaceC853440XTf.LJI();
        } else {
            numLJI = null;
        }
        InterfaceC853440XTf interfaceC853440XTf2 = this.LIZLLL;
        if (interfaceC853440XTf2 != null) {
            iArrLIZ = interfaceC853440XTf2.LIZ();
        } else {
            iArrLIZ = null;
        }
        InterfaceC853440XTf interfaceC853440XTf3 = this.LIZLLL;
        if (interfaceC853440XTf3 != null) {
            numValueOf = Integer.valueOf(interfaceC853440XTf3.getScrollX());
        }
        if (numLJI != null && iArrLIZ != null && numValueOf != null && this.LIZJ != null) {
            int iIntValue = iArrLIZ[0] + numValueOf.intValue();
            int iIntValue2 = numLJI.intValue() + iIntValue;
            List<View> listLJJLJLI = this.LIZJ.LJJLJLI();
            for (int size = listLJJLJLI.size() - 1; -1 < size; size--) {
                View view = listLJJLJLI.get(size);
                int left = view.getLeft() + iArrLIZ[0];
                int right = view.getRight() + iArrLIZ[0];
                float f2 = 0.0f;
                if (right > iIntValue && left < iIntValue2) {
                    if (left >= iIntValue && right <= iIntValue2) {
                        f2 = 1.0f;
                    } else {
                        int i = left + 1;
                        if (i <= iIntValue && iIntValue < right) {
                            f = right - iIntValue;
                            width = view.getWidth();
                        } else if (i <= iIntValue2 && iIntValue2 < right) {
                            f = iIntValue2 - left;
                            width = view.getWidth();
                        }
                        f2 = f / width;
                    }
                }
                if ((view instanceof C1BWY) && (c1bwy = (C1BWY) view) != null && (currentTabId = c1bwy.getCurrentTabId()) != null) {
                    linkedHashMap.put(currentTabId, Float.valueOf(f2));
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager
    public final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJII(reason, true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.BaseTabVisibilityManager
    public final void LJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJII(reason, false);
    }

    @Override // X.C1BWK
    public final boolean LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (this.LJ.isEmpty()) {
            this.LJ = LJI(getTabVisiblePercentage());
        }
        return this.LJ.contains(tabId);
    }

    @Subscribe
    public final void onTopTabScrollEndEvent(C1360120lOB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BTG.LIZIZ.LIZLLL("TopTabVisibilityManager", "[LimitBadgeShow] TopTabScrollEndEvent: checkTabVisibilityChanged");
        LJFF(0);
    }

    public final void LJFF(final int i) {
        String strCurrentShowTab;
        if (!LimitVisibleTabShowBadgeExp.LIZ()) {
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[LimitBadgeShow] checkTabVisibilityChanged: homepage_home is invisible, currentShowTab = ");
            sb.append(strCurrentShowTab);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg.getClass();
                PLog.LJFF("TopTabVisibilityManager", strRelease);
            }
            this.LJI = true;
            return;
        }
        this.LJI = false;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XTb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Float f;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                Map<String, Float> tabVisiblePercentage = this.a.getTabVisiblePercentage();
                C853420XTd c853420XTd = this.a;
                List<String> list = c853420XTd.LJ;
                List<String> listLJI = c853420XTd.LJI(tabVisiblePercentage);
                if (NotifyShowBubbleOnTabUncoverExp.LIZ()) {
                    C853420XTd c853420XTd2 = this.a;
                    int i2 = i;
                    c853420XTd2.getClass();
                    Map<String, List<C0XTY>> mapLIZ = C8210032n.LIZIZ.LIZ();
                    LinkedHashMap linkedHashMap = (LinkedHashMap) c853420XTd2.getTabVisiblePercentage();
                    for (String str : linkedHashMap.keySet()) {
                        if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(str), "homepage_home") && (f = (Float) linkedHashMap.get(str)) != null) {
                            float fFloatValue = f.floatValue();
                            ((ConcurrentHashMap) c853420XTd2.LJFF).put(str, Float.valueOf(fFloatValue));
                            int i3 = 1;
                            if (fFloatValue >= c853420XTd2.LJII) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!Intrinsics.areEqual(((LinkedHashMap) c853420XTd2.LJIIIZ).get(str), Boolean.valueOf(z))) {
                                c853420XTd2.LJIIIZ.put(str, Boolean.valueOf(z));
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (fFloatValue >= c853420XTd2.LJIIIIZZ) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!Intrinsics.areEqual(((LinkedHashMap) c853420XTd2.LJIIJ).get(str), Boolean.valueOf(z3))) {
                                c853420XTd2.LJIIJ.put(str, Boolean.valueOf(z3));
                                z2 = true;
                            }
                            List<C0XTY> list2 = mapLIZ.get(str);
                            if (list2 != null) {
                                for (C0XTY c0xty : list2) {
                                    if (c0xty.LIZ() && i2 == i3 && !c853420XTd2.LJIIJJI) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z2 || z4) {
                                        Boolean bool = (Boolean) ((LinkedHashMap) c853420XTd2.LJIIIZ).get(str);
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                        Boolean bool2 = (Boolean) ((LinkedHashMap) c853420XTd2.LJIIJ).get(str);
                                        if (bool2 != null) {
                                            zBooleanValue2 = bool2.booleanValue();
                                        } else {
                                            zBooleanValue2 = false;
                                        }
                                        c0xty.LIZJ(new C853410XTc(zBooleanValue, zBooleanValue2, c853420XTd2.LJIIJJI, fFloatValue));
                                        IHomepageDebugService homepageDebugService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService();
                                        if (homepageDebugService != null) {
                                            homepageDebugService.isTabVisibilityToastSwitch();
                                        }
                                        i3 = 1;
                                        C1BTG c1btg2 = C1BTG.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("notifyTabVisibilityChanged, needNotifyScrolled = ");
                                        sb2.append(z2);
                                        sb2.append(", needNotifyUncover = ");
                                        sb2.append(z4);
                                        sb2.append(",\ntabId = ");
                                        sb2.append(str);
                                        sb2.append(", canShowBadge = ");
                                        sb2.append(((LinkedHashMap) c853420XTd2.LJIIIZ).get(str));
                                        sb2.append(", canShowBubble = ");
                                        sb2.append(((LinkedHashMap) c853420XTd2.LJIIJ).get(str));
                                        sb2.append(", tabPercent = ");
                                        sb2.append(fFloatValue);
                                        sb2.append(", isTabCovered = ");
                                        sb2.append(c853420XTd2.LJIIJJI);
                                        c1btg2.LIZLLL("TopTabVisibilityManager", StringBuilderCache.release(sb2));
                                    }
                                }
                            }
                        }
                    }
                } else if (!Intrinsics.areEqual(list, listLJI)) {
                    this.a.getClass();
                    ArrayList arrayList = new ArrayList();
                    Map<String, List<C0XTY>> mapLIZ2 = C8210032n.LIZIZ.LIZ();
                    Iterator it = ((ArrayList) listLJI).iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (!list.contains(str2)) {
                            try {
                                List<C0XTY> list3 = mapLIZ2.get(str2);
                                if (list3 != null) {
                                    Iterator<T> it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        ((C0XTY) it2.next()).LIZIZ(str2);
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.top5.top32", "notabchatvis", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.catchException(e);
                            }
                            arrayList.add(str2);
                        }
                    }
                }
                this.a.LJ = listLJI;
            }
        });
    }

    public final List<String> LJI(Map<String, Float> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Number) entry.getValue()).floatValue() >= this.LJII) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getKey());
        }
        return arrayList;
    }

    @Override // X.C1BWK
    public final boolean LIZ(String tabId) {
        Integer numLJI;
        int[] iArrLIZ;
        float f;
        Float fValueOf;
        float f2;
        int width;
        Float f3;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!((Boolean) TabShowPercentDisableCacheAB.LIZ.getValue()).booleanValue() && (f3 = (Float) ((ConcurrentHashMap) this.LJFF).get(tabId)) != null) {
            fValueOf = Float.valueOf(f3.floatValue());
        } else {
            InterfaceC853440XTf interfaceC853440XTf = this.LIZLLL;
            Integer numValueOf = null;
            if (interfaceC853440XTf != null) {
                numLJI = interfaceC853440XTf.LJI();
            } else {
                numLJI = null;
            }
            InterfaceC853440XTf interfaceC853440XTf2 = this.LIZLLL;
            if (interfaceC853440XTf2 != null) {
                iArrLIZ = interfaceC853440XTf2.LIZ();
            } else {
                iArrLIZ = null;
            }
            InterfaceC853440XTf interfaceC853440XTf3 = this.LIZLLL;
            if (interfaceC853440XTf3 != null) {
                numValueOf = Integer.valueOf(interfaceC853440XTf3.getScrollX());
            }
            if (numLJI == null || iArrLIZ == null || numValueOf == null || this.LIZJ == null) {
                return false;
            }
            int iIntValue = iArrLIZ[0] + numValueOf.intValue();
            int iIntValue2 = numLJI.intValue() + iIntValue;
            View tabView = this.LIZJ.getTabView(tabId);
            if (tabView == null) {
                return false;
            }
            int left = tabView.getLeft() + iArrLIZ[0];
            int right = tabView.getRight() + iArrLIZ[0];
            if (right > iIntValue && left < iIntValue2) {
                if (left >= iIntValue && right <= iIntValue2) {
                    f = 1.0f;
                } else {
                    int i = left + 1;
                    if (i <= iIntValue && iIntValue < right) {
                        f2 = right - iIntValue;
                        width = tabView.getWidth();
                    } else {
                        if (i <= iIntValue2 && iIntValue2 < right) {
                            f2 = iIntValue2 - left;
                            width = tabView.getWidth();
                        }
                        f = 0.0f;
                    }
                    f = f2 / width;
                }
                fValueOf = Float.valueOf(f);
            } else {
                f = 0.0f;
                fValueOf = Float.valueOf(f);
            }
        }
        if (fValueOf == null || fValueOf.floatValue() < 0.5f) {
            return false;
        }
        return true;
    }

    public final void LJII(String str, boolean z) {
        String strCurrentShowTab;
        if (!z) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setTopTabCoverStatus(");
                sb.append(z);
                sb.append(") fail, reason = ");
                sb.append(str);
                sb.append(", bottom tab is not homepage_home");
                c1btg.LJIIIIZZ("TopTabVisibilityManager", StringBuilderCache.release(sb));
                return;
            }
        }
        C1BTG c1btg2 = C1BTG.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setTopTabCoverStatus(");
        sb2.append(z);
        sb2.append("), reason = ");
        sb2.append(str);
        c1btg2.LIZLLL("TopTabVisibilityManager", StringBuilderCache.release(sb2));
        boolean z2 = this.LJIIJJI;
        this.LJIIJJI = z;
        if (z2) {
            if (!z) {
                LJFF(1);
            }
        } else if (!z) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0XTe, X.0i7b] */
    public C853420XTd(C1BV7 c1bv7, InterfaceC853440XTf interfaceC853440XTf, FragmentActivity activity) {
        float fFloatValue;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZJ = c1bv7;
        this.LIZLLL = interfaceC853440XTf;
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
        this.LJFF = new ConcurrentHashMap();
        Float fLIZIZ = ((C891703Ts) LimitVisibleTabShowBadgeSetting.LIZIZ.getValue()).LIZIZ();
        if (fLIZIZ != null) {
            fFloatValue = fLIZIZ.floatValue();
        } else {
            fFloatValue = 0.25f;
        }
        this.LJII = fFloatValue;
        this.LJIIIIZZ = 0.5f;
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new LinkedHashMap();
        ?? r2 = new InterfaceC1234520i7b() { // from class: X.0XTe
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[LimitBadgeShow] tabChangeListener: checkTabVisibilityChanged, tabId = ");
                sb.append(tabId);
                c1btg.LIZLLL("TopTabVisibilityManager", StringBuilderCache.release(sb));
                this.a.LJFF(0);
            }
        };
        this.LJIIL = r2;
        EventBusWrapper.register(this);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            mPFTabChangeAbility.yV(r2, "homepage_home");
        }
    }
}
