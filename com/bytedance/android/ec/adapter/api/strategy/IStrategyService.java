package com.bytedance.android.ec.adapter.api.strategy;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IStrategyService {
    <T> LiveData<T> getDecision(String str, T t2);

    <T> void getDecision(String str, LifecycleOwner lifecycleOwner, T t2, Function1<? super T, Unit> function1, Function0<Unit> function0);

    <T> void getDecision(String str, T t2, Function1<? super T, Unit> function1, Function0<Unit> function0);

    <T> T getFeature(String str, T t2);

    <T> boolean putFeature(String str, T t2, FeatureType featureType);
}
