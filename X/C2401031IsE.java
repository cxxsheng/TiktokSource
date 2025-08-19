package X;

import com.bytedance.kmp.aweme.BranchBillboardWeeklyStructV2;
import com.bytedance.kmp.aweme.CategoryCoverStructV2;
import com.bytedance.kmp.aweme.ChallengeGuideStruct;
import com.bytedance.kmp.aweme.ChallengeStructV2;
import com.bytedance.kmp.aweme.ExternalSongStructV2;
import com.bytedance.kmp.aweme.HSVStruct;
import com.bytedance.kmp.aweme.KaraokeBaseStruct;
import com.bytedance.kmp.aweme.LunaInfo;
import com.bytedance.kmp.aweme.LunaSong;
import com.bytedance.kmp.aweme.MatchedPGCSoundStructV2;
import com.bytedance.kmp.aweme.MatchedSongStructV2;
import com.bytedance.kmp.aweme.MusicAnchorStructV2;
import com.bytedance.kmp.aweme.MusicArtistStructV2;
import com.bytedance.kmp.aweme.MusicChartRankStruct;
import com.bytedance.kmp.aweme.MusicClimaxStruct;
import com.bytedance.kmp.aweme.MusicDecorateTagStruct;
import com.bytedance.kmp.aweme.MusicDiversionStruct;
import com.bytedance.kmp.aweme.MusicImageBeatsStructV2;
import com.bytedance.kmp.aweme.MusicPermissionStruct;
import com.bytedance.kmp.aweme.MusicPreviewInfo;
import com.bytedance.kmp.aweme.MusicStructV2;
import com.bytedance.kmp.aweme.MusicTagStruct;
import com.bytedance.kmp.aweme.PositionStructV2;
import com.bytedance.kmp.aweme.PromotedMusicTagStruct;
import com.bytedance.kmp.aweme.RawMapStruct;
import com.bytedance.kmp.aweme.RelevantLinkmicWebcast;
import com.bytedance.kmp.aweme.ShareStructV2;
import com.bytedance.kmp.aweme.SongStructV2;
import com.bytedance.kmp.aweme.UnifiedMusicGroupStructV2;
import com.bytedance.kmp.aweme.UserStructV2;
import com.coremedia.iso.boxes.MetaBox;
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

