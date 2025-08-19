package com.bytedance.android.annie.api.data.subscribe;

import X.C04WH;
import X.InterfaceC1428420nAL;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.google.gson.JsonElement;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseDataObsProvider<T> implements InterfaceC1428420nAL<T> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(0));

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ JsonElement LIZ(String str) {
        return IDataProvider.CC.$default$getValueByKey(this, str);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
        return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
        return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ IDataProvider LJFF() {
        return IDataProvider.CC.$default$toFrozenState(this);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ char LJI() {
        return IDataProvider.CC.$default$split(this);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
        return IDataProvider.CC.$default$getValueByKey(this, str, str2);
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public abstract /* synthetic */ String key();

    public final void LJII(T t2) {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subject>(...)");
        ((PublishSubject) value).onNext(new C04WH(t2));
    }

    @Override // X.InterfaceC1428420nAL
    public Pair<String, Observable<JsonElement>> LJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strKey = key();
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subject>(...)");
        return new Pair<>(strKey, ((Observable) value).map(new AFunctionS463S0100000_30(this, 3)).subscribeOn(Schedulers.io()));
    }
}
