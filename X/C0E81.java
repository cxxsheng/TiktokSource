package X;

import com.bytedance.kmp.aweme.AdmireAuthV2;
import com.bytedance.kmp.aweme.AncestorInfoStructV2;
import com.bytedance.kmp.aweme.AnchorCommonStructV2;
import com.bytedance.kmp.aweme.AnchorStructV2;
import com.bytedance.kmp.aweme.AnimatedImageStructV2;
import com.bytedance.kmp.aweme.ArticleInfoStructV2;
import com.bytedance.kmp.aweme.AwemeACLStructV2;
import com.bytedance.kmp.aweme.AwemeActivityStructV2;
import com.bytedance.kmp.aweme.AwemeAigcStructV2;
import com.bytedance.kmp.aweme.AwemeAnchorListStructV2;
import com.bytedance.kmp.aweme.AwemeAnchorStructV2;
import com.bytedance.kmp.aweme.AwemeBaseStruct;
import com.bytedance.kmp.aweme.AwemeCommerceStickerStructV2;
import com.bytedance.kmp.aweme.AwemeControlStructV2;
import com.bytedance.kmp.aweme.AwemeFloatingCardStructV2;
import com.bytedance.kmp.aweme.AwemeGDAdStructV2;
import com.bytedance.kmp.aweme.AwemeLabelStructV2;
import com.bytedance.kmp.aweme.AwemeNationalTaskStructV2;
import com.bytedance.kmp.aweme.AwemePromotionOtherStructV2;
import com.bytedance.kmp.aweme.AwemeRiskStructV2;
import com.bytedance.kmp.aweme.AwemeSearchStructV2;
import com.bytedance.kmp.aweme.AwemeStarAtlasStructV2;
import com.bytedance.kmp.aweme.AwemeStatisticsStructV2;
import com.bytedance.kmp.aweme.AwemeStatusStructV2;
import com.bytedance.kmp.aweme.BoostInfoStruct;
import com.bytedance.kmp.aweme.ChallengeBaseStruct;
import com.bytedance.kmp.aweme.ClipPagingStructV2;
import com.bytedance.kmp.aweme.CloudGameStructV2;
import com.bytedance.kmp.aweme.CommentBaseStruct;
import com.bytedance.kmp.aweme.CommentPermissionInfoV2;
import com.bytedance.kmp.aweme.CommerceActivityStructV2;
import com.bytedance.kmp.aweme.CommerceConfigDataV2;
import com.bytedance.kmp.aweme.CommonBtnStructV2;
import com.bytedance.kmp.aweme.CrowdPayControllerInfoV2;
import com.bytedance.kmp.aweme.DescendantStructV2;
import com.bytedance.kmp.aweme.FakeHorizontalStructV2;
import com.bytedance.kmp.aweme.FeedDiversitySurveyV2;
import com.bytedance.kmp.aweme.FeedEventCardInfoV2;
import com.bytedance.kmp.aweme.GameStructV2;
import com.bytedance.kmp.aweme.HybridLabelStructV2;
import com.bytedance.kmp.aweme.ImageAlbumMusicInfoV2;
import com.bytedance.kmp.aweme.ImageCommentStructV2;
import com.bytedance.kmp.aweme.ImageInfoStructV2;
import com.bytedance.kmp.aweme.ImageUrlStructV2;
import com.bytedance.kmp.aweme.ImpressionStructV2;
import com.bytedance.kmp.aweme.InteractionStickerStructV2;
import com.bytedance.kmp.aweme.ItemWarnNotificationStructV2;
import com.bytedance.kmp.aweme.LVideoAdChargeInfoV2;
import com.bytedance.kmp.aweme.LVideoBriefStructV2;
import com.bytedance.kmp.aweme.LinkMatchStructV2;
import com.bytedance.kmp.aweme.LongVideoStructV2;
import com.bytedance.kmp.aweme.MaskStructV2;
import com.bytedance.kmp.aweme.MicroAppStructV2;
import com.bytedance.kmp.aweme.MixStructV2;
import com.bytedance.kmp.aweme.MusicBaseStruct;
import com.bytedance.kmp.aweme.MusicPromoteCommentAnchorStructV2;
import com.bytedance.kmp.aweme.NewFaceStickerStructV2;
import com.bytedance.kmp.aweme.OpenPlatformStructV2;
import com.bytedance.kmp.aweme.OriginalAudioStructV2;
import com.bytedance.kmp.aweme.PackedClipStruct;
import com.bytedance.kmp.aweme.PoiBizStructV2;
import com.bytedance.kmp.aweme.PoiPatchStruct;
import com.bytedance.kmp.aweme.PoiStructV2;
import com.bytedance.kmp.aweme.PositionStructV2;
import com.bytedance.kmp.aweme.PreloadStructV2;
import com.bytedance.kmp.aweme.PromotionStructV2;
import com.bytedance.kmp.aweme.QuestionnaireStructV2;
import com.bytedance.kmp.aweme.RawAdDataStruct;
import com.bytedance.kmp.aweme.ReadingBarStructV2;
import com.bytedance.kmp.aweme.RecommendCollectStruct;
import com.bytedance.kmp.aweme.RedPacketStructV2;
import com.bytedance.kmp.aweme.RelatedMusicAnchorStructV2;
import com.bytedance.kmp.aweme.RelationDynamicLableStructV2;
import com.bytedance.kmp.aweme.RelationLabelStructV2;
import com.bytedance.kmp.aweme.RelationRecommendStructV2;
import com.bytedance.kmp.aweme.RewardStatisticsStruct;
import com.bytedance.kmp.aweme.RoomStructV2;
import com.bytedance.kmp.aweme.SelectEpisodeButtonStructV2;
import com.bytedance.kmp.aweme.ShareStructV2;
import com.bytedance.kmp.aweme.SpecialImageStructV2;
import com.bytedance.kmp.aweme.SpecialStickerStructV2;
import com.bytedance.kmp.aweme.StandardBarInfoStructV2;
import com.bytedance.kmp.aweme.StreamUrlStructV2;
import com.bytedance.kmp.aweme.SuggestWordsV2;
import com.bytedance.kmp.aweme.TCVideoRedPacketStructV2;
import com.bytedance.kmp.aweme.TextExtraStructV2;
import com.bytedance.kmp.aweme.UserBaseStruct;
import com.bytedance.kmp.aweme.VPAInfoStructV2;
import com.bytedance.kmp.aweme.VSearchTagStructV2;
import com.bytedance.kmp.aweme.VideoControlV2;
import com.bytedance.kmp.aweme.VideoGameDataChannelConfigStructV2;
import com.bytedance.kmp.aweme.VideoInteractInfoV2;
import com.bytedance.kmp.aweme.VideoReplyStructV2;
import com.bytedance.kmp.aweme.VideoStructV2;
import com.bytedance.kmp.aweme.VideoTextStructV2;
import com.bytedance.kmp.aweme.VisualSearchStructV2;
import com.bytedance.kmp.aweme.WannaInterButtonStructV2;
import com.bytedance.kmp.aweme.XiguaRelatedBarStructV2;
import com.bytedance.kmp.aweme.XiguaTaskStructV2;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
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

