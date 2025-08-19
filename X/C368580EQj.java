package X;

import com.bytedance.kmp.aweme.AccountV2Struct;
import com.bytedance.kmp.aweme.BizTypeStruct;
import com.bytedance.kmp.aweme.CategoryGroup;
import com.bytedance.kmp.aweme.ClueInfoStruct;
import com.bytedance.kmp.aweme.CoinChannelAdInfo;
import com.bytedance.kmp.aweme.CommerceLiveStruct;
import com.bytedance.kmp.aweme.CpsItemStruct;
import com.bytedance.kmp.aweme.DecisionInfo;
import com.bytedance.kmp.aweme.DiscountExtraStruct;
import com.bytedance.kmp.aweme.DiscountIconInfo;
import com.bytedance.kmp.aweme.LiveShelfRoomStruct;
import com.bytedance.kmp.aweme.MSpuStruct;
import com.bytedance.kmp.aweme.MallShopsTextStruct;
import com.bytedance.kmp.aweme.MarketingCouponStruct;
import com.bytedance.kmp.aweme.MiniAppInfo;
import com.bytedance.kmp.aweme.PoiCouponStruct;
import com.bytedance.kmp.aweme.PoiSpuCustomerStruct;
import com.bytedance.kmp.aweme.PoiSpuEntryStruct;
import com.bytedance.kmp.aweme.PoiSpuStruct;
import com.bytedance.kmp.aweme.PoiSpuTag;
import com.bytedance.kmp.aweme.PricePostLabelStruct;
import com.bytedance.kmp.aweme.ProductBizTag;
import com.bytedance.kmp.aweme.ProductConsumerMarketingStruct;
import com.bytedance.kmp.aweme.ProductKeyInfoStruct;
import com.bytedance.kmp.aweme.ProductMemberStruct;
import com.bytedance.kmp.aweme.ProductRateCntStruct;
import com.bytedance.kmp.aweme.RawMapStruct;
import com.bytedance.kmp.aweme.ResourceInfo;
import com.bytedance.kmp.aweme.SimplePoiInfoStruct;
import com.bytedance.kmp.aweme.SpuActivityStruct;
import com.bytedance.kmp.aweme.SpuBackendTagStruct;
import com.bytedance.kmp.aweme.SpuStatInfoStruct;
import com.bytedance.kmp.aweme.SubSpuInfo;
import com.bytedance.kmp.aweme.TimesCardStruct;
import com.bytedance.kmp.aweme.TrackParams;
import com.bytedance.kmp.aweme.TravelRankInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.LinkedHashMap;
import java.util.List;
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
import kotlinx.serialization.internal.IntArraySerializer;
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