/* renamed from: X.1IsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401031IsE implements KSerializer<MusicStructV2> {
    public static final C2401031IsE LIZ = new C2401031IsE();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("MusicStructV2JsonSerializer", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, MusicStructV2 newObj) {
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
        JsonPrimitive jsonPrimitive61;
        String content61;
        JsonPrimitive jsonPrimitive62;
        String content62;
        JsonPrimitive jsonPrimitive63;
        String content63;
        JsonPrimitive jsonPrimitive64;
        String content64;
        JsonPrimitive jsonPrimitive65;
        String content65;
        JsonPrimitive jsonPrimitive66;
        String content66;
        JsonPrimitive jsonPrimitive67;
        String content67;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("id");
        if (jsonElement != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
            newObj.LJJIJL(Long.valueOf(Long.parseLong(content67)));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("id_str");
        if (jsonElement2 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.LJJIJLIJ(content66);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get(MiPushMessage.KEY_TITLE);
        if (jsonElement3 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.LJLJI(content65);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("author");
        if (jsonElement4 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.LJFF(content64);
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("album");
        if (jsonElement5 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.LIZ(content63);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("cover_hd");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LJJIFFI((UrlModel) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement6));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("cover_large");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LJJII((UrlModel) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement7));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("cover_medium");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LJJIII((UrlModel) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement8));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("cover_thumb");
        if (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LJJIIJ((UrlModel) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement9));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("play_url");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LJJLIIIJJIZ((UrlModel) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement10));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("schema_url");
        if (jsonElement11 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.LJJLL(content62);
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("source_platform");
        if (jsonElement12 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.LJLI(Integer.valueOf(Integer.parseInt(content61)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("start_time");
        if (jsonElement13 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.LJLIIIL(Integer.valueOf(Integer.parseInt(content60)));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("end_time");
        if (jsonElement14 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.LJJIJ(Integer.valueOf(Integer.parseInt(content59)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("duration");
        if (jsonElement15 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.LJJIIZ(Integer.valueOf(Integer.parseInt(content58)));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get(MiPushMessage.KEY_EXTRA);
        if (jsonElement16 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LJJIJIL(content57);
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("user_count");
        if (jsonElement17 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.LJLJJLL(Integer.valueOf(Integer.parseInt(content56)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("position");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonArray)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJJLIIIJL((List) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("share_info");
        if (jsonElement19 != null && (jsonElement19 instanceof JsonObject)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LJJZZI((ShareStructV2) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ShareStructV2.Companion.serializer()), jsonElement19));
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("collect_stat");
        if (jsonElement20 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LJJI(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("status");
        if (jsonElement21 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.LJLIIL(Integer.valueOf(Integer.parseInt(content54)));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("offline_desc");
        if (jsonElement22 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LJJL(content53);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("effects_data");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LJJIIZI((UrlModel) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement23));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("owner_id");
        if (jsonElement24 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.LJJLIIIJ(content52);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("owner_nickname");
        if (jsonElement25 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LJJLIIIJILLIZJL(content51);
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("use_count_desc");
        if (jsonElement26 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LJLJJL(content50);
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("audio_track");
        if (jsonElement27 != null && (jsonElement27 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LIZLLL((UrlModel) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement27));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("bodydance_url");
        if (jsonElement28 != null && (jsonElement28 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LJIILL((UrlModel) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement28));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("bodydance_challenge");
        if (jsonElement29 != null && (jsonElement29 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LJIILIIL((ChallengeStructV2) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ChallengeStructV2.Companion.serializer()), jsonElement29));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("is_original");
        if (jsonElement30 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LJLZ(Boolean.valueOf(Boolean.parseBoolean(content49)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("challenge");
        if (jsonElement31 != null && (jsonElement31 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LJIJ((ChallengeStructV2) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ChallengeStructV2.Companion.serializer()), jsonElement31));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("billboard_rank");
        if (jsonElement32 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LJIIJJI(Integer.valueOf(Integer.parseInt(content48)));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("mid");
        if (jsonElement33 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LJJJJL(content47);
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("bodydance_challenge_id");
        if (jsonElement34 != null && (jsonElement34 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LJIILJJIL((UrlModel) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement34));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("binded_challenge_id");
        if (jsonElement35 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.LJIIL(Long.valueOf(Long.parseLong(content46)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("redirect");
        if (jsonElement36 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.LJJLJLI(Boolean.valueOf(Boolean.parseBoolean(content45)));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("is_restricted");
        if (jsonElement37 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.LJZL(Boolean.valueOf(Boolean.parseBoolean(content44)));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("author_deleted");
        if (jsonElement38 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LJI(Boolean.valueOf(Boolean.parseBoolean(content43)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("is_del_video");
        if (jsonElement39 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LJLLJ(Boolean.valueOf(Boolean.parseBoolean(content42)));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("is_video_self_see");
        if (jsonElement40 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LLD(Boolean.valueOf(Boolean.parseBoolean(content41)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("owner_handle");
        if (jsonElement41 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LJJLIIIIJ(content40);
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("author_position");
        if (jsonElement42 != null && (jsonElement42 instanceof JsonArray)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LJII((List) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement42));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("prevent_download");
        if (jsonElement43 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LJJLIIIJLJLI(Boolean.valueOf(Boolean.parseBoolean(content39)));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("music_billboard_type");
        if (jsonElement44 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LJJJJLL(Integer.valueOf(Integer.parseInt(content38)));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("music_billboard_weekly_info");
        if (jsonElement45 != null && (jsonElement45 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LJJJJZ((BranchBillboardWeeklyStructV2) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BranchBillboardWeeklyStructV2.Companion.serializer()), jsonElement45));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("category_cover_info");
        if (jsonElement46 != null && (jsonElement46 instanceof JsonObject)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LJIIZILJ((CategoryCoverStructV2) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CategoryCoverStructV2.Companion.serializer()), jsonElement46));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("is_only_owner_use");
        if (jsonElement47 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LJLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("is_video_not_recommend");
        if (jsonElement48 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LL(Boolean.valueOf(Boolean.parseBoolean(content36)));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("strong_beat_url");
        if (jsonElement49 != null && (jsonElement49 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LJLIL((UrlModel) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement49));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("unshelve_countries");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonArray)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LJLJJI((List) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("prevent_item_download_status");
        if (jsonElement51 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LJJLIIIJLLLLLLLZ(Integer.valueOf(Integer.parseInt(content35)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("external_song_info");
        if (jsonElement52 != null && (jsonElement52 instanceof JsonArray)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LJJIJIIJI((List) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ExternalSongStructV2.Companion.serializer())), jsonElement52));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("sec_uid");
        if (jsonElement53 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement53)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LJJZ(content34);
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("lyric_type");
        if (jsonElement54 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LJJJ(Integer.valueOf(Integer.parseInt(content33)));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("lyric_url");
        if (jsonElement55 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LJJJI(content32);
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("avatar_thumb");
        if (jsonElement56 != null && (jsonElement56 instanceof JsonObject)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LJIIJ((UrlModel) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement56));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("avatar_medium");
        if (jsonElement57 != null && (jsonElement57 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LJIIIZ((UrlModel) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement57));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("avatar_large");
        if (jsonElement58 != null && (jsonElement58 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LJIIIIZZ((UrlModel) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement58));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("preview_start_time");
        if (jsonElement59 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LJJLIL(Double.valueOf(Double.parseDouble(content31)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("preview_end_time");
        if (jsonElement60 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LJJLIIJ(Double.valueOf(Double.parseDouble(content30)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("cluster_id");
        if (jsonElement61 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LJJ(Long.valueOf(Long.parseLong(content29)));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("mute_share");
        if (jsonElement62 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LJJJZ(Boolean.valueOf(Boolean.parseBoolean(content28)));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("is_author_artist");
        if (jsonElement63 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LJLLI(Boolean.valueOf(Boolean.parseBoolean(content27)));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("is_pgc");
        if (jsonElement64 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.LJZI(Boolean.valueOf(Boolean.parseBoolean(content26)));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("matched_pgc_sound");
        if (jsonElement65 != null && (jsonElement65 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LJJJJ((MatchedPGCSoundStructV2) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MatchedPGCSoundStructV2.Companion.serializer()), jsonElement65));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("matched_song");
        if (jsonElement66 != null && (jsonElement66 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LJJJJI((MatchedSongStructV2) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MatchedSongStructV2.Companion.serializer()), jsonElement66));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("music_anchor");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonObject)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LJJJJLI((MusicAnchorStructV2) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicAnchorStructV2.Companion.serializer()), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("audition_duration");
        if (jsonElement68 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LJ(Integer.valueOf(Integer.parseInt(content25)));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("shoot_duration");
        if (jsonElement69 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LJJZZIII(Integer.valueOf(Integer.parseInt(content24)));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("video_duration");
        if (jsonElement70 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LJLJLJ(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("song");
        if (jsonElement71 != null && (jsonElement71 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LJL((SongStructV2) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SongStructV2.Companion.serializer()), jsonElement71));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("artist_user_infos");
        if (jsonElement72 != null && (jsonElement72 instanceof JsonArray)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LIZIZ((List) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(UserStructV2.Companion.serializer())), jsonElement72));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("music_title");
        if (jsonElement73 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.LJJJLZIJ(content22);
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("music_image_beats");
        if (jsonElement74 != null && (jsonElement74 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LJJJLIIL((MusicImageBeatsStructV2) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicImageBeatsStructV2.Companion.serializer()), jsonElement74));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("is_exempt_for_reply");
        if (jsonElement75 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LJLLL(Boolean.valueOf(Boolean.parseBoolean(content21)));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("mask_cover");
        if (jsonElement76 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.LJJJIL(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("pass_through");
        if (jsonElement77 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LJJLIIIJJI(content19);
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("clip_material_id");
        if (jsonElement78 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LJIL(Long.valueOf(Long.parseLong(content18)));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("clip_id");
        if (jsonElement79 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement79)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LJIJJLI(Long.valueOf(Long.parseLong(content17)));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("material_use_count");
        if (jsonElement80 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LJJJJJL(Long.valueOf(Long.parseLong(content16)));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("material_source");
        if (jsonElement81 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LJJJJJ(Integer.valueOf(Integer.parseInt(content15)));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("is_commerce_music");
        if (jsonElement82 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LJLLILLLL(Boolean.valueOf(Boolean.parseBoolean(content14)));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("is_original_sound");
        if (jsonElement83 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LJZ(Boolean.valueOf(Boolean.parseBoolean(content13)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("owner_ban_show_info");
        if (jsonElement84 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.LJJLI(content12);
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("is_allow_shoot");
        if (jsonElement85 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LJLJLLL(Boolean.valueOf(Boolean.parseBoolean(content11)));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("reason_type");
        if (jsonElement86 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.LJJLJ(Integer.valueOf(Integer.parseInt(content10)));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("artists");
        if (jsonElement87 != null && (jsonElement87 instanceof JsonArray)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LIZJ((List) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MusicArtistStructV2.Companion.serializer())), jsonElement87));
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("lyric_short");
        if (jsonElement88 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LJJIL(content9);
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("lyric_short_position");
        if (jsonElement89 != null && (jsonElement89 instanceof JsonArray)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LJJIZ((List) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement89));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("vcd_not_auth");
        if (jsonElement90 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement90)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LJLJL(Boolean.valueOf(Boolean.parseBoolean(content8)));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("tag_list");
        if (jsonElement91 != null && (jsonElement91 instanceof JsonArray)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LJLILLLLZI((List) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MusicTagStruct.Companion.serializer())), jsonElement91));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("dmv_auto_show");
        if (jsonElement92 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LJJIIJZLJL(Boolean.valueOf(Boolean.parseBoolean(content7)));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("matched_sound_id");
        if (jsonElement93 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LJJJJIZL(Long.valueOf(Long.parseLong(content6)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("is_matched_metadata");
        if (jsonElement94 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LJLLLL(Boolean.valueOf(Boolean.parseBoolean(content5)));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("challenge_guide");
        if (jsonElement95 != null && (jsonElement95 instanceof JsonObject)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LJIJI((ChallengeGuideStruct) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ChallengeGuideStruct.Companion.serializer()), jsonElement95));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("is_audio_url_with_cookie");
        if (jsonElement96 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement96)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LJLL(Boolean.valueOf(Boolean.parseBoolean(content4)));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("external_song_subtitle");
        if (jsonElement97 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LJJIJIIJIL(content3);
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("music_chart_ranks");
        if (jsonElement98 != null && (jsonElement98 instanceof JsonArray)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.LJJJJZI((List) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MusicChartRankStruct.Companion.serializer())), jsonElement98));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("can_background_play");
        if (jsonElement99 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LJIILLIIL(Boolean.valueOf(Boolean.parseBoolean(content2)));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("climax");
        if (jsonElement100 != null && (jsonElement100 instanceof JsonObject)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LJIJJ((MusicClimaxStruct) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicClimaxStruct.Companion.serializer()), jsonElement100));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("music_status");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LJJJLL(Integer.valueOf(Integer.parseInt(content)));
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MusicStructV2 value = (MusicStructV2) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonEncoder jsonEncoder = (JsonEncoder) encoder;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Long l = value.LIZ;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json.getSerializersModule();
            linkedHashMap.put("id", json.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        String str = value.LIZIZ;
        if (str != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            linkedHashMap.put("id_str", json2.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        String str2 = value.LIZJ;
        if (str2 != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            linkedHashMap.put(MiPushMessage.KEY_TITLE, json3.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        String str3 = value.LIZLLL;
        if (str3 != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            linkedHashMap.put("author", json4.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        String str4 = value.LJ;
        if (str4 != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            linkedHashMap.put("album", json5.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        UrlModel urlModel = value.LJFF;
        if (urlModel != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            linkedHashMap.put("cover_hd", json6.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        UrlModel urlModel2 = value.LJI;
        if (urlModel2 != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            linkedHashMap.put("cover_large", json7.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        UrlModel urlModel3 = value.LJII;
        if (urlModel3 != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            linkedHashMap.put("cover_medium", json8.encodeToJsonElement(C0E83.LIZLLL, urlModel3));
        }
        UrlModel urlModel4 = value.LJIIIIZZ;
        if (urlModel4 != null) {
            Json json9 = jsonEncoder.getJson();
            json9.getSerializersModule();
            linkedHashMap.put("cover_thumb", json9.encodeToJsonElement(C0E83.LIZLLL, urlModel4));
        }
        UrlModel urlModel5 = value.LJIIIZ;
        if (urlModel5 != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            linkedHashMap.put("play_url", json10.encodeToJsonElement(C0E83.LIZLLL, urlModel5));
        }
        String str5 = value.LJIIJ;
        if (str5 != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            linkedHashMap.put("schema_url", json11.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        Integer num = value.LJIIJJI;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json12.getSerializersModule();
            linkedHashMap.put("source_platform", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Integer num2 = value.LJIIL;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json13 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json13.getSerializersModule();
            linkedHashMap.put("start_time", json13.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Integer num3 = value.LJIILIIL;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json14 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json14.getSerializersModule();
            linkedHashMap.put("end_time", json14.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Integer num4 = value.LJIILJJIL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json15 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json15.getSerializersModule();
            linkedHashMap.put("duration", json15.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        String str6 = value.LJIILL;
        if (str6 != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, json16.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Integer num5 = value.LJIILLIIL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json17.getSerializersModule();
            linkedHashMap.put("user_count", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        List<PositionStructV2> list = value.LJIIZILJ;
        if (list != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            linkedHashMap.put("position", json18.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list));
        }
        ShareStructV2 shareStructV2 = value.LJIJ;
        if (shareStructV2 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            linkedHashMap.put("share_info", json19.encodeToJsonElement(ShareStructV2.Companion.serializer(), shareStructV2));
        }
        Integer num6 = value.LJIJI;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json20 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json20.getSerializersModule();
            linkedHashMap.put("collect_stat", json20.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        Integer num7 = value.LJIJJ;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json21 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json21.getSerializersModule();
            linkedHashMap.put("status", json21.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        String str7 = value.LJIJJLI;
        if (str7 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            linkedHashMap.put("offline_desc", json22.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        UrlModel urlModel6 = value.LJIL;
        if (urlModel6 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            linkedHashMap.put("effects_data", json23.encodeToJsonElement(C0E83.LIZLLL, urlModel6));
        }
        String str8 = value.LJJ;
        if (str8 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            linkedHashMap.put("owner_id", json24.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        String str9 = value.LJJI;
        if (str9 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            linkedHashMap.put("owner_nickname", json25.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        String str10 = value.LJJIFFI;
        if (str10 != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            linkedHashMap.put("use_count_desc", json26.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        UrlModel urlModel7 = value.LJJII;
        if (urlModel7 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            linkedHashMap.put("audio_track", json27.encodeToJsonElement(C0E83.LIZLLL, urlModel7));
        }
        UrlModel urlModel8 = value.LJJIII;
        if (urlModel8 != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            linkedHashMap.put("bodydance_url", json28.encodeToJsonElement(C0E83.LIZLLL, urlModel8));
        }
        ChallengeStructV2 challengeStructV2 = value.LJJIIJ;
        if (challengeStructV2 != null) {
            Json json29 = jsonEncoder.getJson();
            json29.getSerializersModule();
            linkedHashMap.put("bodydance_challenge", json29.encodeToJsonElement(ChallengeStructV2.Companion.serializer(), challengeStructV2));
        }
        Boolean bool = value.LJJIIJZLJL;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json30 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json30.getSerializersModule();
            linkedHashMap.put("is_original", json30.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        ChallengeStructV2 challengeStructV22 = value.LJJIIZ;
        if (challengeStructV22 != null) {
            Json json31 = jsonEncoder.getJson();
            json31.getSerializersModule();
            linkedHashMap.put("challenge", json31.encodeToJsonElement(ChallengeStructV2.Companion.serializer(), challengeStructV22));
        }
        Integer num8 = value.LJJIIZI;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json32 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json32.getSerializersModule();
            linkedHashMap.put("billboard_rank", json32.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        String str11 = value.LJJIJ;
        if (str11 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            linkedHashMap.put("mid", json33.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        UrlModel urlModel9 = value.LJJIJIIJI;
        if (urlModel9 != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            linkedHashMap.put("bodydance_challenge_id", json34.encodeToJsonElement(C0E83.LIZLLL, urlModel9));
        }
        Long l2 = value.LJJIJIIJIL;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json35 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json35.getSerializersModule();
            linkedHashMap.put("binded_challenge_id", json35.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        Boolean bool2 = value.LJJIJIL;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json36 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json36.getSerializersModule();
            linkedHashMap.put("redirect", json36.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Boolean bool3 = value.LJJIJL;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json37 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json37.getSerializersModule();
            linkedHashMap.put("is_restricted", json37.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Boolean bool4 = value.LJJIJLIJ;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json38 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json38.getSerializersModule();
            linkedHashMap.put("author_deleted", json38.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        Boolean bool5 = value.LJJIL;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json39 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json39.getSerializersModule();
            linkedHashMap.put("is_del_video", json39.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        Boolean bool6 = value.LJJIZ;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json40 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json40.getSerializersModule();
            linkedHashMap.put("is_video_self_see", json40.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        String str12 = value.LJJJ;
        if (str12 != null) {
            Json json41 = jsonEncoder.getJson();
            json41.getSerializersModule();
            linkedHashMap.put("owner_handle", json41.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        List<PositionStructV2> list2 = value.LJJJI;
        if (list2 != null) {
            Json json42 = jsonEncoder.getJson();
            json42.getSerializersModule();
            linkedHashMap.put("author_position", json42.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list2));
        }
        Boolean bool7 = value.LJJJIL;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json43 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json43.getSerializersModule();
            linkedHashMap.put("prevent_download", json43.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Integer num9 = value.LJJJJ;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json44 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json44.getSerializersModule();
            linkedHashMap.put("music_billboard_type", json44.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        BranchBillboardWeeklyStructV2 branchBillboardWeeklyStructV2 = value.LJJJJI;
        if (branchBillboardWeeklyStructV2 != null) {
            Json json45 = jsonEncoder.getJson();
            json45.getSerializersModule();
            linkedHashMap.put("music_billboard_weekly_info", json45.encodeToJsonElement(BranchBillboardWeeklyStructV2.Companion.serializer(), branchBillboardWeeklyStructV2));
        }
        CategoryCoverStructV2 categoryCoverStructV2 = value.LJJJJIZL;
        if (categoryCoverStructV2 != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            linkedHashMap.put("category_cover_info", json46.encodeToJsonElement(CategoryCoverStructV2.Companion.serializer(), categoryCoverStructV2));
        }
        Boolean bool8 = value.LJJJJJ;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json47 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json47.getSerializersModule();
            linkedHashMap.put("is_only_owner_use", json47.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        Boolean bool9 = value.LJJJJJL;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json48 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json48.getSerializersModule();
            linkedHashMap.put("is_video_not_recommend", json48.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        UrlModel urlModel10 = value.LJJJJL;
        if (urlModel10 != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            linkedHashMap.put("strong_beat_url", json49.encodeToJsonElement(C0E83.LIZLLL, urlModel10));
        }
        List<String> list3 = value.LJJJJLI;
        if (list3 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            linkedHashMap.put("unshelve_countries", json50.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list3));
        }
        Integer num10 = value.LJJJJLL;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json51 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json51.getSerializersModule();
            linkedHashMap.put("prevent_item_download_status", json51.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        List<ExternalSongStructV2> list4 = value.LJJJJZ;
        if (list4 != null) {
            Json json52 = jsonEncoder.getJson();
            json52.getSerializersModule();
            linkedHashMap.put("external_song_info", json52.encodeToJsonElement(new ArrayListSerializer(ExternalSongStructV2.Companion.serializer()), list4));
        }
        String str13 = value.LJJJJZI;
        if (str13 != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            linkedHashMap.put("sec_uid", json53.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        Integer num11 = value.LJJJLIIL;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json54 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json54.getSerializersModule();
            linkedHashMap.put("lyric_type", json54.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        String str14 = value.LJJJLL;
        if (str14 != null) {
            Json json55 = jsonEncoder.getJson();
            json55.getSerializersModule();
            linkedHashMap.put("lyric_url", json55.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        UrlModel urlModel11 = value.LJJJLZIJ;
        if (urlModel11 != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            linkedHashMap.put("avatar_thumb", json56.encodeToJsonElement(C0E83.LIZLLL, urlModel11));
        }
        UrlModel urlModel12 = value.LJJJZ;
        if (urlModel12 != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            linkedHashMap.put("avatar_medium", json57.encodeToJsonElement(C0E83.LIZLLL, urlModel12));
        }
        UrlModel urlModel13 = value.LJJL;
        if (urlModel13 != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            linkedHashMap.put("avatar_large", json58.encodeToJsonElement(C0E83.LIZLLL, urlModel13));
        }
        Double d = value.LJJLI;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            Json json59 = jsonEncoder.getJson();
            Double dValueOf = Double.valueOf(dDoubleValue);
            json59.getSerializersModule();
            linkedHashMap.put("preview_start_time", json59.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf));
        }
        Double d2 = value.LJJLIIIIJ;
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            Json json60 = jsonEncoder.getJson();
            Double dValueOf2 = Double.valueOf(dDoubleValue2);
            json60.getSerializersModule();
            linkedHashMap.put("preview_end_time", json60.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf2));
        }
        Long l3 = value.LJJLIIIJ;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json61 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json61.getSerializersModule();
            linkedHashMap.put("cluster_id", json61.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        Boolean bool10 = value.LJJLIIIJILLIZJL;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json62 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json62.getSerializersModule();
            linkedHashMap.put("mute_share", json62.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        Boolean bool11 = value.LJJLIIIJJI;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json63 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json63.getSerializersModule();
            linkedHashMap.put("is_author_artist", json63.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Boolean bool12 = value.LJJLIIIJJIZ;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json64 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json64.getSerializersModule();
            linkedHashMap.put("is_pgc", json64.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        MatchedPGCSoundStructV2 matchedPGCSoundStructV2 = value.LJJLIIIJL;
        if (matchedPGCSoundStructV2 != null) {
            Json json65 = jsonEncoder.getJson();
            json65.getSerializersModule();
            linkedHashMap.put("matched_pgc_sound", json65.encodeToJsonElement(MatchedPGCSoundStructV2.Companion.serializer(), matchedPGCSoundStructV2));
        }
        MatchedSongStructV2 matchedSongStructV2 = value.LJJLIIIJLJLI;
        if (matchedSongStructV2 != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            linkedHashMap.put("matched_song", json66.encodeToJsonElement(MatchedSongStructV2.Companion.serializer(), matchedSongStructV2));
        }
        MusicAnchorStructV2 musicAnchorStructV2 = value.LJJLIIIJLLLLLLLZ;
        if (musicAnchorStructV2 != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            linkedHashMap.put("music_anchor", json67.encodeToJsonElement(MusicAnchorStructV2.Companion.serializer(), musicAnchorStructV2));
        }
        Integer num12 = value.LJJLIIJ;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json68 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json68.getSerializersModule();
            linkedHashMap.put("audition_duration", json68.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        Integer num13 = value.LJJLIL;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json69 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json69.getSerializersModule();
            linkedHashMap.put("shoot_duration", json69.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Integer num14 = value.LJJLJ;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json70 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json70.getSerializersModule();
            linkedHashMap.put("video_duration", json70.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        SongStructV2 songStructV2 = value.LJJLJLI;
        if (songStructV2 != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            linkedHashMap.put("song", json71.encodeToJsonElement(SongStructV2.Companion.serializer(), songStructV2));
        }
        List<UserStructV2> list5 = value.LJJLL;
        if (list5 != null) {
            Json json72 = jsonEncoder.getJson();
            json72.getSerializersModule();
            linkedHashMap.put("artist_user_infos", json72.encodeToJsonElement(new ArrayListSerializer(UserStructV2.Companion.serializer()), list5));
        }
        String str15 = value.LJJZ;
        if (str15 != null) {
            Json json73 = jsonEncoder.getJson();
            json73.getSerializersModule();
            linkedHashMap.put("music_title", json73.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        MusicImageBeatsStructV2 musicImageBeatsStructV2 = value.LJJZZI;
        if (musicImageBeatsStructV2 != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            linkedHashMap.put("music_image_beats", json74.encodeToJsonElement(MusicImageBeatsStructV2.Companion.serializer(), musicImageBeatsStructV2));
        }
        Boolean bool13 = value.LJJZZIII;
        if (bool13 != null) {
            boolean zBooleanValue13 = bool13.booleanValue();
            Json json75 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json75.getSerializersModule();
            linkedHashMap.put("is_exempt_for_reply", json75.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        Integer num15 = value.LJL;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json76 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json76.getSerializersModule();
            linkedHashMap.put("mask_cover", json76.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        String str16 = value.LJLI;
        if (str16 != null) {
            Json json77 = jsonEncoder.getJson();
            json77.getSerializersModule();
            linkedHashMap.put("pass_through", json77.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        Long l4 = value.LJLIIIL;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json78 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json78.getSerializersModule();
            linkedHashMap.put("clip_material_id", json78.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Long l5 = value.LJLIIL;
        if (l5 != null) {
            long jLongValue5 = l5.longValue();
            Json json79 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json79.getSerializersModule();
            linkedHashMap.put("clip_id", json79.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        Long l6 = value.LJLIL;
        if (l6 != null) {
            long jLongValue6 = l6.longValue();
            Json json80 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json80.getSerializersModule();
            linkedHashMap.put("material_use_count", json80.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        Integer num16 = value.LJLILLLLZI;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json81 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json81.getSerializersModule();
            linkedHashMap.put("material_source", json81.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Boolean bool14 = value.LJLJI;
        if (bool14 != null) {
            boolean zBooleanValue14 = bool14.booleanValue();
            Json json82 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json82.getSerializersModule();
            linkedHashMap.put("is_commerce_music", json82.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        Boolean bool15 = value.LJLJJI;
        if (bool15 != null) {
            boolean zBooleanValue15 = bool15.booleanValue();
            Json json83 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json83.getSerializersModule();
            linkedHashMap.put("is_original_sound", json83.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        String str17 = value.LJLJJL;
        if (str17 != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            linkedHashMap.put("owner_ban_show_info", json84.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        Boolean bool16 = value.LJLJJLL;
        if (bool16 != null) {
            boolean zBooleanValue16 = bool16.booleanValue();
            Json json85 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json85.getSerializersModule();
            linkedHashMap.put("is_allow_shoot", json85.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        Integer num17 = value.LJLJL;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json86 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json86.getSerializersModule();
            linkedHashMap.put("reason_type", json86.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        List<MusicArtistStructV2> list6 = value.LJLJLJ;
        if (list6 != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            linkedHashMap.put("artists", json87.encodeToJsonElement(new ArrayListSerializer(MusicArtistStructV2.Companion.serializer()), list6));
        }
        String str18 = value.LJLJLLL;
        if (str18 != null) {
            Json json88 = jsonEncoder.getJson();
            json88.getSerializersModule();
            linkedHashMap.put("lyric_short", json88.encodeToJsonElement(StringSerializer.INSTANCE, str18));
        }
        List<PositionStructV2> list7 = value.LJLL;
        if (list7 != null) {
            Json json89 = jsonEncoder.getJson();
            json89.getSerializersModule();
            linkedHashMap.put("lyric_short_position", json89.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), list7));
        }
        Boolean bool17 = value.LJLLI;
        if (bool17 != null) {
            boolean zBooleanValue17 = bool17.booleanValue();
            Json json90 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json90.getSerializersModule();
            linkedHashMap.put("vcd_not_auth", json90.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        List<MusicTagStruct> list8 = value.LJLLILLLL;
        if (list8 != null) {
            Json json91 = jsonEncoder.getJson();
            json91.getSerializersModule();
            linkedHashMap.put("tag_list", json91.encodeToJsonElement(new ArrayListSerializer(MusicTagStruct.Companion.serializer()), list8));
        }
        Boolean bool18 = value.LJLLJ;
        if (bool18 != null) {
            boolean zBooleanValue18 = bool18.booleanValue();
            Json json92 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json92.getSerializersModule();
            linkedHashMap.put("dmv_auto_show", json92.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        Long l7 = value.LJLLL;
        if (l7 != null) {
            long jLongValue7 = l7.longValue();
            Json json93 = jsonEncoder.getJson();
            Long lValueOf7 = Long.valueOf(jLongValue7);
            json93.getSerializersModule();
            linkedHashMap.put("matched_sound_id", json93.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf7));
        }
        Boolean bool19 = value.LJLLLL;
        if (bool19 != null) {
            boolean zBooleanValue19 = bool19.booleanValue();
            Json json94 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json94.getSerializersModule();
            linkedHashMap.put("is_matched_metadata", json94.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        ChallengeGuideStruct challengeGuideStruct = value.LJLLLLLL;
        if (challengeGuideStruct != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            linkedHashMap.put("challenge_guide", json95.encodeToJsonElement(ChallengeGuideStruct.Companion.serializer(), challengeGuideStruct));
        }
        Boolean bool20 = value.LJLZ;
        if (bool20 != null) {
            boolean zBooleanValue20 = bool20.booleanValue();
            Json json96 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json96.getSerializersModule();
            linkedHashMap.put("is_audio_url_with_cookie", json96.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        String str19 = value.LJZ;
        if (str19 != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            linkedHashMap.put("external_song_subtitle", json97.encodeToJsonElement(StringSerializer.INSTANCE, str19));
        }
        List<MusicChartRankStruct> list9 = value.LJZI;
        if (list9 != null) {
            Json json98 = jsonEncoder.getJson();
            json98.getSerializersModule();
            linkedHashMap.put("music_chart_ranks", json98.encodeToJsonElement(new ArrayListSerializer(MusicChartRankStruct.Companion.serializer()), list9));
        }
        Boolean bool21 = value.LJZL;
        if (bool21 != null) {
            boolean zBooleanValue21 = bool21.booleanValue();
            Json json99 = jsonEncoder.getJson();
            Boolean boolValueOf21 = Boolean.valueOf(zBooleanValue21);
            json99.getSerializersModule();
            linkedHashMap.put("can_background_play", json99.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf21));
        }
        MusicClimaxStruct musicClimaxStruct = value.LL;
        if (musicClimaxStruct != null) {
            Json json100 = jsonEncoder.getJson();
            json100.getSerializersModule();
            linkedHashMap.put("climax", json100.encodeToJsonElement(MusicClimaxStruct.Companion.serializer(), musicClimaxStruct));
        }
        Integer num18 = value.LLD;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json101 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json101.getSerializersModule();
            linkedHashMap.put("music_status", json101.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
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
        JsonPrimitive jsonPrimitive8;
        String content8;
        JsonPrimitive jsonPrimitive9;
        String content9;
        JsonPrimitive jsonPrimitive10;
        String content10;
        JsonPrimitive jsonPrimitive11;
        String content11;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = (JsonDecoder) decoder;
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
        MusicStructV2 musicStructV2 = new MusicStructV2();
        LIZ(jsonDecoder, jsonObj, musicStructV2);
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "karaoke");
        if (jsonElement != null && (jsonElement instanceof JsonObject)) {
            Json json = jsonDecoder.getJson();
            json.getSerializersModule();
            musicStructV2.LLF = (KaraokeBaseStruct) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(KaraokeBaseStruct.Companion.serializer()), jsonElement);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "pgc_music_type");
        if (jsonElement2 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            musicStructV2.LLFF = Integer.valueOf(Integer.parseInt(content11));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "cover_color_hsv");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
            Json json2 = jsonDecoder.getJson();
            json2.getSerializersModule();
            musicStructV2.LLFFF = (HSVStruct) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HSVStruct.Companion.serializer()), jsonElement3);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get((Object) "original_musician_display_name");
        if (jsonElement4 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            musicStructV2.LLFII = content10;
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get((Object) "author_status");
        if (jsonElement5 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            musicStructV2.LLFZ = Long.valueOf(Long.parseLong(content9));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get((Object) MetaBox.TYPE);
        if (jsonElement6 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            musicStructV2.LLI = content8;
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get((Object) "permission");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonObject)) {
            Json json3 = jsonDecoder.getJson();
            json3.getSerializersModule();
            musicStructV2.LLIFFJFJJ = (MusicPermissionStruct) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicPermissionStruct.Companion.serializer()), jsonElement7);
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get((Object) "search_impr");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json4 = jsonDecoder.getJson();
            json4.getSerializersModule();
            musicStructV2.LLII = (RawMapStruct) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement8);
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get((Object) "collect_count");
        if (jsonElement9 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            musicStructV2.LLIIII = Long.valueOf(Long.parseLong(content7));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get((Object) "relevant_linkmic_webcast");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonObject)) {
            Json json5 = jsonDecoder.getJson();
            json5.getSerializersModule();
            musicStructV2.LLIIIILZ = (RelevantLinkmicWebcast) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelevantLinkmicWebcast.Companion.serializer()), jsonElement10);
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get((Object) "preview_info");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json6 = jsonDecoder.getJson();
            json6.getSerializersModule();
            musicStructV2.LLIIIJ = (MusicPreviewInfo) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicPreviewInfo.Companion.serializer()), jsonElement11);
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get((Object) "dsp_status");
        if (jsonElement12 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            musicStructV2.LLIIIL = Integer.valueOf(Integer.parseInt(content6));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get((Object) "musician_user_infos");
        if (jsonElement13 != null && (jsonElement13 instanceof JsonArray)) {
            Json json7 = jsonDecoder.getJson();
            json7.getSerializersModule();
            musicStructV2.LLIIIZ = (List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(UserStructV2.Companion.serializer())), jsonElement13);
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get((Object) "luna_info");
        if (jsonElement14 != null && (jsonElement14 instanceof JsonObject)) {
            Json json8 = jsonDecoder.getJson();
            json8.getSerializersModule();
            musicStructV2.LLIIJI = (LunaInfo) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LunaInfo.Companion.serializer()), jsonElement14);
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get((Object) "owner_thumb");
        if (jsonElement15 != null && (jsonElement15 instanceof JsonObject)) {
            Json json9 = jsonDecoder.getJson();
            json9.getSerializersModule();
            musicStructV2.LLIIJLIL = (UrlModel) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement15);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get((Object) "diversion_code");
        if (jsonElement16 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            musicStructV2.LLIIL = Integer.valueOf(Integer.parseInt(content5));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get((Object) "music_diversion");
        if (jsonElement17 != null && (jsonElement17 instanceof JsonObject)) {
            Json json10 = jsonDecoder.getJson();
            json10.getSerializersModule();
            musicStructV2.LLIILII = (MusicDiversionStruct) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicDiversionStruct.Companion.serializer()), jsonElement17);
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get((Object) "music_collect_count");
        if (jsonElement18 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            musicStructV2.LLIILZL = Long.valueOf(Long.parseLong(content4));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get((Object) "music_cover_atmosphere_color_value");
        if (jsonElement19 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            musicStructV2.LLIIZ = content3;
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get((Object) "luna_song");
        if (jsonElement20 != null && (jsonElement20 instanceof JsonObject)) {
            Json json11 = jsonDecoder.getJson();
            json11.getSerializersModule();
            musicStructV2.LLIL = (LunaSong) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LunaSong.Companion.serializer()), jsonElement20);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get((Object) "luna_color");
        if (jsonElement21 != null && (jsonElement21 instanceof JsonObject)) {
            Json json12 = jsonDecoder.getJson();
            json12.getSerializersModule();
            musicStructV2.LLILII = (RawMapStruct) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement21);
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get((Object) "dcm_info");
        if (jsonElement22 != null && (jsonElement22 instanceof JsonObject)) {
            Json json13 = jsonDecoder.getJson();
            json13.getSerializersModule();
            musicStructV2.LLILIL = (RawMapStruct) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement22);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get((Object) "music_decorate_tag");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonObject)) {
            Json json14 = jsonDecoder.getJson();
            json14.getSerializersModule();
            musicStructV2.LLILL = (MusicDecorateTagStruct) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicDecorateTagStruct.Companion.serializer()), jsonElement23);
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get((Object) "unified_music_group");
        if (jsonElement24 != null && (jsonElement24 instanceof JsonObject)) {
            Json json15 = jsonDecoder.getJson();
            json15.getSerializersModule();
            musicStructV2.LLILLIZIL = (UnifiedMusicGroupStructV2) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UnifiedMusicGroupStructV2.Companion.serializer()), jsonElement24);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get((Object) "promote_music_tag");
        if (jsonElement25 != null && (jsonElement25 instanceof JsonObject)) {
            Json json16 = jsonDecoder.getJson();
            json16.getSerializersModule();
            musicStructV2.LLILLJJLI = (PromotedMusicTagStruct) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PromotedMusicTagStruct.Companion.serializer()), jsonElement25);
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get((Object) "trend_music_start_time");
        if (jsonElement26 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            musicStructV2.LLILLL = Integer.valueOf(Integer.parseInt(content2));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get((Object) "open_owner_id");
        if (jsonElement27 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content = jsonPrimitive.getContent()) != null) {
            musicStructV2.LLILZ = content;
        }
        return musicStructV2;
    }

    public static void LIZIZ(JsonEncoder jsonEncoder, Map encodeMap, MusicStructV2 value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        KaraokeBaseStruct karaokeBaseStruct = value.LLF;
        if (karaokeBaseStruct != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("karaoke", json.encodeToJsonElement(KaraokeBaseStruct.Companion.serializer(), karaokeBaseStruct));
        }
        Integer num = value.LLFF;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json2 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json2.getSerializersModule();
            encodeMap.put("pgc_music_type", json2.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        HSVStruct hSVStruct = value.LLFFF;
        if (hSVStruct != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            encodeMap.put("cover_color_hsv", json3.encodeToJsonElement(HSVStruct.Companion.serializer(), hSVStruct));
        }
        String str = value.LLFII;
        if (str != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            encodeMap.put("original_musician_display_name", json4.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        Long l = value.LLFZ;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json5 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json5.getSerializersModule();
            encodeMap.put("author_status", json5.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        String str2 = value.LLI;
        if (str2 != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            encodeMap.put(MetaBox.TYPE, json6.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        MusicPermissionStruct musicPermissionStruct = value.LLIFFJFJJ;
        if (musicPermissionStruct != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            encodeMap.put("permission", json7.encodeToJsonElement(MusicPermissionStruct.Companion.serializer(), musicPermissionStruct));
        }
        RawMapStruct rawMapStruct = value.LLII;
        if (rawMapStruct != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            encodeMap.put("search_impr", json8.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct));
        }
        Long l2 = value.LLIIII;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json9 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json9.getSerializersModule();
            encodeMap.put("collect_count", json9.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        RelevantLinkmicWebcast relevantLinkmicWebcast = value.LLIIIILZ;
        if (relevantLinkmicWebcast != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            encodeMap.put("relevant_linkmic_webcast", json10.encodeToJsonElement(RelevantLinkmicWebcast.Companion.serializer(), relevantLinkmicWebcast));
        }
        MusicPreviewInfo musicPreviewInfo = value.LLIIIJ;
        if (musicPreviewInfo != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            encodeMap.put("preview_info", json11.encodeToJsonElement(MusicPreviewInfo.Companion.serializer(), musicPreviewInfo));
        }
        Integer num2 = value.LLIIIL;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json12.getSerializersModule();
            encodeMap.put("dsp_status", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        List<UserStructV2> list = value.LLIIIZ;
        if (list != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            encodeMap.put("musician_user_infos", json13.encodeToJsonElement(new ArrayListSerializer(UserStructV2.Companion.serializer()), list));
        }
        LunaInfo lunaInfo = value.LLIIJI;
        if (lunaInfo != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            encodeMap.put("luna_info", json14.encodeToJsonElement(LunaInfo.Companion.serializer(), lunaInfo));
        }
        UrlModel urlModel = value.LLIIJLIL;
        if (urlModel != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            encodeMap.put("owner_thumb", json15.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        Integer num3 = value.LLIIL;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json16 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json16.getSerializersModule();
            encodeMap.put("diversion_code", json16.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        MusicDiversionStruct musicDiversionStruct = value.LLIILII;
        if (musicDiversionStruct != null) {
            Json json17 = jsonEncoder.getJson();
            json17.getSerializersModule();
            encodeMap.put("music_diversion", json17.encodeToJsonElement(MusicDiversionStruct.Companion.serializer(), musicDiversionStruct));
        }
        Long l3 = value.LLIILZL;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json18 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json18.getSerializersModule();
            encodeMap.put("music_collect_count", json18.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        String str3 = value.LLIIZ;
        if (str3 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("music_cover_atmosphere_color_value", json19.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        LunaSong lunaSong = value.LLIL;
        if (lunaSong != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            encodeMap.put("luna_song", json20.encodeToJsonElement(LunaSong.Companion.serializer(), lunaSong));
        }
        RawMapStruct rawMapStruct2 = value.LLILII;
        if (rawMapStruct2 != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            encodeMap.put("luna_color", json21.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct2));
        }
        RawMapStruct rawMapStruct3 = value.LLILIL;
        if (rawMapStruct3 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            encodeMap.put("dcm_info", json22.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct3));
        }
        MusicDecorateTagStruct musicDecorateTagStruct = value.LLILL;
        if (musicDecorateTagStruct != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            encodeMap.put("music_decorate_tag", json23.encodeToJsonElement(MusicDecorateTagStruct.Companion.serializer(), musicDecorateTagStruct));
        }
        UnifiedMusicGroupStructV2 unifiedMusicGroupStructV2 = value.LLILLIZIL;
        if (unifiedMusicGroupStructV2 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            encodeMap.put("unified_music_group", json24.encodeToJsonElement(UnifiedMusicGroupStructV2.Companion.serializer(), unifiedMusicGroupStructV2));
        }
        PromotedMusicTagStruct promotedMusicTagStruct = value.LLILLJJLI;
        if (promotedMusicTagStruct != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("promote_music_tag", json25.encodeToJsonElement(PromotedMusicTagStruct.Companion.serializer(), promotedMusicTagStruct));
        }
        Integer num4 = value.LLILLL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json26 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json26.getSerializersModule();
            encodeMap.put("trend_music_start_time", json26.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        String str4 = value.LLILZ;
        if (str4 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            encodeMap.put("open_owner_id", json27.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
    }
}
