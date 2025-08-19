package X;

import com.bytedance.kmp.aweme.BookingEntrance;
import com.bytedance.kmp.aweme.CardButton;
import com.bytedance.kmp.aweme.DeliveryInformation;
import com.bytedance.kmp.aweme.LoadMoreButtonConfig;
import com.bytedance.kmp.aweme.MallPoiInfo;
import com.bytedance.kmp.aweme.MerchantTaskInfo;
import com.bytedance.kmp.aweme.PoiContentTabStruct;
import com.bytedance.kmp.aweme.PoiDebugInfo;
import com.bytedance.kmp.aweme.PoiPatchInfo;
import com.bytedance.kmp.aweme.PoiRankStruct;
import com.bytedance.kmp.aweme.PoiRegisterEntrance;
import com.bytedance.kmp.aweme.RawMapStruct;
import com.bytedance.kmp.aweme.RecommendPoiGroupInfo;
import com.bytedance.kmp.aweme.RecommendReasonInfo;
import com.bytedance.kmp.aweme.RichTextStruct;
import com.bytedance.kmp.aweme.SearchAdCoupon;
import com.bytedance.kmp.aweme.SearchLifeBanner;
import com.bytedance.kmp.aweme.SearchLifeBannerForPoi;
import com.bytedance.kmp.aweme.SearchLifeServiceCoverConfig;
import com.bytedance.kmp.aweme.SearchPoiComponentStruct;
import com.bytedance.kmp.aweme.SearchPoiConfig;
import com.bytedance.kmp.aweme.SearchPoiCouponConfig;
import com.bytedance.kmp.aweme.SearchPoiExtra;
import com.bytedance.kmp.aweme.SearchPoiHighLightReview;
import com.bytedance.kmp.aweme.SearchPoiHonorTagStruct;
import com.bytedance.kmp.aweme.SearchPoiLiveInfo;
import com.bytedance.kmp.aweme.SearchPoiScoreInfo;
import com.bytedance.kmp.aweme.SearchPoiTab;
import com.bytedance.kmp.aweme.SearchPoiTagWithCnt;
import com.bytedance.kmp.aweme.SearchPoiVideoStruct;
import com.bytedance.kmp.aweme.SearchSpuData;
import com.bytedance.kmp.aweme.TalentTaskInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.1IsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401001IsB implements KSerializer<SearchPoiExtra> {
    public static final C2401001IsB LIZ = new C2401001IsB();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("SearchPoiExtraJsonSerializer", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, SearchPoiExtra newObj) {
        JsonPrimitive jsonPrimitive;
        String content;
        JsonPrimitive jsonPrimitive2;
        String content2;
        JsonPrimitive jsonPrimitive3;
        String content3;
        JsonPrimitive jsonPrimitive4;
        String content4;
        JsonPrimitive jsonPrimitive5;
        String content5;
        JsonPrimitive jsonPrimitive6;
        String content6;
        JsonPrimitive jsonPrimitive7;
        String content7;
        JsonPrimitive jsonPrimitive8;
        String content8;
        JsonPrimitive jsonPrimitive9;
        String content9;
        JsonPrimitive jsonPrimitive10;
        String content10;
        JsonPrimitive jsonPrimitive11;
        String content11;
        JsonPrimitive jsonPrimitive12;
        String content12;
        JsonPrimitive jsonPrimitive13;
        String content13;
        JsonPrimitive jsonPrimitive14;
        String content14;
        JsonPrimitive jsonPrimitive15;
        String content15;
        JsonPrimitive jsonPrimitive16;
        String content16;
        JsonPrimitive jsonPrimitive17;
        String content17;
        JsonPrimitive jsonPrimitive18;
        String content18;
        JsonPrimitive jsonPrimitive19;
        String content19;
        JsonPrimitive jsonPrimitive20;
        String content20;
        JsonPrimitive jsonPrimitive21;
        String content21;
        JsonPrimitive jsonPrimitive22;
        String content22;
        JsonPrimitive jsonPrimitive23;
        String content23;
        JsonPrimitive jsonPrimitive24;
        String content24;
        JsonPrimitive jsonPrimitive25;
        String content25;
        JsonPrimitive jsonPrimitive26;
        String content26;
        JsonPrimitive jsonPrimitive27;
        String content27;
        JsonPrimitive jsonPrimitive28;
        String content28;
        JsonPrimitive jsonPrimitive29;
        String content29;
        JsonPrimitive jsonPrimitive30;
        String content30;
        JsonPrimitive jsonPrimitive31;
        String content31;
        JsonPrimitive jsonPrimitive32;
        String content32;
        JsonPrimitive jsonPrimitive33;
        String content33;
        JsonPrimitive jsonPrimitive34;
        String content34;
        JsonPrimitive jsonPrimitive35;
        String content35;
        JsonPrimitive jsonPrimitive36;
        String content36;
        JsonPrimitive jsonPrimitive37;
        String content37;
        JsonPrimitive jsonPrimitive38;
        String content38;
        JsonPrimitive jsonPrimitive39;
        String content39;
        JsonPrimitive jsonPrimitive40;
        String content40;
        JsonPrimitive jsonPrimitive41;
        String content41;
        JsonPrimitive jsonPrimitive42;
        String content42;
        JsonPrimitive jsonPrimitive43;
        String content43;
        JsonPrimitive jsonPrimitive44;
        String content44;
        JsonPrimitive jsonPrimitive45;
        String content45;
        JsonPrimitive jsonPrimitive46;
        String content46;
        JsonPrimitive jsonPrimitive47;
        String content47;
        JsonPrimitive jsonPrimitive48;
        String content48;
        JsonPrimitive jsonPrimitive49;
        String content49;
        JsonPrimitive jsonPrimitive50;
        String content50;
        JsonPrimitive jsonPrimitive51;
        String content51;
        JsonPrimitive jsonPrimitive52;
        String content52;
        JsonPrimitive jsonPrimitive53;
        String content53;
        JsonPrimitive jsonPrimitive54;
        String content54;
        JsonPrimitive jsonPrimitive55;
        String content55;
        JsonPrimitive jsonPrimitive56;
        String content56;
        JsonPrimitive jsonPrimitive57;
        String content57;
        JsonPrimitive jsonPrimitive58;
        String content58;
        JsonPrimitive jsonPrimitive59;
        String content59;
        JsonPrimitive jsonPrimitive60;
        String content60;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("poi_id");
        if (jsonElement != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.LJJJJZI(content60);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("poi_name");
        if (jsonElement2 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.LJJJLIIL(content59);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("distance");
        if (jsonElement3 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.LJIJI(content58);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("quality_url");
        if (jsonElement4 != null && (jsonElement4 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LJJLIIIJJI((UrlModel) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement4));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("sub_type");
        if (jsonElement5 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LJLJJL(content57);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("avg_cost");
        if (jsonElement6 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.LJ(Double.valueOf(Double.parseDouble(content56)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("rank_list");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonArray)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LJJLIIIJJIZ((List) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement7));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("popularity_count");
        if (jsonElement8 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LJJLIIIJILLIZJL(Long.valueOf(Long.parseLong(content55)));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("ad_coupon");
        if (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LIZIZ((SearchAdCoupon) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchAdCoupon.Companion.serializer()), jsonElement9));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("spu_list");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonArray)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LJLIL((List) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchSpuData.Companion.serializer())), jsonElement10));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("fav_rst_subtitle");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LJJ((UrlModel) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement11));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("cover");
        if (jsonElement12 != null && (jsonElement12 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJIILJJIL((UrlModel) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement12));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("img");
        if (jsonElement13 != null && (jsonElement13 instanceof JsonObject)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LJJIJIL((UrlModel) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement13));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("biz_zone");
        if (jsonElement14 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.LJII(content54);
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("recommend_percent_tag");
        if (jsonElement15 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LJJLJ(content53);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("open_status");
        if (jsonElement16 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.LJJJJJL(Long.valueOf(Long.parseLong(content52)));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("is_supplement");
        if (jsonElement17 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LLD(Long.valueOf(Long.parseLong(content51)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("icon");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonArray)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LJJIIZI((List) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(C0E83.LIZLLL)), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("is_live");
        if (jsonElement19 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LJZ(Boolean.valueOf(Boolean.parseBoolean(content50)));
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("live_type");
        if (jsonElement20 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LJJJ(content49);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("highlight_review");
        if (jsonElement21 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LJJIII(content48);
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("user_relation");
        if (jsonElement22 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LJLL(content47);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("tab_list");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonArray)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LJLJJLL((List) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiTab.Companion.serializer())), jsonElement23));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("poi_style");
        if (jsonElement24 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.LJJL(Long.valueOf(Long.parseLong(content46)));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("has_delivery_intent");
        if (jsonElement25 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.LJJII(Boolean.valueOf(Boolean.parseBoolean(content45)));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("spu_style");
        if (jsonElement26 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.LJLJI(Long.valueOf(Long.parseLong(content44)));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("card_height");
        if (jsonElement27 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LJIIJJI(Long.valueOf(Long.parseLong(content43)));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("button_style");
        if (jsonElement28 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LJIIIZ(Long.valueOf(Long.parseLong(content42)));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("poi_shelf_id");
        if (jsonElement29 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LJJJZ(content41);
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("backend_type_code");
        if (jsonElement30 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LJI(content40);
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("load_more_spu_text");
        if (jsonElement31 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LJJJJ(content39);
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("is_ad");
        if (jsonElement32 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LJLLJ(Boolean.valueOf(Boolean.parseBoolean(content38)));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("ad_icon");
        if (jsonElement33 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LIZLLL(content37);
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("spu_title");
        if (jsonElement34 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LJLJJI(content36);
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("video_title");
        if (jsonElement35 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LJLLILLLL(content35);
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("video_list");
        if (jsonElement36 != null && (jsonElement36 instanceof JsonArray)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LJLLI((List) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiVideoStruct.Companion.serializer())), jsonElement36));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("highlight_review_info");
        if (jsonElement37 != null && (jsonElement37 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LJJIIJ((SearchPoiHighLightReview) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiHighLightReview.Companion.serializer()), jsonElement37));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("recommend_food");
        if (jsonElement38 != null && (jsonElement38 instanceof JsonArray)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LJJLIIIJLLLLLLLZ((List) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement38));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("recommend_food_str");
        if (jsonElement39 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LJJLIL(content34);
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("delivery_infomation");
        if (jsonElement40 != null && (jsonElement40 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LJIJ((DeliveryInformation) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DeliveryInformation.Companion.serializer()), jsonElement40));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("poi_config");
        if (jsonElement41 != null && (jsonElement41 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LJJJJLL((SearchPoiConfig) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiConfig.Companion.serializer()), jsonElement41));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("recommend_poi");
        if (jsonElement42 != null && (jsonElement42 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LJJLJLI((RecommendPoiGroupInfo) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RecommendPoiGroupInfo.Companion.serializer()), jsonElement42));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("coupon_config");
        if (jsonElement43 != null && (jsonElement43 instanceof JsonObject)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LJIILIIL((SearchPoiCouponConfig) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiCouponConfig.Companion.serializer()), jsonElement43));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("ad_event_data");
        if (jsonElement44 != null && (jsonElement44 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LIZJ((RawMapStruct) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement44));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("backend_type");
        if (jsonElement45 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LJFF(content33);
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("mall_info");
        if (jsonElement46 != null && (jsonElement46 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LJJJJI((MallPoiInfo) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MallPoiInfo.Companion.serializer()), jsonElement46));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("card_title");
        if (jsonElement47 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LJIIL(content32);
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("card_button");
        if (jsonElement48 != null && (jsonElement48 instanceof JsonObject)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LJIIJ((CardButton) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CardButton.Companion.serializer()), jsonElement48));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("recommend_reason_info");
        if (jsonElement49 != null && (jsonElement49 instanceof JsonObject)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LJJLL((RecommendReasonInfo) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RecommendReasonInfo.Companion.serializer()), jsonElement49));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("floor");
        if (jsonElement50 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement50)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LJJI(content31);
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("booking_entrance");
        if (jsonElement51 != null && (jsonElement51 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LJIIIIZZ((BookingEntrance) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BookingEntrance.Companion.serializer()), jsonElement51));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("recommend_food_count");
        if (jsonElement52 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LJJLIIJ(Long.valueOf(Long.parseLong(content30)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("poi_score");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LJJJLZIJ((SearchPoiScoreInfo) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiScoreInfo.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("debug_info");
        if (jsonElement54 != null && (jsonElement54 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LJIIZILJ((PoiDebugInfo) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiDebugInfo.Companion.serializer()), jsonElement54));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("poi_url");
        if (jsonElement55 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LJJLIIIJ(content29);
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("is_poi_intent");
        if (jsonElement56 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LL(Long.valueOf(Long.parseLong(content28)));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("load_more_button_config");
        if (jsonElement57 != null && (jsonElement57 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LJJJIL((LoadMoreButtonConfig) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LoadMoreButtonConfig.Companion.serializer()), jsonElement57));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("poi_device_samecity");
        if (jsonElement58 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LJJJJZ(Integer.valueOf(Integer.parseInt(content27)));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("open_time");
        if (jsonElement59 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.LJJJJL(content26);
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("poi_type_tag");
        if (jsonElement60 != null && (jsonElement60 instanceof JsonArray)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LJJLIIIIJ((List) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement60));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("living_entrance");
        if (jsonElement61 != null && (jsonElement61 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LJJJI((SearchSpuData) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchSpuData.Companion.serializer()), jsonElement61));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("is_merchant_live");
        if (jsonElement62 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LJZI(Boolean.valueOf(Boolean.parseBoolean(content25)));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("live_info");
        if (jsonElement63 != null && (jsonElement63 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LJJIL((SearchPoiLiveInfo) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiLiveInfo.Companion.serializer()), jsonElement63));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("honor_tag_list");
        if (jsonElement64 != null && (jsonElement64 instanceof JsonArray)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LJJIIJZLJL((List) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement64));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("poi_related_tag");
        if (jsonElement65 != null && (jsonElement65 instanceof JsonArray)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LJJJLL((List) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement65));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("poi_click_doc_id");
        if (jsonElement66 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LJJJJLI(content24);
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("reward_coin");
        if (jsonElement67 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement67)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LJJZZI(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("reward_banner");
        if (jsonElement68 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.LJJZ(content22);
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("dynamic_poi_region");
        if (jsonElement69 != null && (jsonElement69 instanceof JsonObject)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LJIJJLI((SearchPoiComponentStruct) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiComponentStruct.Companion.serializer()), jsonElement69));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("enable_dynamic_poi");
        if (jsonElement70 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LJIL(Integer.valueOf(Integer.parseInt(content21)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("show_poi_time");
        if (jsonElement71 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.LJL(content20);
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("show_poi_stadium");
        if (jsonElement72 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LJJZZIII(content19);
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("text_icons");
        if (jsonElement73 != null && (jsonElement73 instanceof JsonArray)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LJLJL((List) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(RichTextStruct.Companion.serializer())), jsonElement73));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("limit_cover_height");
        if (jsonElement74 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement74)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LJJIJLIJ(Boolean.valueOf(Boolean.parseBoolean(content18)));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("single_spu_info");
        if (jsonElement75 != null && (jsonElement75 instanceof JsonObject)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LJLI((SearchSpuData) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchSpuData.Companion.serializer()), jsonElement75));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("min_price_spu");
        if (jsonElement76 != null && (jsonElement76 instanceof JsonObject)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.LJJJJJ((SearchSpuData) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchSpuData.Companion.serializer()), jsonElement76));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("is_new_poi");
        if (jsonElement77 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LJZL(Boolean.valueOf(Boolean.parseBoolean(content17)));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("dcm_info");
        if (jsonElement78 != null && (jsonElement78 instanceof JsonObject)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LJIILLIIL((RawMapStruct) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement78));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("cover_config");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
            Json json35 = decoder.getJson();
            json35.getSerializersModule();
            newObj.LJIILL((SearchLifeServiceCoverConfig) json35.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchLifeServiceCoverConfig.Companion.serializer()), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("spu_cover_config");
        if (jsonElement80 != null && (jsonElement80 instanceof JsonObject)) {
            Json json36 = decoder.getJson();
            json36.getSerializersModule();
            newObj.LJLIIL((SearchLifeServiceCoverConfig) json36.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchLifeServiceCoverConfig.Companion.serializer()), jsonElement80));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("spu_offset_width");
        if (jsonElement81 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LJLILLLLZI(Long.valueOf(Long.parseLong(content16)));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("rank_v2_list");
        if (jsonElement82 != null && (jsonElement82 instanceof JsonArray)) {
            Json json37 = decoder.getJson();
            json37.getSerializersModule();
            newObj.LJJLIIIJL((List) json37.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiRankStruct.Companion.serializer())), jsonElement82));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("max_card_height");
        if (jsonElement83 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LJJJJIZL(Long.valueOf(Long.parseLong(content15)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("limit_card_height");
        if (jsonElement84 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LJJIJL(Boolean.valueOf(Boolean.parseBoolean(content14)));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("is_delivery_order_poi");
        if (jsonElement85 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LJLLL(Integer.valueOf(Integer.parseInt(content13)));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("text_spu_region_jump_shelf");
        if (jsonElement86 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.LJLJLJ(content12);
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("image_enable_short_title");
        if (jsonElement87 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LJJIJIIJI(Boolean.valueOf(Boolean.parseBoolean(content11)));
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("live_style");
        if (jsonElement88 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.LJJIZ(Integer.valueOf(Integer.parseInt(content10)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("ignore_text_spu_split");
        if (jsonElement89 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LJJIJ(Boolean.valueOf(Boolean.parseBoolean(content9)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("spu_area_spu_list");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonArray)) {
            Json json38 = decoder.getJson();
            json38.getSerializersModule();
            newObj.LJLIIIL((List) json38.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchSpuData.Companion.serializer())), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("hot_area_adjust");
        if (jsonElement91 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LJJIIZ(Long.valueOf(Long.parseLong(content8)));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("image_use_short_title_condition");
        if (jsonElement92 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LJJIJIIJIL(Long.valueOf(Long.parseLong(content7)));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("use_poi_strong_style");
        if (jsonElement93 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LJLJLLL(Long.valueOf(Long.parseLong(content6)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("dynamic_component_config");
        if (jsonElement94 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LJIJJ(content5);
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("is_hidden");
        if (jsonElement95 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LJLLLLLL(Long.valueOf(Long.parseLong(content4)));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("raw_ad_data");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonObject)) {
            Json json39 = decoder.getJson();
            json39.getSerializersModule();
            newObj.LJJLIIIJLJLI((RawMapStruct) json39.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("ab_params_map");
        if (jsonElement97 != null && (jsonElement97 instanceof JsonObject)) {
            Json json40 = decoder.getJson();
            json40.getSerializersModule();
            newObj.LIZ((RawMapStruct) json40.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement97));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("is_highlight");
        if (jsonElement98 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LJLZ(Boolean.valueOf(Boolean.parseBoolean(content3)));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("is_from_life_seven_page");
        if (jsonElement99 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LJLLLL(Boolean.valueOf(Boolean.parseBoolean(content2)));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("free_open");
        if (jsonElement100 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LJJIFFI(content);
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("poi_tag_with_cnt");
        if (jsonElement101 != null && (jsonElement101 instanceof JsonObject)) {
            Json json41 = decoder.getJson();
            json41.getSerializersModule();
            newObj.LJJLI((SearchPoiTagWithCnt) json41.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiTagWithCnt.Companion.serializer()), jsonElement101));
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        SearchPoiExtra value = (SearchPoiExtra) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonEncoder jsonEncoder = (JsonEncoder) encoder;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        String str = value.LIZ;
        if (str != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            linkedHashMap.put("poi_id", json.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        String str2 = value.LIZIZ;
        if (str2 != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            linkedHashMap.put("poi_name", json2.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        String str3 = value.LIZJ;
        if (str3 != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            linkedHashMap.put("distance", json3.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        UrlModel urlModel = value.LIZLLL;
        if (urlModel != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            linkedHashMap.put("quality_url", json4.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        String str4 = value.LJ;
        if (str4 != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            linkedHashMap.put("sub_type", json5.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        Double d = value.LJFF;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            Json json6 = jsonEncoder.getJson();
            Double dValueOf = Double.valueOf(dDoubleValue);
            json6.getSerializersModule();
            linkedHashMap.put("avg_cost", json6.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf));
        }
        List<String> list = value.LJI;
        if (list != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            linkedHashMap.put("rank_list", json7.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list));
        }
        Long l = value.LJII;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json8 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json8.getSerializersModule();
            linkedHashMap.put("popularity_count", json8.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        SearchAdCoupon searchAdCoupon = value.LJIIIIZZ;
        if (searchAdCoupon != null) {
            Json json9 = jsonEncoder.getJson();
            json9.getSerializersModule();
            linkedHashMap.put("ad_coupon", json9.encodeToJsonElement(SearchAdCoupon.Companion.serializer(), searchAdCoupon));
        }
        List<SearchSpuData> list2 = value.LJIIIZ;
        if (list2 != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            linkedHashMap.put("spu_list", json10.encodeToJsonElement(new ArrayListSerializer(SearchSpuData.Companion.serializer()), list2));
        }
        UrlModel urlModel2 = value.LJIIJ;
        if (urlModel2 != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            linkedHashMap.put("fav_rst_subtitle", json11.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        UrlModel urlModel3 = value.LJIIJJI;
        if (urlModel3 != null) {
            Json json12 = jsonEncoder.getJson();
            json12.getSerializersModule();
            linkedHashMap.put("cover", json12.encodeToJsonElement(C0E83.LIZLLL, urlModel3));
        }
        UrlModel urlModel4 = value.LJIIL;
        if (urlModel4 != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            linkedHashMap.put("img", json13.encodeToJsonElement(C0E83.LIZLLL, urlModel4));
        }
        String str5 = value.LJIILIIL;
        if (str5 != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            linkedHashMap.put("biz_zone", json14.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        String str6 = value.LJIILJJIL;
        if (str6 != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            linkedHashMap.put("recommend_percent_tag", json15.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Long l2 = value.LJIILL;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json16 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json16.getSerializersModule();
            linkedHashMap.put("open_status", json16.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        Long l3 = value.LJIILLIIL;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json17 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json17.getSerializersModule();
            linkedHashMap.put("is_supplement", json17.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        List<? extends UrlModel> list3 = value.LJIIZILJ;
        if (list3 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            linkedHashMap.put("icon", json18.encodeToJsonElement(new ArrayListSerializer(C0E83.LIZLLL), list3));
        }
        Boolean bool = value.LJIJ;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json19 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json19.getSerializersModule();
            linkedHashMap.put("is_live", json19.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        String str7 = value.LJIJI;
        if (str7 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            linkedHashMap.put("live_type", json20.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        String str8 = value.LJIJJ;
        if (str8 != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            linkedHashMap.put("highlight_review", json21.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        String str9 = value.LJIJJLI;
        if (str9 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            linkedHashMap.put("user_relation", json22.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        List<SearchPoiTab> list4 = value.LJIL;
        if (list4 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            linkedHashMap.put("tab_list", json23.encodeToJsonElement(new ArrayListSerializer(SearchPoiTab.Companion.serializer()), list4));
        }
        Long l4 = value.LJJ;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json24 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json24.getSerializersModule();
            linkedHashMap.put("poi_style", json24.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Boolean bool2 = value.LJJI;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json25 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json25.getSerializersModule();
            linkedHashMap.put("has_delivery_intent", json25.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Long l5 = value.LJJIFFI;
        if (l5 != null) {
            long jLongValue5 = l5.longValue();
            Json json26 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json26.getSerializersModule();
            linkedHashMap.put("spu_style", json26.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        Long l6 = value.LJJII;
        if (l6 != null) {
            long jLongValue6 = l6.longValue();
            Json json27 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json27.getSerializersModule();
            linkedHashMap.put("card_height", json27.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        Long l7 = value.LJJIII;
        if (l7 != null) {
            long jLongValue7 = l7.longValue();
            Json json28 = jsonEncoder.getJson();
            Long lValueOf7 = Long.valueOf(jLongValue7);
            json28.getSerializersModule();
            linkedHashMap.put("button_style", json28.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf7));
        }
        String str10 = value.LJJIIJ;
        if (str10 != null) {
            Json json29 = jsonEncoder.getJson();
            json29.getSerializersModule();
            linkedHashMap.put("poi_shelf_id", json29.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        String str11 = value.LJJIIJZLJL;
        if (str11 != null) {
            Json json30 = jsonEncoder.getJson();
            json30.getSerializersModule();
            linkedHashMap.put("backend_type_code", json30.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        String str12 = value.LJJIIZ;
        if (str12 != null) {
            Json json31 = jsonEncoder.getJson();
            json31.getSerializersModule();
            linkedHashMap.put("load_more_spu_text", json31.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        Boolean bool3 = value.LJJIIZI;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json32 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json32.getSerializersModule();
            linkedHashMap.put("is_ad", json32.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        String str13 = value.LJJIJ;
        if (str13 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            linkedHashMap.put("ad_icon", json33.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        String str14 = value.LJJIJIIJI;
        if (str14 != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            linkedHashMap.put("spu_title", json34.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        String str15 = value.LJJIJIIJIL;
        if (str15 != null) {
            Json json35 = jsonEncoder.getJson();
            json35.getSerializersModule();
            linkedHashMap.put("video_title", json35.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        List<SearchPoiVideoStruct> list5 = value.LJJIJIL;
        if (list5 != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            linkedHashMap.put("video_list", json36.encodeToJsonElement(new ArrayListSerializer(SearchPoiVideoStruct.Companion.serializer()), list5));
        }
        SearchPoiHighLightReview searchPoiHighLightReview = value.LJJIJL;
        if (searchPoiHighLightReview != null) {
            Json json37 = jsonEncoder.getJson();
            json37.getSerializersModule();
            linkedHashMap.put("highlight_review_info", json37.encodeToJsonElement(SearchPoiHighLightReview.Companion.serializer(), searchPoiHighLightReview));
        }
        List<String> list6 = value.LJJIJLIJ;
        if (list6 != null) {
            Json json38 = jsonEncoder.getJson();
            json38.getSerializersModule();
            linkedHashMap.put("recommend_food", json38.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list6));
        }
        String str16 = value.LJJIL;
        if (str16 != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            linkedHashMap.put("recommend_food_str", json39.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        DeliveryInformation deliveryInformation = value.LJJIZ;
        if (deliveryInformation != null) {
            Json json40 = jsonEncoder.getJson();
            json40.getSerializersModule();
            linkedHashMap.put("delivery_infomation", json40.encodeToJsonElement(DeliveryInformation.Companion.serializer(), deliveryInformation));
        }
        SearchPoiConfig searchPoiConfig = value.LJJJ;
        if (searchPoiConfig != null) {
            Json json41 = jsonEncoder.getJson();
            json41.getSerializersModule();
            linkedHashMap.put("poi_config", json41.encodeToJsonElement(SearchPoiConfig.Companion.serializer(), searchPoiConfig));
        }
        RecommendPoiGroupInfo recommendPoiGroupInfo = value.LJJJI;
        if (recommendPoiGroupInfo != null) {
            Json json42 = jsonEncoder.getJson();
            json42.getSerializersModule();
            linkedHashMap.put("recommend_poi", json42.encodeToJsonElement(RecommendPoiGroupInfo.Companion.serializer(), recommendPoiGroupInfo));
        }
        SearchPoiCouponConfig searchPoiCouponConfig = value.LJJJIL;
        if (searchPoiCouponConfig != null) {
            Json json43 = jsonEncoder.getJson();
            json43.getSerializersModule();
            linkedHashMap.put("coupon_config", json43.encodeToJsonElement(SearchPoiCouponConfig.Companion.serializer(), searchPoiCouponConfig));
        }
        RawMapStruct rawMapStruct = value.LJJJJ;
        if (rawMapStruct != null) {
            Json json44 = jsonEncoder.getJson();
            json44.getSerializersModule();
            linkedHashMap.put("ad_event_data", json44.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct));
        }
        String str17 = value.LJJJJI;
        if (str17 != null) {
            Json json45 = jsonEncoder.getJson();
            json45.getSerializersModule();
            linkedHashMap.put("backend_type", json45.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        MallPoiInfo mallPoiInfo = value.LJJJJIZL;
        if (mallPoiInfo != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            linkedHashMap.put("mall_info", json46.encodeToJsonElement(MallPoiInfo.Companion.serializer(), mallPoiInfo));
        }
        String str18 = value.LJJJJJ;
        if (str18 != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            linkedHashMap.put("card_title", json47.encodeToJsonElement(StringSerializer.INSTANCE, str18));
        }
        CardButton cardButton = value.LJJJJJL;
        if (cardButton != null) {
            Json json48 = jsonEncoder.getJson();
            json48.getSerializersModule();
            linkedHashMap.put("card_button", json48.encodeToJsonElement(CardButton.Companion.serializer(), cardButton));
        }
        RecommendReasonInfo recommendReasonInfo = value.LJJJJL;
        if (recommendReasonInfo != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            linkedHashMap.put("recommend_reason_info", json49.encodeToJsonElement(RecommendReasonInfo.Companion.serializer(), recommendReasonInfo));
        }
        String str19 = value.LJJJJLI;
        if (str19 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            linkedHashMap.put("floor", json50.encodeToJsonElement(StringSerializer.INSTANCE, str19));
        }
        BookingEntrance bookingEntrance = value.LJJJJLL;
        if (bookingEntrance != null) {
            Json json51 = jsonEncoder.getJson();
            json51.getSerializersModule();
            linkedHashMap.put("booking_entrance", json51.encodeToJsonElement(BookingEntrance.Companion.serializer(), bookingEntrance));
        }
        Long l8 = value.LJJJJZ;
        if (l8 != null) {
            long jLongValue8 = l8.longValue();
            Json json52 = jsonEncoder.getJson();
            Long lValueOf8 = Long.valueOf(jLongValue8);
            json52.getSerializersModule();
            linkedHashMap.put("recommend_food_count", json52.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf8));
        }
        SearchPoiScoreInfo searchPoiScoreInfo = value.LJJJJZI;
        if (searchPoiScoreInfo != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            linkedHashMap.put("poi_score", json53.encodeToJsonElement(SearchPoiScoreInfo.Companion.serializer(), searchPoiScoreInfo));
        }
        PoiDebugInfo poiDebugInfo = value.LJJJLIIL;
        if (poiDebugInfo != null) {
            Json json54 = jsonEncoder.getJson();
            json54.getSerializersModule();
            linkedHashMap.put("debug_info", json54.encodeToJsonElement(PoiDebugInfo.Companion.serializer(), poiDebugInfo));
        }
        String str20 = value.LJJJLL;
        if (str20 != null) {
            Json json55 = jsonEncoder.getJson();
            json55.getSerializersModule();
            linkedHashMap.put("poi_url", json55.encodeToJsonElement(StringSerializer.INSTANCE, str20));
        }
        Long l9 = value.LJJJLZIJ;
        if (l9 != null) {
            long jLongValue9 = l9.longValue();
            Json json56 = jsonEncoder.getJson();
            Long lValueOf9 = Long.valueOf(jLongValue9);
            json56.getSerializersModule();
            linkedHashMap.put("is_poi_intent", json56.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf9));
        }
        LoadMoreButtonConfig loadMoreButtonConfig = value.LJJJZ;
        if (loadMoreButtonConfig != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            linkedHashMap.put("load_more_button_config", json57.encodeToJsonElement(LoadMoreButtonConfig.Companion.serializer(), loadMoreButtonConfig));
        }
        Integer num = value.LJJL;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json58 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json58.getSerializersModule();
            linkedHashMap.put("poi_device_samecity", json58.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        String str21 = value.LJJLI;
        if (str21 != null) {
            Json json59 = jsonEncoder.getJson();
            json59.getSerializersModule();
            linkedHashMap.put("open_time", json59.encodeToJsonElement(StringSerializer.INSTANCE, str21));
        }
        List<String> list7 = value.LJJLIIIIJ;
        if (list7 != null) {
            Json json60 = jsonEncoder.getJson();
            json60.getSerializersModule();
            linkedHashMap.put("poi_type_tag", json60.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list7));
        }
        SearchSpuData searchSpuData = value.LJJLIIIJ;
        if (searchSpuData != null) {
            Json json61 = jsonEncoder.getJson();
            json61.getSerializersModule();
            linkedHashMap.put("living_entrance", json61.encodeToJsonElement(SearchSpuData.Companion.serializer(), searchSpuData));
        }
        Boolean bool4 = value.LJJLIIIJILLIZJL;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json62 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json62.getSerializersModule();
            linkedHashMap.put("is_merchant_live", json62.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        SearchPoiLiveInfo searchPoiLiveInfo = value.LJJLIIIJJI;
        if (searchPoiLiveInfo != null) {
            Json json63 = jsonEncoder.getJson();
            json63.getSerializersModule();
            linkedHashMap.put("live_info", json63.encodeToJsonElement(SearchPoiLiveInfo.Companion.serializer(), searchPoiLiveInfo));
        }
        List<SearchPoiHonorTagStruct> list8 = value.LJJLIIIJJIZ;
        if (list8 != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            linkedHashMap.put("honor_tag_list", json64.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list8));
        }
        List<String> list9 = value.LJJLIIIJL;
        if (list9 != null) {
            Json json65 = jsonEncoder.getJson();
            json65.getSerializersModule();
            linkedHashMap.put("poi_related_tag", json65.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list9));
        }
        String str22 = value.LJJLIIIJLJLI;
        if (str22 != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            linkedHashMap.put("poi_click_doc_id", json66.encodeToJsonElement(StringSerializer.INSTANCE, str22));
        }
        Integer num2 = value.LJJLIIIJLLLLLLLZ;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json67 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json67.getSerializersModule();
            linkedHashMap.put("reward_coin", json67.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        String str23 = value.LJJLIIJ;
        if (str23 != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            linkedHashMap.put("reward_banner", json68.encodeToJsonElement(StringSerializer.INSTANCE, str23));
        }
        SearchPoiComponentStruct searchPoiComponentStruct = value.LJJLIL;
        if (searchPoiComponentStruct != null) {
            Json json69 = jsonEncoder.getJson();
            json69.getSerializersModule();
            linkedHashMap.put("dynamic_poi_region", json69.encodeToJsonElement(SearchPoiComponentStruct.Companion.serializer(), searchPoiComponentStruct));
        }
        Integer num3 = value.LJJLJ;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json70 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json70.getSerializersModule();
            linkedHashMap.put("enable_dynamic_poi", json70.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        String str24 = value.LJJLJLI;
        if (str24 != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            linkedHashMap.put("show_poi_time", json71.encodeToJsonElement(StringSerializer.INSTANCE, str24));
        }
        String str25 = value.LJJLL;
        if (str25 != null) {
            Json json72 = jsonEncoder.getJson();
            json72.getSerializersModule();
            linkedHashMap.put("show_poi_stadium", json72.encodeToJsonElement(StringSerializer.INSTANCE, str25));
        }
        List<RichTextStruct> list10 = value.LJJZ;
        if (list10 != null) {
            Json json73 = jsonEncoder.getJson();
            json73.getSerializersModule();
            linkedHashMap.put("text_icons", json73.encodeToJsonElement(new ArrayListSerializer(RichTextStruct.Companion.serializer()), list10));
        }
        Boolean bool5 = value.LJJZZI;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json74 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json74.getSerializersModule();
            linkedHashMap.put("limit_cover_height", json74.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        SearchSpuData searchSpuData2 = value.LJJZZIII;
        if (searchSpuData2 != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            linkedHashMap.put("single_spu_info", json75.encodeToJsonElement(SearchSpuData.Companion.serializer(), searchSpuData2));
        }
        SearchSpuData searchSpuData3 = value.LJL;
        if (searchSpuData3 != null) {
            Json json76 = jsonEncoder.getJson();
            json76.getSerializersModule();
            linkedHashMap.put("min_price_spu", json76.encodeToJsonElement(SearchSpuData.Companion.serializer(), searchSpuData3));
        }
        Boolean bool6 = value.LJLI;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json77 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json77.getSerializersModule();
            linkedHashMap.put("is_new_poi", json77.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        RawMapStruct rawMapStruct2 = value.LJLIIIL;
        if (rawMapStruct2 != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            linkedHashMap.put("dcm_info", json78.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct2));
        }
        SearchLifeServiceCoverConfig searchLifeServiceCoverConfig = value.LJLIIL;
        if (searchLifeServiceCoverConfig != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            linkedHashMap.put("cover_config", json79.encodeToJsonElement(SearchLifeServiceCoverConfig.Companion.serializer(), searchLifeServiceCoverConfig));
        }
        SearchLifeServiceCoverConfig searchLifeServiceCoverConfig2 = value.LJLIL;
        if (searchLifeServiceCoverConfig2 != null) {
            Json json80 = jsonEncoder.getJson();
            json80.getSerializersModule();
            linkedHashMap.put("spu_cover_config", json80.encodeToJsonElement(SearchLifeServiceCoverConfig.Companion.serializer(), searchLifeServiceCoverConfig2));
        }
        Long l10 = value.LJLILLLLZI;
        if (l10 != null) {
            long jLongValue10 = l10.longValue();
            Json json81 = jsonEncoder.getJson();
            Long lValueOf10 = Long.valueOf(jLongValue10);
            json81.getSerializersModule();
            linkedHashMap.put("spu_offset_width", json81.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf10));
        }
        List<PoiRankStruct> list11 = value.LJLJI;
        if (list11 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            linkedHashMap.put("rank_v2_list", json82.encodeToJsonElement(new ArrayListSerializer(PoiRankStruct.Companion.serializer()), list11));
        }
        Long l11 = value.LJLJJI;
        if (l11 != null) {
            long jLongValue11 = l11.longValue();
            Json json83 = jsonEncoder.getJson();
            Long lValueOf11 = Long.valueOf(jLongValue11);
            json83.getSerializersModule();
            linkedHashMap.put("max_card_height", json83.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf11));
        }
        Boolean bool7 = value.LJLJJL;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json84 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json84.getSerializersModule();
            linkedHashMap.put("limit_card_height", json84.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Integer num4 = value.LJLJJLL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json85 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json85.getSerializersModule();
            linkedHashMap.put("is_delivery_order_poi", json85.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        String str26 = value.LJLJL;
        if (str26 != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            linkedHashMap.put("text_spu_region_jump_shelf", json86.encodeToJsonElement(StringSerializer.INSTANCE, str26));
        }
        Boolean bool8 = value.LJLJLJ;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json87 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json87.getSerializersModule();
            linkedHashMap.put("image_enable_short_title", json87.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        Integer num5 = value.LJLJLLL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json88 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json88.getSerializersModule();
            linkedHashMap.put("live_style", json88.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        Boolean bool9 = value.LJLL;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json89 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json89.getSerializersModule();
            linkedHashMap.put("ignore_text_spu_split", json89.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        List<SearchSpuData> list12 = value.LJLLI;
        if (list12 != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            linkedHashMap.put("spu_area_spu_list", json90.encodeToJsonElement(new ArrayListSerializer(SearchSpuData.Companion.serializer()), list12));
        }
        Long l12 = value.LJLLILLLL;
        if (l12 != null) {
            long jLongValue12 = l12.longValue();
            Json json91 = jsonEncoder.getJson();
            Long lValueOf12 = Long.valueOf(jLongValue12);
            json91.getSerializersModule();
            linkedHashMap.put("hot_area_adjust", json91.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf12));
        }
        Long l13 = value.LJLLJ;
        if (l13 != null) {
            long jLongValue13 = l13.longValue();
            Json json92 = jsonEncoder.getJson();
            Long lValueOf13 = Long.valueOf(jLongValue13);
            json92.getSerializersModule();
            linkedHashMap.put("image_use_short_title_condition", json92.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf13));
        }
        Long l14 = value.LJLLL;
        if (l14 != null) {
            long jLongValue14 = l14.longValue();
            Json json93 = jsonEncoder.getJson();
            Long lValueOf14 = Long.valueOf(jLongValue14);
            json93.getSerializersModule();
            linkedHashMap.put("use_poi_strong_style", json93.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf14));
        }
        String str27 = value.LJLLLL;
        if (str27 != null) {
            Json json94 = jsonEncoder.getJson();
            json94.getSerializersModule();
            linkedHashMap.put("dynamic_component_config", json94.encodeToJsonElement(StringSerializer.INSTANCE, str27));
        }
        Long l15 = value.LJLLLLLL;
        if (l15 != null) {
            long jLongValue15 = l15.longValue();
            Json json95 = jsonEncoder.getJson();
            Long lValueOf15 = Long.valueOf(jLongValue15);
            json95.getSerializersModule();
            linkedHashMap.put("is_hidden", json95.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf15));
        }
        RawMapStruct rawMapStruct3 = value.LJLZ;
        if (rawMapStruct3 != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            linkedHashMap.put("raw_ad_data", json96.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct3));
        }
        RawMapStruct rawMapStruct4 = value.LJZ;
        if (rawMapStruct4 != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            linkedHashMap.put("ab_params_map", json97.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct4));
        }
        Boolean bool10 = value.LJZI;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json98 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json98.getSerializersModule();
            linkedHashMap.put("is_highlight", json98.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        Boolean bool11 = value.LJZL;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json99 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json99.getSerializersModule();
            linkedHashMap.put("is_from_life_seven_page", json99.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        String str28 = value.LL;
        if (str28 != null) {
            Json json100 = jsonEncoder.getJson();
            json100.getSerializersModule();
            linkedHashMap.put("free_open", json100.encodeToJsonElement(StringSerializer.INSTANCE, str28));
        }
        SearchPoiTagWithCnt searchPoiTagWithCnt = value.LLD;
        if (searchPoiTagWithCnt != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            linkedHashMap.put("poi_tag_with_cnt", json101.encodeToJsonElement(SearchPoiTagWithCnt.Companion.serializer(), searchPoiTagWithCnt));
        }
        LIZIZ(jsonEncoder, linkedHashMap, value);
        jsonEncoder.encodeJsonElement(new JsonObject(linkedHashMap));
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        JsonPrimitive jsonPrimitive;
        String content;
        JsonPrimitive jsonPrimitive2;
        String content2;
        JsonPrimitive jsonPrimitive3;
        String content3;
        JsonPrimitive jsonPrimitive4;
        String content4;
        JsonPrimitive jsonPrimitive5;
        String content5;
        JsonPrimitive jsonPrimitive6;
        String content6;
        JsonPrimitive jsonPrimitive7;
        String content7;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = (JsonDecoder) decoder;
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
        SearchPoiExtra searchPoiExtra = new SearchPoiExtra();
        LIZ(jsonDecoder, jsonObj, searchPoiExtra);
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "manage_tag");
        if (jsonElement != null && (jsonElement instanceof JsonArray)) {
            Json json = jsonDecoder.getJson();
            json.getSerializersModule();
            searchPoiExtra.LLF = (List) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "honor_brand");
        if (jsonElement2 != null && (jsonElement2 instanceof JsonArray)) {
            Json json2 = jsonDecoder.getJson();
            json2.getSerializersModule();
            searchPoiExtra.LLFF = (List) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement2);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "impression_tag");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonArray)) {
            Json json3 = jsonDecoder.getJson();
            json3.getSerializersModule();
            searchPoiExtra.LLFFF = (List) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement3);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get((Object) "dynamic_data");
        if (jsonElement4 != null && (jsonElement4 instanceof JsonObject)) {
            Json json4 = jsonDecoder.getJson();
            json4.getSerializersModule();
            searchPoiExtra.LLFII = (RawMapStruct) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement4);
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get((Object) "video_start_timestamp");
        if (jsonElement5 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            searchPoiExtra.LLFZ = Long.valueOf(Long.parseLong(content7));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get((Object) "video_end_timestamp");
        if (jsonElement6 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            searchPoiExtra.LLI = Long.valueOf(Long.parseLong(content6));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get((Object) "poi_content_tab");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonArray)) {
            Json json5 = jsonDecoder.getJson();
            json5.getSerializersModule();
            searchPoiExtra.LLIFFJFJJ = (List) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiContentTabStruct.Companion.serializer())), jsonElement7);
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get((Object) "has_split_line");
        if (jsonElement8 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            searchPoiExtra.LLII = Long.valueOf(Long.parseLong(content5));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get((Object) "spu_fe_config");
        if (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) {
            Json json6 = jsonDecoder.getJson();
            json6.getSerializersModule();
            searchPoiExtra.LLIIII = (RawMapStruct) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement9);
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get((Object) "outside_banner");
        if (jsonElement10 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            searchPoiExtra.LLIIIILZ = content4;
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get((Object) "patch_info");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonArray)) {
            Json json7 = jsonDecoder.getJson();
            json7.getSerializersModule();
            searchPoiExtra.LLIIIJ = (List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiPatchInfo.Companion.serializer())), jsonElement11);
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get((Object) "register_entrance");
        if (jsonElement12 != null && (jsonElement12 instanceof JsonArray)) {
            Json json8 = jsonDecoder.getJson();
            json8.getSerializersModule();
            searchPoiExtra.LLIIIL = (List) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiRegisterEntrance.Companion.serializer())), jsonElement12);
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get((Object) "dynamic_config");
        if (jsonElement13 != null && (jsonElement13 instanceof JsonObject)) {
            Json json9 = jsonDecoder.getJson();
            json9.getSerializersModule();
            searchPoiExtra.LLIIIZ = (RawMapStruct) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement13);
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get((Object) "is_keep_highlight");
        if (jsonElement14 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            searchPoiExtra.LLIIJI = Boolean.valueOf(Boolean.parseBoolean(content3));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get((Object) "activity_banner");
        if (jsonElement15 != null && (jsonElement15 instanceof JsonObject)) {
            Json json10 = jsonDecoder.getJson();
            json10.getSerializersModule();
            searchPoiExtra.LLIIJLIL = (SearchLifeBanner) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchLifeBanner.Companion.serializer()), jsonElement15);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get((Object) "service_level");
        if (jsonElement16 != null && (jsonElement16 instanceof JsonObject)) {
            Json json11 = jsonDecoder.getJson();
            json11.getSerializersModule();
            searchPoiExtra.LLIIL = (SearchPoiHonorTagStruct) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiHonorTagStruct.Companion.serializer()), jsonElement16);
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get((Object) "peace_privilege");
        if (jsonElement17 != null && (jsonElement17 instanceof JsonObject)) {
            Json json12 = jsonDecoder.getJson();
            json12.getSerializersModule();
            searchPoiExtra.LLIILII = (SearchPoiHonorTagStruct) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchPoiHonorTagStruct.Companion.serializer()), jsonElement17);
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get((Object) "sale_popularity_tag");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonArray)) {
            Json json13 = jsonDecoder.getJson();
            json13.getSerializersModule();
            searchPoiExtra.LLIILZL = (List) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement18);
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get((Object) "include_years_tag");
        if (jsonElement19 != null && (jsonElement19 instanceof JsonArray)) {
            Json json14 = jsonDecoder.getJson();
            json14.getSerializersModule();
            searchPoiExtra.LLIIZ = (List) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement19);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get((Object) "poi_quality_tag");
        if (jsonElement20 != null && (jsonElement20 instanceof JsonArray)) {
            Json json15 = jsonDecoder.getJson();
            json15.getSerializersModule();
            searchPoiExtra.LLIL = (List) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement20);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get((Object) "expert_recommend_tag");
        if (jsonElement21 != null && (jsonElement21 instanceof JsonArray)) {
            Json json16 = jsonDecoder.getJson();
            json16.getSerializersModule();
            searchPoiExtra.LLILII = (List) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement21);
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get((Object) "new_settle_poi_tag");
        if (jsonElement22 != null && (jsonElement22 instanceof JsonArray)) {
            Json json17 = jsonDecoder.getJson();
            json17.getSerializersModule();
            searchPoiExtra.LLILIL = (List) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement22);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get((Object) "week_new_tag");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonArray)) {
            Json json18 = jsonDecoder.getJson();
            json18.getSerializersModule();
            searchPoiExtra.LLILL = (List) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer())), jsonElement23);
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get((Object) "merchant_task_info");
        if (jsonElement24 != null && (jsonElement24 instanceof JsonObject)) {
            Json json19 = jsonDecoder.getJson();
            json19.getSerializersModule();
            searchPoiExtra.LLILLIZIL = (MerchantTaskInfo) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MerchantTaskInfo.Companion.serializer()), jsonElement24);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get((Object) "lynx_card_index");
        if (jsonElement25 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            searchPoiExtra.LLILLJJLI = Integer.valueOf(Integer.parseInt(content2));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get((Object) "ad_label_position");
        if (jsonElement26 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content = jsonPrimitive.getContent()) != null) {
            searchPoiExtra.LLILLL = Integer.valueOf(Integer.parseInt(content));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get((Object) "talent_task_info");
        if (jsonElement27 != null && (jsonElement27 instanceof JsonObject)) {
            Json json20 = jsonDecoder.getJson();
            json20.getSerializersModule();
            searchPoiExtra.LLILZ = (TalentTaskInfo) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TalentTaskInfo.Companion.serializer()), jsonElement27);
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get((Object) "poi_activity_banner");
        if (jsonElement28 != null && (jsonElement28 instanceof JsonObject)) {
            Json json21 = jsonDecoder.getJson();
            json21.getSerializersModule();
            searchPoiExtra.LLILZIL = (SearchLifeBannerForPoi) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SearchLifeBannerForPoi.Companion.serializer()), jsonElement28);
        }
        return searchPoiExtra;
    }

    public static void LIZIZ(JsonEncoder jsonEncoder, Map encodeMap, SearchPoiExtra value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        List<SearchPoiHonorTagStruct> list = value.LLF;
        if (list != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("manage_tag", json.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list));
        }
        List<SearchPoiHonorTagStruct> list2 = value.LLFF;
        if (list2 != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            encodeMap.put("honor_brand", json2.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list2));
        }
        List<SearchPoiHonorTagStruct> list3 = value.LLFFF;
        if (list3 != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            encodeMap.put("impression_tag", json3.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list3));
        }
        RawMapStruct rawMapStruct = value.LLFII;
        if (rawMapStruct != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            encodeMap.put("dynamic_data", json4.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct));
        }
        Long l = value.LLFZ;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json5 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json5.getSerializersModule();
            encodeMap.put("video_start_timestamp", json5.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Long l2 = value.LLI;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json6 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json6.getSerializersModule();
            encodeMap.put("video_end_timestamp", json6.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        List<PoiContentTabStruct> list4 = value.LLIFFJFJJ;
        if (list4 != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            encodeMap.put("poi_content_tab", json7.encodeToJsonElement(new ArrayListSerializer(PoiContentTabStruct.Companion.serializer()), list4));
        }
        Long l3 = value.LLII;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json8 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json8.getSerializersModule();
            encodeMap.put("has_split_line", json8.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        RawMapStruct rawMapStruct2 = value.LLIIII;
        if (rawMapStruct2 != null) {
            Json json9 = jsonEncoder.getJson();
            json9.getSerializersModule();
            encodeMap.put("spu_fe_config", json9.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct2));
        }
        String str = value.LLIIIILZ;
        if (str != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            encodeMap.put("outside_banner", json10.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        List<PoiPatchInfo> list5 = value.LLIIIJ;
        if (list5 != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            encodeMap.put("patch_info", json11.encodeToJsonElement(new ArrayListSerializer(PoiPatchInfo.Companion.serializer()), list5));
        }
        List<PoiRegisterEntrance> list6 = value.LLIIIL;
        if (list6 != null) {
            Json json12 = jsonEncoder.getJson();
            json12.getSerializersModule();
            encodeMap.put("register_entrance", json12.encodeToJsonElement(new ArrayListSerializer(PoiRegisterEntrance.Companion.serializer()), list6));
        }
        RawMapStruct rawMapStruct3 = value.LLIIIZ;
        if (rawMapStruct3 != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            encodeMap.put("dynamic_config", json13.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct3));
        }
        Boolean bool = value.LLIIJI;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json14 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json14.getSerializersModule();
            encodeMap.put("is_keep_highlight", json14.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        SearchLifeBanner searchLifeBanner = value.LLIIJLIL;
        if (searchLifeBanner != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            encodeMap.put("activity_banner", json15.encodeToJsonElement(SearchLifeBanner.Companion.serializer(), searchLifeBanner));
        }
        SearchPoiHonorTagStruct searchPoiHonorTagStruct = value.LLIIL;
        if (searchPoiHonorTagStruct != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            encodeMap.put("service_level", json16.encodeToJsonElement(SearchPoiHonorTagStruct.Companion.serializer(), searchPoiHonorTagStruct));
        }
        SearchPoiHonorTagStruct searchPoiHonorTagStruct2 = value.LLIILII;
        if (searchPoiHonorTagStruct2 != null) {
            Json json17 = jsonEncoder.getJson();
            json17.getSerializersModule();
            encodeMap.put("peace_privilege", json17.encodeToJsonElement(SearchPoiHonorTagStruct.Companion.serializer(), searchPoiHonorTagStruct2));
        }
        List<SearchPoiHonorTagStruct> list7 = value.LLIILZL;
        if (list7 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("sale_popularity_tag", json18.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list7));
        }
        List<SearchPoiHonorTagStruct> list8 = value.LLIIZ;
        if (list8 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("include_years_tag", json19.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list8));
        }
        List<SearchPoiHonorTagStruct> list9 = value.LLIL;
        if (list9 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            encodeMap.put("poi_quality_tag", json20.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list9));
        }
        List<SearchPoiHonorTagStruct> list10 = value.LLILII;
        if (list10 != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            encodeMap.put("expert_recommend_tag", json21.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list10));
        }
        List<SearchPoiHonorTagStruct> list11 = value.LLILIL;
        if (list11 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            encodeMap.put("new_settle_poi_tag", json22.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list11));
        }
        List<SearchPoiHonorTagStruct> list12 = value.LLILL;
        if (list12 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            encodeMap.put("week_new_tag", json23.encodeToJsonElement(new ArrayListSerializer(SearchPoiHonorTagStruct.Companion.serializer()), list12));
        }
        MerchantTaskInfo merchantTaskInfo = value.LLILLIZIL;
        if (merchantTaskInfo != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            encodeMap.put("merchant_task_info", json24.encodeToJsonElement(MerchantTaskInfo.Companion.serializer(), merchantTaskInfo));
        }
        Integer num = value.LLILLJJLI;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json25 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json25.getSerializersModule();
            encodeMap.put("lynx_card_index", json25.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Integer num2 = value.LLILLL;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json26 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json26.getSerializersModule();
            encodeMap.put("ad_label_position", json26.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        TalentTaskInfo talentTaskInfo = value.LLILZ;
        if (talentTaskInfo != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            encodeMap.put("talent_task_info", json27.encodeToJsonElement(TalentTaskInfo.Companion.serializer(), talentTaskInfo));
        }
        SearchLifeBannerForPoi searchLifeBannerForPoi = value.LLILZIL;
        if (searchLifeBannerForPoi != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            encodeMap.put("poi_activity_banner", json28.encodeToJsonElement(SearchLifeBannerForPoi.Companion.serializer(), searchLifeBannerForPoi));
        }
    }
}
