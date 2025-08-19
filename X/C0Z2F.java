package X;

import Y.AObjectS159S0100000_21;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.ViewModelProviders;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2F, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2F extends BaseModule implements InterfaceC890350Ypa {
    public MusicPlayHelper d;
    public C897110Z1e e;
    public final Map<String, C0Z2G> f = new LinkedHashMap();
    public boolean g;
    public CachalotFeedViewModule h;
    public C0Z4H<C898510Z6o> i;
    public C1178160geh j;
    public C0ZAV k;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        C1178160geh c1178160geh;
        Map<String, ? extends Object> map;
        Object obj;
        C898510Z6o c898510Z6oK0;
        JsonObject businessConfigJson;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        String asString;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchResultParam searchResultParamLJIIIZ;
        if (z && (c1178160geh = this.j) != null && (map = c1178160geh.k) != null && (obj = map.get("search_channel")) != null) {
            CachalotFeedViewModule cachalotFeedViewModule = this.h;
            ActivityResultCaller activityResultCaller = null;
            if (cachalotFeedViewModule != null && (c898510Z6oK0 = cachalotFeedViewModule.K0()) != null && (businessConfigJson = c898510Z6oK0.getBusinessConfigJson()) != null && (jsonElement = businessConfigJson.get(MiPushMessage.KEY_EXTRA)) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("search_channel")) != null && (asString = jsonElement2.getAsString()) != null && !Intrinsics.areEqual(obj, asString)) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
                    searchResultParamLJIIIZ.setFilterOption(null);
                }
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null) {
                    activityResultCaller = c0zhlB02.LIZIZ;
                }
                if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                    interfaceC897950Z4k.d3();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.d = (MusicPlayHelper) ViewModelProviders.of(moduleContext.LIZJ).get(MusicPlayHelper.class);
        this.e = (C897110Z1e) ViewModelProviders.of(moduleContext.LIZJ).get(C897110Z1e.class);
        this.j = (C1178160geh) ViewModelProviders.of(moduleContext.LIZJ).get(C1178160geh.class);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof CachalotFeedViewModule)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotFeedViewModule)) {
            next = null;
        }
        this.h = (CachalotFeedViewModule) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        this.i = (C0Z4H) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C1183590gnS) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        boolean z = next3 instanceof C1183590gnS;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof C0ZAV)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof C0ZAV) {
            obj = next4;
        }
        this.k = (C0ZAV) obj;
        C0Z4H<C898510Z6o> c0z4h = this.i;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 288));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0141  */
    @Override // X.InterfaceC890350Ypa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z2F.t(java.lang.String):void");
    }
}
