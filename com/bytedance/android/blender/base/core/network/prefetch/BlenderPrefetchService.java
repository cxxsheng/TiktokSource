package com.bytedance.android.blender.base.core.network.prefetch;

import X.C029E;
import X.C1EGI;
import X.C1EGM;
import X.C1EGO;
import X.C1EGP;
import X.C1EGV;
import X.C2282551EFu;
import com.bytedance.android.blender.base.core.ability.BlenderFetchScene;
import com.bytedance.android.blender.base.core.render.BlenderLynxLoadPattern;
import com.bytedance.android.blender.base.core.render.LoadPattern;
import com.bytedance.android.blender.base.core.util.BlenderFetchUtil;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderErrorResponse;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class BlenderPrefetchService extends C029E implements C1EGI {
    public final Map<String, C1EGM> LIZIZ;
    public final List<String> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Set<String> LJ;
    public final Set<String> LJFF;
    public int LJI;
    public final Map<String, Pair<String, JSONObject>> LJII;
    public Function2<? super List<String>, ? super Map<String, Object>, Unit> LJIIIIZZ;
    public Function1<? super Pair<String, ? extends JSONObject>, Unit> LJIIIZ;
    public final C2282551EFu LJIIJ;
    public final List<String> LJIIJJI;
    public final Lazy LJIIL;

    @Override // X.C1EGI
    public final List<String> LJIIIIZZ() {
        return this.LJIIJJI;
    }

    @Override // X.C1EGI
    public final List<String> LJIL() {
        return this.LIZJ;
    }

    @Override // X.C1EGI
    public final void LIZIZ() {
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        ((LinkedHashMap) this.LIZLLL).clear();
        this.LJ.clear();
        this.LJFF.clear();
        ((LinkedHashMap) this.LIZIZ).clear();
        this.LJIIIIZZ = null;
    }

    @Override // X.C1EGI
    public final Pair<String, JSONObject> LJJ() {
        if (!this.LJII.isEmpty()) {
            Pair<String, JSONObject> pair = (Pair) ((LinkedHashMap) this.LJII).get(DslLoadType.SERVER.getValue());
            if (pair == null) {
                return (Pair) ((LinkedHashMap) this.LJII).get(DslLoadType.GECKO.getValue());
            }
            return pair;
        }
        return null;
    }

    @Override // X.C1EGI
    public final boolean LJJI() {
        if (((LinkedHashMap) this.LIZIZ).keySet().size() > 0 && ((LinkedHashMap) this.LIZIZ).keySet().size() == this.LJ.size()) {
            return true;
        }
        return false;
    }

    @Override // X.C1EGI
    public final boolean LJJIZ() {
        if (((LinkedHashMap) this.LIZIZ).keySet().size() > 0 && ((LinkedHashMap) this.LIZIZ).keySet().size() == this.LJFF.size()) {
            return true;
        }
        return false;
    }

    @Override // X.C1EGI
    public final void LIZLLL(Function1<? super Pair<String, ? extends JSONObject>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIZ = callback;
    }

    @Override // X.C1EGI
    public final void LJII(Function2<? super List<String>, ? super Map<String, Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIIZZ = callback;
    }

    @Override // X.C1EGI
    public final boolean LJIILL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LJ.contains(key);
    }

    @Override // X.C1EGI
    public final boolean LJJIIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LJFF.contains(key);
    }

    @Override // X.C1EGI
    public final C1EGM LJJIIZI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (C1EGM) ((LinkedHashMap) this.LIZIZ).get(key);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderPrefetchService(WeakReference<C1EGP> blenderContext) {
        C2282551EFu c2282551EFuLIZIZ;
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashSet();
        this.LJFF = new LinkedHashSet();
        this.LJI = -1;
        this.LJII = new LinkedHashMap();
        C1EGP c1egp = blenderContext.get();
        if (c1egp != null) {
            c2282551EFuLIZIZ = c1egp.LIZIZ();
        } else {
            c2282551EFuLIZIZ = null;
        }
        this.LJIIJ = c2282551EFuLIZIZ;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(blenderContext, (WeakReference<C1EGP>) 11));
    }

    @Override // X.C1EGI
    public final void LJIJJLI(C1EGV prefetchResult, long j) {
        Intrinsics.checkNotNullParameter(prefetchResult, "prefetchResult");
        BlenderResponse blenderResponse = prefetchResult.LIZJ;
        String str = "";
        if (blenderResponse instanceof BlenderErrorResponse) {
            if (!prefetchResult.LIZIZ) {
                String str2 = prefetchResult.LIZ;
                String str3 = prefetchResult.LIZLLL;
                if (str3 != null) {
                    str = str3;
                }
                this.LJFF.add(str2);
                LJJLIIIJILLIZJL(str2, blenderResponse, String.valueOf(BlenderFetchScene.PREFETCH.getValue()), j, str);
                return;
            }
            return;
        }
        if (!(blenderResponse instanceof BlenderResponse) || !prefetchResult.LIZIZ) {
            return;
        }
        String str4 = prefetchResult.LIZ;
        String str5 = prefetchResult.LIZLLL;
        if (str5 != null) {
            str = str5;
        }
        this.LJ.add(str4);
        this.LJFF.add(str4);
        LJJLIIIJILLIZJL(str4, blenderResponse, String.valueOf(BlenderFetchScene.PREFETCH.getValue()), j, str);
    }

    @Override // X.C1EGI
    public final void LJJIFFI(List prefetchSequence, Map prefetchConfig, List list) {
        Intrinsics.checkNotNullParameter(prefetchConfig, "prefetchConfig");
        Intrinsics.checkNotNullParameter(prefetchSequence, "prefetchSequence");
        this.LIZIZ.putAll(prefetchConfig);
        ((ArrayList) this.LIZJ).addAll(prefetchSequence);
        if (list != null) {
            ((ArrayList) this.LJIIJJI).addAll(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIIJILLIZJL(String prefetchKey, BlenderResponse response, String scene, long j, String apiVersion) {
        String str;
        BlenderLynxLoadPattern blenderLynxLoadPattern;
        BlenderLynxLoadPattern blenderLynxLoadPattern2;
        BlenderLynxLoadPattern blenderLynxLoadPattern3;
        BlenderLynxLoadPattern blenderLynxLoadPattern4;
        BlenderLynxLoadPattern blenderLynxLoadPattern5;
        Intrinsics.checkNotNullParameter(prefetchKey, "prefetchKey");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
        if (((ArrayList) this.LJIIJJI).size() != 0) {
            int iIndexOf = ((ArrayList) this.LJIIJJI).indexOf(prefetchKey);
            if (iIndexOf > this.LJI) {
                this.LJI = iIndexOf;
                Function2<? super List<String>, ? super Map<String, Object>, Unit> function2 = this.LJIIIIZZ;
                if (function2 != null) {
                    function2.invoke(CollectionsKt__CollectionsJVMKt.listOf(prefetchKey), BlenderFetchUtil.LIZ(prefetchKey, response, scene, j, apiVersion));
                    return;
                }
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) BlenderFetchUtil.LIZIZ(prefetchKey, response, scene, j, apiVersion);
        for (Object obj : linkedHashMap.keySet()) {
            Object obj2 = linkedHashMap.get(obj);
            if (obj2 != null) {
                this.LIZLLL.put(obj, obj2);
            }
        }
        C2282551EFu c2282551EFu = this.LJIIJ;
        String str2 = null;
        if (c2282551EFu != null && (blenderLynxLoadPattern5 = c2282551EFu.LJ) != null) {
            str = blenderLynxLoadPattern5.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE.getValue())) {
            String str3 = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[framework][prefetch] prefetch success ");
            sb.append(prefetchKey);
            Logger.LJ(StringBuilderCache.release(sb), "BlenderPrefetchSuccess");
            C2282551EFu c2282551EFu2 = this.LJIIJ;
            if (c2282551EFu2 != null && (blenderLynxLoadPattern4 = c2282551EFu2.LJ) != null && blenderLynxLoadPattern4.LIZIZ()) {
                C1EGO c1ego = (C1EGO) this.LJIIL.getValue();
                if (c1ego != null) {
                    c1ego.LJIJI("batch_update_global_props", "5");
                }
                Function2<? super List<String>, ? super Map<String, Object>, Unit> function22 = this.LJIIIIZZ;
                if (function22 != null) {
                    function22.invoke(CollectionsKt__CollectionsJVMKt.listOf(prefetchKey), this.LIZLLL);
                    return;
                }
                return;
            }
            return;
        }
        C2282551EFu c2282551EFu3 = this.LJIIJ;
        if (c2282551EFu3 != null && (blenderLynxLoadPattern3 = c2282551EFu3.LJ) != null) {
            str2 = blenderLynxLoadPattern3.LIZIZ;
        }
        if (Intrinsics.areEqual(str2, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE.getValue())) {
            String str4 = Logger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[framework][prefetch] prefetch success ");
            sb2.append(prefetchKey);
            Logger.LJ(StringBuilderCache.release(sb2), "BlenderPrefetchSuccess");
            C2282551EFu c2282551EFu4 = this.LJIIJ;
            if (c2282551EFu4 != null && (blenderLynxLoadPattern2 = c2282551EFu4.LJ) != null && blenderLynxLoadPattern2.LIZLLL()) {
                C1EGO c1ego2 = (C1EGO) this.LJIIL.getValue();
                if (c1ego2 != null) {
                    c1ego2.LJIJI("batch_update_global_props", "3");
                }
                Function2<? super List<String>, ? super Map<String, Object>, Unit> function23 = this.LJIIIIZZ;
                if (function23 != null) {
                    function23.invoke(CollectionsKt__CollectionsJVMKt.listOf(prefetchKey), this.LIZLLL);
                    return;
                }
                return;
            }
            return;
        }
        C2282551EFu c2282551EFu5 = this.LJIIJ;
        if (c2282551EFu5 != null && (blenderLynxLoadPattern = c2282551EFu5.LJ) != null && blenderLynxLoadPattern.LIZLLL()) {
            C1EGO c1ego3 = (C1EGO) this.LJIIL.getValue();
            if (c1ego3 != null) {
                c1ego3.LJIJI("batch_update_global_props", ProfileManager.VERSION);
            }
            Function2<? super List<String>, ? super Map<String, Object>, Unit> function24 = this.LJIIIIZZ;
            if (function24 != null) {
                function24.invoke(CollectionsKt___CollectionsKt.toList(this.LJFF), this.LIZLLL);
                return;
            }
            return;
        }
        C1EGO c1ego4 = (C1EGO) this.LJIIL.getValue();
        if (c1ego4 != null) {
            c1ego4.LJIJI("batch_update_global_props", "0");
        }
        Function2<? super List<String>, ? super Map<String, Object>, Unit> function25 = this.LJIIIIZZ;
        if (function25 == null) {
            return;
        }
        function25.invoke(CollectionsKt__CollectionsJVMKt.listOf(prefetchKey), this.LIZLLL);
    }
}
