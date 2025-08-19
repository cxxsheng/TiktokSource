package com.bytedance.android.blender.base.core.util;

import X.C5726024z;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes.dex */
public final class BlenderFetchUtil {
    public static final Regex LIZ = new Regex(".*\\[(\\d+)].*");
    public static final Regex LIZIZ = new Regex(".*\\[\"([^\"]+)\"].*");

    /* JADX WARN: Removed duplicated region for block: B:114:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0030 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZJ(org.json.JSONObject r28, org.json.JSONObject r29, org.json.JSONObject r30) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.util.BlenderFetchUtil.LIZJ(org.json.JSONObject, org.json.JSONObject, org.json.JSONObject):kotlin.Pair");
    }

    public static void LIZLLL(Function1 requestHandler, List requestList, Function1 onFetchStart, final Function4 onFetchEnd) {
        Intrinsics.checkNotNullParameter(requestHandler, "requestHandler");
        Intrinsics.checkNotNullParameter(requestList, "requestList");
        Intrinsics.checkNotNullParameter(onFetchStart, "onFetchStart");
        Intrinsics.checkNotNullParameter(onFetchEnd, "onFetchEnd");
        for (final Object obj : requestList) {
            onFetchStart.invoke(obj);
            Observable observable = (Observable) requestHandler.invoke(obj);
            final Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.bytedance.android.blender.base.core.util.BlenderFetchUtil$simultaneousFetch$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj2) {
                    onFetchEnd.invoke(Boolean.TRUE, obj2, null, obj);
                    return Unit.INSTANCE;
                }
            };
            Consumer consumer = new Consumer(function1) { // from class: X.024y
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj2) {
                    this.a.invoke(obj2);
                }
            };
            final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.bytedance.android.blender.base.core.util.BlenderFetchUtil$simultaneousFetch$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    onFetchEnd.invoke(Boolean.FALSE, null, th, obj);
                    return Unit.INSTANCE;
                }
            };
            observable.subscribe(consumer, new Consumer(function12) { // from class: X.024y
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj2) {
                    this.a.invoke(obj2);
                }
            });
        }
    }

    public static Map LIZ(String key, BlenderResponse response, String scene, long j, String apiVersion) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("api_response", new C5726024z(response, key, Long.valueOf(j), scene, apiVersion)));
    }

    public static Map LIZIZ(String key, BlenderResponse response, String scene, long j, String apiVersion) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blender_api_response_");
        sb.append(key);
        linkedHashMap.put(StringBuilderCache.release(sb), response);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("blender_api_response_updatetime_");
        sb2.append(key);
        linkedHashMap.put(StringBuilderCache.release(sb2), Long.valueOf(j));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("blender_api_response_scene_");
        sb3.append(key);
        linkedHashMap.put(StringBuilderCache.release(sb3), scene);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("blender_api_version_");
        sb4.append(key);
        linkedHashMap.put(StringBuilderCache.release(sb4), apiVersion);
        return linkedHashMap;
    }
}