/* renamed from: X.0EQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368580EQj implements KSerializer<PoiSpuStruct> {
    public static final C368580EQj LIZ = new C368580EQj();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("PoiSpuStructJsonSerializer", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, PoiSpuStruct newObj) {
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("spu_id");
        if (jsonElement != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.LLLLIIL(content56);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("spu_type");
        if (jsonElement2 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LLLLJ(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("customer_info");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LLIIZ((PoiSpuCustomerStruct) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuCustomerStruct.Companion.serializer()), jsonElement3));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("spu_name");
        if (jsonElement4 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.LLLLIILL(content54);
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("image_url");
        if (jsonElement5 != null && (jsonElement5 instanceof JsonArray)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LLJILJIL((List) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(C0E83.LIZLLL)), jsonElement5));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("sale_tags");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonArray)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LLLILZ((List) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiSpuTag.Companion.serializer())), jsonElement6));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("price");
        if (jsonElement7 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LLL(Long.valueOf(Long.parseLong(content53)));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("origin_price");
        if (jsonElement8 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.LLJLL(Long.valueOf(Long.parseLong(content52)));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("entry");
        if (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LLILLL((PoiSpuEntryStruct) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuEntryStruct.Companion.serializer()), jsonElement9));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("decision_info_list");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonArray)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LLIL((List) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(DecisionInfo.Companion.serializer())), jsonElement10));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("stock");
        if (jsonElement11 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LLLLLIL(Long.valueOf(Long.parseLong(content51)));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("image_tag");
        if (jsonElement12 != null && (jsonElement12 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LLJI((PoiSpuTag) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuTag.Companion.serializer()), jsonElement12));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("spu_stat");
        if (jsonElement13 != null && (jsonElement13 instanceof JsonObject)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LLLLIL((SpuStatInfoStruct) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpuStatInfoStruct.Companion.serializer()), jsonElement13));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("icon_url");
        if (jsonElement14 != null && (jsonElement14 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LLJ((UrlModel) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement14));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("ext_json");
        if (jsonElement15 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LLILZ(content50);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("spu_desc");
        if (jsonElement16 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LLLLIIIILLL(content49);
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("icon_light_url");
        if (jsonElement17 != null && (jsonElement17 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLIZLLLIL((UrlModel) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement17));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("poi_info");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LLJZIJLIL((SimplePoiInfoStruct) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SimplePoiInfoStruct.Companion.serializer()), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("discount_info");
        if (jsonElement19 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LLILLIZIL(content48);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("valid_time_begin");
        if (jsonElement20 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LLLLLLIL(Long.valueOf(Long.parseLong(content47)));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("valid_time_end");
        if (jsonElement21 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.LLLLLLJ(Long.valueOf(Long.parseLong(content46)));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("spu_suggestion");
        if (jsonElement22 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.LLLLILI(content45);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("spu_ranks");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonArray)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LLLLIILLL((List) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement23));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("service_type_bury");
        if (jsonElement24 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.LLLILZLLLI(content44);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("coupon_info");
        if (jsonElement25 != null && (jsonElement25 instanceof JsonArray)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LLIIL((List) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiCouponStruct.Companion.serializer())), jsonElement25));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("special_sale_text");
        if (jsonElement26 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LLLJIL(content43);
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("max_price");
        if (jsonElement27 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LLJJJJ(Long.valueOf(Long.parseLong(content42)));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("image_type");
        if (jsonElement28 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LLJIJIL(content41);
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("discount_extra");
        if (jsonElement29 != null && (jsonElement29 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LLILIL((DiscountExtraStruct) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DiscountExtraStruct.Companion.serializer()), jsonElement29));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("spu_backend_tag");
        if (jsonElement30 != null && (jsonElement30 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LLLLII((SpuBackendTagStruct) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpuBackendTagStruct.Companion.serializer()), jsonElement30));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("using_coupon_price");
        if (jsonElement31 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LLLLLL(Long.valueOf(Long.parseLong(content40)));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("spu_activity_struct");
        if (jsonElement32 != null && (jsonElement32 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LLLJL((SpuActivityStruct) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpuActivityStruct.Companion.serializer()), jsonElement32));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("has_hot_sale_tag");
        if (jsonElement33 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LLIZ(Boolean.valueOf(Boolean.parseBoolean(content39)));
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("price_suffix");
        if (jsonElement34 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LLLFF(content38);
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("resource_info");
        if (jsonElement35 != null && (jsonElement35 instanceof JsonArray)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LLLIIL((List) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ResourceInfo.Companion.serializer())), jsonElement35));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("spu_attrs");
        if (jsonElement36 != null && (jsonElement36 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LLLL((RawMapStruct) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement36));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("poi_count");
        if (jsonElement37 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LLJZ(Long.valueOf(Long.parseLong(content37)));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("status");
        if (jsonElement38 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LLLLL(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("live_room");
        if (jsonElement39 != null && (jsonElement39 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LLJJIJIL((LiveShelfRoomStruct) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LiveShelfRoomStruct.Companion.serializer()), jsonElement39));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("buyable");
        if (jsonElement40 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LLIFFJFJJ(Integer.valueOf(Integer.parseInt(content35)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("lading_page_entry");
        if (jsonElement41 != null && (jsonElement41 instanceof JsonObject)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LLJJI((PoiSpuEntryStruct) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuEntryStruct.Companion.serializer()), jsonElement41));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("sold");
        if (jsonElement42 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LLLJ(Long.valueOf(Long.parseLong(content34)));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("simple_spu_name");
        if (jsonElement43 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LLLIZZ(content33);
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("consumption_times");
        if (jsonElement44 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LLIIJLIL(Long.valueOf(Long.parseLong(content32)));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("sell_status");
        if (jsonElement45 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LLLILZJ(Integer.valueOf(Integer.parseInt(content31)));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("product_type_from_center");
        if (jsonElement46 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLLII(Long.valueOf(Long.parseLong(content30)));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("mul_applicable_poi_page_url");
        if (jsonElement47 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LLJJLIIIJLLLLLLLZ(content29);
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("marketing_coupons");
        if (jsonElement48 != null && (jsonElement48 instanceof JsonArray)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LLJJJIL((List) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MarketingCouponStruct.Companion.serializer())), jsonElement48));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("track_params");
        if (jsonElement49 != null && (jsonElement49 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LLLLLJIL((TrackParams) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TrackParams.Companion.serializer()), jsonElement49));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("member_info");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LLJJJJJIL((ProductMemberStruct) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProductMemberStruct.Companion.serializer()), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("is_instant_buy");
        if (jsonElement51 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LLLLLLLZIL(Boolean.valueOf(Boolean.parseBoolean(content28)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("classify_tag_list");
        if (jsonElement52 != null && (jsonElement52 instanceof JsonArray)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LLIIIJ((int[]) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntArraySerializer.INSTANCE), jsonElement52));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("product_sub_type");
        if (jsonElement53 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement53)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LLLI(Integer.valueOf(Integer.parseInt(content27)));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("element_list");
        if (jsonElement54 != null && (jsonElement54 instanceof JsonArray)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LLILLJJLI((List) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement54));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("price_post_label");
        if (jsonElement55 != null && (jsonElement55 instanceof JsonObject)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LLLF((PricePostLabelStruct) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PricePostLabelStruct.Companion.serializer()), jsonElement55));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("mall_shops_text");
        if (jsonElement56 != null && (jsonElement56 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LLJJJ((MallShopsTextStruct) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MallShopsTextStruct.Companion.serializer()), jsonElement56));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("mspu");
        if (jsonElement57 != null && (jsonElement57 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LLJJL((MSpuStruct) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MSpuStruct.Companion.serializer()), jsonElement57));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("fmt_price");
        if (jsonElement58 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.LLILZLL(content26);
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("fmt_origin_price");
        if (jsonElement59 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LLILZIL(content25);
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("card");
        if (jsonElement60 != null && (jsonElement60 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LLIIII((TimesCardStruct) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TimesCardStruct.Companion.serializer()), jsonElement60));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("root_account_id");
        if (jsonElement61 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LLLIILIL(Long.valueOf(Long.parseLong(content24)));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("account_v2_info");
        if (jsonElement62 != null && (jsonElement62 instanceof JsonArray)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LLF((List) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(AccountV2Struct.Companion.serializer())), jsonElement62));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("industry_biz_type");
        if (jsonElement63 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LLJILJILJ(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("product_biz_tags");
        if (jsonElement64 != null && (jsonElement64 instanceof JsonArray)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LLLFFI((List) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ProductBizTag.Companion.serializer())), jsonElement64));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("live_info");
        if (jsonElement65 != null && (jsonElement65 instanceof JsonObject)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LLJJIJIIJIL((CommerceLiveStruct) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceLiveStruct.Companion.serializer()), jsonElement65));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("bizline");
        if (jsonElement66 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.LLFII(Integer.valueOf(Integer.parseInt(content22)));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("mini_app");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonObject)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LLJJJJLIIL((MiniAppInfo) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MiniAppInfo.Companion.serializer()), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("category_group");
        if (jsonElement68 != null && (jsonElement68 instanceof JsonObject)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.LLIIIILZ((CategoryGroup) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CategoryGroup.Companion.serializer()), jsonElement68));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("life_account_id");
        if (jsonElement69 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LLJJIJI(Long.valueOf(Long.parseLong(content21)));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("owner_account_id");
        if (jsonElement70 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.LLJLLIL(Long.valueOf(Long.parseLong(content20)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("creator_account_id");
        if (jsonElement71 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LLIILZL(Long.valueOf(Long.parseLong(content19)));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("pattern_type");
        if (jsonElement72 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LLJLLL(Integer.valueOf(Integer.parseInt(content18)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("test_flag");
        if (jsonElement73 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LLLLLILLIL(Integer.valueOf(Integer.parseInt(content17)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("consumer_marketing");
        if (jsonElement74 != null && (jsonElement74 instanceof JsonObject)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LLIIJI((ProductConsumerMarketingStruct) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProductConsumerMarketingStruct.Companion.serializer()), jsonElement74));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("buy_entry");
        if (jsonElement75 != null && (jsonElement75 instanceof JsonObject)) {
            Json json35 = decoder.getJson();
            json35.getSerializersModule();
            newObj.LLI((PoiSpuEntryStruct) json35.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiSpuEntryStruct.Companion.serializer()), jsonElement75));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("discount_icon_info");
        if (jsonElement76 != null && (jsonElement76 instanceof JsonObject)) {
            Json json36 = decoder.getJson();
            json36.getSerializersModule();
            newObj.LLILL((DiscountIconInfo) json36.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DiscountIconInfo.Companion.serializer()), jsonElement76));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("cps_item");
        if (jsonElement77 != null && (jsonElement77 instanceof JsonObject)) {
            Json json37 = decoder.getJson();
            json37.getSerializersModule();
            newObj.LLIILII((CpsItemStruct) json37.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CpsItemStruct.Companion.serializer()), jsonElement77));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("clue_info");
        if (jsonElement78 != null && (jsonElement78 instanceof JsonObject)) {
            Json json38 = decoder.getJson();
            json38.getSerializersModule();
            newObj.LLIIIL((ClueInfoStruct) json38.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ClueInfoStruct.Companion.serializer()), jsonElement78));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("rate_cnt_info");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
            Json json39 = decoder.getJson();
            json39.getSerializersModule();
            newObj.LLLIIIIL((ProductRateCntStruct) json39.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProductRateCntStruct.Companion.serializer()), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("travel_rank_info");
        if (jsonElement80 != null && (jsonElement80 instanceof JsonObject)) {
            Json json40 = decoder.getJson();
            json40.getSerializersModule();
            newObj.LLLLLJLJLL((TravelRankInfo) json40.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TravelRankInfo.Companion.serializer()), jsonElement80));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("discount");
        if (jsonElement81 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LLILII(Double.valueOf(Double.parseDouble(content16)));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("product_point");
        if (jsonElement82 != null && (jsonElement82 instanceof JsonArray)) {
            Json json41 = decoder.getJson();
            json41.getSerializersModule();
            newObj.LLLFZ((List) json41.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ProductKeyInfoStruct.Companion.serializer())), jsonElement82));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("industry_ext_data");
        if (jsonElement83 != null && (jsonElement83 instanceof JsonObject)) {
            Json json42 = decoder.getJson();
            json42.getSerializersModule();
            newObj.LLJILLL((RawMapStruct) json42.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement83));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("biz_code");
        if (jsonElement84 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LLFFF(content15);
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("sale_channel");
        if (jsonElement85 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LLLIL(content14);
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("recommend_sale_tags");
        if (jsonElement86 != null && (jsonElement86 instanceof JsonArray)) {
            Json json43 = decoder.getJson();
            json43.getSerializersModule();
            newObj.LLLIIIL((List) json43.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PoiSpuTag.Companion.serializer())), jsonElement86));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("quark");
        if (jsonElement87 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LLLIIII(content13);
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("spu_use_tips");
        if (jsonElement88 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.LLLLJI(content12);
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("best_guide_price");
        if (jsonElement89 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LLFF(Long.valueOf(Long.parseLong(content11)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("coin_channel_ad_info");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonObject)) {
            Json json44 = decoder.getJson();
            json44.getSerializersModule();
            newObj.LLIIIZ((CoinChannelAdInfo) json44.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CoinChannelAdInfo.Companion.serializer()), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("is_cps_spu");
        if (jsonElement91 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.LLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content10)));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("brand_name");
        if (jsonElement92 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LLFZ(content9);
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("is_micro_app");
        if (jsonElement93 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LLLLLLZ(Boolean.valueOf(Boolean.parseBoolean(content8)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("order");
        if (jsonElement94 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LLJLILLLLZIIL(Long.valueOf(Long.parseLong(content7)));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("canal_param");
        if (jsonElement95 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LLII(content6);
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("nka_price_expression");
        if (jsonElement96 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement96)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LLJL(content5);
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("left_corner_icon");
        if (jsonElement97 != null && (jsonElement97 instanceof JsonObject)) {
            Json json45 = decoder.getJson();
            json45.getSerializersModule();
            newObj.LLJJIII((UrlModel) json45.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement97));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("industry_product_type");
        if (jsonElement98 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LLJJ(Long.valueOf(Long.parseLong(content4)));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("is_cps_rec_spu");
        if (jsonElement99 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content3)));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("is_cps_spu_force");
        if (jsonElement100 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LLLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content2)));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("not_login_price");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LLJLIL(content);
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        PoiSpuStruct value = (PoiSpuStruct) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonEncoder jsonEncoder = (JsonEncoder) encoder;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        String strLJLJI = value.LJLJI();
        if (strLJLJI != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            linkedHashMap.put("spu_id", json.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJI));
        }
        Integer numLJLJLJ = value.LJLJLJ();
        if (numLJLJLJ != null) {
            int iIntValue = numLJLJLJ.intValue();
            Json json2 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json2.getSerializersModule();
            linkedHashMap.put("spu_type", json2.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        PoiSpuCustomerStruct poiSpuCustomerStructLJIJ = value.LJIJ();
        if (poiSpuCustomerStructLJIJ != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            linkedHashMap.put("customer_info", json3.encodeToJsonElement(PoiSpuCustomerStruct.Companion.serializer(), poiSpuCustomerStructLJIJ));
        }
        String strLJLJJI = value.LJLJJI();
        if (strLJLJJI != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            linkedHashMap.put("spu_name", json4.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJJI));
        }
        List<UrlModel> listLJJIJIIJIL = value.LJJIJIIJIL();
        if (listLJJIJIIJIL != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            linkedHashMap.put("image_url", json5.encodeToJsonElement(new ArrayListSerializer(C0E83.LIZLLL), listLJJIJIIJIL));
        }
        List<PoiSpuTag> listLJJLL = value.LJJLL();
        if (listLJJLL != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            linkedHashMap.put("sale_tags", json6.encodeToJsonElement(new ArrayListSerializer(PoiSpuTag.Companion.serializer()), listLJJLL));
        }
        Long lLJJLI = value.LJJLI();
        if (lLJJLI != null) {
            long jLongValue = lLJJLI.longValue();
            Json json7 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json7.getSerializersModule();
            linkedHashMap.put("price", json7.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Long lLJJJLIIL = value.LJJJLIIL();
        if (lLJJJLIIL != null) {
            long jLongValue2 = lLJJJLIIL.longValue();
            Json json8 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json8.getSerializersModule();
            linkedHashMap.put("origin_price", json8.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        PoiSpuEntryStruct poiSpuEntryStructLJJIFFI = value.LJJIFFI();
        if (poiSpuEntryStructLJJIFFI != null) {
            Json json9 = jsonEncoder.getJson();
            json9.getSerializersModule();
            linkedHashMap.put("entry", json9.encodeToJsonElement(PoiSpuEntryStruct.Companion.serializer(), poiSpuEntryStructLJJIFFI));
        }
        List<DecisionInfo> listLJIJI = value.LJIJI();
        if (listLJIJI != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            linkedHashMap.put("decision_info_list", json10.encodeToJsonElement(new ArrayListSerializer(DecisionInfo.Companion.serializer()), listLJIJI));
        }
        Long lLJLLI = value.LJLLI();
        if (lLJLLI != null) {
            long jLongValue3 = lLJLLI.longValue();
            Json json11 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json11.getSerializersModule();
            linkedHashMap.put("stock", json11.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        PoiSpuTag poiSpuTagLJJIJ = value.LJJIJ();
        if (poiSpuTagLJJIJ != null) {
            Json json12 = jsonEncoder.getJson();
            json12.getSerializersModule();
            linkedHashMap.put("image_tag", json12.encodeToJsonElement(PoiSpuTag.Companion.serializer(), poiSpuTagLJJIJ));
        }
        SpuStatInfoStruct spuStatInfoStructLJLJJLL = value.LJLJJLL();
        if (spuStatInfoStructLJLJJLL != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            linkedHashMap.put("spu_stat", json13.encodeToJsonElement(SpuStatInfoStruct.Companion.serializer(), spuStatInfoStructLJLJJLL));
        }
        UrlModel urlModelLJJIIZI = value.LJJIIZI();
        if (urlModelLJJIIZI != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            linkedHashMap.put("icon_url", json14.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIIZI));
        }
        String strLJJII = value.LJJII();
        if (strLJJII != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            linkedHashMap.put("ext_json", json15.encodeToJsonElement(StringSerializer.INSTANCE, strLJJII));
        }
        String strLJLILLLLZI = value.LJLILLLLZI();
        if (strLJLILLLLZI != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            linkedHashMap.put("spu_desc", json16.encodeToJsonElement(StringSerializer.INSTANCE, strLJLILLLLZI));
        }
        UrlModel urlModelLJJIIZ = value.LJJIIZ();
        if (urlModelLJJIIZ != null) {
            Json json17 = jsonEncoder.getJson();
            json17.getSerializersModule();
            linkedHashMap.put("icon_light_url", json17.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIIZ));
        }
        SimplePoiInfoStruct simplePoiInfoStructLJJL = value.LJJL();
        if (simplePoiInfoStructLJJL != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            linkedHashMap.put("poi_info", json18.encodeToJsonElement(SimplePoiInfoStruct.Companion.serializer(), simplePoiInfoStructLJJL));
        }
        String strLJJ = value.LJJ();
        if (strLJJ != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            linkedHashMap.put("discount_info", json19.encodeToJsonElement(StringSerializer.INSTANCE, strLJJ));
        }
        Long lLJLLLLLL = value.LJLLLLLL();
        if (lLJLLLLLL != null) {
            long jLongValue4 = lLJLLLLLL.longValue();
            Json json20 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json20.getSerializersModule();
            linkedHashMap.put("valid_time_begin", json20.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Long lLJLZ = value.LJLZ();
        if (lLJLZ != null) {
            long jLongValue5 = lLJLZ.longValue();
            Json json21 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json21.getSerializersModule();
            linkedHashMap.put("valid_time_end", json21.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        String strLJLJL = value.LJLJL();
        if (strLJLJL != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            linkedHashMap.put("spu_suggestion", json22.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJL));
        }
        List<String> listLJLJJL = value.LJLJJL();
        if (listLJLJJL != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            linkedHashMap.put("spu_ranks", json23.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), listLJLJJL));
        }
        String strLJJZZI = value.LJJZZI();
        if (strLJJZZI != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            linkedHashMap.put("service_type_bury", json24.encodeToJsonElement(StringSerializer.INSTANCE, strLJJZZI));
        }
        List<PoiCouponStruct> listLJIILL = value.LJIILL();
        if (listLJIILL != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            linkedHashMap.put("coupon_info", json25.encodeToJsonElement(new ArrayListSerializer(PoiCouponStruct.Companion.serializer()), listLJIILL));
        }
        String strLJLI = value.LJLI();
        if (strLJLI != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            linkedHashMap.put("special_sale_text", json26.encodeToJsonElement(StringSerializer.INSTANCE, strLJLI));
        }
        Long lLJJJJIZL = value.LJJJJIZL();
        if (lLJJJJIZL != null) {
            long jLongValue6 = lLJJJJIZL.longValue();
            Json json27 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json27.getSerializersModule();
            linkedHashMap.put("max_price", json27.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        String strLJJIJIIJI = value.LJJIJIIJI();
        if (strLJJIJIIJI != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            linkedHashMap.put("image_type", json28.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJIIJI));
        }
        DiscountExtraStruct discountExtraStructLJIJJLI = value.LJIJJLI();
        if (discountExtraStructLJIJJLI != null) {
            Json json29 = jsonEncoder.getJson();
            json29.getSerializersModule();
            linkedHashMap.put("discount_extra", json29.encodeToJsonElement(DiscountExtraStruct.Companion.serializer(), discountExtraStructLJIJJLI));
        }
        SpuBackendTagStruct spuBackendTagStructLJLIL = value.LJLIL();
        if (spuBackendTagStructLJLIL != null) {
            Json json30 = jsonEncoder.getJson();
            json30.getSerializersModule();
            linkedHashMap.put("spu_backend_tag", json30.encodeToJsonElement(SpuBackendTagStruct.Companion.serializer(), spuBackendTagStructLJLIL));
        }
        Long lLJLLLL = value.LJLLLL();
        if (lLJLLLL != null) {
            long jLongValue7 = lLJLLLL.longValue();
            Json json31 = jsonEncoder.getJson();
            Long lValueOf7 = Long.valueOf(jLongValue7);
            json31.getSerializersModule();
            linkedHashMap.put("using_coupon_price", json31.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf7));
        }
        SpuActivityStruct spuActivityStructLJLIIIL = value.LJLIIIL();
        if (spuActivityStructLJLIIIL != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            linkedHashMap.put("spu_activity_struct", json32.encodeToJsonElement(SpuActivityStruct.Companion.serializer(), spuActivityStructLJLIIIL));
        }
        Boolean boolLJJIIJZLJL = value.LJJIIJZLJL();
        if (boolLJJIIJZLJL != null) {
            boolean zBooleanValue = boolLJJIIJZLJL.booleanValue();
            Json json33 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json33.getSerializersModule();
            linkedHashMap.put("has_hot_sale_tag", json33.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        String strLJJLIIIJ = value.LJJLIIIJ();
        if (strLJJLIIIJ != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            linkedHashMap.put("price_suffix", json34.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJ));
        }
        List<ResourceInfo> listLJJLIL = value.LJJLIL();
        if (listLJJLIL != null) {
            Json json35 = jsonEncoder.getJson();
            json35.getSerializersModule();
            linkedHashMap.put("resource_info", json35.encodeToJsonElement(new ArrayListSerializer(ResourceInfo.Companion.serializer()), listLJJLIL));
        }
        RawMapStruct rawMapStructLJLIIL = value.LJLIIL();
        if (rawMapStructLJLIIL != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            linkedHashMap.put("spu_attrs", json36.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStructLJLIIL));
        }
        Long lLJJJZ = value.LJJJZ();
        if (lLJJJZ != null) {
            long jLongValue8 = lLJJJZ.longValue();
            Json json37 = jsonEncoder.getJson();
            Long lValueOf8 = Long.valueOf(jLongValue8);
            json37.getSerializersModule();
            linkedHashMap.put("poi_count", json37.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf8));
        }
        Integer numLJLL = value.LJLL();
        if (numLJLL != null) {
            int iIntValue2 = numLJLL.intValue();
            Json json38 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json38.getSerializersModule();
            linkedHashMap.put("status", json38.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        LiveShelfRoomStruct liveShelfRoomStructLJJJIL = value.LJJJIL();
        if (liveShelfRoomStructLJJJIL != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            linkedHashMap.put("live_room", json39.encodeToJsonElement(LiveShelfRoomStruct.Companion.serializer(), liveShelfRoomStructLJJJIL));
        }
        Integer numLJI = value.LJI();
        if (numLJI != null) {
            int iIntValue3 = numLJI.intValue();
            Json json40 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json40.getSerializersModule();
            linkedHashMap.put("buyable", json40.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        PoiSpuEntryStruct poiSpuEntryStructLJJIL = value.LJJIL();
        if (poiSpuEntryStructLJJIL != null) {
            Json json41 = jsonEncoder.getJson();
            json41.getSerializersModule();
            linkedHashMap.put("lading_page_entry", json41.encodeToJsonElement(PoiSpuEntryStruct.Companion.serializer(), poiSpuEntryStructLJJIL));
        }
        Long lLJL = value.LJL();
        if (lLJL != null) {
            long jLongValue9 = lLJL.longValue();
            Json json42 = jsonEncoder.getJson();
            Long lValueOf9 = Long.valueOf(jLongValue9);
            json42.getSerializersModule();
            linkedHashMap.put("sold", json42.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf9));
        }
        String strLJJZZIII = value.LJJZZIII();
        if (strLJJZZIII != null) {
            Json json43 = jsonEncoder.getJson();
            json43.getSerializersModule();
            linkedHashMap.put("simple_spu_name", json43.encodeToJsonElement(StringSerializer.INSTANCE, strLJJZZIII));
        }
        Long lLJIILJJIL = value.LJIILJJIL();
        if (lLJIILJJIL != null) {
            long jLongValue10 = lLJIILJJIL.longValue();
            Json json44 = jsonEncoder.getJson();
            Long lValueOf10 = Long.valueOf(jLongValue10);
            json44.getSerializersModule();
            linkedHashMap.put("consumption_times", json44.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf10));
        }
        Integer numLJJZ = value.LJJZ();
        if (numLJJZ != null) {
            int iIntValue4 = numLJJZ.intValue();
            Json json45 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json45.getSerializersModule();
            linkedHashMap.put("sell_status", json45.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Long lLJJLIIIJL = value.LJJLIIIJL();
        if (lLJJLIIIJL != null) {
            long jLongValue11 = lLJJLIIIJL.longValue();
            Json json46 = jsonEncoder.getJson();
            Long lValueOf11 = Long.valueOf(jLongValue11);
            json46.getSerializersModule();
            linkedHashMap.put("product_type_from_center", json46.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf11));
        }
        String strLJJJJLI = value.LJJJJLI();
        if (strLJJJJLI != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            linkedHashMap.put("mul_applicable_poi_page_url", json47.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJLI));
        }
        List<MarketingCouponStruct> listLJJJJI = value.LJJJJI();
        if (listLJJJJI != null) {
            Json json48 = jsonEncoder.getJson();
            json48.getSerializersModule();
            linkedHashMap.put("marketing_coupons", json48.encodeToJsonElement(new ArrayListSerializer(MarketingCouponStruct.Companion.serializer()), listLJJJJI));
        }
        TrackParams trackParamsLJLLJ = value.LJLLJ();
        if (trackParamsLJLLJ != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            linkedHashMap.put("track_params", json49.encodeToJsonElement(TrackParams.Companion.serializer(), trackParamsLJLLJ));
        }
        ProductMemberStruct productMemberStructLJJJJJ = value.LJJJJJ();
        if (productMemberStructLJJJJJ != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            linkedHashMap.put("member_info", json50.encodeToJsonElement(ProductMemberStruct.Companion.serializer(), productMemberStructLJJJJJ));
        }
        Boolean boolLL = value.LL();
        if (boolLL != null) {
            boolean zBooleanValue2 = boolLL.booleanValue();
            Json json51 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json51.getSerializersModule();
            linkedHashMap.put("is_instant_buy", json51.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        int[] iArrLJIIJ = value.LJIIJ();
        if (iArrLJIIJ != null) {
            Json json52 = jsonEncoder.getJson();
            json52.getSerializersModule();
            linkedHashMap.put("classify_tag_list", json52.encodeToJsonElement(IntArraySerializer.INSTANCE, iArrLJIIJ));
        }
        Integer numLJJLIIIJJIZ = value.LJJLIIIJJIZ();
        if (numLJJLIIIJJIZ != null) {
            int iIntValue5 = numLJJLIIIJJIZ.intValue();
            Json json53 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json53.getSerializersModule();
            linkedHashMap.put("product_sub_type", json53.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        List<String> listLJJI = value.LJJI();
        if (listLJJI != null) {
            Json json54 = jsonEncoder.getJson();
            json54.getSerializersModule();
            linkedHashMap.put("element_list", json54.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), listLJJI));
        }
        PricePostLabelStruct pricePostLabelStructLJJLIIIIJ = value.LJJLIIIIJ();
        if (pricePostLabelStructLJJLIIIIJ != null) {
            Json json55 = jsonEncoder.getJson();
            json55.getSerializersModule();
            linkedHashMap.put("price_post_label", json55.encodeToJsonElement(PricePostLabelStruct.Companion.serializer(), pricePostLabelStructLJJLIIIIJ));
        }
        MallShopsTextStruct mallShopsTextStructLJJJJ = value.LJJJJ();
        if (mallShopsTextStructLJJJJ != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            linkedHashMap.put("mall_shops_text", json56.encodeToJsonElement(MallShopsTextStruct.Companion.serializer(), mallShopsTextStructLJJJJ));
        }
        MSpuStruct mSpuStructLJJJJL = value.LJJJJL();
        if (mSpuStructLJJJJL != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            linkedHashMap.put("mspu", json57.encodeToJsonElement(MSpuStruct.Companion.serializer(), mSpuStructLJJJJL));
        }
        String strLJJIIJ = value.LJJIIJ();
        if (strLJJIIJ != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            linkedHashMap.put("fmt_price", json58.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIIJ));
        }
        String strLJJIII = value.LJJIII();
        if (strLJJIII != null) {
            Json json59 = jsonEncoder.getJson();
            json59.getSerializersModule();
            linkedHashMap.put("fmt_origin_price", json59.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIII));
        }
        TimesCardStruct timesCardStructLJIIIIZZ = value.LJIIIIZZ();
        if (timesCardStructLJIIIIZZ != null) {
            Json json60 = jsonEncoder.getJson();
            json60.getSerializersModule();
            linkedHashMap.put("card", json60.encodeToJsonElement(TimesCardStruct.Companion.serializer(), timesCardStructLJIIIIZZ));
        }
        Long lLJJLJ = value.LJJLJ();
        if (lLJJLJ != null) {
            long jLongValue12 = lLJJLJ.longValue();
            Json json61 = jsonEncoder.getJson();
            Long lValueOf12 = Long.valueOf(jLongValue12);
            json61.getSerializersModule();
            linkedHashMap.put("root_account_id", json61.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf12));
        }
        List<AccountV2Struct> listLIZ = value.LIZ();
        if (listLIZ != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            linkedHashMap.put("account_v2_info", json62.encodeToJsonElement(new ArrayListSerializer(AccountV2Struct.Companion.serializer()), listLIZ));
        }
        Integer numLJJIJIL = value.LJJIJIL();
        if (numLJJIJIL != null) {
            int iIntValue6 = numLJJIJIL.intValue();
            Json json63 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json63.getSerializersModule();
            linkedHashMap.put("industry_biz_type", json63.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        List<ProductBizTag> listLJJLIIIJILLIZJL = value.LJJLIIIJILLIZJL();
        if (listLJJLIIIJILLIZJL != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            linkedHashMap.put("product_biz_tags", json64.encodeToJsonElement(new ArrayListSerializer(ProductBizTag.Companion.serializer()), listLJJLIIIJILLIZJL));
        }
        CommerceLiveStruct commerceLiveStructLJJJI = value.LJJJI();
        if (commerceLiveStructLJJJI != null) {
            Json json65 = jsonEncoder.getJson();
            json65.getSerializersModule();
            linkedHashMap.put("live_info", json65.encodeToJsonElement(CommerceLiveStruct.Companion.serializer(), commerceLiveStructLJJJI));
        }
        Integer numLIZLLL = value.LIZLLL();
        if (numLIZLLL != null) {
            int iIntValue7 = numLIZLLL.intValue();
            Json json66 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json66.getSerializersModule();
            linkedHashMap.put("bizline", json66.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        MiniAppInfo miniAppInfoLJJJJJL = value.LJJJJJL();
        if (miniAppInfoLJJJJJL != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            linkedHashMap.put("mini_app", json67.encodeToJsonElement(MiniAppInfo.Companion.serializer(), miniAppInfoLJJJJJL));
        }
        CategoryGroup categoryGroupLJIIIZ = value.LJIIIZ();
        if (categoryGroupLJIIIZ != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            linkedHashMap.put("category_group", json68.encodeToJsonElement(CategoryGroup.Companion.serializer(), categoryGroupLJIIIZ));
        }
        Long lLJJJ = value.LJJJ();
        if (lLJJJ != null) {
            long jLongValue13 = lLJJJ.longValue();
            Json json69 = jsonEncoder.getJson();
            Long lValueOf13 = Long.valueOf(jLongValue13);
            json69.getSerializersModule();
            linkedHashMap.put("life_account_id", json69.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf13));
        }
        Long lLJJJLL = value.LJJJLL();
        if (lLJJJLL != null) {
            long jLongValue14 = lLJJJLL.longValue();
            Json json70 = jsonEncoder.getJson();
            Long lValueOf14 = Long.valueOf(jLongValue14);
            json70.getSerializersModule();
            linkedHashMap.put("owner_account_id", json70.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf14));
        }
        Long lLJIIZILJ = value.LJIIZILJ();
        if (lLJIIZILJ != null) {
            long jLongValue15 = lLJIIZILJ.longValue();
            Json json71 = jsonEncoder.getJson();
            Long lValueOf15 = Long.valueOf(jLongValue15);
            json71.getSerializersModule();
            linkedHashMap.put("creator_account_id", json71.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf15));
        }
        Integer numLJJJLZIJ = value.LJJJLZIJ();
        if (numLJJJLZIJ != null) {
            int iIntValue8 = numLJJJLZIJ.intValue();
            Json json72 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json72.getSerializersModule();
            linkedHashMap.put("pattern_type", json72.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        Integer numLJLLILLLL = value.LJLLILLLL();
        if (numLJLLILLLL != null) {
            int iIntValue9 = numLJLLILLLL.intValue();
            Json json73 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json73.getSerializersModule();
            linkedHashMap.put("test_flag", json73.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        ProductConsumerMarketingStruct productConsumerMarketingStructLJIILIIL = value.LJIILIIL();
        if (productConsumerMarketingStructLJIILIIL != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            linkedHashMap.put("consumer_marketing", json74.encodeToJsonElement(ProductConsumerMarketingStruct.Companion.serializer(), productConsumerMarketingStructLJIILIIL));
        }
        PoiSpuEntryStruct poiSpuEntryStructLJFF = value.LJFF();
        if (poiSpuEntryStructLJFF != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            linkedHashMap.put("buy_entry", json75.encodeToJsonElement(PoiSpuEntryStruct.Companion.serializer(), poiSpuEntryStructLJFF));
        }
        DiscountIconInfo discountIconInfoLJIL = value.LJIL();
        if (discountIconInfoLJIL != null) {
            Json json76 = jsonEncoder.getJson();
            json76.getSerializersModule();
            linkedHashMap.put("discount_icon_info", json76.encodeToJsonElement(DiscountIconInfo.Companion.serializer(), discountIconInfoLJIL));
        }
        CpsItemStruct cpsItemStructLJIILLIIL = value.LJIILLIIL();
        if (cpsItemStructLJIILLIIL != null) {
            Json json77 = jsonEncoder.getJson();
            json77.getSerializersModule();
            linkedHashMap.put("cps_item", json77.encodeToJsonElement(CpsItemStruct.Companion.serializer(), cpsItemStructLJIILLIIL));
        }
        ClueInfoStruct clueInfoStructLJIIJJI = value.LJIIJJI();
        if (clueInfoStructLJIIJJI != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            linkedHashMap.put("clue_info", json78.encodeToJsonElement(ClueInfoStruct.Companion.serializer(), clueInfoStructLJIIJJI));
        }
        ProductRateCntStruct productRateCntStructLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        if (productRateCntStructLJJLIIIJLLLLLLLZ != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            linkedHashMap.put("rate_cnt_info", json79.encodeToJsonElement(ProductRateCntStruct.Companion.serializer(), productRateCntStructLJJLIIIJLLLLLLLZ));
        }
        TravelRankInfo travelRankInfoLJLLL = value.LJLLL();
        if (travelRankInfoLJLLL != null) {
            Json json80 = jsonEncoder.getJson();
            json80.getSerializersModule();
            linkedHashMap.put("travel_rank_info", json80.encodeToJsonElement(TravelRankInfo.Companion.serializer(), travelRankInfoLJLLL));
        }
        Double dLJIJJ = value.LJIJJ();
        if (dLJIJJ != null) {
            double dDoubleValue = dLJIJJ.doubleValue();
            Json json81 = jsonEncoder.getJson();
            Double dValueOf = Double.valueOf(dDoubleValue);
            json81.getSerializersModule();
            linkedHashMap.put("discount", json81.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf));
        }
        List<ProductKeyInfoStruct> listLJJLIIIJJI = value.LJJLIIIJJI();
        if (listLJJLIIIJJI != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            linkedHashMap.put("product_point", json82.encodeToJsonElement(new ArrayListSerializer(ProductKeyInfoStruct.Companion.serializer()), listLJJLIIIJJI));
        }
        RawMapStruct rawMapStructLJJIJL = value.LJJIJL();
        if (rawMapStructLJJIJL != null) {
            Json json83 = jsonEncoder.getJson();
            json83.getSerializersModule();
            linkedHashMap.put("industry_ext_data", json83.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStructLJJIJL));
        }
        String strLIZJ = value.LIZJ();
        if (strLIZJ != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            linkedHashMap.put("biz_code", json84.encodeToJsonElement(StringSerializer.INSTANCE, strLIZJ));
        }
        String strLJJLJLI = value.LJJLJLI();
        if (strLJJLJLI != null) {
            Json json85 = jsonEncoder.getJson();
            json85.getSerializersModule();
            linkedHashMap.put("sale_channel", json85.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLJLI));
        }
        List<PoiSpuTag> listLJJLIIJ = value.LJJLIIJ();
        if (listLJJLIIJ != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            linkedHashMap.put("recommend_sale_tags", json86.encodeToJsonElement(new ArrayListSerializer(PoiSpuTag.Companion.serializer()), listLJJLIIJ));
        }
        String strLJJLIIIJLJLI = value.LJJLIIIJLJLI();
        if (strLJJLIIIJLJLI != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            linkedHashMap.put("quark", json87.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJLJLI));
        }
        String strLJLJLLL = value.LJLJLLL();
        if (strLJLJLLL != null) {
            Json json88 = jsonEncoder.getJson();
            json88.getSerializersModule();
            linkedHashMap.put("spu_use_tips", json88.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJLLL));
        }
        Long lLIZIZ = value.LIZIZ();
        if (lLIZIZ != null) {
            long jLongValue16 = lLIZIZ.longValue();
            Json json89 = jsonEncoder.getJson();
            Long lValueOf16 = Long.valueOf(jLongValue16);
            json89.getSerializersModule();
            linkedHashMap.put("best_guide_price", json89.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf16));
        }
        CoinChannelAdInfo coinChannelAdInfoLJIIL = value.LJIIL();
        if (coinChannelAdInfoLJIIL != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            linkedHashMap.put("coin_channel_ad_info", json90.encodeToJsonElement(CoinChannelAdInfo.Companion.serializer(), coinChannelAdInfoLJIIL));
        }
        Boolean boolLJZI = value.LJZI();
        if (boolLJZI != null) {
            boolean zBooleanValue3 = boolLJZI.booleanValue();
            Json json91 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json91.getSerializersModule();
            linkedHashMap.put("is_cps_spu", json91.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        String strLJ = value.LJ();
        if (strLJ != null) {
            Json json92 = jsonEncoder.getJson();
            json92.getSerializersModule();
            linkedHashMap.put("brand_name", json92.encodeToJsonElement(StringSerializer.INSTANCE, strLJ));
        }
        Boolean boolLLD = value.LLD();
        if (boolLLD != null) {
            boolean zBooleanValue4 = boolLLD.booleanValue();
            Json json93 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json93.getSerializersModule();
            linkedHashMap.put("is_micro_app", json93.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        Long lLJJJJZI = value.LJJJJZI();
        if (lLJJJJZI != null) {
            long jLongValue17 = lLJJJJZI.longValue();
            Json json94 = jsonEncoder.getJson();
            Long lValueOf17 = Long.valueOf(jLongValue17);
            json94.getSerializersModule();
            linkedHashMap.put("order", json94.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf17));
        }
        String strLJII = value.LJII();
        if (strLJII != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            linkedHashMap.put("canal_param", json95.encodeToJsonElement(StringSerializer.INSTANCE, strLJII));
        }
        String strLJJJJLL = value.LJJJJLL();
        if (strLJJJJLL != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            linkedHashMap.put("nka_price_expression", json96.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJLL));
        }
        UrlModel urlModelLJJIZ = value.LJJIZ();
        if (urlModelLJJIZ != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            linkedHashMap.put("left_corner_icon", json97.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIZ));
        }
        Long lLJJIJLIJ = value.LJJIJLIJ();
        if (lLJJIJLIJ != null) {
            long jLongValue18 = lLJJIJLIJ.longValue();
            Json json98 = jsonEncoder.getJson();
            Long lValueOf18 = Long.valueOf(jLongValue18);
            json98.getSerializersModule();
            linkedHashMap.put("industry_product_type", json98.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf18));
        }
        Boolean boolLJZ = value.LJZ();
        if (boolLJZ != null) {
            boolean zBooleanValue5 = boolLJZ.booleanValue();
            Json json99 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json99.getSerializersModule();
            linkedHashMap.put("is_cps_rec_spu", json99.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        Boolean boolLJZL = value.LJZL();
        if (boolLJZL != null) {
            boolean zBooleanValue6 = boolLJZL.booleanValue();
            Json json100 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json100.getSerializersModule();
            linkedHashMap.put("is_cps_spu_force", json100.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        String strLJJJJZ = value.LJJJJZ();
        if (strLJJJJZ != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            linkedHashMap.put("not_login_price", json101.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJZ));
        }
        Boolean bool = value.LLF;
        if (bool != null) {
            boolean zBooleanValue7 = bool.booleanValue();
            Json json102 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json102.getSerializersModule();
            linkedHashMap.put("is_selection", json102.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        List<SubSpuInfo> list = value.LLFF;
        if (list != null) {
            Json json103 = jsonEncoder.getJson();
            json103.getSerializersModule();
            linkedHashMap.put("sub_spu_info_list", json103.encodeToJsonElement(new ArrayListSerializer(SubSpuInfo.Companion.serializer()), list));
        }
        BizTypeStruct bizTypeStruct = value.LLFFF;
        if (bizTypeStruct != null) {
            Json json104 = jsonEncoder.getJson();
            json104.getSerializersModule();
            linkedHashMap.put("biz_type", json104.encodeToJsonElement(BizTypeStruct.Companion.serializer(), bizTypeStruct));
        }
        Long l = value.LLFII;
        if (l != null) {
            long jLongValue19 = l.longValue();
            Json json105 = jsonEncoder.getJson();
            Long lValueOf19 = Long.valueOf(jLongValue19);
            json105.getSerializersModule();
            linkedHashMap.put("is_hit_ccr_not_available", json105.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf19));
        }
        jsonEncoder.encodeJsonElement(new JsonObject(linkedHashMap));
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        JsonPrimitive jsonPrimitive;
        String content;
        JsonPrimitive jsonPrimitive2;
        String content2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = (JsonDecoder) decoder;
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
        PoiSpuStruct poiSpuStruct = new PoiSpuStruct();
        LIZ(jsonDecoder, jsonObj, poiSpuStruct);
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "is_selection");
        if (jsonElement != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            poiSpuStruct.LLF = Boolean.valueOf(Boolean.parseBoolean(content2));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "sub_spu_info_list");
        if (jsonElement2 != null && (jsonElement2 instanceof JsonArray)) {
            Json json = jsonDecoder.getJson();
            json.getSerializersModule();
            poiSpuStruct.LLFF = (List) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SubSpuInfo.Companion.serializer())), jsonElement2);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "biz_type");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
            Json json2 = jsonDecoder.getJson();
            json2.getSerializersModule();
            poiSpuStruct.LLFFF = (BizTypeStruct) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BizTypeStruct.Companion.serializer()), jsonElement3);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get((Object) "is_hit_ccr_not_available");
        if (jsonElement4 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content = jsonPrimitive.getContent()) != null) {
            poiSpuStruct.LLFII = Long.valueOf(Long.parseLong(content));
        }
        return poiSpuStruct;
    }
}
