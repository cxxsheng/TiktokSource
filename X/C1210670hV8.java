package X;

import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLoadmoreEventEnableExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.RecordType;
import com.ss.android.ugc.aweme.search.mob.searchLoadmoreDepthMonitorMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210670hV8 extends BaseModule {
    public C0Z4H<C898510Z6o> d;
    public InterfaceC891850Ys0<?> e;
    public InterfaceC887880Ylb<?, C898510Z6o> f;
    public final HashMap<String, C1210680hV9> g = new HashMap<>();
    public String h;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (!SearchLoadmoreEventEnableExp.LIZ()) {
            return;
        }
        J0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        if (SearchLoadmoreEventEnableExp.LIZ()) {
            I0(RecordType.ON_PAUSE, null);
        }
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
    }

    public final void J0() {
        boolean z;
        String str;
        for (Map.Entry<String, C1210680hV9> entry : this.g.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<String, C1210680hV9> entry2 = entry;
            String key = entry2.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            String str2 = key;
            C1210680hV9 value = entry2.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            C1210680hV9 c1210680hV9 = value;
            int i = c1210680hV9.LJII;
            int i2 = c1210680hV9.LJI;
            int i3 = c1210680hV9.LIZLLL;
            if (i3 >= i2 - i) {
                z = true;
            } else {
                z = false;
            }
            searchLoadmoreDepthMonitorMobEvent searchloadmoredepthmonitormobevent = new searchLoadmoreDepthMonitorMobEvent();
            searchloadmoredepthmonitormobevent.LJJLL(str2);
            searchloadmoredepthmonitormobevent.LJJIJIIJI(c1210680hV9.LIZ);
            String params = c1210680hV9.LIZIZ;
            Intrinsics.checkNotNullParameter(params, "params");
            searchloadmoredepthmonitormobevent.LJJI("search_source", params);
            String params2 = c1210680hV9.LIZJ;
            Intrinsics.checkNotNullParameter(params2, "params");
            searchloadmoredepthmonitormobevent.LJJI("tab_type", params2);
            String params3 = String.valueOf(i3);
            Intrinsics.checkNotNullParameter(params3, "params");
            searchloadmoredepthmonitormobevent.LJJI("max_rank", params3);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            searchloadmoredepthmonitormobevent.LJJI("last_result_has_show", str);
            String params4 = String.valueOf(c1210680hV9.LJ);
            Intrinsics.checkNotNullParameter(params4, "params");
            searchloadmoredepthmonitormobevent.LJJI("loadmore_cnt", params4);
            searchloadmoredepthmonitormobevent.post();
        }
        this.g.clear();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (!SearchLoadmoreEventEnableExp.LIZ()) {
            return;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        this.d = (C0Z4H) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        this.e = (InterfaceC891850Ys0) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof InterfaceC887880Ylb)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof InterfaceC887880Ylb) {
            obj = next3;
        }
        this.f = (InterfaceC887880Ylb) obj;
        C0Z4H<C898510Z6o> c0z4h = this.d;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 38));
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(moduleContext, this, 4));
        }
    }

    public final void I0(RecordType recordType, C898510Z6o c898510Z6o) {
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        int size;
        int i;
        C898340Z5x c898340Z5xLLIIJI;
        int i2;
        C898340Z5x c898340Z5xLLIIJI2;
        String enterSearchFrom;
        String strLJIIJ;
        C898340Z5x c898340Z5xLLIIJI3;
        SearchResultParam searchResultParamLJIIIZ;
        String searchSource;
        SearchResultParam searchResultParamLJIIIZ2;
        SearchEnterParam searchEnterParam;
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        RecordType recordType2 = RecordType.REFRESH;
        if (recordType != recordType2 && recordType != RecordType.LOAD_MORE) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 == null || (asString = C897930Z4i.LJIIIIZZ(c0zhlB0)) == null) {
                asString = this.h;
            }
        } else if (c898510Z6o != null && (log = c898510Z6o.getLog()) != null && (jsonElement = log.get("search_id")) != null) {
            asString = jsonElement.getAsString();
        } else {
            return;
        }
        int i3 = 0;
        if (asString != null && asString.length() != 0) {
            if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null) {
                size = flatList.size();
            } else {
                size = 0;
            }
            if (recordType == recordType2) {
                this.h = asString;
                C0ZHL c0zhlB02 = B0();
                String str = "";
                if (c0zhlB02 == null || (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB02)) == null || (searchEnterParam = searchResultParamLJIIIZ2.getSearchEnterParam()) == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                    enterSearchFrom = "";
                }
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB03)) != null && (searchSource = searchResultParamLJIIIZ.getSearchSource()) != null) {
                    str = searchSource;
                }
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 == null || (strLJIIJ = C897930Z4i.LJIIJ(c0zhlB04)) == null) {
                    strLJIIJ = "default";
                }
                InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.e;
                if (interfaceC891850Ys0 != null && (c898340Z5xLLIIJI3 = interfaceC891850Ys0.LLIIJI()) != null) {
                    i3 = c898340Z5xLLIIJI3.LIZIZ;
                }
                this.g.put(asString, new C1210680hV9(enterSearchFrom, str, strLJIIJ, i3, size, size));
                return;
            }
            if (recordType == RecordType.LOAD_MORE) {
                C1210680hV9 c1210680hV9 = this.g.get(asString);
                InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.e;
                if (interfaceC891850Ys02 != null && (c898340Z5xLLIIJI2 = interfaceC891850Ys02.LLIIJI()) != null) {
                    i2 = c898340Z5xLLIIJI2.LIZIZ;
                } else {
                    i2 = 0;
                }
                if (c1210680hV9 == null) {
                    return;
                }
                int i4 = c1210680hV9.LJ;
                int i5 = c1210680hV9.LJI;
                c1210680hV9.LIZLLL = i2;
                c1210680hV9.LJ = i4 + 1;
                c1210680hV9.LJFF = i5;
                c1210680hV9.LJI = i5 + size;
                c1210680hV9.LJII = size;
                return;
            }
            if (recordType != RecordType.ON_PAUSE && recordType != RecordType.BEFORE_SEND) {
                return;
            }
            C1210680hV9 c1210680hV92 = this.g.get(asString);
            InterfaceC891850Ys0<?> interfaceC891850Ys03 = this.e;
            if (interfaceC891850Ys03 != null && (c898340Z5xLLIIJI = interfaceC891850Ys03.LLIIJI()) != null) {
                i = c898340Z5xLLIIJI.LIZIZ;
            } else {
                i = 0;
            }
            if (c1210680hV92 != null) {
                i3 = c1210680hV92.LIZLLL;
            }
            if (i <= i3 || c1210680hV92 == null) {
                return;
            }
            c1210680hV92.LIZLLL = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K0(java.lang.String r13, boolean r14) {
        /*
            r12 = this;
            r9 = 0
            r2 = 1
            if (r13 == 0) goto L15
            int r0 = r13.length()
            if (r0 == 0) goto L15
            java.util.HashMap<java.lang.String, X.0hV9> r0 = r12.g
            java.lang.Object r5 = r0.get(r13)
            X.0hV9 r5 = (X.C1210680hV9) r5
            if (r5 != 0) goto L67
            return
        L15:
            if (r14 == 0) goto L18
            return
        L18:
            X.0ZHL r0 = r12.B0()
            java.lang.String r7 = ""
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = X.C897930Z4i.LJIIIZ(r0)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.getSearchEnterParam()
            if (r0 == 0) goto L32
            java.lang.String r6 = r0.getEnterSearchFrom()
            if (r6 != 0) goto L33
        L32:
            r6 = r7
        L33:
            X.0ZHL r0 = r12.B0()
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = X.C897930Z4i.LJIIIZ(r0)
            if (r0 == 0) goto L46
            java.lang.String r0 = r0.getSearchSource()
            if (r0 == 0) goto L46
            r7 = r0
        L46:
            X.0ZHL r0 = r12.B0()
            if (r0 == 0) goto L52
            java.lang.String r8 = X.C897930Z4i.LJIIJ(r0)
            if (r8 != 0) goto L54
        L52:
            java.lang.String r8 = "default"
        L54:
            X.0Ys0<?> r0 = r12.e
            if (r0 == 0) goto L60
            X.0Z5x r0 = r0.LLIIJI()
            if (r0 == 0) goto L60
            int r9 = r0.LIZIZ
        L60:
            X.0hV9 r5 = new X.0hV9
            r10 = 0
            r11 = r10
            r5.<init>(r6, r7, r8, r9, r10, r11)
        L67:
            X.0Ys0<?> r0 = r12.e
            r4 = 0
            if (r0 == 0) goto L80
            X.0Z5x r0 = r0.LLIIJI()
            if (r0 == 0) goto L80
            int r0 = r0.LIZ
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            if (r4 == 0) goto L80
            int r0 = r4.intValue()
            if (r0 == 0) goto L8b
        L80:
            int r1 = r5.LJFF
            int r1 = r1 - r2
            if (r4 == 0) goto L92
            int r0 = r4.intValue()
            if (r0 != r1) goto L92
        L8b:
            int r0 = r5.LJFF
            int r0 = r0 - r2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L92:
            com.ss.android.ugc.aweme.search.mob.SearchOnceLoadmoreMonitorMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.SearchOnceLoadmoreMonitorMobEvent
            r2.<init>()
            java.lang.String r1 = r5.LIZJ
            java.lang.String r3 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.String r0 = "tab_type"
            r2.LJJI(r0, r1)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.String r0 = "trigger_rank"
            r2.LJJI(r0, r1)
            int r0 = r5.LJFF
            java.lang.String r1 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.String r0 = "curr_doc_cnt"
            r2.LJJI(r0, r1)
            int r0 = r5.LJII
            java.lang.String r1 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.String r0 = "loadmore_doc_cnt"
            r2.LJJI(r0, r1)
            int r0 = r5.LJ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.String r0 = "loadmore_cnt"
            r2.LJJI(r0, r1)
            r2.LJJLL(r13)
            if (r14 == 0) goto Le9
            java.lang.String r1 = "1"
        Le0:
            java.lang.String r0 = "is_success"
            r2.LJJI(r0, r1)
            r2.post()
            return
        Le9:
            java.lang.String r1 = "0"
            goto Le0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1210670hV8.K0(java.lang.String, boolean):void");
    }
}
