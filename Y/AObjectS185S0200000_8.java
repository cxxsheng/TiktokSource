package Y;

import X.AnonymousClass0974;
import X.C0F9A;
import X.C0FG8;
import X.C0FGA;
import X.C0FGB;
import X.C0FGR;
import X.C1ILX;
import X.C408301ba;
import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.kmp.shopping.live.model.AuctionAtmosphere;
import com.bytedance.kmp.shopping.live.model.ECHotAtmosphere;
import com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage;
import com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler;
import com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler$handleIntent$2$1;
import com.bytedance.kmp.shopping.live.pop_card.intent.LiveIntentHandler;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* loaded from: classes54.dex */
public class AObjectS185S0200000_8 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$2(AObjectS185S0200000_8 aObjectS185S0200000_8, Object obj) {
        return AuctionIntentHandler$handleIntent$2$1.lambda$semisugar$invokeSuspend$lambda$0$0((AuctionIntentHandler) aObjectS185S0200000_8.l0, (Map) aObjectS185S0200000_8.l1, (C0FGB) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS185S0200000_8 aObjectS185S0200000_8, Object it) {
        Function1 function1 = (Function1) aObjectS185S0200000_8.l0;
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS185S0200000_8.l1;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        anonymousClass0974.setValue(-1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS185S0200000_8 aObjectS185S0200000_8, Object obj) {
        Subcategory subcategory = (Subcategory) aObjectS185S0200000_8.l0;
        Lazy lazy = (Lazy) aObjectS185S0200000_8.l1;
        ((C0F9A) lazy.getValue()).cl1(subcategory.LIZ, ((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS185S0200000_8 aObjectS185S0200000_8, Object obj) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS185S0200000_8.l0;
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS185S0200000_8.l1;
        Map newSelectedItems = (Map) obj;
        Intrinsics.checkNotNullParameter(newSelectedItems, "newSelectedItems");
        ((C1ILX) objectRef.element).clear();
        ((C1ILX) objectRef.element).putAll(newSelectedItems);
        anonymousClass0974.setValue(Boolean.valueOf(C408301ba.LIZ((Map) objectRef.element)));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS185S0200000_8 aObjectS185S0200000_8, Object obj) {
        Map<String, JsonElement> map;
        C0FG8 c0fg8 = (C0FG8) aObjectS185S0200000_8.l0;
        KMPProductRefreshMessage kMPProductRefreshMessage = (KMPProductRefreshMessage) aObjectS185S0200000_8.l1;
        C0FGB cardData = (C0FGB) obj;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Json.Default r2 = Json.Default;
        AuctionAtmosphere auctionAtmosphere = kMPProductRefreshMessage.LJIIIIZZ;
        r2.getSerializersModule();
        linkedHashMap2.put("model", r2.encodeToJsonElement(BuiltinSerializersKt.getNullable(AuctionAtmosphere.Companion.serializer()), auctionAtmosphere));
        linkedHashMap.put("hot_atmosphere_message", new JsonObject(linkedHashMap2));
        Card card = cardData.LIZIZ;
        if (card != null && (map = card.LIZIZ) != null) {
            map.put("client_update", new JsonObject(linkedHashMap));
        }
        c0fg8.LIZ.LIZ(new C0FGA(cardData, MapsKt__MapsKt.emptyMap()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS185S0200000_8 aObjectS185S0200000_8, Object obj) {
        Map<String, JsonElement> map;
        JsonObject jsonObject;
        LiveIntentHandler liveIntentHandler = (LiveIntentHandler) aObjectS185S0200000_8.l0;
        ECHotAtmosphere eCHotAtmosphere = (ECHotAtmosphere) aObjectS185S0200000_8.l1;
        C0FGB cardData = (C0FGB) obj;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        linkedHashMap2.put("model", r1.encodeToJsonElement(ECHotAtmosphere.Companion.serializer(), eCHotAtmosphere));
        linkedHashMap.put("hot_atmosphere_message", new JsonObject(linkedHashMap2));
        Card card = cardData.LIZIZ;
        if (card != null && (map = card.LIZIZ) != null) {
            JsonElement jsonElement = map.get("client_update");
            if (jsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) jsonElement;
            } else {
                jsonObject = null;
            }
            map.put("client_update", new JsonObject(MapsKt__MapsKt.plus(C0FGR.LIZ(jsonObject), linkedHashMap)));
        }
        liveIntentHandler.LIZ.LIZ(new C0FGA(cardData, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hot_atmosphere", eCHotAtmosphere))));
        return Unit.INSTANCE;
    }

    public AObjectS185S0200000_8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
