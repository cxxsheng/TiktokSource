package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$3 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$3(Object obj) {
        super(1, obj, C0PBI.class, "createMusicPlayer", "createMusicPlayer(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(final JsonObject jsonObject) {
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject2 = new JsonObject();
        C0PAM.LIZ("KtvJsbHandler", "createMusicPlayer");
        C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
        if (c0pbjLIZIZ != null) {
            c0pbjLIZIZ.release();
        }
        c0pbi.LIZ.LJII();
        RxUtilKt.LIZIZ(Single.create(new SingleOnSubscribe() { // from class: X.0BjP
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<KtvMusic> observer) {
                JsonElement jsonElement;
                JsonObject asJsonObject;
                Object objFromJson;
                Intrinsics.checkNotNullParameter(observer, "observer");
                JsonObject jsonObject3 = jsonObject;
                if (jsonObject3 != null && (jsonElement = jsonObject3.get("music")) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (objFromJson = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) asJsonObject, (Class<Object>) KtvMusic.class)) != null) {
                    observer.onSuccess(objFromJson);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(jsonObject, c0pbi, 94), 218), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(201), 218)), c0pbi.LIZLLL);
        return jsonObject2;
    }
}
