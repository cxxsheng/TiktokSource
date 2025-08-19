package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabShowEventAddParamsExp;
import com.ss.android.ugc.aweme.homepage.tab.top.ITopTabContainerMargin;
import com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl.TopTabContainerMarginDefaultImpl;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVW {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZIZ(C1BVV c1bvv, InterfaceC2210131BVg interfaceC2210131BVg, Triple triple, Map map) {
        int iIntValue;
        String strValueOf;
        C1BWY c1bwy;
        int tabPosition;
        String tabId;
        float fFloatValue;
        String str;
        String strCurrentSelectTab;
        String str2;
        ITopTabAbility topTabAbility;
        InterfaceC853440XTf interfaceC853440XTf;
        Integer numLIZJ;
        List<View> listLJJLJLI = c1bvv.LJJLJLI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int iIntValue2 = ((Number) triple.getFirst()).intValue();
        int iIntValue3 = ((Number) triple.getSecond()).intValue();
        int iIntValue4 = ((Number) triple.getThird()).intValue();
        if ((interfaceC2210131BVg instanceof InterfaceC853440XTf) && (interfaceC853440XTf = (InterfaceC853440XTf) interfaceC2210131BVg) != null && (numLIZJ = interfaceC853440XTf.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
            if (iIntValue > 0) {
                iIntValue3 -= iIntValue;
            }
        } else {
            iIntValue = -1;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        linkedHashMap2.put("left_cta_width", String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, iIntValue2)));
        linkedHashMap2.put("right_cta_width", String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, iIntValue4)));
        linkedHashMap2.put("tab_container_width", String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, iIntValue3)));
        if (iIntValue > 0) {
            strValueOf = String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, iIntValue));
        } else {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap2.put("right_back_icon_width", strValueOf);
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        linkedHashMap2.put("top_ratio", String.valueOf(c1fj4.s3()));
        linkedHashMap2.put("cta_ratio", String.valueOf(c1fj4.x3()));
        linkedHashMap2.put("item_padding", String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, c1bvv.LJFF / 2.0f)));
        linkedHashMap2.put("tab_font_size", String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, c1bvv.LJI)));
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(listLJJLJLI)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            KeyEvent.Callback callback = (View) obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("order_");
            sb.append(i2);
            sb.append("_item_info");
            String strRelease = StringBuilderCache.release(sb);
            if (callback instanceof C1BWY) {
                c1bwy = (C1BWY) callback;
            } else {
                c1bwy = null;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (c1bwy != null) {
                String currentTabId = c1bwy.getCurrentTabId();
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null) {
                    tabPosition = topTabAbility2.getTabPosition(currentTabId);
                } else {
                    tabPosition = -1;
                }
                if (tabPosition < 0 || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (tabId = topTabAbility.getTabId(tabPosition, true)) == null) {
                    tabId = currentTabId;
                }
                linkedHashMap3.put("tab_id", tabId);
                linkedHashMap3.put(MiPushMessage.KEY_TITLE, c1bwy.getTabViewDelegate().getText());
                linkedHashMap3.put("item_width", String.valueOf(DuxUnitExtensionKt.LIZLLL(applicationContext, c1bwy.getTabViewDelegate().getExpectTabWidth())));
                Float f = (Float) map.get(currentTabId);
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                linkedHashMap3.put("visible_percent", String.valueOf(fFloatValue));
                int style = c1bwy.getTabViewDelegate().getStyle();
                if (style != 0) {
                    if (style != 1) {
                        if (style != 2 && style != 3) {
                            str = "other";
                        } else {
                            str = "lottie";
                        }
                    } else {
                        str = "image";
                    }
                } else {
                    str = "text";
                }
                linkedHashMap3.put("item_type", str);
                ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                if (topTabAbility3 != null) {
                    strCurrentSelectTab = topTabAbility3.currentSelectTab(false);
                } else {
                    strCurrentSelectTab = null;
                }
                if (Intrinsics.areEqual(strCurrentSelectTab, currentTabId)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                linkedHashMap3.put("is_selected", str2);
            }
            linkedHashMap.put(strRelease, linkedHashMap3);
            i = i2;
        }
        return new Pair(linkedHashMap2, linkedHashMap);
    }

    public static C409880FvT LIZ(FragmentActivity context, C1BVV c1bvv, InterfaceC2210131BVg interfaceC2210131BVg, String str) {
        int iLIZ;
        int iLIZJ;
        int contentWidth;
        boolean z;
        Map<String, Float> mapEmptyMap;
        Pair pair;
        Pair pair2;
        int i;
        float fFloatValue;
        float fFloatValue2;
        String currentTabId;
        Float f;
        C1BWY c1bwy;
        String tabId;
        MainTab mainTab;
        String string;
        CharSequence text;
        InterfaceC853440XTf interfaceC853440XTf;
        Intrinsics.checkNotNullParameter(context, "context");
        View tabView = null;
        if (c1bvv == null) {
            return null;
        }
        c1bvv.LJJLJ();
        ((ArrayList) c1bvv.LJJLJLI()).size();
        ITopTabContainerMargin iTopTabContainerMarginLIZIZ = TopTabContainerMarginDefaultImpl.LIZIZ();
        int screenWidth = UIUtils.getScreenWidth(context);
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.W3()) {
            C20517715Ae.LIZ.getClass();
            iLIZ = C20517715Ae.LIZ();
        } else {
            iLIZ = iTopTabContainerMarginLIZIZ.LIZ();
        }
        if (c1fj4.W3()) {
            C20517715Ae.LIZ.getClass();
            iLIZJ = C20517715Ae.LIZIZ();
        } else {
            iLIZJ = iTopTabContainerMarginLIZIZ.LIZJ();
        }
        Triple triple = new Triple(Integer.valueOf(iLIZ), Integer.valueOf((screenWidth - iLIZ) - iLIZJ), Integer.valueOf(iLIZJ));
        ((Number) triple.getFirst()).intValue();
        int iIntValue = ((Number) triple.getSecond()).intValue();
        ((Number) triple.getThird()).intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((interfaceC2210131BVg instanceof InterfaceC853440XTf) && (interfaceC853440XTf = (InterfaceC853440XTf) interfaceC2210131BVg) != null) {
            contentWidth = interfaceC853440XTf.getContentWidth();
        } else {
            contentWidth = 0;
        }
        if (contentWidth > iIntValue) {
            z = true;
        } else {
            z = false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (mapEmptyMap = topTabAbility.getTabVisiblePercentage()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (CollectionsKt___CollectionsKt.contains((List) HpTopTabShowEventAddParamsExp.LIZIZ.getValue(), str)) {
            try {
                pair = LIZIZ(c1bvv, interfaceC2210131BVg, triple, mapEmptyMap);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.top5.top47", "gtabmet1i", "java/lang/Throwable", ProfileManager.VERSION);
                C1BTG.LIZIZ.LIZIZ("TopTabShowHelper", "getTopBarInfo failed", th);
                pair = new Pair(new LinkedHashMap(), new LinkedHashMap());
            }
        } else {
            pair = new Pair(new LinkedHashMap(), new LinkedHashMap());
        }
        Map map = (Map) pair.getFirst();
        Map map2 = (Map) pair.getSecond();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            int tabCount = bottomTabAbility.getTabCount();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            int i2 = 0;
            while (i2 < tabCount) {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null && (tabId = bottomTabAbility2.getTabId(i2)) != null) {
                    IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility3 != null) {
                        tabView = bottomTabAbility3.getTabView(tabId);
                    }
                    if ((tabView instanceof MainTab) && (mainTab = (MainTab) tabView) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bottom_order_");
                        sb.append(i2 + 1);
                        sb.append("_item_info");
                        String strRelease = StringBuilderCache.release(sb);
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.put("tab_id", tabId);
                        TextView tabTitle = mainTab.getTabTitle();
                        if (tabTitle == null || (text = tabTitle.getText()) == null || (string = text.toString()) == null) {
                            string = "";
                        }
                        linkedHashMap4.put(MiPushMessage.KEY_TITLE, string);
                        linkedHashMap3.put(strRelease, linkedHashMap4);
                    }
                }
                i2++;
                tabView = null;
            }
            pair2 = new Pair(linkedHashMap2, linkedHashMap3);
        } else {
            pair2 = new Pair(new LinkedHashMap(), new LinkedHashMap());
        }
        Map map3 = (Map) pair2.getFirst();
        Map map4 = (Map) pair2.getSecond();
        map.putAll(map3);
        map2.putAll(map4);
        if (mapEmptyMap != null) {
            i = 0;
            for (Map.Entry<String, Float> entry : mapEmptyMap.entrySet()) {
                if (entry.getValue().floatValue() >= 0.99f) {
                    linkedHashMap.put(entry.getKey(), Boolean.TRUE);
                    i++;
                }
            }
        } else {
            i = 0;
        }
        List<View> listLJJLJLI = c1bvv.LJJLJLI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLJLI, 10));
        Iterator<View> it = listLJJLJLI.iterator();
        while (true) {
            float fFloatValue3 = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            KeyEvent.Callback callback = (View) it.next();
            if (!(callback instanceof C1BWY) || (c1bwy = (C1BWY) callback) == null || (currentTabId = c1bwy.getCurrentTabId()) == null) {
                currentTabId = "";
            }
            if (mapEmptyMap != null && (f = mapEmptyMap.get(currentTabId)) != null) {
                fFloatValue3 = f.floatValue();
            }
            arrayList.add(Float.valueOf(fFloatValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).floatValue() > 0.0f) {
                arrayList2.add(next);
            }
        }
        Float f2 = (Float) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        Float f3 = (Float) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList2);
        if (f3 != null) {
            fFloatValue2 = f3.floatValue();
        } else {
            fFloatValue2 = 0.0f;
        }
        return new C409880FvT(z, i, linkedHashMap, fFloatValue, fFloatValue2, map, map2);
    }
}
