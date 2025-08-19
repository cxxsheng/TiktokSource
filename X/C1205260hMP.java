package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModelExt;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0hMP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205260hMP implements InterfaceC1203940hKH {
    public static final ConcurrentHashMap<String, Long> LJ = new ConcurrentHashMap<>();
    public final String LIZ = "scene_main";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(620));
    public final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_search", 1);
    public final String LIZLLL = AccountProxyService.userService().getCurUserId();

    public final Gson LIZIZ() {
        return (Gson) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1203940hKH
    public final boolean LJI() {
        String strRelease;
        if (Intrinsics.areEqual(this.LIZ, "scene_main")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append('_');
            sb2.append(this.LIZ);
            sb2.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb2);
        }
        return this.LIZJ.contains(strRelease);
    }

    @Override // X.InterfaceC1203940hKH
    public final boolean LJIJ() {
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("_conversation_order");
        String[] stringArray = keva.getStringArray(StringBuilderCache.release(sb), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        if (ArraysKt___ArraysKt.toMutableList(stringArray).size() < 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1203940hKH
    public final long LJIJJLI() {
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append('_');
        sb.append(this.LIZ);
        sb.append("_last_update_history_time");
        return keva.getLong(StringBuilderCache.release(sb), -1L);
    }

    @Override // X.InterfaceC1203940hKH
    public final String[] LJIIIZ() {
        String strRelease;
        if (Intrinsics.areEqual(this.LIZ, "scene_main")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append('_');
            sb2.append(this.LIZ);
            sb2.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb2);
        }
        String[] stringArray = this.LIZJ.getStringArray(strRelease, new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    @Override // X.InterfaceC1203940hKH
    public final void clearAll() {
        File[] fileArrListFiles;
        this.LIZJ.clear();
        Keva keva = this.LIZJ;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        try {
            File fileLIZIZ = C1205350hMY.LIZIZ(keva);
            if (fileLIZIZ != null && (fileArrListFiles = fileLIZIZ.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt__StringsJVMKt.endsWith$default(name, ".sgv", false, 2, null)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea153", "clerep5sg", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchAiHistoryLocalDataSource", "clear repo error", e);
        }
        LJ.clear();
    }

    @Override // X.InterfaceC1203940hKH
    public final List<String> LIZ(String str) {
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_content");
        String[] stringArray = keva.getStringArray(StringBuilderCache.release(sb), null);
        if (stringArray == null) {
            return null;
        }
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJIIJ(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Keva keva = this.LIZJ;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(clientId);
        sb.append("_content");
        C1205350hMY.LIZ(keva, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJIILL(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(clientId);
        sb.append("_a");
        keva.storeString(StringBuilderCache.release(sb), "");
    }

    @Override // X.InterfaceC1203940hKH
    public final SearchAiHistoryModel LJIILLIIL(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(clientId);
        sb.append("_q");
        return LIZJ(clientId, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1203940hKH
    public final Map<String, List<String>> LJIIZILJ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (Map) LIZIZ().fromJson(this.LIZJ.getString(str.concat("_content_map"), ""), new TypeToken<Map<String, ? extends List<? extends String>>>() { // from class: X.01To
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea31", "gcon2ma", "java/lang/Exception", ProfileManager.VERSION);
            C1200500hEj.LJFF("localHistory: getContentMap", e);
            return null;
        }
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJIJI(long j) {
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("_scene_main_last_update_history_time");
        keva.storeLong(StringBuilderCache.release(sb), j);
        Keva keva2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZLLL);
        sb2.append('_');
        sb2.append(this.LIZ);
        sb2.append("_last_update_history_time");
        keva2.storeLong(StringBuilderCache.release(sb2), j);
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJIJJ(SearchAiHistoryModel answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(answer.getClientId());
        sb.append("_a");
        keva.storeString(StringBuilderCache.release(sb), GsonProtectorUtils.toJson(LIZIZ(), answer));
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJIL(SearchAiHistoryModel query) {
        Intrinsics.checkNotNullParameter(query, "query");
        try {
            Keva keva = this.LIZJ;
            new StringBuilder();
            keva.storeString(O.C(query.getClientId(), "_q"), LIZIZ().toJson(query));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea31", "uhisq", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchAiHistoryLocalDataSource", "query toJson error", e);
        }
    }

    @Override // X.InterfaceC1203940hKH
    public final SearchAiHistoryModelExt LJIIIIZZ(String clientId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Keva keva = this.LIZJ;
        new StringBuilder();
        String string = keva.getString(O.C(clientId, "_ext"), "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (SearchAiHistoryModelExt) LIZIZ().fromJson(string, SearchAiHistoryModelExt.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea31", "glocext1", "java/lang/Exception", ProfileManager.VERSION);
            Keva keva2 = this.LIZJ;
            new StringBuilder();
            keva2.erase(O.C(clientId, "_ext"));
            C1181120gjT.LIZJ("SearchAiHistoryLocalDataSource", "getLocalExt json parse error", e);
            return null;
        }
    }

    @Override // X.InterfaceC1203940hKH
    public final boolean LJIILJJIL(String str) {
        String strRelease;
        if (str == null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZ, "scene_main")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append('_');
            sb2.append(this.LIZ);
            sb2.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb2);
        }
        String[] stringArray = this.LIZJ.getStringArray(strRelease, new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.contains(stringArray, str);
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJIIL(LinkedHashMap<SearchAiHistoryModel, SearchAiHistoryModel> qaMap) {
        String strRelease;
        Intrinsics.checkNotNullParameter(qaMap, "qaMap");
        if (qaMap.isEmpty()) {
            return;
        }
        if (Intrinsics.areEqual(this.LIZ, "scene_main")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL);
            sb2.append('_');
            sb2.append(this.LIZ);
            sb2.append("_conversation_order");
            strRelease = StringBuilderCache.release(sb2);
        }
        String[] stringArray = this.LIZJ.getStringArray(strRelease, new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        if (mutableList.size() >= 2) {
            return;
        }
        int size = 2 - mutableList.size();
        ArrayList arrayList = new ArrayList();
        Set<SearchAiHistoryModel> setKeySet = qaMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        int size2 = setKeySet.size() - size;
        if (size2 < 0) {
            return;
        }
        while (size2 < setKeySet.size()) {
            Object objElementAt = CollectionsKt___CollectionsKt.elementAt(setKeySet, size2);
            Intrinsics.checkNotNullExpressionValue(objElementAt, "elementAt(...)");
            SearchAiHistoryModel searchAiHistoryModel = (SearchAiHistoryModel) objElementAt;
            SearchAiHistoryModel searchAiHistoryModel2 = qaMap.get(searchAiHistoryModel);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
            SearchAiHistoryModelExt ext = searchAiHistoryModel.getExt();
            if (ext != null) {
                LIZLLL(string, ext);
            }
            searchAiHistoryModel.setClientId(string);
            Keva keva = this.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string);
            sb3.append("_q");
            keva.storeString(StringBuilderCache.release(sb3), GsonProtectorUtils.toJson(LIZIZ(), searchAiHistoryModel));
            if (searchAiHistoryModel2 != null) {
                searchAiHistoryModel2.setClientId(string);
                Keva keva2 = this.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(string);
                sb4.append("_a");
                keva2.storeString(StringBuilderCache.release(sb4), GsonProtectorUtils.toJson(LIZIZ(), searchAiHistoryModel2));
            }
            size2++;
        }
        mutableList.addAll(0, arrayList);
        this.LIZJ.storeStringArray(strRelease, (String[]) mutableList.toArray(new String[0]));
    }

    public final void LIZLLL(String clientId, SearchAiHistoryModelExt searchAiHistoryModelExt) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        if (searchAiHistoryModelExt == null) {
            Keva keva = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(clientId);
            sb.append("_ext");
            keva.erase(StringBuilderCache.release(sb));
            return;
        }
        Keva keva2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(clientId);
        sb2.append("_ext");
        keva2.storeString(StringBuilderCache.release(sb2), GsonProtectorUtils.toJson(LIZIZ(), searchAiHistoryModelExt));
    }

    @Override // X.InterfaceC1203940hKH
    public final void LJII(String clientId, Map<String, ? extends List<String>> contentMap) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        if (contentMap.isEmpty()) {
            Keva keva = this.LIZJ;
            Intrinsics.checkNotNullExpressionValue(keva, "keva");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(clientId);
            sb.append("_content_map");
            C1205350hMY.LIZ(keva, StringBuilderCache.release(sb));
            return;
        }
        Keva keva2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(clientId);
        sb2.append("_content_map");
        keva2.storeString(StringBuilderCache.release(sb2), GsonProtectorUtils.toJson(LIZIZ(), contentMap));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    @Override // X.InterfaceC1203940hKH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.SearchAiHistoryModel> LJIIJJI(long r15, boolean r17) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1205260hMP.LJIIJJI(long, boolean):java.util.List");
    }

    @Override // X.InterfaceC1203940hKH
    public final String LJIILIIL(SearchAiHistoryModel query, long j) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(query, "query");
        if (query.getClientId() == null) {
            query.setClientId(UUID.randomUUID().toString());
        }
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(query.getClientId());
        sb.append("_q");
        if (!keva.contains(StringBuilderCache.release(sb))) {
            HashSet hashSet = new HashSet();
            if (!Intrinsics.areEqual(this.LIZ, "scene_main")) {
                Keva keva2 = this.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZLLL);
                sb2.append("_scene");
                String[] stringArray = keva2.getStringArray(StringBuilderCache.release(sb2), new String[0]);
                if (stringArray == null || (arrayList = ArraysKt___ArraysKt.toMutableList(stringArray)) == null) {
                    arrayList = new ArrayList();
                }
                if (j <= 0) {
                    j = System.currentTimeMillis();
                }
                Keva keva3 = this.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZLLL);
                char c = '_';
                sb3.append('_');
                sb3.append(this.LIZ);
                sb3.append("_expire_time");
                keva3.storeLong(StringBuilderCache.release(sb3), j + 604800000);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Keva keva4 = this.LIZJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.LIZLLL);
                    sb4.append(c);
                    sb4.append(str);
                    sb4.append("_expire_time");
                    if (keva4.getLong(StringBuilderCache.release(sb4), 0L) < j) {
                        it.remove();
                        Keva keva5 = this.LIZJ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(this.LIZLLL);
                        sb5.append('_');
                        sb5.append(str);
                        sb5.append("_conversation_order");
                        keva5.erase(StringBuilderCache.release(sb5));
                        Keva keva6 = this.LIZJ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(this.LIZLLL);
                        sb6.append('_');
                        sb6.append(str);
                        sb6.append("_expire_time");
                        keva6.erase(StringBuilderCache.release(sb6));
                    }
                    c = '_';
                }
                if (arrayList.contains(this.LIZ)) {
                    arrayList.remove(this.LIZ);
                    arrayList.add(this.LIZ);
                } else {
                    if (arrayList.size() >= 10) {
                        String str2 = (String) arrayList.remove(0);
                        Keva keva7 = this.LIZJ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(this.LIZLLL);
                        sb7.append(c);
                        sb7.append(str2);
                        sb7.append("_conversation_order");
                        keva7.erase(StringBuilderCache.release(sb7));
                        Keva keva8 = this.LIZJ;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(this.LIZLLL);
                        sb8.append(c);
                        sb8.append(str2);
                        sb8.append("_expire_time");
                        keva8.erase(StringBuilderCache.release(sb8));
                        Keva keva9 = this.LIZJ;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(this.LIZLLL);
                        sb9.append(c);
                        sb9.append(str2);
                        sb9.append("_latest_conversation");
                        keva9.erase(StringBuilderCache.release(sb9));
                    }
                    arrayList.add(this.LIZ);
                }
                Keva keva10 = this.LIZJ;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(this.LIZLLL);
                sb10.append("_scene");
                keva10.storeStringArray(StringBuilderCache.release(sb10), (String[]) arrayList.toArray(new String[0]));
                Keva keva11 = this.LIZJ;
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(this.LIZLLL);
                sb11.append(c);
                sb11.append(this.LIZ);
                sb11.append("_conversation_order");
                String[] stringArray2 = keva11.getStringArray(StringBuilderCache.release(sb11), new String[0]);
                Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
                List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray2);
                while (mutableList.size() > 10) {
                    mutableList.remove(0);
                }
                if (!mutableList.contains(query.getClientId())) {
                    String clientId = query.getClientId();
                    Intrinsics.checkNotNull(clientId);
                    mutableList.add(clientId);
                }
                Keva keva12 = this.LIZJ;
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(this.LIZLLL);
                sb12.append(c);
                sb12.append(this.LIZ);
                sb12.append("_conversation_order");
                keva12.storeStringArray(StringBuilderCache.release(sb12), (String[]) mutableList.toArray(new String[0]));
                for (String str3 : arrayList) {
                    Keva keva13 = this.LIZJ;
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(this.LIZLLL);
                    sb13.append(c);
                    sb13.append(str3);
                    sb13.append("_conversation_order");
                    String[] stringArray3 = keva13.getStringArray(StringBuilderCache.release(sb13), new String[0]);
                    Intrinsics.checkNotNull(stringArray3);
                    for (String str4 : stringArray3) {
                        hashSet.add(str4);
                    }
                }
            }
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(this.LIZLLL);
            sb14.append("_conversation_order");
            String strRelease = StringBuilderCache.release(sb14);
            String[] stringArray4 = this.LIZJ.getStringArray(strRelease, new String[0]);
            if (stringArray4 == null) {
                stringArray4 = new String[0];
            }
            if (stringArray4.length > 1) {
                for (String str5 : ArraysKt___ArraysKt.slice((Object[]) stringArray4, new IntRange(0, stringArray4.length - 2))) {
                    if (!hashSet.contains(str5)) {
                        Keva keva14 = this.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(keva14, "keva");
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append(str5);
                        sb15.append("_q");
                        C1205350hMY.LIZ(keva14, StringBuilderCache.release(sb15));
                        Keva keva15 = this.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(keva15, "keva");
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append(str5);
                        sb16.append("_a");
                        C1205350hMY.LIZ(keva15, StringBuilderCache.release(sb16));
                        Keva keva16 = this.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(keva16, "keva");
                        StringBuilder sb17 = StringBuilderCache.get();
                        sb17.append(str5);
                        sb17.append("_content");
                        C1205350hMY.LIZ(keva16, StringBuilderCache.release(sb17));
                        Keva keva17 = this.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(keva17, "keva");
                        StringBuilder sb18 = StringBuilderCache.get();
                        sb18.append(str5);
                        sb18.append("_content_map");
                        C1205350hMY.LIZ(keva17, StringBuilderCache.release(sb18));
                        Keva keva18 = this.LIZJ;
                        StringBuilder sb19 = StringBuilderCache.get();
                        sb19.append(str5);
                        sb19.append("_ext");
                        keva18.erase(StringBuilderCache.release(sb19));
                    }
                }
                List listSlice = ArraysKt___ArraysKt.slice((Object[]) stringArray4, new IntRange((stringArray4.length - 2) + 1, stringArray4.length - 1));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listSlice);
                String clientId2 = query.getClientId();
                Intrinsics.checkNotNull(clientId2);
                arrayList2.add(clientId2);
                this.LIZJ.storeStringArray(strRelease, (String[]) arrayList2.toArray(new String[0]));
            } else {
                ArrayList arrayList3 = new ArrayList();
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, stringArray4);
                String clientId3 = query.getClientId();
                Intrinsics.checkNotNull(clientId3);
                arrayList3.add(clientId3);
                Keva keva19 = this.LIZJ;
                StringBuilder sb20 = StringBuilderCache.get();
                sb20.append(this.LIZLLL);
                sb20.append("_conversation_order");
                keva19.storeStringArray(StringBuilderCache.release(sb20), (String[]) arrayList3.toArray(new String[0]));
            }
        }
        try {
            Keva keva20 = this.LIZJ;
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append(query.getClientId());
            sb21.append("_q");
            keva20.storeString(StringBuilderCache.release(sb21), LIZIZ().toJson(query));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea31", "uq", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchAiHistoryLocalDataSource", "query toJson error", e);
        }
        SearchAiHistoryModelExt ext = query.getExt();
        if (ext != null) {
            String clientId4 = query.getClientId();
            Intrinsics.checkNotNull(clientId4);
            LIZLLL(clientId4, ext);
        }
        String clientId5 = query.getClientId();
        Intrinsics.checkNotNull(clientId5);
        return clientId5;
    }

    public final SearchAiHistoryModel LIZJ(String str, String str2, SearchAiHistoryModelExt searchAiHistoryModelExt) {
        String string = this.LIZJ.getString(str2, "");
        SearchAiHistoryModel searchAiHistoryModel = null;
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            SearchAiHistoryModel searchAiHistoryModel2 = (SearchAiHistoryModel) LIZIZ().fromJson(string, SearchAiHistoryModel.class);
            if (searchAiHistoryModelExt == null) {
                try {
                    searchAiHistoryModelExt = LJIIIIZZ(str);
                } catch (Exception e) {
                    e = e;
                    searchAiHistoryModel = searchAiHistoryModel2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.dat.sou.sea31", "ghismod", "java/lang/Exception", ProfileManager.VERSION);
                    C1181120gjT.LIZJ("SearchAiHistoryLocalDataSource", "getLocalData query json parse error", e);
                    return searchAiHistoryModel;
                }
            }
            searchAiHistoryModel2.setExt(searchAiHistoryModelExt);
            String clientId = searchAiHistoryModel2.getClientId();
            if (clientId == null || clientId.length() == 0) {
                searchAiHistoryModel2.setClientId(str);
                return searchAiHistoryModel2;
            }
            return searchAiHistoryModel2;
        } catch (Exception e2) {
            e = e2;
        }
    }
}
