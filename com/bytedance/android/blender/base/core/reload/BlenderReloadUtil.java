package com.bytedance.android.blender.base.core.reload;

import X.AnonymousClass0239;
import X.AnonymousClass0293;
import X.C0CZU;
import X.C1EGI;
import X.C1EGM;
import X.C1EGN;
import X.C1EGP;
import X.C1EGS;
import X.C1EGT;
import X.C1EGU;
import X.InterfaceC2181341AIn;
import com.bytedance.android.blender.base.core.ability.BlenderFetchScene;
import com.bytedance.android.blender.base.core.util.BlenderFetchUtil;
import com.bytedance.android.ec.model.BlenderResponse;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S0601000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class BlenderReloadUtil {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static Pair LJFF(JSONObject jSONObject, C1EGP c1egp) {
        JSONObject jSONObject2;
        JSONObject queryItems;
        AnonymousClass0293 anonymousClass0293 = (AnonymousClass0293) c1egp.getService(AnonymousClass0293.class);
        C1EGU c1egu = (C1EGU) c1egp.getService(C1EGU.class);
        if (c1egu == null || (jSONObject2 = c1egu.LJJJ()) == null) {
            jSONObject2 = new JSONObject();
        }
        Regex regex = BlenderFetchUtil.LIZ;
        if (anonymousClass0293 != null) {
            queryItems = anonymousClass0293.getQueryItems();
        } else {
            queryItems = null;
        }
        return BlenderFetchUtil.LIZJ(jSONObject, queryItems, jSONObject2);
    }

    public static Observable LIZLLL(C1EGT c1egt, C1EGP c1egp) {
        C1EGM c1egmLJJIIZI;
        final C1EGM c1egm;
        Set<String> setKeySet;
        Set<String> setKeySet2;
        InterfaceC2181341AIn interfaceC2181341AInLIZIZ;
        final String str = c1egt.LIZ;
        C1EGI c1egi = (C1EGI) c1egp.getService(C1EGI.class);
        Map mapLIZIZ = null;
        if (c1egi != null) {
            c1egmLJJIIZI = c1egi.LJJIIZI(str);
        } else {
            c1egmLJJIIZI = null;
        }
        C1EGS c1egsLJI = c1egp.LJI();
        if (c1egsLJI != null && (interfaceC2181341AInLIZIZ = c1egsLJI.LIZIZ()) != null) {
            mapLIZIZ = interfaceC2181341AInLIZIZ.LIZIZ(BlenderFetchScene.RELOAD, str);
        }
        C0CZU c0czu = c1egt.LIZJ;
        Pair pairLJFF = LJFF(c0czu.LIZIZ, c1egp);
        Pair pairLJFF2 = LJFF(c0czu.LIZ, c1egp);
        List list = (List) pairLJFF2.getSecond();
        List list2 = (List) pairLJFF.getSecond();
        Map map = (Map) pairLJFF2.getFirst();
        Map map2 = (Map) pairLJFF.getFirst();
        if (c1egmLJJIIZI != null) {
            String str2 = c1egmLJJIIZI.LIZIZ;
            String str3 = c1egmLJJIIZI.LIZJ;
            String str4 = c1egmLJJIIZI.LIZLLL;
            Map<String, String> map3 = c1egmLJJIIZI.LJFF;
            Map<String, Object> map4 = c1egmLJJIIZI.LJII;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            Map<String, String> map5 = c1egmLJJIIZI.LJ;
            if (map5 != null && (setKeySet2 = map5.keySet()) != null) {
                for (String str5 : setKeySet2) {
                    if (linkedHashMap.get(str5) == null) {
                        linkedHashMap.put(str5, LIZIZ(str5, map, c1egmLJJIIZI.LJ, mapLIZIZ));
                    }
                }
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashMap.remove(it.next());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (map2 != null) {
                linkedHashMap2.putAll(map2);
            }
            Map<String, String> map6 = c1egmLJJIIZI.LJI;
            if (map6 != null && (setKeySet = map6.keySet()) != null) {
                for (String str6 : setKeySet) {
                    if (linkedHashMap2.get(str6) == null) {
                        linkedHashMap2.put(str6, LIZIZ(str6, map2, c1egmLJJIIZI.LJI, mapLIZIZ));
                    }
                }
            }
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    linkedHashMap2.remove(it2.next());
                }
            }
            c1egm = new C1EGM(str2, str3, str4, linkedHashMap, map3, linkedHashMap2, map4, 128);
        } else {
            c1egm = new C1EGM("", (String) null, (String) null, (Map) null, (Map) null, (Map) null, (Map) null, 254);
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.blender.base.core.reload.BlenderReloadUtil$handleReload$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Pair<String, BlenderResponse>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C1EGN c1egn = C1EGN.LIZ;
                C1EGM c1egm2 = c1egm;
                c1egn.getClass();
                Observable observableLIZIZ = C1EGN.LIZIZ(c1egm2);
                final String str7 = str;
                observableLIZIZ.subscribe(new AnonymousClass0239(new Function1<BlenderResponse, Unit>() { // from class: com.bytedance.android.blender.base.core.reload.BlenderReloadUtil$handleReload$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BlenderResponse blenderResponse) {
                        emitter.onNext(new Pair<>(str7, blenderResponse));
                        emitter.onComplete();
                        return Unit.INSTANCE;
                    }
                }), new AnonymousClass0239(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.blender.base.core.reload.BlenderReloadUtil$handleReload$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        ObservableEmitter<Pair<String, BlenderResponse>> observableEmitter = emitter;
                        if (th2 == null) {
                            th2 = new Throwable("");
                        }
                        observableEmitter.onError(th2);
                        return Unit.INSTANCE;
                    }
                }));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e A[PHI: r0
      0x003e: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v13 java.lang.String) binds: [B:22:0x0039, B:18:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r2, java.util.Map r3, java.util.Map r4, java.util.Map r5) {
        /*
            r0 = 0
            if (r3 == 0) goto L9
            java.lang.Object r0 = r3.get(r2)
            java.lang.String r0 = (java.lang.String) r0
        L9:
            if (r0 == 0) goto L3c
            int r0 = r0.length()
            if (r0 == 0) goto L3c
            r0 = 0
        L12:
            java.lang.String r1 = ""
            if (r0 == 0) goto L3f
            if (r5 == 0) goto L31
            java.lang.Object r0 = r5.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 == 0) goto L31
            if (r5 == 0) goto L30
            java.lang.Object r0 = r5.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L3e
        L30:
            return r1
        L31:
            if (r4 == 0) goto L30
            java.lang.Object r0 = r4.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L3e
            return r1
        L3c:
            r0 = 1
            goto L12
        L3e:
            return r0
        L3f:
            if (r3 == 0) goto L4a
            java.lang.Object r0 = r3.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L4a
            return r0
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LIZIZ(java.lang.String, java.util.Map, java.util.Map, java.util.Map):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a A[PHI: r2
      0x001a: PHI (r2v3 boolean) = (r2v0 boolean), (r2v4 boolean) binds: [B:5:0x000f, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[PHI: r2
      0x0026: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean), (r2v3 boolean), (r2v4 boolean) binds: [B:3:0x0009, B:11:0x0020, B:13:0x0024, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(kotlin.Pair r5, java.lang.Throwable r6, X.C1EGT r7, X.C1EGP r8) {
        /*
            java.lang.Class<X.1EGI> r0 = X.C1EGI.class
            java.lang.Object r1 = r8.getService(r0)
            X.1EGI r1 = (X.C1EGI) r1
            r2 = 0
            if (r1 == 0) goto L26
            java.util.List r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L1a
            int r0 = r0.size()
            if (r0 <= 0) goto L18
            r2 = 1
        L18:
            if (r1 == 0) goto L26
        L1a:
            java.lang.String r0 = r7.LIZ
            X.1EGM r0 = r1.LJJIIZI(r0)
            if (r0 == 0) goto L26
            java.lang.String r8 = r0.LJIIIIZZ
            if (r8 != 0) goto L28
        L26:
            java.lang.String r8 = ""
        L28:
            if (r5 == 0) goto L5e
            java.lang.Object r3 = r5.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r5.getSecond()
            com.bytedance.android.ec.model.BlenderResponse r4 = (com.bytedance.android.ec.model.BlenderResponse) r4
            if (r2 == 0) goto L4b
            kotlin.text.Regex r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZ
            com.bytedance.android.blender.base.core.ability.BlenderFetchScene r0 = com.bytedance.android.blender.base.core.ability.BlenderFetchScene.RELOAD
            int r0 = r0.getValue()
            java.lang.String r5 = java.lang.String.valueOf(r0)
            long r6 = com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LIZ
            java.util.Map r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZ(r3, r4, r5, r6, r8)
            return r0
        L4b:
            kotlin.text.Regex r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZ
            com.bytedance.android.blender.base.core.ability.BlenderFetchScene r0 = com.bytedance.android.blender.base.core.ability.BlenderFetchScene.RELOAD
            int r0 = r0.getValue()
            java.lang.String r5 = java.lang.String.valueOf(r0)
            long r6 = com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LIZ
            java.util.Map r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZIZ(r3, r4, r5, r6, r8)
            return r0
        L5e:
            if (r6 == 0) goto L92
            com.bytedance.android.ec.model.BlenderErrorResponse r4 = new com.bytedance.android.ec.model.BlenderErrorResponse
            java.lang.String r1 = r6.getMessage()
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.<init>(r0, r1)
            if (r2 == 0) goto L81
            kotlin.text.Regex r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZ
            java.lang.String r3 = r7.LIZ
            int r0 = r7.LIZIZ
            java.lang.String r5 = java.lang.String.valueOf(r0)
            long r6 = com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LIZ
            java.util.Map r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZ(r3, r4, r5, r6, r8)
            return r0
        L81:
            kotlin.text.Regex r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZ
            java.lang.String r3 = r7.LIZ
            int r0 = r7.LIZIZ
            java.lang.String r5 = java.lang.String.valueOf(r0)
            long r6 = com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LIZ
            java.util.Map r0 = com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZIZ(r3, r4, r5, r6, r8)
            return r0
        L92:
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LIZ(kotlin.Pair, java.lang.Throwable, X.1EGT, X.1EGP):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.util.Map r20, X.C1EGP r21, kotlin.jvm.functions.Function1 r22, kotlin.jvm.functions.Function1 r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.reload.BlenderReloadUtil.LJ(java.util.Map, X.1EGP, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public static void LIZJ(int i, List list, C1EGP c1egp, Function1 function1, Function1 function12, Map map) {
        if (i >= list.size()) {
            return;
        }
        C1EGT c1egt = (C1EGT) list.get(i);
        if (c1egt != null && c1egt.LIZ.length() != 0) {
            LIZLLL(c1egt, c1egp).subscribe(new AnonymousClass0239(new ALambdaS3S0601000_49(c1egt, c1egp, function1, i, list, function12, map, 0)), new AnonymousClass0239(new ALambdaS3S0601000_49(c1egt, c1egp, function1, i, list, function12, map, 1)));
        } else {
            LIZ = 0L;
        }
    }
}