/* renamed from: X.0E81, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0E81 implements KSerializer<AwemeBaseStruct> {
    public static final C0E81 LIZ = new C0E81();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("AwemeBaseStructJsonSerializer", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, AwemeBaseStruct newObj) {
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("aweme_id");
        if (jsonElement != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LJIIZILJ(content51);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("desc");
        if (jsonElement2 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LJJIZ(content50);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("create_time");
        if (jsonElement3 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LJJIL(Long.valueOf(Long.parseLong(content49)));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("author");
        if (jsonElement4 != null && (jsonElement4 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LJIILIIL((UserBaseStruct) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserBaseStruct.Companion.serializer()), jsonElement4));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("music");
        if (jsonElement5 != null && (jsonElement5 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LLFZ((MusicBaseStruct) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicBaseStruct.Companion.serializer()), jsonElement5));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("cha_list");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonArray)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LJJ((List) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ChallengeBaseStruct.Companion.serializer())), jsonElement6));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get(UGCMonitor.TYPE_VIDEO);
        if (jsonElement7 != null && (jsonElement7 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LLLIL((VideoStructV2) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VideoStructV2.Companion.serializer()), jsonElement7));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("share_url");
        if (jsonElement8 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LLJJJIL(content48);
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("user_digged");
        if (jsonElement9 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LLLIILIL(Integer.valueOf(Integer.parseInt(content47)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("statistics");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LLJLLIL((AwemeStatisticsStructV2) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeStatisticsStructV2.Companion.serializer()), jsonElement10));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("status");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LLJLLL((AwemeStatusStructV2) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeStatusStructV2.Companion.serializer()), jsonElement11));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get(MiPushMessage.KEY_EXTRA);
        if (jsonElement12 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.LJJJJZ(content46);
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("rate");
        if (jsonElement13 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.LLILZLL(Integer.valueOf(Integer.parseInt(content45)));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("text_extra");
        if (jsonElement14 != null && (jsonElement14 instanceof JsonArray)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LLLII((List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(TextExtraStructV2.Companion.serializer())), jsonElement14));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("label_large");
        if (jsonElement15 != null && (jsonElement15 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LJLJLJ((UrlModel) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement15));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("label_thumb");
        if (jsonElement16 != null && (jsonElement16 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LJLLJ((UrlModel) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement16));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("is_top");
        if (jsonElement17 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.LLLLLLLZIL(Integer.valueOf(Integer.parseInt(content44)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("label_top");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LJLLL((UrlModel) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("share_info");
        if (jsonElement19 != null && (jsonElement19 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LLJJJ((ShareStructV2) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ShareStructV2.Companion.serializer()), jsonElement19));
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("label_origin_author");
        if (jsonElement20 != null && (jsonElement20 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LJLLI((UrlModel) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement20));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("distance");
        if (jsonElement21 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LJJJJ(content43);
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("label_music_starter");
        if (jsonElement22 != null && (jsonElement22 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LJLJLLL((UrlModel) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement22));
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("label_private");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LJLLILLLL((UrlModel) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement23));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("video_labels");
        if (jsonElement24 != null && (jsonElement24 instanceof JsonArray)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LLLILZJ((List) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(AwemeLabelStructV2.Companion.serializer())), jsonElement24));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("is_vr");
        if (jsonElement25 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LLLLLLZ(Boolean.valueOf(Boolean.parseBoolean(content42)));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("landing_page");
        if (jsonElement26 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LJLLLLLL(content41);
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("is_ads");
        if (jsonElement27 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LLLLILI(Boolean.valueOf(Boolean.parseBoolean(content40)));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("poi_info");
        if (jsonElement28 != null && (jsonElement28 instanceof JsonObject)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LLIIZ((PoiStructV2) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiStructV2.Companion.serializer()), jsonElement28));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("duration");
        if (jsonElement29 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LJJJJL(Integer.valueOf(Integer.parseInt(content39)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("aweme_type");
        if (jsonElement30 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LJIJ(Integer.valueOf(Integer.parseInt(content38)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("gd_ad");
        if (jsonElement31 != null && (jsonElement31 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LJJLIIIJJI((AwemeGDAdStructV2) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeGDAdStructV2.Companion.serializer()), jsonElement31));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("relation_label");
        if (jsonElement32 != null && (jsonElement32 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LLJILJILJ((RelationDynamicLableStructV2) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelationDynamicLableStructV2.Companion.serializer()), jsonElement32));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("red_packet");
        if (jsonElement33 != null && (jsonElement33 instanceof JsonObject)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LLJI((RedPacketStructV2) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RedPacketStructV2.Companion.serializer()), jsonElement33));
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("is_fantasy");
        if (jsonElement34 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LLLLL(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("cmt_swt");
        if (jsonElement35 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LJJIII(Boolean.valueOf(Boolean.parseBoolean(content36)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("image_infos");
        if (jsonElement36 != null && (jsonElement36 instanceof JsonArray)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LJLI((List) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ImageInfoStructV2.Companion.serializer())), jsonElement36));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("risk_infos");
        if (jsonElement37 != null && (jsonElement37 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LLJJI((AwemeRiskStructV2) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeRiskStructV2.Companion.serializer()), jsonElement37));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("is_relieve");
        if (jsonElement38 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LLLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content35)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("label_friend");
        if (jsonElement39 != null && (jsonElement39 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LJLJL((UrlModel) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement39));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("sort_label");
        if (jsonElement40 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LLJJL(content34);
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("position");
        if (jsonElement41 != null && (jsonElement41 instanceof JsonArray)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LLILII((List) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement41));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("uniqid_position");
        if (jsonElement42 != null && (jsonElement42 instanceof JsonArray)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LLLIIL((List) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement42));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("comment_list");
        if (jsonElement43 != null && (jsonElement43 instanceof JsonArray)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LJJIIZ((List) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(CommentBaseStruct.Companion.serializer())), jsonElement43));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("author_user_id");
        if (jsonElement44 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LJIILJJIL(Long.valueOf(Long.parseLong(content33)));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("bodydance_score");
        if (jsonElement45 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LJIJI(Integer.valueOf(Integer.parseInt(content32)));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("geofencing");
        if (jsonElement46 != null && (jsonElement46 instanceof JsonArray)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LJJLIIIJJIZ((List) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement46));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("is_hash_tag");
        if (jsonElement47 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LLLLLILLIL(Integer.valueOf(Integer.parseInt(content31)));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("is_pgcshow");
        if (jsonElement48 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content30)));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("region");
        if (jsonElement49 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LLJIJIL(content29);
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("video_text");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonArray)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LLLJ((List) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(VideoTextStructV2.Companion.serializer())), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("vr_type");
        if (jsonElement51 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LLLJL(Integer.valueOf(Integer.parseInt(content28)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("sp_sticker");
        if (jsonElement52 != null && (jsonElement52 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LLJJLIIIJLLLLLLLZ((SpecialStickerStructV2) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpecialStickerStructV2.Companion.serializer()), jsonElement52));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("ad_schedule");
        if (jsonElement53 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement53)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LJI(content27);
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("collect_stat");
        if (jsonElement54 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.LJJIIJZLJL(Integer.valueOf(Integer.parseInt(content26)));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("label_top_text");
        if (jsonElement55 != null && (jsonElement55 instanceof JsonArray)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LJLLLL((List) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(VideoTextStructV2.Companion.serializer())), jsonElement55));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("promotions");
        if (jsonElement56 != null && (jsonElement56 instanceof JsonArray)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LLILZ((List) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PromotionStructV2.Companion.serializer())), jsonElement56));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("stickers");
        if (jsonElement57 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement57)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LLJZIJLIL(content25);
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("forward_item");
        if (jsonElement58 != null && (jsonElement58 instanceof JsonObject)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LJJLIIIIJ((AwemeBaseStruct) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeBaseStruct.Companion.serializer()), jsonElement58));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("forward_comment_id");
        if (jsonElement59 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LJJLI(content24);
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("segment_longitudes");
        if (jsonElement60 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LLJJIJIIJIL(content23);
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("segment_latitudes");
        if (jsonElement61 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.LLJJIJI(content22);
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("forward_item_id");
        if (jsonElement62 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LJJLIIIJ(content21);
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("group_id");
        if (jsonElement63 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.LJJLIIJ(content20);
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("pre_forward_id");
        if (jsonElement64 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LLILIL(content19);
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("prevent_download");
        if (jsonElement65 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LLILLJJLI(Boolean.valueOf(Boolean.parseBoolean(content18)));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("nickname_position");
        if (jsonElement66 != null && (jsonElement66 instanceof JsonArray)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LLIIII((List) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement66));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("challenge_position");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonArray)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.LJJI((List) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("item_comment_settings");
        if (jsonElement68 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LJLILLLLZI(Integer.valueOf(Integer.parseInt(content17)));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("descendants");
        if (jsonElement69 != null && (jsonElement69 instanceof JsonObject)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LJJJI((DescendantStructV2) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DescendantStructV2.Companion.serializer()), jsonElement69));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("raw_ad_data");
        if (jsonElement70 != null && (jsonElement70 instanceof JsonObject)) {
            Json json35 = decoder.getJson();
            json35.getSerializersModule();
            newObj.LLIZ((RawAdDataStruct) json35.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawAdDataStruct.Companion.serializer()), jsonElement70));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("game_info");
        if (jsonElement71 != null && (jsonElement71 instanceof JsonObject)) {
            Json json36 = decoder.getJson();
            json36.getSerializersModule();
            newObj.LJJLIIIJILLIZJL((GameStructV2) json36.decodeFromJsonElement(BuiltinSerializersKt.getNullable(GameStructV2.Companion.serializer()), jsonElement71));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("micro_app_info");
        if (jsonElement72 != null && (jsonElement72 instanceof JsonObject)) {
            Json json37 = decoder.getJson();
            json37.getSerializersModule();
            newObj.LLFF((MicroAppStructV2) json37.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MicroAppStructV2.Companion.serializer()), jsonElement72));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("with_promotional_music");
        if (jsonElement73 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LLLLII(Boolean.valueOf(Boolean.parseBoolean(content16)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("link_ad_data");
        if (jsonElement74 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement74)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LJLZ(content15);
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("xigua_task");
        if (jsonElement75 != null && (jsonElement75 instanceof JsonObject)) {
            Json json38 = decoder.getJson();
            json38.getSerializersModule();
            newObj.LLLLIL((XiguaTaskStructV2) json38.decodeFromJsonElement(BuiltinSerializersKt.getNullable(XiguaTaskStructV2.Companion.serializer()), jsonElement75));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("gesture_red_packet");
        if (jsonElement76 != null && (jsonElement76 instanceof JsonObject)) {
            Json json39 = decoder.getJson();
            json39.getSerializersModule();
            newObj.LJJLIIIJLLLLLLLZ((CommerceActivityStructV2) json39.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceActivityStructV2.Companion.serializer()), jsonElement76));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("activity_pendant");
        if (jsonElement77 != null && (jsonElement77 instanceof JsonObject)) {
            Json json40 = decoder.getJson();
            json40.getSerializersModule();
            newObj.LIZJ((CommerceActivityStructV2) json40.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceActivityStructV2.Companion.serializer()), jsonElement77));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("sticker_detail");
        if (jsonElement78 != null && (jsonElement78 instanceof JsonObject)) {
            Json json41 = decoder.getJson();
            json41.getSerializersModule();
            newObj.LLJZ((NewFaceStickerStructV2) json41.decodeFromJsonElement(BuiltinSerializersKt.getNullable(NewFaceStickerStructV2.Companion.serializer()), jsonElement78));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("long_video");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonArray)) {
            Json json42 = decoder.getJson();
            json42.getSerializersModule();
            newObj.LL((List) json42.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(LongVideoStructV2.Companion.serializer())), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("item_duet");
        if (jsonElement80 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LJLJI(Integer.valueOf(Integer.parseInt(content14)));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("item_react");
        if (jsonElement81 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LJLJJI(Integer.valueOf(Integer.parseInt(content13)));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("hot_info");
        if (jsonElement82 != null && (jsonElement82 instanceof JsonObject)) {
            Json json43 = decoder.getJson();
            json43.getSerializersModule();
            newObj.LJJZ((AwemeSearchStructV2) json43.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeSearchStructV2.Companion.serializer()), jsonElement82));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("star_atlas_order_id");
        if (jsonElement83 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.LLJLILLLLZIIL(Long.valueOf(Long.parseLong(content12)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("label_music_starter_text");
        if (jsonElement84 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LJLL(content11);
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("without_watermark");
        if (jsonElement85 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.LLLLIIL(Boolean.valueOf(Boolean.parseBoolean(content10)));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("preload");
        if (jsonElement86 != null && (jsonElement86 instanceof JsonObject)) {
            Json json44 = decoder.getJson();
            json44.getSerializersModule();
            newObj.LLILL((PreloadStructV2) json44.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PreloadStructV2.Companion.serializer()), jsonElement86));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("star_recommend_tag");
        if (jsonElement87 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LLJLL(content9);
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("ad_order_id");
        if (jsonElement88 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LJFF(content8);
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("open_platform_name");
        if (jsonElement89 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LLIIIL(content7);
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("star_atlas_info");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonObject)) {
            Json json45 = decoder.getJson();
            json45.getSerializersModule();
            newObj.LLJLIL((AwemeStarAtlasStructV2) json45.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeStarAtlasStructV2.Companion.serializer()), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("desc_language");
        if (jsonElement91 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LJJJ(content6);
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("floating_card_content");
        if (jsonElement92 != null && (jsonElement92 instanceof JsonObject)) {
            Json json46 = decoder.getJson();
            json46.getSerializersModule();
            newObj.LJJL((AwemeFloatingCardStructV2) json46.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeFloatingCardStructV2.Companion.serializer()), jsonElement92));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("interaction_stickers");
        if (jsonElement93 != null && (jsonElement93 instanceof JsonArray)) {
            Json json47 = decoder.getJson();
            json47.getSerializersModule();
            newObj.LJLIIL((List) json47.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(InteractionStickerStructV2.Companion.serializer())), jsonElement93));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("open_platform_info");
        if (jsonElement94 != null && (jsonElement94 instanceof JsonObject)) {
            Json json48 = decoder.getJson();
            json48.getSerializersModule();
            newObj.LLIIIJ((OpenPlatformStructV2) json48.decodeFromJsonElement(BuiltinSerializersKt.getNullable(OpenPlatformStructV2.Companion.serializer()), jsonElement94));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("ad_link_type");
        if (jsonElement95 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LJ(Integer.valueOf(Integer.parseInt(content5)));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("take_down_reason");
        if (jsonElement96 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement96)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LLLI(Integer.valueOf(Integer.parseInt(content4)));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("take_down_desc");
        if (jsonElement97 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LLLFZ(content3);
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("simple_promotions");
        if (jsonElement98 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LLJJJJJIL(content2);
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("misc_info");
        if (jsonElement99 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LLFFF(content);
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("promotion_other_info");
        if (jsonElement100 != null && (jsonElement100 instanceof JsonObject)) {
            Json json49 = decoder.getJson();
            json49.getSerializersModule();
            newObj.LLILLL((AwemePromotionOtherStructV2) json49.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemePromotionOtherStructV2.Companion.serializer()), jsonElement100));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("origin_comment_ids");
        if (jsonElement101 != null && (jsonElement101 instanceof JsonArray)) {
            Json json50 = decoder.getJson();
            json50.getSerializersModule();
            newObj.LLIIIZ((List) json50.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement101));
        }
    }

    public static void LIZIZ(JsonDecoder decoder, JsonObject jsonObj, AwemeBaseStruct newObj) {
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("commerce_config_data");
        if (jsonElement != null && (jsonElement instanceof JsonArray)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LJJIJIIJIL((List) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(CommerceConfigDataV2.Companion.serializer())), jsonElement));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("commerce_sticker_info");
        if (jsonElement2 != null && (jsonElement2 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LJJIJIL((AwemeCommerceStickerStructV2) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeCommerceStickerStructV2.Companion.serializer()), jsonElement2));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("enable_top_view");
        if (jsonElement3 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LJJJJLI(Boolean.valueOf(Boolean.parseBoolean(content43)));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("distribute_type");
        if (jsonElement4 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LJJJJI(Integer.valueOf(Integer.parseInt(content42)));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("video_control");
        if (jsonElement5 != null && (jsonElement5 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LLLILZ((VideoControlV2) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VideoControlV2.Companion.serializer()), jsonElement5));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("is_effect_designer");
        if (jsonElement6 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LLLLJI(Integer.valueOf(Integer.parseInt(content41)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("ad_aweme_source");
        if (jsonElement7 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LIZLLL(Integer.valueOf(Integer.parseInt(content40)));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("aweme_control");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LJIILLIIL((AwemeControlStructV2) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeControlStructV2.Companion.serializer()), jsonElement8));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("has_vs_entry");
        if (jsonElement9 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LJJLJLI(Boolean.valueOf(Boolean.parseBoolean(content39)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("feed_relation_label");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LJJJZ((RelationLabelStructV2) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelationLabelStructV2.Companion.serializer()), jsonElement10));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("anchor");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJIIIZ((AnchorStructV2) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AnchorStructV2.Companion.serializer()), jsonElement11));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("can_play");
        if (jsonElement12 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LJIJJLI(Boolean.valueOf(Boolean.parseBoolean(content38)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("room");
        if (jsonElement13 != null && (jsonElement13 instanceof JsonObject)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LLJJIII((RoomStructV2) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RoomStructV2.Companion.serializer()), jsonElement13));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("stream_url");
        if (jsonElement14 != null && (jsonElement14 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LLLFF((StreamUrlStructV2) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(StreamUrlStructV2.Companion.serializer()), jsonElement14));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("total_user_count");
        if (jsonElement15 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LLLIIIIL(Integer.valueOf(Integer.parseInt(content37)));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("digg_count");
        if (jsonElement16 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LJJJIL(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("coins");
        if (jsonElement17 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LJJIIJ(Integer.valueOf(Integer.parseInt(content35)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("mix_info");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLFII((MixStructV2) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MixStructV2.Companion.serializer()), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get(MiPushMessage.KEY_TITLE);
        if (jsonElement19 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LLLIIII(content34);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("external_video_type");
        if (jsonElement20 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LJJJJLL(Integer.valueOf(Integer.parseInt(content33)));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("personal_item_status");
        if (jsonElement21 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LLIILII(Integer.valueOf(Integer.parseInt(content32)));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("simple_shop_seeding");
        if (jsonElement22 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LLJJJJLIIL(content31);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("national_task_info");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LLIFFJFJJ((AwemeNationalTaskStructV2) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeNationalTaskStructV2.Companion.serializer()), jsonElement23));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("acl_info");
        if (jsonElement24 != null && (jsonElement24 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LIZ((AwemeACLStructV2) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeACLStructV2.Companion.serializer()), jsonElement24));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("vpa_info");
        if (jsonElement25 != null && (jsonElement25 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LLLJIL((VPAInfoStructV2) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VPAInfoStructV2.Companion.serializer()), jsonElement25));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("need_vs_entry");
        if (jsonElement26 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLII(Boolean.valueOf(Boolean.parseBoolean(content30)));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("mask_info");
        if (jsonElement27 != null && (jsonElement27 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LLF((MaskStructV2) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MaskStructV2.Companion.serializer()), jsonElement27));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("anchor_info");
        if (jsonElement28 != null && (jsonElement28 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LJIIJ((AwemeAnchorStructV2) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeAnchorStructV2.Companion.serializer()), jsonElement28));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("video_reply_info");
        if (jsonElement29 != null && (jsonElement29 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LLLIZZ((VideoReplyStructV2) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VideoReplyStructV2.Companion.serializer()), jsonElement29));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("anchors");
        if (jsonElement30 != null && (jsonElement30 instanceof JsonArray)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LJIIJJI((List) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(AnchorCommonStructV2.Companion.serializer())), jsonElement30));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("rawdata");
        if (jsonElement31 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LLIZLLLIL(content29);
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("is_live_replay");
        if (jsonElement32 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LLLLLL(Boolean.valueOf(Boolean.parseBoolean(content28)));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("hybrid_label");
        if (jsonElement33 != null && (jsonElement33 instanceof JsonArray)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LJJZZI((List) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(HybridLabelStructV2.Companion.serializer())), jsonElement33));
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("relation_recommend_info");
        if (jsonElement34 != null && (jsonElement34 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LLJILLL((RelationRecommendStructV2) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelationRecommendStructV2.Companion.serializer()), jsonElement34));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("with_survey");
        if (jsonElement35 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LLLLIIIILLL(Boolean.valueOf(Boolean.parseBoolean(content27)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("live_id");
        if (jsonElement36 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.LJZI(Long.valueOf(Long.parseLong(content26)));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("dou_discount_mix_info");
        if (jsonElement37 != null && (jsonElement37 instanceof JsonObject)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LJJJJIZL((AwemeSearchStructV2) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeSearchStructV2.Companion.serializer()), jsonElement37));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("geofencing_regions");
        if (jsonElement38 != null && (jsonElement38 instanceof JsonArray)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LJJLIIIJL((List) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement38));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("link_match");
        if (jsonElement39 != null && (jsonElement39 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LJZ((LinkMatchStructV2) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LinkMatchStructV2.Companion.serializer()), jsonElement39));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("aweme_acl");
        if (jsonElement40 != null && (jsonElement40 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LJIILL((AwemeACLStructV2) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeACLStructV2.Companion.serializer()), jsonElement40));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("activity");
        if (jsonElement41 != null && (jsonElement41 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LIZIZ((AwemeActivityStructV2) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeActivityStructV2.Companion.serializer()), jsonElement41));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("poi_patch_info");
        if (jsonElement42 != null && (jsonElement42 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LLIL((PoiPatchStruct) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiPatchStruct.Companion.serializer()), jsonElement42));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("live_type");
        if (jsonElement43 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LJZL(content25);
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("cloud_game");
        if (jsonElement44 != null && (jsonElement44 instanceof JsonObject)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LJJII((CloudGameStructV2) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CloudGameStructV2.Companion.serializer()), jsonElement44));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("is_first_video");
        if (jsonElement45 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LLLLLIL(Boolean.valueOf(Boolean.parseBoolean(content24)));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("video_red_packet_info");
        if (jsonElement46 != null && (jsonElement46 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LLLILZLLLI((TCVideoRedPacketStructV2) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TCVideoRedPacketStructV2.Companion.serializer()), jsonElement46));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("toutiao_reading_bar");
        if (jsonElement47 != null && (jsonElement47 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LLLIIIL((ReadingBarStructV2) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ReadingBarStructV2.Companion.serializer()), jsonElement47));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("xigua_related_bar");
        if (jsonElement48 != null && (jsonElement48 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LLLLIILLL((XiguaRelatedBarStructV2) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(XiguaRelatedBarStructV2.Companion.serializer()), jsonElement48));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("ancestor_info");
        if (jsonElement49 != null && (jsonElement49 instanceof JsonObject)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LJIIIIZZ((AncestorInfoStructV2) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AncestorInfoStructV2.Companion.serializer()), jsonElement49));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("poi_biz");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonObject)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LLIILZL((PoiBizStructV2) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PoiBizStructV2.Companion.serializer()), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("questionnaire");
        if (jsonElement51 != null && (jsonElement51 instanceof JsonObject)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LLILZIL((QuestionnaireStructV2) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(QuestionnaireStructV2.Companion.serializer()), jsonElement51));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("horizontal_type");
        if (jsonElement52 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LJJLL(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("fake_horizontal_info");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LJJJJZI((FakeHorizontalStructV2) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FakeHorizontalStructV2.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("is_karaoke");
        if (jsonElement54 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.LLLLLJLJLL(Boolean.valueOf(Boolean.parseBoolean(content22)));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("reward_statistics");
        if (jsonElement55 != null && (jsonElement55 instanceof JsonObject)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.LLJJ((RewardStatisticsStruct) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RewardStatisticsStruct.Companion.serializer()), jsonElement55));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("impression_data");
        if (jsonElement56 != null && (jsonElement56 instanceof JsonObject)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LJLIIIL((ImpressionStructV2) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ImpressionStructV2.Companion.serializer()), jsonElement56));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("recommend_collect_feedback");
        if (jsonElement57 != null && (jsonElement57 instanceof JsonObject)) {
            Json json35 = decoder.getJson();
            json35.getSerializersModule();
            newObj.LLJ((RecommendCollectStruct) json35.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RecommendCollectStruct.Companion.serializer()), jsonElement57));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("feature_tag");
        if (jsonElement58 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LJJJLIIL(Integer.valueOf(Integer.parseInt(content21)));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("is_meteor");
        if (jsonElement59 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.LLLLLLIL(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("has_viewed");
        if (jsonElement60 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LJJLJ(Integer.valueOf(Integer.parseInt(content19)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("geohash");
        if (jsonElement61 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LJJLIIIJLJLI(content18);
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("boost_info");
        if (jsonElement62 != null && (jsonElement62 instanceof JsonObject)) {
            Json json36 = decoder.getJson();
            json36.getSerializersModule();
            newObj.LJIJJ((BoostInfoStruct) json36.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BoostInfoStruct.Companion.serializer()), jsonElement62));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("story_source_type");
        if (jsonElement63 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LLL(Integer.valueOf(Integer.parseInt(content17)));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("share_from");
        if (jsonElement64 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LLJJIJIL(content16);
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("item_share");
        if (jsonElement65 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LJLJJL(Integer.valueOf(Integer.parseInt(content15)));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("suggest_words");
        if (jsonElement66 != null && (jsonElement66 instanceof JsonObject)) {
            Json json37 = decoder.getJson();
            json37.getSerializersModule();
            newObj.LLLFFI((SuggestWordsV2) json37.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SuggestWordsV2.Companion.serializer()), jsonElement66));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("shared_item");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonObject)) {
            Json json38 = decoder.getJson();
            json38.getSerializersModule();
            newObj.LLJJJJ((AwemeBaseStruct) json38.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeBaseStruct.Companion.serializer()), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("feed_diversity_survey");
        if (jsonElement68 != null && (jsonElement68 instanceof JsonObject)) {
            Json json39 = decoder.getJson();
            json39.getSerializersModule();
            newObj.LJJJLL((FeedDiversitySurveyV2) json39.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FeedDiversitySurveyV2.Companion.serializer()), jsonElement68));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("duet_origin_item");
        if (jsonElement69 != null && (jsonElement69 instanceof JsonObject)) {
            Json json40 = decoder.getJson();
            json40.getSerializersModule();
            newObj.LJJJJJL((AwemeBaseStruct) json40.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeBaseStruct.Companion.serializer()), jsonElement69));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("duet_aggregate_in_music_tab");
        if (jsonElement70 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LJJJJJ(Boolean.valueOf(Boolean.parseBoolean(content14)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("is_duet_sing");
        if (jsonElement71 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LLLLJ(Boolean.valueOf(Boolean.parseBoolean(content13)));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("comment_permission_info");
        if (jsonElement72 != null && (jsonElement72 instanceof JsonObject)) {
            Json json41 = decoder.getJson();
            json41.getSerializersModule();
            newObj.LJJIIZI((CommentPermissionInfoV2) json41.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommentPermissionInfoV2.Companion.serializer()), jsonElement72));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("no_selected_music");
        if (jsonElement73 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.LLIIIILZ(Integer.valueOf(Integer.parseInt(content12)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("original_images");
        if (jsonElement74 != null && (jsonElement74 instanceof JsonArray)) {
            Json json42 = decoder.getJson();
            json42.getSerializersModule();
            newObj.LLIIJLIL((List) json42.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ImageUrlStructV2.Companion.serializer())), jsonElement74));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("is_multi_content");
        if (jsonElement75 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LLLLLLJ(Integer.valueOf(Integer.parseInt(content11)));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("category_da");
        if (jsonElement76 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.LJIL(Integer.valueOf(Integer.parseInt(content10)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("admire_auth");
        if (jsonElement77 != null && (jsonElement77 instanceof JsonObject)) {
            Json json43 = decoder.getJson();
            json43.getSerializersModule();
            newObj.LJII((AdmireAuthV2) json43.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AdmireAuthV2.Companion.serializer()), jsonElement77));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("press_panel_info");
        if (jsonElement78 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LLILLIZIL(content9);
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("related_music_anchor");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
            Json json44 = decoder.getJson();
            json44.getSerializersModule();
            newObj.LLJILJIL((RelatedMusicAnchorStructV2) json44.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelatedMusicAnchorStructV2.Companion.serializer()), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("image_album_music_info");
        if (jsonElement80 != null && (jsonElement80 instanceof JsonObject)) {
            Json json45 = decoder.getJson();
            json45.getSerializersModule();
            newObj.LJJZZIII((ImageAlbumMusicInfoV2) json45.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ImageAlbumMusicInfoV2.Companion.serializer()), jsonElement80));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("comment_toutiao_reading_bar");
        if (jsonElement81 != null && (jsonElement81 instanceof JsonObject)) {
            Json json46 = decoder.getJson();
            json46.getSerializersModule();
            newObj.LJJIJ((ReadingBarStructV2) json46.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ReadingBarStructV2.Companion.serializer()), jsonElement81));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("comment_xigua_related_bar");
        if (jsonElement82 != null && (jsonElement82 instanceof JsonObject)) {
            Json json47 = decoder.getJson();
            json47.getSerializersModule();
            newObj.LJJIJIIJI((XiguaRelatedBarStructV2) json47.decodeFromJsonElement(BuiltinSerializersKt.getNullable(XiguaRelatedBarStructV2.Companion.serializer()), jsonElement82));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("story_ttl_minute");
        if (jsonElement83 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LLLF(Integer.valueOf(Integer.parseInt(content8)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("original_audio");
        if (jsonElement84 != null && (jsonElement84 instanceof JsonObject)) {
            Json json48 = decoder.getJson();
            json48.getSerializersModule();
            newObj.LLIIJI((OriginalAudioStructV2) json48.decodeFromJsonElement(BuiltinSerializersKt.getNullable(OriginalAudioStructV2.Companion.serializer()), jsonElement84));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("feed_event_card_info");
        if (jsonElement85 != null && (jsonElement85 instanceof JsonObject)) {
            Json json49 = decoder.getJson();
            json49.getSerializersModule();
            newObj.LJJJLZIJ((FeedEventCardInfoV2) json49.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FeedEventCardInfoV2.Companion.serializer()), jsonElement85));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("ip_attribution");
        if (jsonElement86 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LJLIL(content7);
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("xigua_extra_info");
        if (jsonElement87 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LLLLIILL(content6);
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("is_origin_text");
        if (jsonElement88 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content5)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("is_image_beat");
        if (jsonElement89 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LLLLLJIL(Boolean.valueOf(Boolean.parseBoolean(content4)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("music_promote_comment_anchor");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonObject)) {
            Json json50 = decoder.getJson();
            json50.getSerializersModule();
            newObj.LLI((MusicPromoteCommentAnchorStructV2) json50.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicPromoteCommentAnchorStructV2.Companion.serializer()), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("standard_bar_info_list");
        if (jsonElement91 != null && (jsonElement91 instanceof JsonArray)) {
            Json json51 = decoder.getJson();
            json51.getSerializersModule();
            newObj.LLJL((List) json51.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StandardBarInfoStructV2.Companion.serializer())), jsonElement91));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("lvideo_brief");
        if (jsonElement92 != null && (jsonElement92 instanceof JsonObject)) {
            Json json52 = decoder.getJson();
            json52.getSerializersModule();
            newObj.LLD((LVideoBriefStructV2) json52.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LVideoBriefStructV2.Companion.serializer()), jsonElement92));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("component_info_v2");
        if (jsonElement93 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LJJIJLIJ(content3);
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("common_bar_info");
        if (jsonElement94 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LJJIJL(content2);
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("item_warn_notification");
        if (jsonElement95 != null && (jsonElement95 instanceof JsonObject)) {
            Json json53 = decoder.getJson();
            json53.getSerializersModule();
            newObj.LJLJJLL((ItemWarnNotificationStructV2) json53.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ItemWarnNotificationStructV2.Companion.serializer()), jsonElement95));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("clip_paging");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonObject)) {
            Json json54 = decoder.getJson();
            json54.getSerializersModule();
            newObj.LJJIFFI((ClipPagingStructV2) json54.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ClipPagingStructV2.Companion.serializer()), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("animated_image_info");
        if (jsonElement97 != null && (jsonElement97 instanceof JsonObject)) {
            Json json55 = decoder.getJson();
            json55.getSerializersModule();
            newObj.LJIIL((AnimatedImageStructV2) json55.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AnimatedImageStructV2.Companion.serializer()), jsonElement97));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("packed_clips");
        if (jsonElement98 != null && (jsonElement98 instanceof JsonArray)) {
            Json json56 = decoder.getJson();
            json56.getSerializersModule();
            newObj.LLIIL((List) json56.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PackedClipStruct.Companion.serializer())), jsonElement98));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("vtag_search");
        if (jsonElement99 != null && (jsonElement99 instanceof JsonObject)) {
            Json json57 = decoder.getJson();
            json57.getSerializersModule();
            newObj.LLLL((VSearchTagStructV2) json57.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VSearchTagStructV2.Companion.serializer()), jsonElement99));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("has_business_prop");
        if (jsonElement100 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LJJLIL(Integer.valueOf(Integer.parseInt(content)));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("image_comment");
        if (jsonElement101 != null && (jsonElement101 instanceof JsonObject)) {
            Json json58 = decoder.getJson();
            json58.getSerializersModule();
            newObj.LJL((ImageCommentStructV2) json58.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ImageCommentStructV2.Companion.serializer()), jsonElement101));
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        AwemeBaseStruct value = (AwemeBaseStruct) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonEncoder jsonEncoder = (JsonEncoder) encoder;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        String str = value.LIZ;
        if (str != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            linkedHashMap.put("aweme_id", json.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        String str2 = value.LIZIZ;
        if (str2 != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            linkedHashMap.put("desc", json2.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        Long l = value.LIZJ;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json3 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json3.getSerializersModule();
            linkedHashMap.put("create_time", json3.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        UserBaseStruct userBaseStruct = value.LIZLLL;
        if (userBaseStruct != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            linkedHashMap.put("author", json4.encodeToJsonElement(UserBaseStruct.Companion.serializer(), userBaseStruct));
        }
        MusicBaseStruct musicBaseStruct = value.LJ;
        if (musicBaseStruct != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            linkedHashMap.put("music", json5.encodeToJsonElement(MusicBaseStruct.Companion.serializer(), musicBaseStruct));
        }
        List<ChallengeBaseStruct> list = value.LJFF;
        if (list != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            linkedHashMap.put("cha_list", json6.encodeToJsonElement(new ArrayListSerializer(ChallengeBaseStruct.Companion.serializer()), list));
        }
        VideoStructV2 videoStructV2 = value.LJI;
        if (videoStructV2 != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            linkedHashMap.put(UGCMonitor.TYPE_VIDEO, json7.encodeToJsonElement(VideoStructV2.Companion.serializer(), videoStructV2));
        }
        String str3 = value.LJII;
        if (str3 != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            linkedHashMap.put("share_url", json8.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        Integer num = value.LJIIIIZZ;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json9 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json9.getSerializersModule();
            linkedHashMap.put("user_digged", json9.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        AwemeStatisticsStructV2 awemeStatisticsStructV2 = value.LJIIIZ;
        if (awemeStatisticsStructV2 != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            linkedHashMap.put("statistics", json10.encodeToJsonElement(AwemeStatisticsStructV2.Companion.serializer(), awemeStatisticsStructV2));
        }
        AwemeStatusStructV2 awemeStatusStructV2 = value.LJIIJ;
        if (awemeStatusStructV2 != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            linkedHashMap.put("status", json11.encodeToJsonElement(AwemeStatusStructV2.Companion.serializer(), awemeStatusStructV2));
        }
        String str4 = value.LJIIJJI;
        if (str4 != null) {
            Json json12 = jsonEncoder.getJson();
            json12.getSerializersModule();
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, json12.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        Integer num2 = value.LJIIL;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json13 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json13.getSerializersModule();
            linkedHashMap.put("rate", json13.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        List<TextExtraStructV2> list2 = value.LJIILIIL;
        if (list2 != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            linkedHashMap.put("text_extra", json14.encodeToJsonElement(new ArrayListSerializer(TextExtraStructV2.Companion.serializer()), list2));
        }
        UrlModel urlModel = value.LJIILJJIL;
        if (urlModel != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            linkedHashMap.put("label_large", json15.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        UrlModel urlModel2 = value.LJIILL;
        if (urlModel2 != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            linkedHashMap.put("label_thumb", json16.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        Integer num3 = value.LJIILLIIL;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json17.getSerializersModule();
            linkedHashMap.put("is_top", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        UrlModel urlModel3 = value.LJIIZILJ;
        if (urlModel3 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            linkedHashMap.put("label_top", json18.encodeToJsonElement(C0E83.LIZLLL, urlModel3));
        }
        ShareStructV2 shareStructV2 = value.LJIJ;
        if (shareStructV2 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            linkedHashMap.put("share_info", json19.encodeToJsonElement(ShareStructV2.Companion.serializer(), shareStructV2));
        }
        UrlModel urlModel4 = value.LJIJI;
        if (urlModel4 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            linkedHashMap.put("label_origin_author", json20.encodeToJsonElement(C0E83.LIZLLL, urlModel4));
        }
        String str5 = value.LJIJJ;
        if (str5 != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            linkedHashMap.put("distance", json21.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        UrlModel urlModel5 = value.LJIJJLI;
        if (urlModel5 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            linkedHashMap.put("label_music_starter", json22.encodeToJsonElement(C0E83.LIZLLL, urlModel5));
        }
        UrlModel urlModel6 = value.LJIL;
        if (urlModel6 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            linkedHashMap.put("label_private", json23.encodeToJsonElement(C0E83.LIZLLL, urlModel6));
        }
        List<AwemeLabelStructV2> list3 = value.LJJ;
        if (list3 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            linkedHashMap.put("video_labels", json24.encodeToJsonElement(new ArrayListSerializer(AwemeLabelStructV2.Companion.serializer()), list3));
        }
        Boolean bool = value.LJJI;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json25 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json25.getSerializersModule();
            linkedHashMap.put("is_vr", json25.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        String str6 = value.LJJIFFI;
        if (str6 != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            linkedHashMap.put("landing_page", json26.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Boolean bool2 = value.LJJII;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json27 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json27.getSerializersModule();
            linkedHashMap.put("is_ads", json27.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        PoiStructV2 poiStructV2 = value.LJJIII;
        if (poiStructV2 != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            linkedHashMap.put("poi_info", json28.encodeToJsonElement(PoiStructV2.Companion.serializer(), poiStructV2));
        }
        Integer num4 = value.LJJIIJ;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json29 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json29.getSerializersModule();
            linkedHashMap.put("duration", json29.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Integer num5 = value.LJJIIJZLJL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json30 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json30.getSerializersModule();
            linkedHashMap.put("aweme_type", json30.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        AwemeGDAdStructV2 awemeGDAdStructV2 = value.LJJIIZ;
        if (awemeGDAdStructV2 != null) {
            Json json31 = jsonEncoder.getJson();
            json31.getSerializersModule();
            linkedHashMap.put("gd_ad", json31.encodeToJsonElement(AwemeGDAdStructV2.Companion.serializer(), awemeGDAdStructV2));
        }
        RelationDynamicLableStructV2 relationDynamicLableStructV2 = value.LJJIIZI;
        if (relationDynamicLableStructV2 != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            linkedHashMap.put("relation_label", json32.encodeToJsonElement(RelationDynamicLableStructV2.Companion.serializer(), relationDynamicLableStructV2));
        }
        RedPacketStructV2 redPacketStructV2 = value.LJJIJ;
        if (redPacketStructV2 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            linkedHashMap.put("red_packet", json33.encodeToJsonElement(RedPacketStructV2.Companion.serializer(), redPacketStructV2));
        }
        Boolean bool3 = value.LJJIJIIJI;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json34 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json34.getSerializersModule();
            linkedHashMap.put("is_fantasy", json34.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Boolean bool4 = value.LJJIJIIJIL;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json35 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json35.getSerializersModule();
            linkedHashMap.put("cmt_swt", json35.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        List<ImageInfoStructV2> list4 = value.LJJIJIL;
        if (list4 != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            linkedHashMap.put("image_infos", json36.encodeToJsonElement(new ArrayListSerializer(ImageInfoStructV2.Companion.serializer()), list4));
        }
        AwemeRiskStructV2 awemeRiskStructV2 = value.LJJIJL;
        if (awemeRiskStructV2 != null) {
            Json json37 = jsonEncoder.getJson();
            json37.getSerializersModule();
            linkedHashMap.put("risk_infos", json37.encodeToJsonElement(AwemeRiskStructV2.Companion.serializer(), awemeRiskStructV2));
        }
        Boolean bool5 = value.LJJIJLIJ;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json38 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json38.getSerializersModule();
            linkedHashMap.put("is_relieve", json38.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        UrlModel urlModel7 = value.LJJIL;
        if (urlModel7 != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            linkedHashMap.put("label_friend", json39.encodeToJsonElement(C0E83.LIZLLL, urlModel7));
        }
        String str7 = value.LJJIZ;
        if (str7 != null) {
            Json json40 = jsonEncoder.getJson();
            json40.getSerializersModule();
            linkedHashMap.put("sort_label", json40.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        List<PositionStructV2> list5 = value.LJJJ;
        if (list5 != null) {
            Json json41 = jsonEncoder.getJson();
            json41.getSerializersModule();
            linkedHashMap.put("position", json41.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list5));
        }
        List<PositionStructV2> list6 = value.LJJJI;
        if (list6 != null) {
            Json json42 = jsonEncoder.getJson();
            json42.getSerializersModule();
            linkedHashMap.put("uniqid_position", json42.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list6));
        }
        List<CommentBaseStruct> list7 = value.LJJJIL;
        if (list7 != null) {
            Json json43 = jsonEncoder.getJson();
            json43.getSerializersModule();
            linkedHashMap.put("comment_list", json43.encodeToJsonElement(new ArrayListSerializer(CommentBaseStruct.Companion.serializer()), list7));
        }
        Long l2 = value.LJJJJ;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json44 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json44.getSerializersModule();
            linkedHashMap.put("author_user_id", json44.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        Integer num6 = value.LJJJJI;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json45 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json45.getSerializersModule();
            linkedHashMap.put("bodydance_score", json45.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        List<String> list8 = value.LJJJJIZL;
        if (list8 != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            linkedHashMap.put("geofencing", json46.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list8));
        }
        Integer num7 = value.LJJJJJ;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json47 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json47.getSerializersModule();
            linkedHashMap.put("is_hash_tag", json47.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Boolean bool6 = value.LJJJJJL;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json48 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json48.getSerializersModule();
            linkedHashMap.put("is_pgcshow", json48.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        String str8 = value.LJJJJL;
        if (str8 != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            linkedHashMap.put("region", json49.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        List<VideoTextStructV2> list9 = value.LJJJJLI;
        if (list9 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            linkedHashMap.put("video_text", json50.encodeToJsonElement(new ArrayListSerializer(VideoTextStructV2.Companion.serializer()), list9));
        }
        Integer num8 = value.LJJJJLL;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json51 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json51.getSerializersModule();
            linkedHashMap.put("vr_type", json51.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        SpecialStickerStructV2 specialStickerStructV2 = value.LJJJJZ;
        if (specialStickerStructV2 != null) {
            Json json52 = jsonEncoder.getJson();
            json52.getSerializersModule();
            linkedHashMap.put("sp_sticker", json52.encodeToJsonElement(SpecialStickerStructV2.Companion.serializer(), specialStickerStructV2));
        }
        String str9 = value.LJJJJZI;
        if (str9 != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            linkedHashMap.put("ad_schedule", json53.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        Integer num9 = value.LJJJLIIL;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json54 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json54.getSerializersModule();
            linkedHashMap.put("collect_stat", json54.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        List<VideoTextStructV2> list10 = value.LJJJLL;
        if (list10 != null) {
            Json json55 = jsonEncoder.getJson();
            json55.getSerializersModule();
            linkedHashMap.put("label_top_text", json55.encodeToJsonElement(new ArrayListSerializer(VideoTextStructV2.Companion.serializer()), list10));
        }
        List<PromotionStructV2> list11 = value.LJJJLZIJ;
        if (list11 != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            linkedHashMap.put("promotions", json56.encodeToJsonElement(new ArrayListSerializer(PromotionStructV2.Companion.serializer()), list11));
        }
        String str10 = value.LJJJZ;
        if (str10 != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            linkedHashMap.put("stickers", json57.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        AwemeBaseStruct awemeBaseStruct = value.LJJL;
        if (awemeBaseStruct != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            linkedHashMap.put("forward_item", json58.encodeToJsonElement(AwemeBaseStruct.Companion.serializer(), awemeBaseStruct));
        }
        String str11 = value.LJJLI;
        if (str11 != null) {
            Json json59 = jsonEncoder.getJson();
            json59.getSerializersModule();
            linkedHashMap.put("forward_comment_id", json59.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        String str12 = value.LJJLIIIIJ;
        if (str12 != null) {
            Json json60 = jsonEncoder.getJson();
            json60.getSerializersModule();
            linkedHashMap.put("segment_longitudes", json60.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        String str13 = value.LJJLIIIJ;
        if (str13 != null) {
            Json json61 = jsonEncoder.getJson();
            json61.getSerializersModule();
            linkedHashMap.put("segment_latitudes", json61.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        String str14 = value.LJJLIIIJILLIZJL;
        if (str14 != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            linkedHashMap.put("forward_item_id", json62.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        String str15 = value.LJJLIIIJJI;
        if (str15 != null) {
            Json json63 = jsonEncoder.getJson();
            json63.getSerializersModule();
            linkedHashMap.put("group_id", json63.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        String str16 = value.LJJLIIIJJIZ;
        if (str16 != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            linkedHashMap.put("pre_forward_id", json64.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        Boolean bool7 = value.LJJLIIIJL;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json65 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json65.getSerializersModule();
            linkedHashMap.put("prevent_download", json65.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        List<PositionStructV2> list12 = value.LJJLIIIJLJLI;
        if (list12 != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            linkedHashMap.put("nickname_position", json66.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list12));
        }
        List<PositionStructV2> list13 = value.LJJLIIIJLLLLLLLZ;
        if (list13 != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            linkedHashMap.put("challenge_position", json67.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list13));
        }
        Integer num10 = value.LJJLIIJ;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json68 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json68.getSerializersModule();
            linkedHashMap.put("item_comment_settings", json68.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        DescendantStructV2 descendantStructV2 = value.LJJLIL;
        if (descendantStructV2 != null) {
            Json json69 = jsonEncoder.getJson();
            json69.getSerializersModule();
            linkedHashMap.put("descendants", json69.encodeToJsonElement(DescendantStructV2.Companion.serializer(), descendantStructV2));
        }
        RawAdDataStruct rawAdDataStruct = value.LJJLJ;
        if (rawAdDataStruct != null) {
            Json json70 = jsonEncoder.getJson();
            json70.getSerializersModule();
            linkedHashMap.put("raw_ad_data", json70.encodeToJsonElement(RawAdDataStruct.Companion.serializer(), rawAdDataStruct));
        }
        GameStructV2 gameStructV2 = value.LJJLJLI;
        if (gameStructV2 != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            linkedHashMap.put("game_info", json71.encodeToJsonElement(GameStructV2.Companion.serializer(), gameStructV2));
        }
        MicroAppStructV2 microAppStructV2 = value.LJJLL;
        if (microAppStructV2 != null) {
            Json json72 = jsonEncoder.getJson();
            json72.getSerializersModule();
            linkedHashMap.put("micro_app_info", json72.encodeToJsonElement(MicroAppStructV2.Companion.serializer(), microAppStructV2));
        }
        Boolean bool8 = value.LJJZ;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json73 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json73.getSerializersModule();
            linkedHashMap.put("with_promotional_music", json73.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        String str17 = value.LJJZZI;
        if (str17 != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            linkedHashMap.put("link_ad_data", json74.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        XiguaTaskStructV2 xiguaTaskStructV2 = value.LJJZZIII;
        if (xiguaTaskStructV2 != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            linkedHashMap.put("xigua_task", json75.encodeToJsonElement(XiguaTaskStructV2.Companion.serializer(), xiguaTaskStructV2));
        }
        CommerceActivityStructV2 commerceActivityStructV2 = value.LJL;
        if (commerceActivityStructV2 != null) {
            Json json76 = jsonEncoder.getJson();
            json76.getSerializersModule();
            linkedHashMap.put("gesture_red_packet", json76.encodeToJsonElement(CommerceActivityStructV2.Companion.serializer(), commerceActivityStructV2));
        }
        CommerceActivityStructV2 commerceActivityStructV22 = value.LJLI;
        if (commerceActivityStructV22 != null) {
            Json json77 = jsonEncoder.getJson();
            json77.getSerializersModule();
            linkedHashMap.put("activity_pendant", json77.encodeToJsonElement(CommerceActivityStructV2.Companion.serializer(), commerceActivityStructV22));
        }
        NewFaceStickerStructV2 newFaceStickerStructV2 = value.LJLIIIL;
        if (newFaceStickerStructV2 != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            linkedHashMap.put("sticker_detail", json78.encodeToJsonElement(NewFaceStickerStructV2.Companion.serializer(), newFaceStickerStructV2));
        }
        List<LongVideoStructV2> list14 = value.LJLIIL;
        if (list14 != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            linkedHashMap.put("long_video", json79.encodeToJsonElement(new ArrayListSerializer(LongVideoStructV2.Companion.serializer()), list14));
        }
        Integer num11 = value.LJLIL;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json80 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json80.getSerializersModule();
            linkedHashMap.put("item_duet", json80.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        Integer num12 = value.LJLILLLLZI;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json81 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json81.getSerializersModule();
            linkedHashMap.put("item_react", json81.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        AwemeSearchStructV2 awemeSearchStructV2 = value.LJLJI;
        if (awemeSearchStructV2 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            linkedHashMap.put("hot_info", json82.encodeToJsonElement(AwemeSearchStructV2.Companion.serializer(), awemeSearchStructV2));
        }
        Long l3 = value.LJLJJI;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json83 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json83.getSerializersModule();
            linkedHashMap.put("star_atlas_order_id", json83.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        String str18 = value.LJLJJL;
        if (str18 != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            linkedHashMap.put("label_music_starter_text", json84.encodeToJsonElement(StringSerializer.INSTANCE, str18));
        }
        Boolean bool9 = value.LJLJJLL;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json85 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json85.getSerializersModule();
            linkedHashMap.put("without_watermark", json85.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        PreloadStructV2 preloadStructV2 = value.LJLJL;
        if (preloadStructV2 != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            linkedHashMap.put("preload", json86.encodeToJsonElement(PreloadStructV2.Companion.serializer(), preloadStructV2));
        }
        String str19 = value.LJLJLJ;
        if (str19 != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            linkedHashMap.put("star_recommend_tag", json87.encodeToJsonElement(StringSerializer.INSTANCE, str19));
        }
        String str20 = value.LJLJLLL;
        if (str20 != null) {
            Json json88 = jsonEncoder.getJson();
            json88.getSerializersModule();
            linkedHashMap.put("ad_order_id", json88.encodeToJsonElement(StringSerializer.INSTANCE, str20));
        }
        String str21 = value.LJLL;
        if (str21 != null) {
            Json json89 = jsonEncoder.getJson();
            json89.getSerializersModule();
            linkedHashMap.put("open_platform_name", json89.encodeToJsonElement(StringSerializer.INSTANCE, str21));
        }
        AwemeStarAtlasStructV2 awemeStarAtlasStructV2 = value.LJLLI;
        if (awemeStarAtlasStructV2 != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            linkedHashMap.put("star_atlas_info", json90.encodeToJsonElement(AwemeStarAtlasStructV2.Companion.serializer(), awemeStarAtlasStructV2));
        }
        String str22 = value.LJLLILLLL;
        if (str22 != null) {
            Json json91 = jsonEncoder.getJson();
            json91.getSerializersModule();
            linkedHashMap.put("desc_language", json91.encodeToJsonElement(StringSerializer.INSTANCE, str22));
        }
        AwemeFloatingCardStructV2 awemeFloatingCardStructV2 = value.LJLLJ;
        if (awemeFloatingCardStructV2 != null) {
            Json json92 = jsonEncoder.getJson();
            json92.getSerializersModule();
            linkedHashMap.put("floating_card_content", json92.encodeToJsonElement(AwemeFloatingCardStructV2.Companion.serializer(), awemeFloatingCardStructV2));
        }
        List<InteractionStickerStructV2> list15 = value.LJLLL;
        if (list15 != null) {
            Json json93 = jsonEncoder.getJson();
            json93.getSerializersModule();
            linkedHashMap.put("interaction_stickers", json93.encodeToJsonElement(new ArrayListSerializer(InteractionStickerStructV2.Companion.serializer()), list15));
        }
        OpenPlatformStructV2 openPlatformStructV2 = value.LJLLLL;
        if (openPlatformStructV2 != null) {
            Json json94 = jsonEncoder.getJson();
            json94.getSerializersModule();
            linkedHashMap.put("open_platform_info", json94.encodeToJsonElement(OpenPlatformStructV2.Companion.serializer(), openPlatformStructV2));
        }
        Integer num13 = value.LJLLLLLL;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json95 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json95.getSerializersModule();
            linkedHashMap.put("ad_link_type", json95.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Integer num14 = value.LJLZ;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json96 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json96.getSerializersModule();
            linkedHashMap.put("take_down_reason", json96.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        String str23 = value.LJZ;
        if (str23 != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            linkedHashMap.put("take_down_desc", json97.encodeToJsonElement(StringSerializer.INSTANCE, str23));
        }
        String str24 = value.LJZI;
        if (str24 != null) {
            Json json98 = jsonEncoder.getJson();
            json98.getSerializersModule();
            linkedHashMap.put("simple_promotions", json98.encodeToJsonElement(StringSerializer.INSTANCE, str24));
        }
        String str25 = value.LJZL;
        if (str25 != null) {
            Json json99 = jsonEncoder.getJson();
            json99.getSerializersModule();
            linkedHashMap.put("misc_info", json99.encodeToJsonElement(StringSerializer.INSTANCE, str25));
        }
        AwemePromotionOtherStructV2 awemePromotionOtherStructV2 = value.LL;
        if (awemePromotionOtherStructV2 != null) {
            Json json100 = jsonEncoder.getJson();
            json100.getSerializersModule();
            linkedHashMap.put("promotion_other_info", json100.encodeToJsonElement(AwemePromotionOtherStructV2.Companion.serializer(), awemePromotionOtherStructV2));
        }
        List<String> list16 = value.LLD;
        if (list16 != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            linkedHashMap.put("origin_comment_ids", json101.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list16));
        }
        LIZJ(jsonEncoder, linkedHashMap, value);
        LIZLLL(jsonEncoder, linkedHashMap, value);
        jsonEncoder.encodeJsonElement(new JsonObject(linkedHashMap));
    }

    public static void LIZJ(JsonEncoder jsonEncoder, Map encodeMap, AwemeBaseStruct value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        List<CommerceConfigDataV2> list = value.LLF;
        if (list != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("commerce_config_data", json.encodeToJsonElement(new ArrayListSerializer(CommerceConfigDataV2.Companion.serializer()), list));
        }
        AwemeCommerceStickerStructV2 awemeCommerceStickerStructV2 = value.LLFF;
        if (awemeCommerceStickerStructV2 != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            encodeMap.put("commerce_sticker_info", json2.encodeToJsonElement(AwemeCommerceStickerStructV2.Companion.serializer(), awemeCommerceStickerStructV2));
        }
        Boolean bool = value.LLFFF;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json3 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json3.getSerializersModule();
            encodeMap.put("enable_top_view", json3.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        Integer num = value.LLFII;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json4 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json4.getSerializersModule();
            encodeMap.put("distribute_type", json4.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        VideoControlV2 videoControlV2 = value.LLFZ;
        if (videoControlV2 != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            encodeMap.put("video_control", json5.encodeToJsonElement(VideoControlV2.Companion.serializer(), videoControlV2));
        }
        Integer num2 = value.LLI;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json6 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json6.getSerializersModule();
            encodeMap.put("is_effect_designer", json6.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Integer num3 = value.LLIFFJFJJ;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json7 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json7.getSerializersModule();
            encodeMap.put("ad_aweme_source", json7.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        AwemeControlStructV2 awemeControlStructV2 = value.LLII;
        if (awemeControlStructV2 != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            encodeMap.put("aweme_control", json8.encodeToJsonElement(AwemeControlStructV2.Companion.serializer(), awemeControlStructV2));
        }
        Boolean bool2 = value.LLIIII;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json9 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json9.getSerializersModule();
            encodeMap.put("has_vs_entry", json9.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        RelationLabelStructV2 relationLabelStructV2 = value.LLIIIILZ;
        if (relationLabelStructV2 != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            encodeMap.put("feed_relation_label", json10.encodeToJsonElement(RelationLabelStructV2.Companion.serializer(), relationLabelStructV2));
        }
        AnchorStructV2 anchorStructV2 = value.LLIIIJ;
        if (anchorStructV2 != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            encodeMap.put("anchor", json11.encodeToJsonElement(AnchorStructV2.Companion.serializer(), anchorStructV2));
        }
        Boolean bool3 = value.LLIIIL;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json12 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json12.getSerializersModule();
            encodeMap.put("can_play", json12.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        RoomStructV2 roomStructV2 = value.LLIIIZ;
        if (roomStructV2 != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            encodeMap.put("room", json13.encodeToJsonElement(RoomStructV2.Companion.serializer(), roomStructV2));
        }
        StreamUrlStructV2 streamUrlStructV2 = value.LLIIJI;
        if (streamUrlStructV2 != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            encodeMap.put("stream_url", json14.encodeToJsonElement(StreamUrlStructV2.Companion.serializer(), streamUrlStructV2));
        }
        Integer num4 = value.LLIIJLIL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json15 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json15.getSerializersModule();
            encodeMap.put("total_user_count", json15.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Integer num5 = value.LLIIL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json16 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json16.getSerializersModule();
            encodeMap.put("digg_count", json16.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        Integer num6 = value.LLIILII;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json17.getSerializersModule();
            encodeMap.put("coins", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        MixStructV2 mixStructV2 = value.LLIILZL;
        if (mixStructV2 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("mix_info", json18.encodeToJsonElement(MixStructV2.Companion.serializer(), mixStructV2));
        }
        String str = value.LLIIZ;
        if (str != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put(MiPushMessage.KEY_TITLE, json19.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        Integer num7 = value.LLIL;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json20 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json20.getSerializersModule();
            encodeMap.put("external_video_type", json20.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Integer num8 = value.LLILII;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json21 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json21.getSerializersModule();
            encodeMap.put("personal_item_status", json21.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        String str2 = value.LLILIL;
        if (str2 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            encodeMap.put("simple_shop_seeding", json22.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        AwemeNationalTaskStructV2 awemeNationalTaskStructV2 = value.LLILL;
        if (awemeNationalTaskStructV2 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            encodeMap.put("national_task_info", json23.encodeToJsonElement(AwemeNationalTaskStructV2.Companion.serializer(), awemeNationalTaskStructV2));
        }
        AwemeACLStructV2 awemeACLStructV2 = value.LLILLIZIL;
        if (awemeACLStructV2 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            encodeMap.put("acl_info", json24.encodeToJsonElement(AwemeACLStructV2.Companion.serializer(), awemeACLStructV2));
        }
        VPAInfoStructV2 vPAInfoStructV2 = value.LLILLJJLI;
        if (vPAInfoStructV2 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("vpa_info", json25.encodeToJsonElement(VPAInfoStructV2.Companion.serializer(), vPAInfoStructV2));
        }
        Boolean bool4 = value.LLILLL;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json26 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json26.getSerializersModule();
            encodeMap.put("need_vs_entry", json26.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        MaskStructV2 maskStructV2 = value.LLILZ;
        if (maskStructV2 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            encodeMap.put("mask_info", json27.encodeToJsonElement(MaskStructV2.Companion.serializer(), maskStructV2));
        }
        AwemeAnchorStructV2 awemeAnchorStructV2 = value.LLILZIL;
        if (awemeAnchorStructV2 != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            encodeMap.put("anchor_info", json28.encodeToJsonElement(AwemeAnchorStructV2.Companion.serializer(), awemeAnchorStructV2));
        }
        VideoReplyStructV2 videoReplyStructV2 = value.LLILZLL;
        if (videoReplyStructV2 != null) {
            Json json29 = jsonEncoder.getJson();
            json29.getSerializersModule();
            encodeMap.put("video_reply_info", json29.encodeToJsonElement(VideoReplyStructV2.Companion.serializer(), videoReplyStructV2));
        }
        List<AnchorCommonStructV2> list2 = value.LLIZ;
        if (list2 != null) {
            Json json30 = jsonEncoder.getJson();
            json30.getSerializersModule();
            encodeMap.put("anchors", json30.encodeToJsonElement(new ArrayListSerializer(AnchorCommonStructV2.Companion.serializer()), list2));
        }
        String str3 = value.LLIZLLLIL;
        if (str3 != null) {
            Json json31 = jsonEncoder.getJson();
            json31.getSerializersModule();
            encodeMap.put("rawdata", json31.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        Boolean bool5 = value.LLJ;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json32 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json32.getSerializersModule();
            encodeMap.put("is_live_replay", json32.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        List<HybridLabelStructV2> list3 = value.LLJI;
        if (list3 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            encodeMap.put("hybrid_label", json33.encodeToJsonElement(new ArrayListSerializer(HybridLabelStructV2.Companion.serializer()), list3));
        }
        RelationRecommendStructV2 relationRecommendStructV2 = value.LLJIJIL;
        if (relationRecommendStructV2 != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            encodeMap.put("relation_recommend_info", json34.encodeToJsonElement(RelationRecommendStructV2.Companion.serializer(), relationRecommendStructV2));
        }
        Boolean bool6 = value.LLJILJIL;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json35 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json35.getSerializersModule();
            encodeMap.put("with_survey", json35.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Long l = value.LLJILJILJ;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json36 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json36.getSerializersModule();
            encodeMap.put("live_id", json36.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        AwemeSearchStructV2 awemeSearchStructV2 = value.LLJILLL;
        if (awemeSearchStructV2 != null) {
            Json json37 = jsonEncoder.getJson();
            json37.getSerializersModule();
            encodeMap.put("dou_discount_mix_info", json37.encodeToJsonElement(AwemeSearchStructV2.Companion.serializer(), awemeSearchStructV2));
        }
        List<String> list4 = value.LLJJ;
        if (list4 != null) {
            Json json38 = jsonEncoder.getJson();
            json38.getSerializersModule();
            encodeMap.put("geofencing_regions", json38.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list4));
        }
        LinkMatchStructV2 linkMatchStructV2 = value.LLJJI;
        if (linkMatchStructV2 != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            encodeMap.put("link_match", json39.encodeToJsonElement(LinkMatchStructV2.Companion.serializer(), linkMatchStructV2));
        }
        AwemeACLStructV2 awemeACLStructV22 = value.LLJJIII;
        if (awemeACLStructV22 != null) {
            Json json40 = jsonEncoder.getJson();
            json40.getSerializersModule();
            encodeMap.put("aweme_acl", json40.encodeToJsonElement(AwemeACLStructV2.Companion.serializer(), awemeACLStructV22));
        }
        AwemeActivityStructV2 awemeActivityStructV2 = value.LLJJIJI;
        if (awemeActivityStructV2 != null) {
            Json json41 = jsonEncoder.getJson();
            json41.getSerializersModule();
            encodeMap.put("activity", json41.encodeToJsonElement(AwemeActivityStructV2.Companion.serializer(), awemeActivityStructV2));
        }
        PoiPatchStruct poiPatchStruct = value.LLJJIJIIJIL;
        if (poiPatchStruct != null) {
            Json json42 = jsonEncoder.getJson();
            json42.getSerializersModule();
            encodeMap.put("poi_patch_info", json42.encodeToJsonElement(PoiPatchStruct.Companion.serializer(), poiPatchStruct));
        }
        String str4 = value.LLJJIJIL;
        if (str4 != null) {
            Json json43 = jsonEncoder.getJson();
            json43.getSerializersModule();
            encodeMap.put("live_type", json43.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        CloudGameStructV2 cloudGameStructV2 = value.LLJJJ;
        if (cloudGameStructV2 != null) {
            Json json44 = jsonEncoder.getJson();
            json44.getSerializersModule();
            encodeMap.put("cloud_game", json44.encodeToJsonElement(CloudGameStructV2.Companion.serializer(), cloudGameStructV2));
        }
        Boolean bool7 = value.LLJJJIL;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json45 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json45.getSerializersModule();
            encodeMap.put("is_first_video", json45.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        TCVideoRedPacketStructV2 tCVideoRedPacketStructV2 = value.LLJJJJ;
        if (tCVideoRedPacketStructV2 != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            encodeMap.put("video_red_packet_info", json46.encodeToJsonElement(TCVideoRedPacketStructV2.Companion.serializer(), tCVideoRedPacketStructV2));
        }
        ReadingBarStructV2 readingBarStructV2 = value.LLJJJJJIL;
        if (readingBarStructV2 != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            encodeMap.put("toutiao_reading_bar", json47.encodeToJsonElement(ReadingBarStructV2.Companion.serializer(), readingBarStructV2));
        }
        XiguaRelatedBarStructV2 xiguaRelatedBarStructV2 = value.LLJJJJLIIL;
        if (xiguaRelatedBarStructV2 != null) {
            Json json48 = jsonEncoder.getJson();
            json48.getSerializersModule();
            encodeMap.put("xigua_related_bar", json48.encodeToJsonElement(XiguaRelatedBarStructV2.Companion.serializer(), xiguaRelatedBarStructV2));
        }
        AncestorInfoStructV2 ancestorInfoStructV2 = value.LLJJL;
        if (ancestorInfoStructV2 != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            encodeMap.put("ancestor_info", json49.encodeToJsonElement(AncestorInfoStructV2.Companion.serializer(), ancestorInfoStructV2));
        }
        PoiBizStructV2 poiBizStructV2 = value.LLJJLIIIJLLLLLLLZ;
        if (poiBizStructV2 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            encodeMap.put("poi_biz", json50.encodeToJsonElement(PoiBizStructV2.Companion.serializer(), poiBizStructV2));
        }
        QuestionnaireStructV2 questionnaireStructV2 = value.LLJL;
        if (questionnaireStructV2 != null) {
            Json json51 = jsonEncoder.getJson();
            json51.getSerializersModule();
            encodeMap.put("questionnaire", json51.encodeToJsonElement(QuestionnaireStructV2.Companion.serializer(), questionnaireStructV2));
        }
        Integer num9 = value.LLJLIL;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json52 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json52.getSerializersModule();
            encodeMap.put("horizontal_type", json52.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        FakeHorizontalStructV2 fakeHorizontalStructV2 = value.LLJLILLLLZIIL;
        if (fakeHorizontalStructV2 != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            encodeMap.put("fake_horizontal_info", json53.encodeToJsonElement(FakeHorizontalStructV2.Companion.serializer(), fakeHorizontalStructV2));
        }
        Boolean bool8 = value.LLJLL;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json54 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json54.getSerializersModule();
            encodeMap.put("is_karaoke", json54.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        RewardStatisticsStruct rewardStatisticsStruct = value.LLJLLIL;
        if (rewardStatisticsStruct != null) {
            Json json55 = jsonEncoder.getJson();
            json55.getSerializersModule();
            encodeMap.put("reward_statistics", json55.encodeToJsonElement(RewardStatisticsStruct.Companion.serializer(), rewardStatisticsStruct));
        }
        ImpressionStructV2 impressionStructV2 = value.LLJLLL;
        if (impressionStructV2 != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            encodeMap.put("impression_data", json56.encodeToJsonElement(ImpressionStructV2.Companion.serializer(), impressionStructV2));
        }
        RecommendCollectStruct recommendCollectStruct = value.LLJZ;
        if (recommendCollectStruct != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            encodeMap.put("recommend_collect_feedback", json57.encodeToJsonElement(RecommendCollectStruct.Companion.serializer(), recommendCollectStruct));
        }
        Integer num10 = value.LLJZIJLIL;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json58 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json58.getSerializersModule();
            encodeMap.put("feature_tag", json58.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        Integer num11 = value.LLL;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json59 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json59.getSerializersModule();
            encodeMap.put("is_meteor", json59.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        Integer num12 = value.LLLF;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json60 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json60.getSerializersModule();
            encodeMap.put("has_viewed", json60.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        String str5 = value.LLLFF;
        if (str5 != null) {
            Json json61 = jsonEncoder.getJson();
            json61.getSerializersModule();
            encodeMap.put("geohash", json61.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        BoostInfoStruct boostInfoStruct = value.LLLFFI;
        if (boostInfoStruct != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            encodeMap.put("boost_info", json62.encodeToJsonElement(BoostInfoStruct.Companion.serializer(), boostInfoStruct));
        }
        Integer num13 = value.LLLFZ;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json63 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json63.getSerializersModule();
            encodeMap.put("story_source_type", json63.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        String str6 = value.LLLI;
        if (str6 != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            encodeMap.put("share_from", json64.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Integer num14 = value.LLLII;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json65 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json65.getSerializersModule();
            encodeMap.put("item_share", json65.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        SuggestWordsV2 suggestWordsV2 = value.LLLIIII;
        if (suggestWordsV2 != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            encodeMap.put("suggest_words", json66.encodeToJsonElement(SuggestWordsV2.Companion.serializer(), suggestWordsV2));
        }
        AwemeBaseStruct awemeBaseStruct = value.LLLIIIIL;
        if (awemeBaseStruct != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            encodeMap.put("shared_item", json67.encodeToJsonElement(AwemeBaseStruct.Companion.serializer(), awemeBaseStruct));
        }
        FeedDiversitySurveyV2 feedDiversitySurveyV2 = value.LLLIIIL;
        if (feedDiversitySurveyV2 != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            encodeMap.put("feed_diversity_survey", json68.encodeToJsonElement(FeedDiversitySurveyV2.Companion.serializer(), feedDiversitySurveyV2));
        }
        AwemeBaseStruct awemeBaseStruct2 = value.LLLIIL;
        if (awemeBaseStruct2 != null) {
            Json json69 = jsonEncoder.getJson();
            json69.getSerializersModule();
            encodeMap.put("duet_origin_item", json69.encodeToJsonElement(AwemeBaseStruct.Companion.serializer(), awemeBaseStruct2));
        }
        Boolean bool9 = value.LLLIILIL;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json70 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json70.getSerializersModule();
            encodeMap.put("duet_aggregate_in_music_tab", json70.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        Boolean bool10 = value.LLLIL;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json71 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json71.getSerializersModule();
            encodeMap.put("is_duet_sing", json71.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        CommentPermissionInfoV2 commentPermissionInfoV2 = value.LLLILZ;
        if (commentPermissionInfoV2 != null) {
            Json json72 = jsonEncoder.getJson();
            json72.getSerializersModule();
            encodeMap.put("comment_permission_info", json72.encodeToJsonElement(CommentPermissionInfoV2.Companion.serializer(), commentPermissionInfoV2));
        }
        Integer num15 = value.LLLILZJ;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json73 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json73.getSerializersModule();
            encodeMap.put("no_selected_music", json73.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        List<ImageUrlStructV2> list5 = value.LLLILZLLLI;
        if (list5 != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            encodeMap.put("original_images", json74.encodeToJsonElement(new ArrayListSerializer(ImageUrlStructV2.Companion.serializer()), list5));
        }
        Integer num16 = value.LLLIZZ;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json75 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json75.getSerializersModule();
            encodeMap.put("is_multi_content", json75.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Integer num17 = value.LLLJ;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json76 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json76.getSerializersModule();
            encodeMap.put("category_da", json76.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        AdmireAuthV2 admireAuthV2 = value.LLLJIL;
        if (admireAuthV2 != null) {
            Json json77 = jsonEncoder.getJson();
            json77.getSerializersModule();
            encodeMap.put("admire_auth", json77.encodeToJsonElement(AdmireAuthV2.Companion.serializer(), admireAuthV2));
        }
        String str7 = value.LLLJL;
        if (str7 != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            encodeMap.put("press_panel_info", json78.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        RelatedMusicAnchorStructV2 relatedMusicAnchorStructV2 = value.LLLL;
        if (relatedMusicAnchorStructV2 != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            encodeMap.put("related_music_anchor", json79.encodeToJsonElement(RelatedMusicAnchorStructV2.Companion.serializer(), relatedMusicAnchorStructV2));
        }
        ImageAlbumMusicInfoV2 imageAlbumMusicInfoV2 = value.LLLLII;
        if (imageAlbumMusicInfoV2 != null) {
            Json json80 = jsonEncoder.getJson();
            json80.getSerializersModule();
            encodeMap.put("image_album_music_info", json80.encodeToJsonElement(ImageAlbumMusicInfoV2.Companion.serializer(), imageAlbumMusicInfoV2));
        }
        ReadingBarStructV2 readingBarStructV22 = value.LLLLIIIILLL;
        if (readingBarStructV22 != null) {
            Json json81 = jsonEncoder.getJson();
            json81.getSerializersModule();
            encodeMap.put("comment_toutiao_reading_bar", json81.encodeToJsonElement(ReadingBarStructV2.Companion.serializer(), readingBarStructV22));
        }
        XiguaRelatedBarStructV2 xiguaRelatedBarStructV22 = value.LLLLIIL;
        if (xiguaRelatedBarStructV22 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            encodeMap.put("comment_xigua_related_bar", json82.encodeToJsonElement(XiguaRelatedBarStructV2.Companion.serializer(), xiguaRelatedBarStructV22));
        }
        Integer num18 = value.LLLLIILL;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json83 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json83.getSerializersModule();
            encodeMap.put("story_ttl_minute", json83.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        OriginalAudioStructV2 originalAudioStructV2 = value.LLLLIILLL;
        if (originalAudioStructV2 != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            encodeMap.put("original_audio", json84.encodeToJsonElement(OriginalAudioStructV2.Companion.serializer(), originalAudioStructV2));
        }
        FeedEventCardInfoV2 feedEventCardInfoV2 = value.LLLLIL;
        if (feedEventCardInfoV2 != null) {
            Json json85 = jsonEncoder.getJson();
            json85.getSerializersModule();
            encodeMap.put("feed_event_card_info", json85.encodeToJsonElement(FeedEventCardInfoV2.Companion.serializer(), feedEventCardInfoV2));
        }
        String str8 = value.LLLLILI;
        if (str8 != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            encodeMap.put("ip_attribution", json86.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        String str9 = value.LLLLJ;
        if (str9 != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            encodeMap.put("xigua_extra_info", json87.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        Boolean bool11 = value.LLLLJI;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json88 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json88.getSerializersModule();
            encodeMap.put("is_origin_text", json88.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Boolean bool12 = value.LLLLL;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json89 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json89.getSerializersModule();
            encodeMap.put("is_image_beat", json89.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        MusicPromoteCommentAnchorStructV2 musicPromoteCommentAnchorStructV2 = value.LLLLLIL;
        if (musicPromoteCommentAnchorStructV2 != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            encodeMap.put("music_promote_comment_anchor", json90.encodeToJsonElement(MusicPromoteCommentAnchorStructV2.Companion.serializer(), musicPromoteCommentAnchorStructV2));
        }
        List<StandardBarInfoStructV2> list6 = value.LLLLLILLIL;
        if (list6 != null) {
            Json json91 = jsonEncoder.getJson();
            json91.getSerializersModule();
            encodeMap.put("standard_bar_info_list", json91.encodeToJsonElement(new ArrayListSerializer(StandardBarInfoStructV2.Companion.serializer()), list6));
        }
        LVideoBriefStructV2 lVideoBriefStructV2 = value.LLLLLJIL;
        if (lVideoBriefStructV2 != null) {
            Json json92 = jsonEncoder.getJson();
            json92.getSerializersModule();
            encodeMap.put("lvideo_brief", json92.encodeToJsonElement(LVideoBriefStructV2.Companion.serializer(), lVideoBriefStructV2));
        }
        String str10 = value.LLLLLJLJLL;
        if (str10 != null) {
            Json json93 = jsonEncoder.getJson();
            json93.getSerializersModule();
            encodeMap.put("component_info_v2", json93.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        String str11 = value.LLLLLL;
        if (str11 != null) {
            Json json94 = jsonEncoder.getJson();
            json94.getSerializersModule();
            encodeMap.put("common_bar_info", json94.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        ItemWarnNotificationStructV2 itemWarnNotificationStructV2 = value.LLLLLLIL;
        if (itemWarnNotificationStructV2 != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            encodeMap.put("item_warn_notification", json95.encodeToJsonElement(ItemWarnNotificationStructV2.Companion.serializer(), itemWarnNotificationStructV2));
        }
        ClipPagingStructV2 clipPagingStructV2 = value.LLLLLLJ;
        if (clipPagingStructV2 != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            encodeMap.put("clip_paging", json96.encodeToJsonElement(ClipPagingStructV2.Companion.serializer(), clipPagingStructV2));
        }
        AnimatedImageStructV2 animatedImageStructV2 = value.LLLLLLL;
        if (animatedImageStructV2 != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            encodeMap.put("animated_image_info", json97.encodeToJsonElement(AnimatedImageStructV2.Companion.serializer(), animatedImageStructV2));
        }
        List<PackedClipStruct> list7 = value.LLLLLLLLL;
        if (list7 != null) {
            Json json98 = jsonEncoder.getJson();
            json98.getSerializersModule();
            encodeMap.put("packed_clips", json98.encodeToJsonElement(new ArrayListSerializer(PackedClipStruct.Companion.serializer()), list7));
        }
        VSearchTagStructV2 vSearchTagStructV2 = value.LLLLLLLLLL;
        if (vSearchTagStructV2 != null) {
            Json json99 = jsonEncoder.getJson();
            json99.getSerializersModule();
            encodeMap.put("vtag_search", json99.encodeToJsonElement(VSearchTagStructV2.Companion.serializer(), vSearchTagStructV2));
        }
        Integer num19 = value.LLLLLLLZIL;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json100 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json100.getSerializersModule();
            encodeMap.put("has_business_prop", json100.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        ImageCommentStructV2 imageCommentStructV2 = value.LLLLLLZ;
        if (imageCommentStructV2 != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            encodeMap.put("image_comment", json101.encodeToJsonElement(ImageCommentStructV2.Companion.serializer(), imageCommentStructV2));
        }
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = (JsonDecoder) decoder;
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
        AwemeBaseStruct awemeBaseStruct = new AwemeBaseStruct();
        LIZ(jsonDecoder, jsonObj, awemeBaseStruct);
        LIZIZ(jsonDecoder, jsonObj, awemeBaseStruct);
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "visual_search_info");
        if (jsonElement != null && (jsonElement instanceof JsonObject)) {
            Json json = jsonDecoder.getJson();
            json.getSerializersModule();
            awemeBaseStruct.LLLLLLZZ = (VisualSearchStructV2) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VisualSearchStructV2.Companion.serializer()), jsonElement);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "authentication_token");
        if (jsonElement2 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            awemeBaseStruct.LLLLLZ = content13;
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "article_info");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
            Json json2 = jsonDecoder.getJson();
            json2.getSerializersModule();
            awemeBaseStruct.LLLLLZIL = (ArticleInfoStructV2) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ArticleInfoStructV2.Companion.serializer()), jsonElement3);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get((Object) "video_game_data_channel_config");
        if (jsonElement4 != null && (jsonElement4 instanceof JsonObject)) {
            Json json3 = jsonDecoder.getJson();
            json3.getSerializersModule();
            awemeBaseStruct.LLLLLZL = (VideoGameDataChannelConfigStructV2) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VideoGameDataChannelConfigStructV2.Companion.serializer()), jsonElement4);
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get((Object) "anchor_list");
        if (jsonElement5 != null && (jsonElement5 instanceof JsonObject)) {
            Json json4 = jsonDecoder.getJson();
            json4.getSerializersModule();
            awemeBaseStruct.LLLLZ = (AwemeAnchorListStructV2) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeAnchorListStructV2.Companion.serializer()), jsonElement5);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get((Object) "link_digg_data");
        if (jsonElement6 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            awemeBaseStruct.LLLLZI = content12;
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get((Object) "image_crop_ctrl");
        if (jsonElement7 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            awemeBaseStruct.LLLLZIL = Integer.valueOf(Integer.parseInt(content11));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get((Object) "is_slides");
        if (jsonElement8 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            awemeBaseStruct.LLLLZLL = Boolean.valueOf(Boolean.parseBoolean(content10));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get((Object) "is_slides_beat");
        if (jsonElement9 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            awemeBaseStruct.LLLLZLLIL = Integer.valueOf(Integer.parseInt(content9));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get((Object) "slides_music_beats");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonArray)) {
            Json json5 = jsonDecoder.getJson();
            json5.getSerializersModule();
            awemeBaseStruct.LLLLZLLLI = (int[]) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntArraySerializer.INSTANCE), jsonElement10);
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get((Object) "special_image_info");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json6 = jsonDecoder.getJson();
            json6.getSerializersModule();
            awemeBaseStruct.LLLZ = (SpecialImageStructV2) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SpecialImageStructV2.Companion.serializer()), jsonElement11);
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get((Object) "media_type");
        if (jsonElement12 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            awemeBaseStruct.LLLZI = Integer.valueOf(Integer.parseInt(content8));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get((Object) "activity_video_type");
        if (jsonElement13 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            awemeBaseStruct.LLLZIIL = Long.valueOf(Long.parseLong(content7));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get((Object) "aigc_info");
        if (jsonElement14 != null && (jsonElement14 instanceof JsonObject)) {
            Json json7 = jsonDecoder.getJson();
            json7.getSerializersModule();
            awemeBaseStruct.LLLZIL = (AwemeAigcStructV2) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeAigcStructV2.Companion.serializer()), jsonElement14);
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get((Object) "create_scale_type");
        if (jsonElement15 != null && (jsonElement15 instanceof JsonArray)) {
            Json json8 = jsonDecoder.getJson();
            json8.getSerializersModule();
            awemeBaseStruct.LLLZL = (List) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement15);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get((Object) "video_interact_info");
        if (jsonElement16 != null && (jsonElement16 instanceof JsonObject)) {
            Json json9 = jsonDecoder.getJson();
            json9.getSerializersModule();
            awemeBaseStruct.LLLZLL = (VideoInteractInfoV2) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VideoInteractInfoV2.Companion.serializer()), jsonElement16);
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get((Object) "select_episode_button");
        if (jsonElement17 != null && (jsonElement17 instanceof JsonObject)) {
            Json json10 = jsonDecoder.getJson();
            json10.getSerializersModule();
            awemeBaseStruct.LLLZLZ = (SelectEpisodeButtonStructV2) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SelectEpisodeButtonStructV2.Companion.serializer()), jsonElement17);
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get((Object) "caption");
        if (jsonElement18 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            awemeBaseStruct.LLLZZ = content6;
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get((Object) "item_title");
        if (jsonElement19 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            awemeBaseStruct.LLLZZIL = content5;
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get((Object) "crowd_pay_controller_info");
        if (jsonElement20 != null && (jsonElement20 instanceof JsonObject)) {
            Json json11 = jsonDecoder.getJson();
            json11.getSerializersModule();
            awemeBaseStruct.LLZ = (CrowdPayControllerInfoV2) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CrowdPayControllerInfoV2.Companion.serializer()), jsonElement20);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get((Object) "original");
        if (jsonElement21 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            awemeBaseStruct.LLZIL = Long.valueOf(Long.parseLong(content4));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get((Object) "comment_common_data");
        if (jsonElement22 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            awemeBaseStruct.LLZILL = content3;
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get((Object) "wanna_inter_button");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonObject)) {
            Json json12 = jsonDecoder.getJson();
            json12.getSerializersModule();
            awemeBaseStruct.LLZL = (WannaInterButtonStructV2) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(WannaInterButtonStructV2.Companion.serializer()), jsonElement23);
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get((Object) "is_24_story");
        if (jsonElement24 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            awemeBaseStruct.LLZLI = Integer.valueOf(Integer.parseInt(content2));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get((Object) "lvideo_ad_charge_config");
        if (jsonElement25 != null && (jsonElement25 instanceof JsonObject)) {
            Json json13 = jsonDecoder.getJson();
            json13.getSerializersModule();
            awemeBaseStruct.LLZLL = (LVideoAdChargeInfoV2) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LVideoAdChargeInfoV2.Companion.serializer()), jsonElement25);
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get((Object) "common_button");
        if (jsonElement26 != null && (jsonElement26 instanceof JsonObject)) {
            Json json14 = jsonDecoder.getJson();
            json14.getSerializersModule();
            awemeBaseStruct.LLZLLIL = (CommonBtnStructV2) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommonBtnStructV2.Companion.serializer()), jsonElement26);
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get((Object) "is_friend_panel");
        if (jsonElement27 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content = jsonPrimitive.getContent()) != null) {
            awemeBaseStruct.LLZLLLL = Integer.valueOf(Integer.parseInt(content));
        }
        return awemeBaseStruct;
    }

    public static void LIZLLL(JsonEncoder jsonEncoder, Map encodeMap, AwemeBaseStruct value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        VisualSearchStructV2 visualSearchStructV2 = value.LLLLLLZZ;
        if (visualSearchStructV2 != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("visual_search_info", json.encodeToJsonElement(VisualSearchStructV2.Companion.serializer(), visualSearchStructV2));
        }
        String str = value.LLLLLZ;
        if (str != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            encodeMap.put("authentication_token", json2.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        ArticleInfoStructV2 articleInfoStructV2 = value.LLLLLZIL;
        if (articleInfoStructV2 != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            encodeMap.put("article_info", json3.encodeToJsonElement(ArticleInfoStructV2.Companion.serializer(), articleInfoStructV2));
        }
        VideoGameDataChannelConfigStructV2 videoGameDataChannelConfigStructV2 = value.LLLLLZL;
        if (videoGameDataChannelConfigStructV2 != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            encodeMap.put("video_game_data_channel_config", json4.encodeToJsonElement(VideoGameDataChannelConfigStructV2.Companion.serializer(), videoGameDataChannelConfigStructV2));
        }
        AwemeAnchorListStructV2 awemeAnchorListStructV2 = value.LLLLZ;
        if (awemeAnchorListStructV2 != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            encodeMap.put("anchor_list", json5.encodeToJsonElement(AwemeAnchorListStructV2.Companion.serializer(), awemeAnchorListStructV2));
        }
        String str2 = value.LLLLZI;
        if (str2 != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            encodeMap.put("link_digg_data", json6.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        Integer num = value.LLLLZIL;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json7 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json7.getSerializersModule();
            encodeMap.put("image_crop_ctrl", json7.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Boolean bool = value.LLLLZLL;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json8 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json8.getSerializersModule();
            encodeMap.put("is_slides", json8.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        Integer num2 = value.LLLLZLLIL;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json9 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json9.getSerializersModule();
            encodeMap.put("is_slides_beat", json9.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        int[] iArr = value.LLLLZLLLI;
        if (iArr != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            encodeMap.put("slides_music_beats", json10.encodeToJsonElement(IntArraySerializer.INSTANCE, iArr));
        }
        SpecialImageStructV2 specialImageStructV2 = value.LLLZ;
        if (specialImageStructV2 != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            encodeMap.put("special_image_info", json11.encodeToJsonElement(SpecialImageStructV2.Companion.serializer(), specialImageStructV2));
        }
        Integer num3 = value.LLLZI;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json12.getSerializersModule();
            encodeMap.put("media_type", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Long l = value.LLLZIIL;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json13 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json13.getSerializersModule();
            encodeMap.put("activity_video_type", json13.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        AwemeAigcStructV2 awemeAigcStructV2 = value.LLLZIL;
        if (awemeAigcStructV2 != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            encodeMap.put("aigc_info", json14.encodeToJsonElement(AwemeAigcStructV2.Companion.serializer(), awemeAigcStructV2));
        }
        List<String> list = value.LLLZL;
        if (list != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            encodeMap.put("create_scale_type", json15.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list));
        }
        VideoInteractInfoV2 videoInteractInfoV2 = value.LLLZLL;
        if (videoInteractInfoV2 != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            encodeMap.put("video_interact_info", json16.encodeToJsonElement(VideoInteractInfoV2.Companion.serializer(), videoInteractInfoV2));
        }
        SelectEpisodeButtonStructV2 selectEpisodeButtonStructV2 = value.LLLZLZ;
        if (selectEpisodeButtonStructV2 != null) {
            Json json17 = jsonEncoder.getJson();
            json17.getSerializersModule();
            encodeMap.put("select_episode_button", json17.encodeToJsonElement(SelectEpisodeButtonStructV2.Companion.serializer(), selectEpisodeButtonStructV2));
        }
        String str3 = value.LLLZZ;
        if (str3 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("caption", json18.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        String str4 = value.LLLZZIL;
        if (str4 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("item_title", json19.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        CrowdPayControllerInfoV2 crowdPayControllerInfoV2 = value.LLZ;
        if (crowdPayControllerInfoV2 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            encodeMap.put("crowd_pay_controller_info", json20.encodeToJsonElement(CrowdPayControllerInfoV2.Companion.serializer(), crowdPayControllerInfoV2));
        }
        Long l2 = value.LLZIL;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json21 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json21.getSerializersModule();
            encodeMap.put("original", json21.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        String str5 = value.LLZILL;
        if (str5 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            encodeMap.put("comment_common_data", json22.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        WannaInterButtonStructV2 wannaInterButtonStructV2 = value.LLZL;
        if (wannaInterButtonStructV2 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            encodeMap.put("wanna_inter_button", json23.encodeToJsonElement(WannaInterButtonStructV2.Companion.serializer(), wannaInterButtonStructV2));
        }
        Integer num4 = value.LLZLI;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json24 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json24.getSerializersModule();
            encodeMap.put("is_24_story", json24.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        LVideoAdChargeInfoV2 lVideoAdChargeInfoV2 = value.LLZLL;
        if (lVideoAdChargeInfoV2 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("lvideo_ad_charge_config", json25.encodeToJsonElement(LVideoAdChargeInfoV2.Companion.serializer(), lVideoAdChargeInfoV2));
        }
        CommonBtnStructV2 commonBtnStructV2 = value.LLZLLIL;
        if (commonBtnStructV2 != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            encodeMap.put("common_button", json26.encodeToJsonElement(CommonBtnStructV2.Companion.serializer(), commonBtnStructV2));
        }
        Integer num5 = value.LLZLLLL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json27 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json27.getSerializersModule();
            encodeMap.put("is_friend_panel", json27.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
    }
}
