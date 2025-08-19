package Y;

import X.AnonymousClass0974;
import X.C03WH;
import X.C0ET8;
import X.C0EV2;
import X.C0EWV;
import X.C0EX9;
import X.C0EXK;
import X.C0EXS;
import X.C0F5S;
import X.C0FG8;
import X.C0FGA;
import X.C0FGB;
import X.C1GNV;
import X.C1GNZ;
import X.C1ILX;
import X.C971180bGr;
import X.InterfaceC385230Ewo;
import X.InterfaceC385310Eww;
import X.InterfaceC388150F3q;
import X.InterfaceC390490FCq;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.kmp.aweme.AwemeStructV2;
import com.bytedance.kmp.play_feedback.model.VideoHistoryResp;
import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.kmp.shopping.live.model.AuctionAtmosphere;
import com.bytedance.kmp.shopping.live.model.AuctionInfo;
import com.bytedance.kmp.shopping.live.model.AuctionUser;
import com.bytedance.kmp.shopping.live.model.ECV2AuctionInfo;
import com.bytedance.kmp.shopping.live.model.KMPLiveMarketingMessage;
import com.bytedance.kmp.shopping.live.model.KMPProductRefreshMessage;
import com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler;
import com.coremedia.iso.boxes.UserBox;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random.OpTemporalWiggle;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.random.OpWiggle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* loaded from: classes54.dex */
public class AObjectS176S0300000_8 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS176S0300000_8 aObjectS176S0300000_8, Object DisposableEffect) {
        final AutoCloseable autoCloseable = (AutoCloseable) aObjectS176S0300000_8.l0;
        final AutoCloseable autoCloseable2 = (AutoCloseable) aObjectS176S0300000_8.l1;
        final AutoCloseable autoCloseable3 = (AutoCloseable) aObjectS176S0300000_8.l2;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new InterfaceC385310Eww() { // from class: X.0FA9
            @Override // X.InterfaceC385310Eww
            public final void dispose() throws Exception {
                autoCloseable.close();
                autoCloseable2.close();
                autoCloseable3.close();
            }
        };
    }

    public static final Object invoke$10(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        OpWiggle opWiggle = (OpWiggle) aObjectS176S0300000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS176S0300000_8.l1;
        C0EX9 c0ex9 = (C0EX9) aObjectS176S0300000_8.l2;
        C0EV2 it = (C0EV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return opWiggle.LIZJ(c0et8, c0ex9, it);
    }

    public static final Object invoke$5(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        C0EXK c0exk = (C0EXK) aObjectS176S0300000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS176S0300000_8.l1;
        C0EV2 c0ev2 = (C0EV2) aObjectS176S0300000_8.l2;
        C0EX9 it = (C0EX9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return c0exk.LIZJ(c0et8, it, c0ev2);
    }

    public static final Object invoke$6(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        C0EXS c0exs = (C0EXS) aObjectS176S0300000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS176S0300000_8.l1;
        C0EV2 c0ev2 = (C0EV2) aObjectS176S0300000_8.l2;
        C0EX9 it = (C0EX9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return c0exs.LIZJ.LIZ(c0et8, it, c0ev2);
    }

    public static final Object invoke$7(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        C0EWV c0ewv = (C0EWV) aObjectS176S0300000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS176S0300000_8.l1;
        C0EV2 c0ev2 = (C0EV2) aObjectS176S0300000_8.l2;
        C0EX9 it = (C0EX9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return c0ewv.LIZ(c0et8, it, c0ev2);
    }

    public static final Object invoke$8(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        C0EWV c0ewv = (C0EWV) aObjectS176S0300000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS176S0300000_8.l1;
        C0EV2 c0ev2 = (C0EV2) aObjectS176S0300000_8.l2;
        C0EX9 it = (C0EX9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return c0ewv.LIZ(c0et8, it, c0ev2);
    }

    public static final Object invoke$9(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        OpTemporalWiggle opTemporalWiggle = (OpTemporalWiggle) aObjectS176S0300000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS176S0300000_8.l1;
        C0EX9 c0ex9 = (C0EX9) aObjectS176S0300000_8.l2;
        C0EV2 it = (C0EV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return opTemporalWiggle.LIZJ(c0et8, c0ex9, it);
    }

    public static final Object invoke$1(AObjectS176S0300000_8 aObjectS176S0300000_8, Object DisposableEffect) {
        final C1GNZ c1gnz = (C1GNZ) aObjectS176S0300000_8.l0;
        final C1GNV c1gnv = (C1GNV) aObjectS176S0300000_8.l1;
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS176S0300000_8.l2;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        c1gnz.LIZIZ(new AObjectS299S0100000_8(interfaceC390490FCq, 3));
        c1gnv.LIZIZ(new AObjectS299S0100000_8(interfaceC390490FCq, 4));
        return new InterfaceC385310Eww() { // from class: X.0FCr
            @Override // X.InterfaceC385310Eww
            public final void dispose() throws Exception {
                c1gnv.close();
                c1gnz.close();
            }
        };
    }

    public static final Object invoke$2(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        final AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS176S0300000_8.l0;
        final C1ILX c1ilx = (C1ILX) aObjectS176S0300000_8.l1;
        final Function1 function1 = (Function1) aObjectS176S0300000_8.l2;
        InterfaceC385230Ewo LazyVerticalGrid = (InterfaceC385230Ewo) obj;
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        List<AwemeStructV2> list = ((VideoHistoryResp) anonymousClass0974.getValue()).LIZ;
        Intrinsics.checkNotNull(list);
        LazyVerticalGrid.LIZLLL(list.size(), null, null, AFLambdaS360S0000000_8.get$arr$(44), new ComposableLambdaImpl(-1887538275, new Function4<InterfaceC388150F3q, Integer, C0F5S, Integer, Unit>() { // from class: X.0Ewl
            /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Unit invoke(X.InterfaceC388150F3q r13, java.lang.Integer r14, X.C0F5S r15, java.lang.Integer r16) {
                /*
                    r12 = this;
                    r0 = r16
                    r9 = r15
                    java.lang.Number r14 = (java.lang.Number) r14
                    int r4 = r14.intValue()
                    X.0F5S r9 = (X.C0F5S) r9
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r3 = r0.intValue()
                    java.lang.String r0 = "$this$items"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    r0 = r3 & 48
                    r2 = 32
                    if (r0 != 0) goto L25
                    boolean r0 = r9.LJJIIJ(r4)
                    if (r0 == 0) goto L95
                    r0 = 32
                L24:
                    r3 = r3 | r0
                L25:
                    r1 = r3 & 145(0x91, float:2.03E-43)
                    r0 = 144(0x90, float:2.02E-43)
                    if (r1 != r0) goto L37
                    boolean r0 = r9.LJIIZILJ()
                    if (r0 == 0) goto L37
                    r9.LJIJ()
                L34:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L37:
                    X.1ILX<java.lang.Integer, java.lang.Boolean> r1 = r2
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    java.lang.Object r1 = r1.get(r0)
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    X.0974<com.bytedance.kmp.play_feedback.model.VideoHistoryResp> r0 = r1
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.kmp.play_feedback.model.VideoHistoryResp r0 = (com.bytedance.kmp.play_feedback.model.VideoHistoryResp) r0
                    java.util.List<com.bytedance.kmp.aweme.AwemeStructV2> r0 = r0.LIZ
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Object r7 = r0.get(r4)
                    com.bytedance.kmp.aweme.AwemeStructV2 r7 = (com.bytedance.kmp.aweme.AwemeStructV2) r7
                    r5 = 0
                    r0 = 1873801407(0x6faff0bf, float:1.0890184E29)
                    r9.LJIILJJIL(r0)
                    r0 = r3 & 112(0x70, float:1.57E-43)
                    if (r0 != r2) goto L93
                    r3 = 1
                L66:
                    kotlin.jvm.functions.Function1<java.util.Map<java.lang.Integer, java.lang.Boolean>, kotlin.Unit> r0 = r3
                    boolean r0 = r9.LJIIJJI(r0)
                    r3 = r3 | r0
                    X.1ILX<java.lang.Integer, java.lang.Boolean> r2 = r2
                    kotlin.jvm.functions.Function1<java.util.Map<java.lang.Integer, java.lang.Boolean>, kotlin.Unit> r1 = r3
                    java.lang.Object r8 = r9.LJII()
                    if (r3 != 0) goto L80
                    X.0F5X r0 = X.C0F5S.LIZ
                    r0.getClass()
                    X.0F5Y r0 = X.C0F5X.LIZIZ
                    if (r8 != r0) goto L88
                L80:
                    X.0EZr r8 = new X.0EZr
                    r8.<init>()
                    r9.LJIILIIL(r8)
                L88:
                    kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                    r9.LJJIJIIJI()
                    r10 = 0
                    r11 = 1
                    X.C0F1M.LIZ(r5, r6, r7, r8, r9, r10, r11)
                    goto L34
                L93:
                    r3 = 0
                    goto L66
                L95:
                    r0 = 16
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C385200Ewl.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }, true));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        String str;
        String str2;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Map<String, JsonElement> map;
        Map<String, JsonElement> map2;
        JsonElement jsonElement;
        JsonObject jsonObject;
        JsonElement jsonElement2;
        JsonObject jsonObject2;
        JsonElement jsonElement3;
        ECV2AuctionInfo.ECV2AuctionUserInfo eCV2AuctionUserInfo;
        ECV2AuctionInfo.ECV2AuctionUserInfo eCV2AuctionUserInfo2;
        ECV2AuctionInfo.ECV2AuctionUserInfo eCV2AuctionUserInfo3;
        ECV2AuctionInfo.ECV2AuctionImg eCV2AuctionImg;
        List<String> list;
        C0FGB c0fgb = (C0FGB) aObjectS176S0300000_8.l0;
        AuctionIntentHandler auctionIntentHandler = (AuctionIntentHandler) aObjectS176S0300000_8.l1;
        KMPLiveMarketingMessage kMPLiveMarketingMessage = (KMPLiveMarketingMessage) aObjectS176S0300000_8.l2;
        C0FGB cardData = (C0FGB) obj;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ECV2AuctionInfo eCV2AuctionInfo = kMPLiveMarketingMessage.LIZJ;
        JsonObject jsonObject3 = null;
        if (eCV2AuctionInfo != null && (eCV2AuctionUserInfo3 = eCV2AuctionInfo.LJ) != null && (eCV2AuctionImg = eCV2AuctionUserInfo3.LIZ) != null && (list = eCV2AuctionImg.LIZ) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            str = null;
        }
        linkedHashMap.put("url", JsonElementKt.JsonPrimitive(str));
        ECV2AuctionInfo eCV2AuctionInfo2 = kMPLiveMarketingMessage.LIZJ;
        if (eCV2AuctionInfo2 != null && (eCV2AuctionUserInfo2 = eCV2AuctionInfo2.LJ) != null) {
            str2 = eCV2AuctionUserInfo2.LIZIZ;
        } else {
            str2 = null;
        }
        linkedHashMap.put("user_name", JsonElementKt.JsonPrimitive(str2));
        ECV2AuctionInfo eCV2AuctionInfo3 = kMPLiveMarketingMessage.LIZJ;
        if (eCV2AuctionInfo3 != null && (eCV2AuctionUserInfo = eCV2AuctionInfo3.LJ) != null) {
            lValueOf = Long.valueOf(eCV2AuctionUserInfo.LIZJ);
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("user_id", JsonElementKt.JsonPrimitive(lValueOf));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("type", JsonElementKt.JsonPrimitive((Number) 1));
        ECV2AuctionInfo eCV2AuctionInfo4 = kMPLiveMarketingMessage.LIZJ;
        if (eCV2AuctionInfo4 != null) {
            lValueOf2 = Long.valueOf(eCV2AuctionInfo4.LIZ);
        } else {
            lValueOf2 = null;
        }
        linkedHashMap2.put("auction_price", JsonElementKt.JsonPrimitive(lValueOf2));
        ECV2AuctionInfo eCV2AuctionInfo5 = kMPLiveMarketingMessage.LIZJ;
        if (eCV2AuctionInfo5 != null) {
            lValueOf3 = Long.valueOf(eCV2AuctionInfo5.LJIIIZ);
        } else {
            lValueOf3 = null;
        }
        linkedHashMap2.put("auction_end_time", JsonElementKt.JsonPrimitive(lValueOf3));
        linkedHashMap2.put("user_info", new JsonObject(linkedHashMap));
        Card card = c0fgb.LIZIZ;
        if (card != null && (map2 = card.LIZIZ) != null && (jsonElement = map2.get("client_update")) != null && (jsonObject = JsonElementKt.getJsonObject(jsonElement)) != null && (jsonElement2 = (JsonElement) jsonObject.get((Object) "auction_message")) != null && (jsonObject2 = JsonElementKt.getJsonObject(jsonElement2)) != null && (jsonElement3 = (JsonElement) jsonObject2.get((Object) "new")) != null) {
            jsonObject3 = JsonElementKt.getJsonObject(jsonElement3);
        }
        String strLIZ = C971180bGr.LIZIZ.LIZ();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("current_user_id", JsonElementKt.JsonPrimitive(strLIZ));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put(UserBox.TYPE, JsonElementKt.JsonPrimitive(C03WH.LIZIZ()));
        if (jsonObject3 != null) {
            linkedHashMap4.put("old", jsonObject3);
        }
        Json.Default r3 = Json.Default;
        r3.getSerializersModule();
        linkedHashMap4.put("new", r3.encodeToJsonElement(new LinkedHashMapSerializer(StringSerializer.INSTANCE, JsonElement.Companion.serializer()), linkedHashMap2));
        linkedHashMap3.put("auction_message", new JsonObject(linkedHashMap4));
        Card card2 = cardData.LIZIZ;
        if (card2 != null && (map = card2.LIZIZ) != null) {
            map.put("client_update", new JsonObject(linkedHashMap3));
        }
        auctionIntentHandler.LIZ.LIZ(new C0FGA(cardData, MapsKt__MapsKt.emptyMap()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS176S0300000_8 aObjectS176S0300000_8, Object obj) {
        String str;
        String str2;
        Boolean boolValueOf;
        Long lValueOf;
        Long lValueOf2;
        Map<String, JsonElement> map;
        AuctionAtmosphere auctionAtmosphere;
        Map<String, JsonElement> map2;
        JsonElement jsonElement;
        JsonObject jsonObject;
        JsonElement jsonElement2;
        JsonObject jsonObject2;
        JsonElement jsonElement3;
        AuctionUser auctionUser;
        AuctionUser auctionUser2;
        AuctionUser auctionUser3;
        C0FGB c0fgb = (C0FGB) aObjectS176S0300000_8.l0;
        KMPProductRefreshMessage kMPProductRefreshMessage = (KMPProductRefreshMessage) aObjectS176S0300000_8.l1;
        C0FG8 c0fg8 = (C0FG8) aObjectS176S0300000_8.l2;
        C0FGB cardData = (C0FGB) obj;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        AuctionInfo auctionInfo = kMPProductRefreshMessage.LJII;
        JsonObject jsonObject3 = null;
        if (auctionInfo != null && (auctionUser3 = auctionInfo.LJ) != null) {
            str = auctionUser3.LIZJ;
        } else {
            str = null;
        }
        linkedHashMap2.put("profile", JsonElementKt.JsonPrimitive(str));
        AuctionInfo auctionInfo2 = kMPProductRefreshMessage.LJII;
        if (auctionInfo2 != null && (auctionUser2 = auctionInfo2.LJ) != null) {
            str2 = auctionUser2.LIZIZ;
        } else {
            str2 = null;
        }
        linkedHashMap2.put("name", JsonElementKt.JsonPrimitive(str2));
        AuctionInfo auctionInfo3 = kMPProductRefreshMessage.LJII;
        if (auctionInfo3 != null && (auctionUser = auctionInfo3.LJ) != null) {
            boolValueOf = Boolean.valueOf(auctionUser.LIZ);
        } else {
            boolValueOf = null;
        }
        linkedHashMap2.put("is_self", JsonElementKt.JsonPrimitive(boolValueOf));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("type", JsonElementKt.JsonPrimitive((Number) 1));
        AuctionInfo auctionInfo4 = kMPProductRefreshMessage.LJII;
        if (auctionInfo4 != null) {
            lValueOf = Long.valueOf(auctionInfo4.LIZ);
        } else {
            lValueOf = null;
        }
        linkedHashMap3.put("auction_price", JsonElementKt.JsonPrimitive(lValueOf));
        AuctionInfo auctionInfo5 = kMPProductRefreshMessage.LJII;
        if (auctionInfo5 != null) {
            lValueOf2 = Long.valueOf(auctionInfo5.LIZLLL);
        } else {
            lValueOf2 = null;
        }
        linkedHashMap3.put("auction_end_time", JsonElementKt.JsonPrimitive(lValueOf2));
        linkedHashMap3.put("user_info", new JsonObject(linkedHashMap2));
        Card card = c0fgb.LIZIZ;
        if (card != null && (map2 = card.LIZIZ) != null && (jsonElement = map2.get("client_update")) != null && (jsonObject = JsonElementKt.getJsonObject(jsonElement)) != null && (jsonElement2 = (JsonElement) jsonObject.get((Object) "auction_message")) != null && (jsonObject2 = JsonElementKt.getJsonObject(jsonElement2)) != null && (jsonElement3 = (JsonElement) jsonObject2.get((Object) "new")) != null) {
            jsonObject3 = JsonElementKt.getJsonObject(jsonElement3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put(UserBox.TYPE, JsonElementKt.JsonPrimitive(C03WH.LIZIZ()));
        if (jsonObject3 != null) {
            linkedHashMap4.put("old", jsonObject3);
        }
        Json.Default r6 = Json.Default;
        r6.getSerializersModule();
        linkedHashMap4.put("new", r6.encodeToJsonElement(new LinkedHashMapSerializer(StringSerializer.INSTANCE, JsonElement.Companion.serializer()), linkedHashMap3));
        linkedHashMap.put("auction_message", new JsonObject(linkedHashMap4));
        AuctionInfo auctionInfo6 = kMPProductRefreshMessage.LJII;
        if (auctionInfo6 != null && (auctionAtmosphere = auctionInfo6.LIZJ) != null) {
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            r6.getSerializersModule();
            linkedHashMap5.put("model", r6.encodeToJsonElement(AuctionAtmosphere.Companion.serializer(), auctionAtmosphere));
            linkedHashMap.put("hot_atmosphere_message", new JsonObject(linkedHashMap5));
        }
        Card card2 = cardData.LIZIZ;
        if (card2 != null && (map = card2.LIZIZ) != null) {
            map.put("client_update", new JsonObject(linkedHashMap));
        }
        c0fg8.LIZ.LIZ(new C0FGA(cardData, MapsKt__MapsKt.emptyMap()));
        return Unit.INSTANCE;
    }

    public AObjectS176S0300000_8(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
