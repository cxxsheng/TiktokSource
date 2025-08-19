package com.bytedance.android.live.profit.livepet.container;

import X.C02PC;
import X.C07VH;
import X.C21064317Ok;
import X.C21064617On;
import X.C21065417Ov;
import X.C21065817Oz;
import X.C21223317um;
import X.CallableC21064517Om;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.livepet.instance.LivePetInstance;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.android.livesdk.message.model.IPetMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class LivePetInstanceLoader implements C07VH {
    public final LivePetMessageDispatcher a;
    public final LivePetContainerWidget b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        C21064317Ok<IPetEffectInfo> c21064317Ok = this.a.d;
        c21064317Ok.getClass();
        Observable observableDefer = Observable.defer(new CallableC21064517Om(false, c21064317Ok));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        RxUtilKt.LIZIZ(observableDefer.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 153), 116)), this.c);
    }

    public final void LIZ(IPetEffectInfo iPetEffectInfo) {
        long petType = ((IPetMeta) GsonProtectorUtils.fromJson(GsonHelper.get(), iPetEffectInfo.getPetMeta(), IPetMeta.class)).getPetType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process effect, petType = ");
        sb.append(petType);
        C21223317um.LIZ("LivePet/InstanceLoader", StringBuilderCache.release(sb));
        C21065817Oz c21065817OzLIZJ = C21064617On.LIZ.LIZJ(petType);
        if (c21065817OzLIZJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pet config for <type: ");
            sb2.append(petType);
            sb2.append("> not found");
            C21223317um.LJ("LivePet/InstanceLoader", StringBuilderCache.release(sb2), null);
            return;
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = c21065817OzLIZJ.LIZ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, "\n", null, null, 0, null, (LivePetInstanceLoader$processMessage$1) new Function1<Map.Entry<String, JsonElement>, CharSequence>() { // from class: com.bytedance.android.live.profit.livepet.container.LivePetInstanceLoader$processMessage$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, JsonElement> entry) {
                Map.Entry<String, JsonElement> entry2 = entry;
                Intrinsics.checkNotNull(entry2);
                String key = entry2.getKey();
                JsonElement value = entry2.getValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(key);
                sb3.append(" = ");
                sb3.append(value);
                return StringBuilderCache.release(sb3);
            }
        }, 30, null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pet config for <type: ");
        sb3.append(petType);
        sb3.append(">:\n");
        sb3.append(strJoinToString$default);
        C21223317um.LIZ("LivePet/InstanceLoader", StringBuilderCache.release(sb3));
        C02PC c02pc = c21065817OzLIZJ.LIZIZ;
        KProperty<?>[] kPropertyArr = C21065817Oz.LIZJ;
        String str = (String) c02pc.LIZ(c21065817OzLIZJ, kPropertyArr[0]);
        if (str == null || str.length() == 0) {
            C21223317um.LJ("LivePet/InstanceLoader", "pet scheme is empty", null);
        }
        String str2 = (String) c21065817OzLIZJ.LIZIZ.LIZ(c21065817OzLIZJ, kPropertyArr[0]);
        if (str2 == null) {
            return;
        }
        C21065417Ov c21065417Ov = new C21065417Ov(petType, str2, false);
        LivePetInstance livePetInstance = this.b.d;
        if (livePetInstance != null) {
            C21065417Ov c21065417Ov2 = livePetInstance.LIZIZ;
            if (!c21065417Ov2.LIZJ && !Intrinsics.areEqual(c21065417Ov2.LIZIZ, str2)) {
                C21223317um.LIZ("LivePet/InstanceLoader", "current instance is not compatible, unloading");
                this.b.Kg();
            } else {
                C21223317um.LIZ("LivePet/InstanceLoader", "current instance is compatible and will be reused");
                return;
            }
        }
        this.b.Jg(c21065417Ov);
    }

    public LivePetInstanceLoader(LivePetMessageDispatcher messageDispatcher, LivePetContainerWidget widget) {
        Intrinsics.checkNotNullParameter(messageDispatcher, "messageDispatcher");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a = messageDispatcher;
        this.b = widget;
        this.c = new CompositeDisposable();
    }
}
