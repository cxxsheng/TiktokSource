package com.bytedance.android.live.network;

import android.os.SystemClock;
import com.bytedance.android.live.network.annotation.MonitorTimeCost;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.scene.Scene;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes21.dex */
public final class MonitorTimeCostRequestConverterFactory extends Converter.Factory {
    public final Converter.Factory LIZ;

    public MonitorTimeCostRequestConverterFactory(Converter.Factory originalConverterFactory) {
        Intrinsics.checkNotNullParameter(originalConverterFactory, "originalConverterFactory");
        this.LIZ = originalConverterFactory;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, Header> headerConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.headerConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, Object> objectConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.objectConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, String> stringConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.LIZ.stringConverter(type, annotationArr, retrofit);
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(annotations), AFLambdaS377S0000000_19.get$arr$(50));
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        MonitorTimeCost monitorTimeCost = (MonitorTimeCost) SequencesKt___SequencesKt.firstOrNull(sequenceFilter);
        if (monitorTimeCost == null) {
            return this.LIZ.responseBodyConverter(type, annotations, retrofit);
        }
        final String strKey = monitorTimeCost.key();
        final Converter<TypedInput, ?> converterResponseBodyConverter = this.LIZ.responseBodyConverter(type, annotations, retrofit);
        return new Converter() { // from class: X.12La
            @Override // com.bytedance.retrofit2.Converter
            public final Object convert(Object typedInput) {
                Object objConvert;
                Intrinsics.checkNotNullParameter(typedInput, "typedInput");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    Converter<TypedInput, ?> converter = converterResponseBodyConverter;
                    if (converter != null) {
                        objConvert = converter.convert(typedInput);
                    } else {
                        objConvert = null;
                    }
                    if (Intrinsics.areEqual(strKey, "enterRoom")) {
                        RxBus.LIZJ().LIZ(new C1127304Mi(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                    C2359291HGy.LIZLLL().sendLog("network_request_parsing_time_cost", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, strKey), TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime))), new Object[0]);
                    return objConvert;
                } catch (Throwable th) {
                    if (Intrinsics.areEqual(strKey, "enterRoom")) {
                        RxBus.LIZJ().LIZ(new C1127304Mi(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                    C2359291HGy.LIZLLL().sendLog("network_request_parsing_time_cost", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, strKey), TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime))), new Object[0]);
                    throw th;
                }
            }
        };
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return this.LIZ.requestBodyConverter(type, annotationArr, annotationArr2, retrofit);
    }
}
