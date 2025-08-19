package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.api.mall.model.SkinInfoData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.event.ECEventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.NextShowTabConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabList;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabListBffData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallSubChannelFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0N5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592500N5p extends QViewModel {
    public boolean A;
    public Pair<? extends MutableLiveData<Boolean>, ? extends Object> d;
    public long f;
    public String l;
    public C592580N5x o;
    public C592580N5x p;
    public final PublishSubject<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final QLiveData<Integer> f1822t;
    public final QLiveData<Boolean> u;
    public String v;
    public final MutableLiveData<C592510N5q<C592520N5r>> w;
    public final QLiveData<C592510N5q<Unit>> x;
    public final QLiveData<SkinInfoData> y;
    public WeakReference<ECMallSubChannelFragment> z;
    public final C592560N5v a = new C592560N5v();
    public final C592480N5n b = new C592480N5n(this);
    public final ECAppStateManager c = new ECAppStateManager();
    public String e = C594480NDf.LIZ();
    public final Map<String, Long> g = new LinkedHashMap();
    public final Map<String, Long> h = new LinkedHashMap();
    public final Map<String, String> i = new LinkedHashMap();
    public final Map<String, String> j = new LinkedHashMap();
    public final List<TabItemData> k = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f1821m = new MutableLiveData<>();
    public final MutableLiveData<C592580N5x> n = new MutableLiveData<>();
    public final Map<String, C592580N5x> q = new LinkedHashMap();
    public final QLiveData<Boolean> r = new QLiveData<>();

    public final String al1() {
        String str = (String) ((LinkedHashMap) this.i).get("page_name");
        if (str == null) {
            return "";
        }
        return str;
    }

    public C592500N5p() {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.s = publishSubjectCreate;
        this.f1822t = new QLiveData<>();
        this.u = new QLiveData<>();
        this.v = "";
        this.w = new MutableLiveData<>();
        this.x = new QLiveData<>();
        this.y = new QLiveData<>();
    }

    public final int Yk1(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        for (TabItemData tabItemData : this.k) {
            if (Intrinsics.areEqual(tabItemData.getTabId(), tabId)) {
                if (tabItemData != null) {
                    return ((ArrayList) this.k).indexOf(tabItemData);
                }
                return -1;
            }
        }
        return -1;
    }

    public final String Zk1(String str) {
        String str2 = this.v;
        Intrinsics.checkNotNullParameter(str2, "<this>");
        if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "mall_tab_shopping")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("__xtab_homepage_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public final String bl1(String tabId) {
        Object next;
        String btmData;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Iterator it = ((ArrayList) this.k).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((TabItemData) next).getTabId(), tabId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TabItemData tabItemData = (TabItemData) next;
        if (tabItemData == null || (btmData = tabItemData.getBtmData()) == null) {
            return "";
        }
        return btmData;
    }

    public final int cl1(int i) {
        Integer tabContainerType;
        if (i < 0 || i > ((ArrayList) this.k).size() - 1 || (tabContainerType = ((TabItemData) ((ArrayList) this.k).get(i)).getTabContainerType()) == null) {
            return 0;
        }
        return tabContainerType.intValue();
    }

    public final String dl1(int i) {
        String tabId;
        if (i < 0 || i > ((ArrayList) this.k).size() - 1 || (tabId = ((TabItemData) ((ArrayList) this.k).get(i)).getTabId()) == null) {
            return "";
        }
        return tabId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hl1(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.i.putAll(map);
        Object obj = ((LinkedHashMap) map).get("previous_page");
        if (obj != null) {
            this.i.put("enter_from", obj);
            this.i.put("history_path", obj);
        }
        this.u.postValue(Boolean.TRUE);
    }

    public final String gl1(String str) {
        boolean z;
        String encodedQuery;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        if (SettingsManager.getInstance().getBooleanValue("fallback_multi_tab_id", false)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema://mall/xtab?");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        String queryParameter = uri.getQueryParameter("mall_tab_id");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (Yk1(queryParameter) < 0) {
            queryParameter = "mall_tab_shopping";
        }
        Intrinsics.checkNotNull(uri);
        Uri uriLIZJ = C028B.LIZJ(uri, "mall_tab_id", queryParameter);
        if (uriLIZJ == null || (encodedQuery = uriLIZJ.getEncodedQuery()) == null) {
            return "";
        }
        return encodedQuery;
    }

    public final String el1(String str) {
        boolean z;
        Uri uriBuild;
        Set<String> queryParameterNames;
        Set<String> queryParameterNames2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        String str2 = (String) ((LinkedHashMap) this.j).get("routerParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema://mall/xtab?");
        sb.append(str2);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Uri.Builder builderBuildUpon = Uri.parse("schema://mall/xtab").buildUpon();
        if (uri != null && (queryParameterNames2 = uri.getQueryParameterNames()) != null) {
            for (String str3 : queryParameterNames2) {
                builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        Uri uri2 = Uri.parse(str);
        if (uri2 != null && (queryParameterNames = uri2.getQueryParameterNames()) != null) {
            for (String str4 : queryParameterNames) {
                builderBuildUpon.appendQueryParameter(str4, uri2.getQueryParameter(str4));
            }
        }
        if (builderBuildUpon == null || (uriBuild = builderBuildUpon.build()) == null) {
            return null;
        }
        return uriBuild.getEncodedQuery();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fl1(Map<String, ? extends Object> multiTabContext, String str, Bundle bundle, boolean z) {
        String defaultTabId;
        String str2;
        String ecomSceneId;
        String string;
        ECMallSubChannelFragment eCMallSubChannelFragment;
        String str3;
        TabListBffData tabListBffData;
        TabList lynxData;
        NextShowTabConfig nextShowTabConfig;
        String jSONString;
        TabList lynxData2;
        TabList lynxData3;
        Intrinsics.checkNotNullParameter(multiTabContext, "multiTabContext");
        this.A = z;
        this.b.getClass();
        TabListBffData tabListBffData2 = C592530N5s.LIZJ;
        String str4 = "";
        if (tabListBffData2 == null || (lynxData3 = tabListBffData2.getLynxData()) == null || (defaultTabId = lynxData3.getDefaultTabId()) == null) {
            defaultTabId = "";
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            defaultTabId = str;
        }
        ((LinkedHashMap) this.i).clear();
        Iterator<T> it = multiTabContext.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getKey(), "enter_from")) {
                this.i.put("previous_page", entry.getValue().toString());
                this.v = entry.getValue().toString();
            } else {
                this.i.put(entry.getKey(), entry.getValue().toString());
            }
        }
        boolean z2 = false;
        if ((str == null || str.length() == 0) && !z) {
            str2 = "click_button_icon";
        } else {
            str2 = "landing";
        }
        Map<String, String> map = this.i;
        C0NIQ c0niq = C0NIQ.LIZ;
        boolean zLIZLLL = C594480NDf.LIZLLL();
        c0niq.getClass();
        map.put("app_theme", C0NIQ.LJFF(zLIZLLL));
        String strZk1 = Zk1(defaultTabId);
        this.i.put("previous_page", strZk1);
        String str5 = (String) ((LinkedHashMap) this.i).get("origin_enter_from");
        if (str5 != null && !TextUtils.isEmpty(str5)) {
            this.i.put("enter_from", str5);
        } else {
            this.i.put("enter_from", strZk1);
        }
        this.b.getClass();
        TabListBffData tabListBffData3 = C592530N5s.LIZJ;
        if (tabListBffData3 == null || (lynxData2 = tabListBffData3.getLynxData()) == null || (ecomSceneId = lynxData2.getEcomSceneId()) == null) {
            ecomSceneId = "";
        }
        map.put("ecom_scene_id", ecomSceneId);
        this.l = defaultTabId;
        this.f1821m.setValue(defaultTabId);
        String string2 = null;
        C592580N5x c592580N5x = new C592580N5x(defaultTabId, (String) ((LinkedHashMap) this.i).get("enter_from"), str2, null, Integer.valueOf(Yk1(defaultTabId)), null, 48);
        this.o = c592580N5x;
        this.n.setValue(c592580N5x);
        ECEventActionImpl eCEventActionImpl = this.a.LIZ;
        Map<String, String> paramsMap = this.i;
        eCEventActionImpl.getClass();
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map map2 = (Map) eCEventActionImpl.LIZ.getValue();
        LinkedHashMap linkedHashMap = (LinkedHashMap) paramsMap;
        map2.put("previous_page", C337880D6h.LIZ(linkedHashMap.get("previous_page")));
        map2.put("enter_from", C337880D6h.LIZ(linkedHashMap.get("enter_from")));
        map2.put("page_name", "xtab_homepage");
        map2.put("is_mall_multi_tab", ProfileManager.VERSION);
        if (bundle == null || (string = bundle.getString("routerParams", "")) == null) {
            string = "";
        }
        if (bundle != null) {
            string2 = bundle.getString("schema", "");
        }
        ((LinkedHashMap) this.j).clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema://mall/xtab?");
        sb.append(string);
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        this.b.getClass();
        if (!C592530N5s.LJ && (tabListBffData = C592530N5s.LIZJ) != null && (lynxData = tabListBffData.getLynxData()) != null && (nextShowTabConfig = lynxData.getNextShowTabConfig()) != null && (jSONString = FormatExtensionKtKt.toJSONString(nextShowTabConfig)) != null) {
            builderBuildUpon.appendQueryParameter("top_multi_tab_config", jSONString);
            C0CZN.LIZ.put("top_multi_tab_config", jSONString);
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.i).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry2.getKey(), (String) entry2.getValue());
        }
        Uri uri = Uri.parse(builderBuildUpon.toString());
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery != null) {
            this.j.put("routerParams", encodedQuery);
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str6 : queryParameterNames) {
            Map<String, String> map3 = this.j;
            String queryParameter = uri.getQueryParameter(str6);
            if (queryParameter == null) {
                queryParameter = "";
            }
            map3.put(str6, queryParameter);
            Map<String, String> map4 = this.j;
            if (string2 == null) {
                str3 = "";
            } else {
                str3 = string2;
            }
            map4.put("schema", str3);
        }
        Map<String, String> map5 = this.j;
        String str7 = this.l;
        if (str7 != null) {
            str4 = str7;
        }
        map5.put("landing_tab_id", str4);
        if (z || (string2 != null && StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "//mall/xtab", false, 2, (Object) null))) {
            String str8 = this.l;
            C592520N5r c592520N5r = new C592520N5r(str8, 2);
            if (Intrinsics.areEqual(str8, "mall_tab_shopping")) {
                WeakReference<ECMallSubChannelFragment> weakReference = this.z;
                if (weakReference != null && (eCMallSubChannelFragment = weakReference.get()) != null && eCMallSubChannelFragment.G) {
                    z2 = true;
                }
                c592520N5r.LIZIZ = Boolean.valueOf(z2);
            }
            this.w.setValue(new C592510N5q<>(c592520N5r));
        }
    }
}
