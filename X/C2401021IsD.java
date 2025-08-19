package X;

import com.bytedance.kmp.aweme.BitRateStructV2;
import com.bytedance.kmp.aweme.BranchBillboardWeeklyStructV2;
import com.bytedance.kmp.aweme.CategoryCoverStructV2;
import com.bytedance.kmp.aweme.ChallengeBaseStruct;
import com.bytedance.kmp.aweme.ChallengeGuideStruct;
import com.bytedance.kmp.aweme.ExternalSongStructV2;
import com.bytedance.kmp.aweme.HSVStruct;
import com.bytedance.kmp.aweme.KaraokeBaseStruct;
import com.bytedance.kmp.aweme.LunaInfo;
import com.bytedance.kmp.aweme.LunaSong;
import com.bytedance.kmp.aweme.MatchedPGCSoundStructV2;
import com.bytedance.kmp.aweme.MatchedSongStructV2;
import com.bytedance.kmp.aweme.MusicAnchorStructV2;
import com.bytedance.kmp.aweme.MusicArtistStructV2;
import com.bytedance.kmp.aweme.MusicBaseStruct;
import com.bytedance.kmp.aweme.MusicChartRankStruct;
import com.bytedance.kmp.aweme.MusicClimaxStruct;
import com.bytedance.kmp.aweme.MusicDecorateTagStruct;
import com.bytedance.kmp.aweme.MusicDiversionStruct;
import com.bytedance.kmp.aweme.MusicImageBeatsStructV2;
import com.bytedance.kmp.aweme.MusicPermissionStruct;
import com.bytedance.kmp.aweme.MusicPreviewInfo;
import com.bytedance.kmp.aweme.MusicTagStruct;
import com.bytedance.kmp.aweme.PositionStructV2;
import com.bytedance.kmp.aweme.PromotedMusicTagStruct;
import com.bytedance.kmp.aweme.RawMapStruct;
import com.bytedance.kmp.aweme.RelevantLinkmicWebcast;
import com.bytedance.kmp.aweme.ShareStructV2;
import com.bytedance.kmp.aweme.SongStructV2;
import com.bytedance.kmp.aweme.UnifiedMusicGroupStructV2;
import com.bytedance.kmp.aweme.UserBaseStruct;
import com.bytedance.kmp.aweme.UserStructV2;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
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

/* renamed from: X.1IsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401021IsD implements KSerializer<MusicBaseStruct> {
    public static final C2401021IsD LIZ = new C2401021IsD();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("MusicBaseStructJsonSerializer", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, MusicBaseStruct newObj) {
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("id");
        if (jsonElement != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.LLJILJILJ(Long.valueOf(Long.parseLong(content61)));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("id_str");
        if (jsonElement2 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.LLJILLL(content60);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get(MiPushMessage.KEY_TITLE);
        if (jsonElement3 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.LLLLIILL(content59);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("author");
        if (jsonElement4 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.LLI(content58);
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("album");
        if (jsonElement5 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LLF(content57);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("cover_hd");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LLILLJJLI((UrlModel) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement6));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("cover_large");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LLILLL((UrlModel) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement7));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("cover_medium");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LLILZ((UrlModel) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement8));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("cover_thumb");
        if (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LLILZIL((UrlModel) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement9));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("play_url");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LLLIIII((UrlModel) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement10));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("source_platform");
        if (jsonElement11 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.LLLL(Integer.valueOf(Integer.parseInt(content56)));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("duration");
        if (jsonElement12 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LLIZLLLIL(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get(MiPushMessage.KEY_EXTRA);
        if (jsonElement13 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.LLJILJIL(content54);
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("user_count");
        if (jsonElement14 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LLLLILI(Integer.valueOf(Integer.parseInt(content53)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("position");
        if (jsonElement15 != null && (jsonElement15 instanceof JsonArray)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LLLIIIIL((List) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement15));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("share_info");
        if (jsonElement16 != null && (jsonElement16 instanceof JsonObject)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LLLJ((ShareStructV2) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ShareStructV2.Companion.serializer()), jsonElement16));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("collect_stat");
        if (jsonElement17 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.LLILL(Integer.valueOf(Integer.parseInt(content52)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("status");
        if (jsonElement18 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LLLLII(Integer.valueOf(Integer.parseInt(content51)));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("offline_desc");
        if (jsonElement19 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LLJZ(content50);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("effects_data");
        if (jsonElement20 != null && (jsonElement20 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LLJ((UrlModel) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement20));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("owner_id");
        if (jsonElement21 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LLLFF(content49);
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("owner_nickname");
        if (jsonElement22 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LLLFFI(content48);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("use_count_desc");
        if (jsonElement23 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LLLLIL(content47);
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("audio_track");
        if (jsonElement24 != null && (jsonElement24 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLFII((UrlModel) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement24));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("is_original");
        if (jsonElement25 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.LLLLLLJ(Boolean.valueOf(Boolean.parseBoolean(content46)));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("challenge");
        if (jsonElement26 != null && (jsonElement26 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LLIIZ((ChallengeBaseStruct) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ChallengeBaseStruct.Companion.serializer()), jsonElement26));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("billboard_rank");
        if (jsonElement27 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.LLIIIZ(Integer.valueOf(Integer.parseInt(content45)));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("mid");
        if (jsonElement28 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.LLJJJJLIIL(content44);
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("binded_challenge_id");
        if (jsonElement29 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LLIIJI(Long.valueOf(Long.parseLong(content43)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("is_restricted");
        if (jsonElement30 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LLLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content42)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("author_deleted");
        if (jsonElement31 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LLIFFJFJJ(Boolean.valueOf(Boolean.parseBoolean(content41)));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("is_del_video");
        if (jsonElement32 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LLLLLJLJLL(Boolean.valueOf(Boolean.parseBoolean(content40)));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("is_video_self_see");
        if (jsonElement33 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LLLLLLZ(Boolean.valueOf(Boolean.parseBoolean(content39)));
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("owner_handle");
        if (jsonElement34 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LLLF(content38);
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("author_position");
        if (jsonElement35 != null && (jsonElement35 instanceof JsonArray)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LLII((List) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement35));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("prevent_download");
        if (jsonElement36 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LLLIIIL(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("music_billboard_type");
        if (jsonElement37 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LLJJLIIIJLLLLLLLZ(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("music_billboard_weekly_info");
        if (jsonElement38 != null && (jsonElement38 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LLJL((BranchBillboardWeeklyStructV2) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BranchBillboardWeeklyStructV2.Companion.serializer()), jsonElement38));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("category_cover_info");
        if (jsonElement39 != null && (jsonElement39 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LLIILII((CategoryCoverStructV2) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CategoryCoverStructV2.Companion.serializer()), jsonElement39));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("is_only_owner_use");
        if (jsonElement40 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LLLLLLIL(Boolean.valueOf(Boolean.parseBoolean(content35)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("is_video_not_recommend");
        if (jsonElement41 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LLLLLLLZIL(Boolean.valueOf(Boolean.parseBoolean(content34)));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("strong_beat_url");
        if (jsonElement42 != null && (jsonElement42 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LLLLIIIILLL((UrlModel) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement42));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("unshelve_countries");
        if (jsonElement43 != null && (jsonElement43 instanceof JsonArray)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LLLLIILLL((List) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement43));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("prevent_item_download_status");
        if (jsonElement44 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LLLIIL(Integer.valueOf(Integer.parseInt(content33)));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("external_song_info");
        if (jsonElement45 != null && (jsonElement45 instanceof JsonArray)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LLJI((List) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ExternalSongStructV2.Companion.serializer())), jsonElement45));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("sec_uid");
        if (jsonElement46 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LLLIZZ(content32);
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("lyric_type");
        if (jsonElement47 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LLJJIJIIJIL(Integer.valueOf(Integer.parseInt(content31)));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("lyric_url");
        if (jsonElement48 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLJJIJIL(content30);
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("avatar_thumb");
        if (jsonElement49 != null && (jsonElement49 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LLIIIL((UrlModel) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement49));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("avatar_medium");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LLIIIJ((UrlModel) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("avatar_large");
        if (jsonElement51 != null && (jsonElement51 instanceof JsonObject)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LLIIIILZ((UrlModel) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement51));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("preview_start_time");
        if (jsonElement52 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LLLILZ(Double.valueOf(Double.parseDouble(content29)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("preview_end_time");
        if (jsonElement53 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement53)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LLLIILIL(Double.valueOf(Double.parseDouble(content28)));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("cluster_id");
        if (jsonElement54 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LLILIL(Long.valueOf(Long.parseLong(content27)));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("is_commerce_music");
        if (jsonElement55 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.LLLLLJIL(Boolean.valueOf(Boolean.parseBoolean(content26)));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("is_original_sound");
        if (jsonElement56 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content25)));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("owner_ban_show_info");
        if (jsonElement57 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement57)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LLL(content24);
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("audition_duration");
        if (jsonElement58 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LLFZ(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("shoot_duration");
        if (jsonElement59 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.LLLJIL(Integer.valueOf(Integer.parseInt(content22)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("is_allow_shoot");
        if (jsonElement60 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LLLLL(Boolean.valueOf(Boolean.parseBoolean(content21)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("reason_type");
        if (jsonElement61 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.LLLILZJ(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("artists");
        if (jsonElement62 != null && (jsonElement62 instanceof JsonArray)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LLFFF((List) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MusicArtistStructV2.Companion.serializer())), jsonElement62));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("lyric_short");
        if (jsonElement63 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LLJJIII(content19);
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("lyric_short_position");
        if (jsonElement64 != null && (jsonElement64 instanceof JsonArray)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LLJJIJI((List) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PositionStructV2.Companion.serializer())), jsonElement64));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("mute_share");
        if (jsonElement65 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LLJLLL(Boolean.valueOf(Boolean.parseBoolean(content18)));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("vcd_not_auth");
        if (jsonElement66 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LLLLJ(Boolean.valueOf(Boolean.parseBoolean(content17)));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("tag_list");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonArray)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LLLLIIL((List) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MusicTagStruct.Companion.serializer())), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("dmv_auto_show");
        if (jsonElement68 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LLILZLL(Boolean.valueOf(Boolean.parseBoolean(content16)));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("is_author_artist");
        if (jsonElement69 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LLLLLILLIL(Boolean.valueOf(Boolean.parseBoolean(content15)));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("is_pgc");
        if (jsonElement70 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LLLLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content14)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("matched_sound_id");
        if (jsonElement71 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LLJJJJ(Long.valueOf(Long.parseLong(content13)));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("is_matched_metadata");
        if (jsonElement72 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.LLLLLL(Boolean.valueOf(Boolean.parseBoolean(content12)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("challenge_guide");
        if (jsonElement73 != null && (jsonElement73 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LLIL((ChallengeGuideStruct) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ChallengeGuideStruct.Companion.serializer()), jsonElement73));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("is_audio_url_with_cookie");
        if (jsonElement74 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement74)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LLLLLIL(Boolean.valueOf(Boolean.parseBoolean(content11)));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("external_song_subtitle");
        if (jsonElement75 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.LLJIJIL(content10);
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("matched_pgc_sound");
        if (jsonElement76 != null && (jsonElement76 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LLJJJ((MatchedPGCSoundStructV2) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MatchedPGCSoundStructV2.Companion.serializer()), jsonElement76));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("matched_song");
        if (jsonElement77 != null && (jsonElement77 instanceof JsonObject)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LLJJJIL((MatchedSongStructV2) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MatchedSongStructV2.Companion.serializer()), jsonElement77));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("music_chart_ranks");
        if (jsonElement78 != null && (jsonElement78 instanceof JsonArray)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LLJLIL((List) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(MusicChartRankStruct.Companion.serializer())), jsonElement78));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("can_background_play");
        if (jsonElement79 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement79)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LLIIL(Boolean.valueOf(Boolean.parseBoolean(content9)));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("climax");
        if (jsonElement80 != null && (jsonElement80 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LLILII((MusicClimaxStruct) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicClimaxStruct.Companion.serializer()), jsonElement80));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("music_status");
        if (jsonElement81 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LLJLL(Integer.valueOf(Integer.parseInt(content8)));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("video_duration");
        if (jsonElement82 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LLLLJI(Integer.valueOf(Integer.parseInt(content7)));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("music_anchor");
        if (jsonElement83 != null && (jsonElement83 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LLJJL((MusicAnchorStructV2) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicAnchorStructV2.Companion.serializer()), jsonElement83));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("karaoke");
        if (jsonElement84 != null && (jsonElement84 instanceof JsonObject)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LLJJ((KaraokeBaseStruct) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(KaraokeBaseStruct.Companion.serializer()), jsonElement84));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("cover_color_hsv");
        if (jsonElement85 != null && (jsonElement85 instanceof JsonObject)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LLILLIZIL((HSVStruct) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HSVStruct.Companion.serializer()), jsonElement85));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("pgc_music_type");
        if (jsonElement86 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LLLII(Integer.valueOf(Integer.parseInt(content6)));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("original_musician_display_name");
        if (jsonElement87 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LLJZIJLIL(content5);
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("author_status");
        if (jsonElement88 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LLIIII(Long.valueOf(Long.parseLong(content4)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get(MetaBox.TYPE);
        if (jsonElement89 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LLJJJJJIL(content3);
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("permission");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonObject)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LLLI((MusicPermissionStruct) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicPermissionStruct.Companion.serializer()), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("song");
        if (jsonElement91 != null && (jsonElement91 instanceof JsonObject)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LLLJL((SongStructV2) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SongStructV2.Companion.serializer()), jsonElement91));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("artist_user_infos");
        if (jsonElement92 != null && (jsonElement92 instanceof JsonArray)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.LLFF((List) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(UserBaseStruct.Companion.serializer())), jsonElement92));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("bit_rate");
        if (jsonElement93 != null && (jsonElement93 instanceof JsonArray)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LLIIJLIL((List) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(BitRateStructV2.Companion.serializer())), jsonElement93));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("cdn_url_expired");
        if (jsonElement94 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LLIILZL(Long.valueOf(Long.parseLong(content2)));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("relevant_linkmic_webcast");
        if (jsonElement95 != null && (jsonElement95 instanceof JsonObject)) {
            Json json35 = decoder.getJson();
            json35.getSerializersModule();
            newObj.LLLILZLLLI((RelevantLinkmicWebcast) json35.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelevantLinkmicWebcast.Companion.serializer()), jsonElement95));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("preview_info");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonObject)) {
            Json json36 = decoder.getJson();
            json36.getSerializersModule();
            newObj.LLLIL((MusicPreviewInfo) json36.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicPreviewInfo.Companion.serializer()), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("dsp_status");
        if (jsonElement97 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LLIZ(Integer.valueOf(Integer.parseInt(content)));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("musician_user_infos");
        if (jsonElement98 != null && (jsonElement98 instanceof JsonArray)) {
            Json json37 = decoder.getJson();
            json37.getSerializersModule();
            newObj.LLJLLIL((List) json37.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(UserStructV2.Companion.serializer())), jsonElement98));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("luna_info");
        if (jsonElement99 != null && (jsonElement99 instanceof JsonObject)) {
            Json json38 = decoder.getJson();
            json38.getSerializersModule();
            newObj.LLJJI((LunaInfo) json38.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LunaInfo.Companion.serializer()), jsonElement99));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("owner_thumb");
        if (jsonElement100 != null && (jsonElement100 instanceof JsonObject)) {
            Json json39 = decoder.getJson();
            json39.getSerializersModule();
            newObj.LLLFZ((UrlModel) json39.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement100));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("music_image_beats");
        if (jsonElement101 != null && (jsonElement101 instanceof JsonObject)) {
            Json json40 = decoder.getJson();
            json40.getSerializersModule();
            newObj.LLJLILLLLZIIL((MusicImageBeatsStructV2) json40.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicImageBeatsStructV2.Companion.serializer()), jsonElement101));
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MusicBaseStruct value = (MusicBaseStruct) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonEncoder jsonEncoder = (JsonEncoder) encoder;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Long lLJJIJIL = value.LJJIJIL();
        if (lLJJIJIL != null) {
            long jLongValue = lLJJIJIL.longValue();
            Json json = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json.getSerializersModule();
            linkedHashMap.put("id", json.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        String strLJJIJL = value.LJJIJL();
        if (strLJJIJL != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            linkedHashMap.put("id_str", json2.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJL));
        }
        String strLJLJJI = value.LJLJJI();
        if (strLJLJJI != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            linkedHashMap.put(MiPushMessage.KEY_TITLE, json3.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJJI));
        }
        String strLJFF = value.LJFF();
        if (strLJFF != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            linkedHashMap.put("author", json4.encodeToJsonElement(StringSerializer.INSTANCE, strLJFF));
        }
        String strLIZ = value.LIZ();
        if (strLIZ != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            linkedHashMap.put("album", json5.encodeToJsonElement(StringSerializer.INSTANCE, strLIZ));
        }
        UrlModel urlModelLJJI = value.LJJI();
        if (urlModelLJJI != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            linkedHashMap.put("cover_hd", json6.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJI));
        }
        UrlModel urlModelLJJIFFI = value.LJJIFFI();
        if (urlModelLJJIFFI != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            linkedHashMap.put("cover_large", json7.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIFFI));
        }
        UrlModel urlModelLJJII = value.LJJII();
        if (urlModelLJJII != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            linkedHashMap.put("cover_medium", json8.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJII));
        }
        UrlModel urlModelLJJIII = value.LJJIII();
        if (urlModelLJJIII != null) {
            Json json9 = jsonEncoder.getJson();
            json9.getSerializersModule();
            linkedHashMap.put("cover_thumb", json9.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIII));
        }
        UrlModel urlModelLJJLIIIJLJLI = value.LJJLIIIJLJLI();
        if (urlModelLJJLIIIJLJLI != null) {
            Json json10 = jsonEncoder.getJson();
            json10.getSerializersModule();
            linkedHashMap.put("play_url", json10.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJLIIIJLJLI));
        }
        Integer numLJLIIL = value.LJLIIL();
        if (numLJLIIL != null) {
            int iIntValue = numLJLIIL.intValue();
            Json json11 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json11.getSerializersModule();
            linkedHashMap.put("source_platform", json11.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Integer numLJJIIZ = value.LJJIIZ();
        if (numLJJIIZ != null) {
            int iIntValue2 = numLJJIIZ.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json12.getSerializersModule();
            linkedHashMap.put("duration", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        String strLJJIJIIJIL = value.LJJIJIIJIL();
        if (strLJJIJIIJIL != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, json13.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJIIJIL));
        }
        Integer numLJLJL = value.LJLJL();
        if (numLJLJL != null) {
            int iIntValue3 = numLJLJL.intValue();
            Json json14 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json14.getSerializersModule();
            linkedHashMap.put("user_count", json14.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        List<PositionStructV2> listLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            linkedHashMap.put("position", json15.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), listLJJLIIIJLLLLLLLZ));
        }
        ShareStructV2 shareStructV2LJL = value.LJL();
        if (shareStructV2LJL != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            linkedHashMap.put("share_info", json16.encodeToJsonElement(ShareStructV2.Companion.serializer(), shareStructV2LJL));
        }
        Integer numLJIL = value.LJIL();
        if (numLJIL != null) {
            int iIntValue4 = numLJIL.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json17.getSerializersModule();
            linkedHashMap.put("collect_stat", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Integer numLJLIL = value.LJLIL();
        if (numLJLIL != null) {
            int iIntValue5 = numLJLIL.intValue();
            Json json18 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json18.getSerializersModule();
            linkedHashMap.put("status", json18.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        String strLJJJZ = value.LJJJZ();
        if (strLJJJZ != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            linkedHashMap.put("offline_desc", json19.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJZ));
        }
        UrlModel urlModelLJJIIZI = value.LJJIIZI();
        if (urlModelLJJIIZI != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            linkedHashMap.put("effects_data", json20.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJIIZI));
        }
        String strLJJLIIIJ = value.LJJLIIIJ();
        if (strLJJLIIIJ != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            linkedHashMap.put("owner_id", json21.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJ));
        }
        String strLJJLIIIJILLIZJL = value.LJJLIIIJILLIZJL();
        if (strLJJLIIIJILLIZJL != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            linkedHashMap.put("owner_nickname", json22.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIJILLIZJL));
        }
        String strLJLJJLL = value.LJLJJLL();
        if (strLJLJJLL != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            linkedHashMap.put("use_count_desc", json23.encodeToJsonElement(StringSerializer.INSTANCE, strLJLJJLL));
        }
        UrlModel urlModelLIZLLL = value.LIZLLL();
        if (urlModelLIZLLL != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            linkedHashMap.put("audio_track", json24.encodeToJsonElement(C0E83.LIZLLL, urlModelLIZLLL));
        }
        Boolean boolLJLZ = value.LJLZ();
        if (boolLJLZ != null) {
            boolean zBooleanValue = boolLJLZ.booleanValue();
            Json json25 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json25.getSerializersModule();
            linkedHashMap.put("is_original", json25.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        ChallengeBaseStruct challengeBaseStructLJIJ = value.LJIJ();
        if (challengeBaseStructLJIJ != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            linkedHashMap.put("challenge", json26.encodeToJsonElement(ChallengeBaseStruct.Companion.serializer(), challengeBaseStructLJIJ));
        }
        Integer numLJIIL = value.LJIIL();
        if (numLJIIL != null) {
            int iIntValue6 = numLJIIL.intValue();
            Json json27 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json27.getSerializersModule();
            linkedHashMap.put("billboard_rank", json27.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        String strLJJJJJL = value.LJJJJJL();
        if (strLJJJJJL != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            linkedHashMap.put("mid", json28.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJJL));
        }
        Long lLJIILIIL = value.LJIILIIL();
        if (lLJIILIIL != null) {
            long jLongValue2 = lLJIILIIL.longValue();
            Json json29 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json29.getSerializersModule();
            linkedHashMap.put("binded_challenge_id", json29.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        Boolean boolLJZL = value.LJZL();
        if (boolLJZL != null) {
            boolean zBooleanValue2 = boolLJZL.booleanValue();
            Json json30 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json30.getSerializersModule();
            linkedHashMap.put("is_restricted", json30.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Boolean boolLJI = value.LJI();
        if (boolLJI != null) {
            boolean zBooleanValue3 = boolLJI.booleanValue();
            Json json31 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json31.getSerializersModule();
            linkedHashMap.put("author_deleted", json31.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Boolean boolLJLLL = value.LJLLL();
        if (boolLJLLL != null) {
            boolean zBooleanValue4 = boolLJLLL.booleanValue();
            Json json32 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json32.getSerializersModule();
            linkedHashMap.put("is_del_video", json32.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        Boolean boolLLD = value.LLD();
        if (boolLLD != null) {
            boolean zBooleanValue5 = boolLLD.booleanValue();
            Json json33 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json33.getSerializersModule();
            linkedHashMap.put("is_video_self_see", json33.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        String strLJJLIIIIJ = value.LJJLIIIIJ();
        if (strLJJLIIIIJ != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            linkedHashMap.put("owner_handle", json34.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLIIIIJ));
        }
        List<PositionStructV2> listLJII = value.LJII();
        if (listLJII != null) {
            Json json35 = jsonEncoder.getJson();
            json35.getSerializersModule();
            linkedHashMap.put("author_position", json35.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), listLJII));
        }
        Boolean boolLJJLIIJ = value.LJJLIIJ();
        if (boolLJJLIIJ != null) {
            boolean zBooleanValue6 = boolLJJLIIJ.booleanValue();
            Json json36 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json36.getSerializersModule();
            linkedHashMap.put("prevent_download", json36.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Integer numLJJJJLI = value.LJJJJLI();
        if (numLJJJJLI != null) {
            int iIntValue7 = numLJJJJLI.intValue();
            Json json37 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json37.getSerializersModule();
            linkedHashMap.put("music_billboard_type", json37.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        BranchBillboardWeeklyStructV2 branchBillboardWeeklyStructV2LJJJJLL = value.LJJJJLL();
        if (branchBillboardWeeklyStructV2LJJJJLL != null) {
            Json json38 = jsonEncoder.getJson();
            json38.getSerializersModule();
            linkedHashMap.put("music_billboard_weekly_info", json38.encodeToJsonElement(BranchBillboardWeeklyStructV2.Companion.serializer(), branchBillboardWeeklyStructV2LJJJJLL));
        }
        CategoryCoverStructV2 categoryCoverStructV2LJIILLIIL = value.LJIILLIIL();
        if (categoryCoverStructV2LJIILLIIL != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            linkedHashMap.put("category_cover_info", json39.encodeToJsonElement(CategoryCoverStructV2.Companion.serializer(), categoryCoverStructV2LJIILLIIL));
        }
        Boolean boolLJLLLLLL = value.LJLLLLLL();
        if (boolLJLLLLLL != null) {
            boolean zBooleanValue7 = boolLJLLLLLL.booleanValue();
            Json json40 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json40.getSerializersModule();
            linkedHashMap.put("is_only_owner_use", json40.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Boolean boolLL = value.LL();
        if (boolLL != null) {
            boolean zBooleanValue8 = boolLL.booleanValue();
            Json json41 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json41.getSerializersModule();
            linkedHashMap.put("is_video_not_recommend", json41.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        UrlModel urlModelLJLILLLLZI = value.LJLILLLLZI();
        if (urlModelLJLILLLLZI != null) {
            Json json42 = jsonEncoder.getJson();
            json42.getSerializersModule();
            linkedHashMap.put("strong_beat_url", json42.encodeToJsonElement(C0E83.LIZLLL, urlModelLJLILLLLZI));
        }
        List<String> listLJLJJL = value.LJLJJL();
        if (listLJLJJL != null) {
            Json json43 = jsonEncoder.getJson();
            json43.getSerializersModule();
            linkedHashMap.put("unshelve_countries", json43.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), listLJLJJL));
        }
        Integer numLJJLIL = value.LJJLIL();
        if (numLJJLIL != null) {
            int iIntValue8 = numLJJLIL.intValue();
            Json json44 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json44.getSerializersModule();
            linkedHashMap.put("prevent_item_download_status", json44.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        List<ExternalSongStructV2> listLJJIJ = value.LJJIJ();
        if (listLJJIJ != null) {
            Json json45 = jsonEncoder.getJson();
            json45.getSerializersModule();
            linkedHashMap.put("external_song_info", json45.encodeToJsonElement(new ArrayListSerializer(ExternalSongStructV2.Companion.serializer()), listLJJIJ));
        }
        String strLJJZZIII = value.LJJZZIII();
        if (strLJJZZIII != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            linkedHashMap.put("sec_uid", json46.encodeToJsonElement(StringSerializer.INSTANCE, strLJJZZIII));
        }
        Integer numLJJJI = value.LJJJI();
        if (numLJJJI != null) {
            int iIntValue9 = numLJJJI.intValue();
            Json json47 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json47.getSerializersModule();
            linkedHashMap.put("lyric_type", json47.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        String strLJJJIL = value.LJJJIL();
        if (strLJJJIL != null) {
            Json json48 = jsonEncoder.getJson();
            json48.getSerializersModule();
            linkedHashMap.put("lyric_url", json48.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJIL));
        }
        UrlModel urlModelLJIIJJI = value.LJIIJJI();
        if (urlModelLJIIJJI != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            linkedHashMap.put("avatar_thumb", json49.encodeToJsonElement(C0E83.LIZLLL, urlModelLJIIJJI));
        }
        UrlModel urlModelLJIIJ = value.LJIIJ();
        if (urlModelLJIIJ != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            linkedHashMap.put("avatar_medium", json50.encodeToJsonElement(C0E83.LIZLLL, urlModelLJIIJ));
        }
        UrlModel urlModelLJIIIZ = value.LJIIIZ();
        if (urlModelLJIIIZ != null) {
            Json json51 = jsonEncoder.getJson();
            json51.getSerializersModule();
            linkedHashMap.put("avatar_large", json51.encodeToJsonElement(C0E83.LIZLLL, urlModelLJIIIZ));
        }
        Double dLJJLL = value.LJJLL();
        if (dLJJLL != null) {
            double dDoubleValue = dLJJLL.doubleValue();
            Json json52 = jsonEncoder.getJson();
            Double dValueOf = Double.valueOf(dDoubleValue);
            json52.getSerializersModule();
            linkedHashMap.put("preview_start_time", json52.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf));
        }
        Double dLJJLJ = value.LJJLJ();
        if (dLJJLJ != null) {
            double dDoubleValue2 = dLJJLJ.doubleValue();
            Json json53 = jsonEncoder.getJson();
            Double dValueOf2 = Double.valueOf(dDoubleValue2);
            json53.getSerializersModule();
            linkedHashMap.put("preview_end_time", json53.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf2));
        }
        Long lLJIJJLI = value.LJIJJLI();
        if (lLJIJJLI != null) {
            long jLongValue3 = lLJIJJLI.longValue();
            Json json54 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json54.getSerializersModule();
            linkedHashMap.put("cluster_id", json54.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        Boolean boolLJLLJ = value.LJLLJ();
        if (boolLJLLJ != null) {
            boolean zBooleanValue9 = boolLJLLJ.booleanValue();
            Json json55 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json55.getSerializersModule();
            linkedHashMap.put("is_commerce_music", json55.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        Boolean boolLJZ = value.LJZ();
        if (boolLJZ != null) {
            boolean zBooleanValue10 = boolLJZ.booleanValue();
            Json json56 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json56.getSerializersModule();
            linkedHashMap.put("is_original_sound", json56.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        String strLJJLI = value.LJJLI();
        if (strLJJLI != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            linkedHashMap.put("owner_ban_show_info", json57.encodeToJsonElement(StringSerializer.INSTANCE, strLJJLI));
        }
        Integer numLJ = value.LJ();
        if (numLJ != null) {
            int iIntValue10 = numLJ.intValue();
            Json json58 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json58.getSerializersModule();
            linkedHashMap.put("audition_duration", json58.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        Integer numLJLI = value.LJLI();
        if (numLJLI != null) {
            int iIntValue11 = numLJLI.intValue();
            Json json59 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json59.getSerializersModule();
            linkedHashMap.put("shoot_duration", json59.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        Boolean boolLJLL = value.LJLL();
        if (boolLJLL != null) {
            boolean zBooleanValue11 = boolLJLL.booleanValue();
            Json json60 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json60.getSerializersModule();
            linkedHashMap.put("is_allow_shoot", json60.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Integer numLJJZ = value.LJJZ();
        if (numLJJZ != null) {
            int iIntValue12 = numLJJZ.intValue();
            Json json61 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json61.getSerializersModule();
            linkedHashMap.put("reason_type", json61.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        List<MusicArtistStructV2> listLIZJ = value.LIZJ();
        if (listLIZJ != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            linkedHashMap.put("artists", json62.encodeToJsonElement(new ArrayListSerializer(MusicArtistStructV2.Companion.serializer()), listLIZJ));
        }
        String strLJJIZ = value.LJJIZ();
        if (strLJJIZ != null) {
            Json json63 = jsonEncoder.getJson();
            json63.getSerializersModule();
            linkedHashMap.put("lyric_short", json63.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIZ));
        }
        List<PositionStructV2> listLJJJ = value.LJJJ();
        if (listLJJJ != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            linkedHashMap.put("lyric_short_position", json64.encodeToJsonElement(new ArrayListSerializer(PositionStructV2.Companion.serializer()), listLJJJ));
        }
        Boolean boolLJJJLZIJ = value.LJJJLZIJ();
        if (boolLJJJLZIJ != null) {
            boolean zBooleanValue12 = boolLJJJLZIJ.booleanValue();
            Json json65 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json65.getSerializersModule();
            linkedHashMap.put("mute_share", json65.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        Boolean boolLJLJLJ = value.LJLJLJ();
        if (boolLJLJLJ != null) {
            boolean zBooleanValue13 = boolLJLJLJ.booleanValue();
            Json json66 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json66.getSerializersModule();
            linkedHashMap.put("vcd_not_auth", json66.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        List<MusicTagStruct> listLJLJI = value.LJLJI();
        if (listLJLJI != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            linkedHashMap.put("tag_list", json67.encodeToJsonElement(new ArrayListSerializer(MusicTagStruct.Companion.serializer()), listLJLJI));
        }
        Boolean boolLJJIIJ = value.LJJIIJ();
        if (boolLJJIIJ != null) {
            boolean zBooleanValue14 = boolLJJIIJ.booleanValue();
            Json json68 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json68.getSerializersModule();
            linkedHashMap.put("dmv_auto_show", json68.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        Boolean boolLJLLILLLL = value.LJLLILLLL();
        if (boolLJLLILLLL != null) {
            boolean zBooleanValue15 = boolLJLLILLLL.booleanValue();
            Json json69 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json69.getSerializersModule();
            linkedHashMap.put("is_author_artist", json69.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        Boolean boolLJZI = value.LJZI();
        if (boolLJZI != null) {
            boolean zBooleanValue16 = boolLJZI.booleanValue();
            Json json70 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json70.getSerializersModule();
            linkedHashMap.put("is_pgc", json70.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        Long lLJJJJIZL = value.LJJJJIZL();
        if (lLJJJJIZL != null) {
            long jLongValue4 = lLJJJJIZL.longValue();
            Json json71 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json71.getSerializersModule();
            linkedHashMap.put("matched_sound_id", json71.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Boolean boolLJLLLL = value.LJLLLL();
        if (boolLJLLLL != null) {
            boolean zBooleanValue17 = boolLJLLLL.booleanValue();
            Json json72 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json72.getSerializersModule();
            linkedHashMap.put("is_matched_metadata", json72.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        ChallengeGuideStruct challengeGuideStructLJIJI = value.LJIJI();
        if (challengeGuideStructLJIJI != null) {
            Json json73 = jsonEncoder.getJson();
            json73.getSerializersModule();
            linkedHashMap.put("challenge_guide", json73.encodeToJsonElement(ChallengeGuideStruct.Companion.serializer(), challengeGuideStructLJIJI));
        }
        Boolean boolLJLLI = value.LJLLI();
        if (boolLJLLI != null) {
            boolean zBooleanValue18 = boolLJLLI.booleanValue();
            Json json74 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json74.getSerializersModule();
            linkedHashMap.put("is_audio_url_with_cookie", json74.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        String strLJJIJIIJI = value.LJJIJIIJI();
        if (strLJJIJIIJI != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            linkedHashMap.put("external_song_subtitle", json75.encodeToJsonElement(StringSerializer.INSTANCE, strLJJIJIIJI));
        }
        MatchedPGCSoundStructV2 matchedPGCSoundStructV2LJJJJ = value.LJJJJ();
        if (matchedPGCSoundStructV2LJJJJ != null) {
            Json json76 = jsonEncoder.getJson();
            json76.getSerializersModule();
            linkedHashMap.put("matched_pgc_sound", json76.encodeToJsonElement(MatchedPGCSoundStructV2.Companion.serializer(), matchedPGCSoundStructV2LJJJJ));
        }
        MatchedSongStructV2 matchedSongStructV2LJJJJI = value.LJJJJI();
        if (matchedSongStructV2LJJJJI != null) {
            Json json77 = jsonEncoder.getJson();
            json77.getSerializersModule();
            linkedHashMap.put("matched_song", json77.encodeToJsonElement(MatchedSongStructV2.Companion.serializer(), matchedSongStructV2LJJJJI));
        }
        List<MusicChartRankStruct> listLJJJJZ = value.LJJJJZ();
        if (listLJJJJZ != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            linkedHashMap.put("music_chart_ranks", json78.encodeToJsonElement(new ArrayListSerializer(MusicChartRankStruct.Companion.serializer()), listLJJJJZ));
        }
        Boolean boolLJIILL = value.LJIILL();
        if (boolLJIILL != null) {
            boolean zBooleanValue19 = boolLJIILL.booleanValue();
            Json json79 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json79.getSerializersModule();
            linkedHashMap.put("can_background_play", json79.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        MusicClimaxStruct musicClimaxStructLJIJJ = value.LJIJJ();
        if (musicClimaxStructLJIJJ != null) {
            Json json80 = jsonEncoder.getJson();
            json80.getSerializersModule();
            linkedHashMap.put("climax", json80.encodeToJsonElement(MusicClimaxStruct.Companion.serializer(), musicClimaxStructLJIJJ));
        }
        Integer numLJJJLIIL = value.LJJJLIIL();
        if (numLJJJLIIL != null) {
            int iIntValue13 = numLJJJLIIL.intValue();
            Json json81 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json81.getSerializersModule();
            linkedHashMap.put("music_status", json81.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Integer numLJLJLLL = value.LJLJLLL();
        if (numLJLJLLL != null) {
            int iIntValue14 = numLJLJLLL.intValue();
            Json json82 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json82.getSerializersModule();
            linkedHashMap.put("video_duration", json82.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        MusicAnchorStructV2 musicAnchorStructV2LJJJJL = value.LJJJJL();
        if (musicAnchorStructV2LJJJJL != null) {
            Json json83 = jsonEncoder.getJson();
            json83.getSerializersModule();
            linkedHashMap.put("music_anchor", json83.encodeToJsonElement(MusicAnchorStructV2.Companion.serializer(), musicAnchorStructV2LJJJJL));
        }
        KaraokeBaseStruct karaokeBaseStructLJJIJLIJ = value.LJJIJLIJ();
        if (karaokeBaseStructLJJIJLIJ != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            linkedHashMap.put("karaoke", json84.encodeToJsonElement(KaraokeBaseStruct.Companion.serializer(), karaokeBaseStructLJJIJLIJ));
        }
        HSVStruct hSVStructLJJ = value.LJJ();
        if (hSVStructLJJ != null) {
            Json json85 = jsonEncoder.getJson();
            json85.getSerializersModule();
            linkedHashMap.put("cover_color_hsv", json85.encodeToJsonElement(HSVStruct.Companion.serializer(), hSVStructLJJ));
        }
        Integer numLJJLIIIJL = value.LJJLIIIJL();
        if (numLJJLIIIJL != null) {
            int iIntValue15 = numLJJLIIIJL.intValue();
            Json json86 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json86.getSerializersModule();
            linkedHashMap.put("pgc_music_type", json86.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        String strLJJL = value.LJJL();
        if (strLJJL != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            linkedHashMap.put("original_musician_display_name", json87.encodeToJsonElement(StringSerializer.INSTANCE, strLJJL));
        }
        Long lLJIIIIZZ = value.LJIIIIZZ();
        if (lLJIIIIZZ != null) {
            long jLongValue5 = lLJIIIIZZ.longValue();
            Json json88 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json88.getSerializersModule();
            linkedHashMap.put("author_status", json88.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        String strLJJJJJ = value.LJJJJJ();
        if (strLJJJJJ != null) {
            Json json89 = jsonEncoder.getJson();
            json89.getSerializersModule();
            linkedHashMap.put(MetaBox.TYPE, json89.encodeToJsonElement(StringSerializer.INSTANCE, strLJJJJJ));
        }
        MusicPermissionStruct musicPermissionStructLJJLIIIJJIZ = value.LJJLIIIJJIZ();
        if (musicPermissionStructLJJLIIIJJIZ != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            linkedHashMap.put("permission", json90.encodeToJsonElement(MusicPermissionStruct.Companion.serializer(), musicPermissionStructLJJLIIIJJIZ));
        }
        SongStructV2 songStructV2LJLIIIL = value.LJLIIIL();
        if (songStructV2LJLIIIL != null) {
            Json json91 = jsonEncoder.getJson();
            json91.getSerializersModule();
            linkedHashMap.put("song", json91.encodeToJsonElement(SongStructV2.Companion.serializer(), songStructV2LJLIIIL));
        }
        List<UserBaseStruct> listLIZIZ = value.LIZIZ();
        if (listLIZIZ != null) {
            Json json92 = jsonEncoder.getJson();
            json92.getSerializersModule();
            linkedHashMap.put("artist_user_infos", json92.encodeToJsonElement(new ArrayListSerializer(UserBaseStruct.Companion.serializer()), listLIZIZ));
        }
        List<BitRateStructV2> listLJIILJJIL = value.LJIILJJIL();
        if (listLJIILJJIL != null) {
            Json json93 = jsonEncoder.getJson();
            json93.getSerializersModule();
            linkedHashMap.put("bit_rate", json93.encodeToJsonElement(new ArrayListSerializer(BitRateStructV2.Companion.serializer()), listLJIILJJIL));
        }
        Long lLJIIZILJ = value.LJIIZILJ();
        if (lLJIIZILJ != null) {
            long jLongValue6 = lLJIIZILJ.longValue();
            Json json94 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json94.getSerializersModule();
            linkedHashMap.put("cdn_url_expired", json94.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        RelevantLinkmicWebcast relevantLinkmicWebcastLJJZZI = value.LJJZZI();
        if (relevantLinkmicWebcastLJJZZI != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            linkedHashMap.put("relevant_linkmic_webcast", json95.encodeToJsonElement(RelevantLinkmicWebcast.Companion.serializer(), relevantLinkmicWebcastLJJZZI));
        }
        MusicPreviewInfo musicPreviewInfoLJJLJLI = value.LJJLJLI();
        if (musicPreviewInfoLJJLJLI != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            linkedHashMap.put("preview_info", json96.encodeToJsonElement(MusicPreviewInfo.Companion.serializer(), musicPreviewInfoLJJLJLI));
        }
        Integer numLJJIIJZLJL = value.LJJIIJZLJL();
        if (numLJJIIJZLJL != null) {
            int iIntValue16 = numLJJIIJZLJL.intValue();
            Json json97 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json97.getSerializersModule();
            linkedHashMap.put("dsp_status", json97.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        List<UserStructV2> listLJJJLL = value.LJJJLL();
        if (listLJJJLL != null) {
            Json json98 = jsonEncoder.getJson();
            json98.getSerializersModule();
            linkedHashMap.put("musician_user_infos", json98.encodeToJsonElement(new ArrayListSerializer(UserStructV2.Companion.serializer()), listLJJJLL));
        }
        LunaInfo lunaInfoLJJIL = value.LJJIL();
        if (lunaInfoLJJIL != null) {
            Json json99 = jsonEncoder.getJson();
            json99.getSerializersModule();
            linkedHashMap.put("luna_info", json99.encodeToJsonElement(LunaInfo.Companion.serializer(), lunaInfoLJJIL));
        }
        UrlModel urlModelLJJLIIIJJI = value.LJJLIIIJJI();
        if (urlModelLJJLIIIJJI != null) {
            Json json100 = jsonEncoder.getJson();
            json100.getSerializersModule();
            linkedHashMap.put("owner_thumb", json100.encodeToJsonElement(C0E83.LIZLLL, urlModelLJJLIIIJJI));
        }
        MusicImageBeatsStructV2 musicImageBeatsStructV2LJJJJZI = value.LJJJJZI();
        if (musicImageBeatsStructV2LJJJJZI != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            linkedHashMap.put("music_image_beats", json101.encodeToJsonElement(MusicImageBeatsStructV2.Companion.serializer(), musicImageBeatsStructV2LJJJJZI));
        }
        Integer num = value.LLF;
        if (num != null) {
            int iIntValue17 = num.intValue();
            Json json102 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json102.getSerializersModule();
            linkedHashMap.put("diversion_code", json102.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        Boolean bool = value.LLFF;
        if (bool != null) {
            boolean zBooleanValue20 = bool.booleanValue();
            Json json103 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json103.getSerializersModule();
            linkedHashMap.put("is_exempt_for_reply", json103.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        MusicDiversionStruct musicDiversionStruct = value.LLFFF;
        if (musicDiversionStruct != null) {
            Json json104 = jsonEncoder.getJson();
            json104.getSerializersModule();
            linkedHashMap.put("music_diversion", json104.encodeToJsonElement(MusicDiversionStruct.Companion.serializer(), musicDiversionStruct));
        }
        Long l = value.LLFII;
        if (l != null) {
            long jLongValue7 = l.longValue();
            Json json105 = jsonEncoder.getJson();
            Long lValueOf7 = Long.valueOf(jLongValue7);
            json105.getSerializersModule();
            linkedHashMap.put("music_collect_count", json105.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf7));
        }
        String str = value.LLFZ;
        if (str != null) {
            Json json106 = jsonEncoder.getJson();
            json106.getSerializersModule();
            linkedHashMap.put("music_cover_atmosphere_color_value", json106.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        LunaSong lunaSong = value.LLI;
        if (lunaSong != null) {
            Json json107 = jsonEncoder.getJson();
            json107.getSerializersModule();
            linkedHashMap.put("luna_song", json107.encodeToJsonElement(LunaSong.Companion.serializer(), lunaSong));
        }
        RawMapStruct rawMapStruct = value.LLIFFJFJJ;
        if (rawMapStruct != null) {
            Json json108 = jsonEncoder.getJson();
            json108.getSerializersModule();
            linkedHashMap.put("luna_color", json108.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct));
        }
        MusicDecorateTagStruct musicDecorateTagStruct = value.LLII;
        if (musicDecorateTagStruct != null) {
            Json json109 = jsonEncoder.getJson();
            json109.getSerializersModule();
            linkedHashMap.put("music_decorate_tag", json109.encodeToJsonElement(MusicDecorateTagStruct.Companion.serializer(), musicDecorateTagStruct));
        }
        UnifiedMusicGroupStructV2 unifiedMusicGroupStructV2 = value.LLIIII;
        if (unifiedMusicGroupStructV2 != null) {
            Json json110 = jsonEncoder.getJson();
            json110.getSerializersModule();
            linkedHashMap.put("unified_music_group", json110.encodeToJsonElement(UnifiedMusicGroupStructV2.Companion.serializer(), unifiedMusicGroupStructV2));
        }
        Integer num2 = value.LLIIIILZ;
        if (num2 != null) {
            int iIntValue18 = num2.intValue();
            Json json111 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json111.getSerializersModule();
            linkedHashMap.put("mask_cover", json111.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        PromotedMusicTagStruct promotedMusicTagStruct = value.LLIIIJ;
        if (promotedMusicTagStruct != null) {
            Json json112 = jsonEncoder.getJson();
            json112.getSerializersModule();
            linkedHashMap.put("promote_music_tag", json112.encodeToJsonElement(PromotedMusicTagStruct.Companion.serializer(), promotedMusicTagStruct));
        }
        Integer num3 = value.LLIIIL;
        if (num3 != null) {
            int iIntValue19 = num3.intValue();
            Json json113 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json113.getSerializersModule();
            linkedHashMap.put("trend_music_start_time", json113.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = (JsonDecoder) decoder;
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
        MusicBaseStruct musicBaseStruct = new MusicBaseStruct();
        LIZ(jsonDecoder, jsonObj, musicBaseStruct);
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "diversion_code");
        if (jsonElement != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            musicBaseStruct.LLF = Integer.valueOf(Integer.parseInt(content6));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "is_exempt_for_reply");
        if (jsonElement2 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            musicBaseStruct.LLFF = Boolean.valueOf(Boolean.parseBoolean(content5));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "music_diversion");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
            Json json = jsonDecoder.getJson();
            json.getSerializersModule();
            musicBaseStruct.LLFFF = (MusicDiversionStruct) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicDiversionStruct.Companion.serializer()), jsonElement3);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get((Object) "music_collect_count");
        if (jsonElement4 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            musicBaseStruct.LLFII = Long.valueOf(Long.parseLong(content4));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get((Object) "music_cover_atmosphere_color_value");
        if (jsonElement5 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            musicBaseStruct.LLFZ = content3;
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get((Object) "luna_song");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonObject)) {
            Json json2 = jsonDecoder.getJson();
            json2.getSerializersModule();
            musicBaseStruct.LLI = (LunaSong) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LunaSong.Companion.serializer()), jsonElement6);
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get((Object) "luna_color");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonObject)) {
            Json json3 = jsonDecoder.getJson();
            json3.getSerializersModule();
            musicBaseStruct.LLIFFJFJJ = (RawMapStruct) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement7);
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get((Object) "music_decorate_tag");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json4 = jsonDecoder.getJson();
            json4.getSerializersModule();
            musicBaseStruct.LLII = (MusicDecorateTagStruct) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MusicDecorateTagStruct.Companion.serializer()), jsonElement8);
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get((Object) "unified_music_group");
        if (jsonElement9 != null && (jsonElement9 instanceof JsonObject)) {
            Json json5 = jsonDecoder.getJson();
            json5.getSerializersModule();
            musicBaseStruct.LLIIII = (UnifiedMusicGroupStructV2) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UnifiedMusicGroupStructV2.Companion.serializer()), jsonElement9);
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get((Object) "mask_cover");
        if (jsonElement10 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            musicBaseStruct.LLIIIILZ = Integer.valueOf(Integer.parseInt(content2));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get((Object) "promote_music_tag");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json6 = jsonDecoder.getJson();
            json6.getSerializersModule();
            musicBaseStruct.LLIIIJ = (PromotedMusicTagStruct) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PromotedMusicTagStruct.Companion.serializer()), jsonElement11);
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get((Object) "trend_music_start_time");
        if (jsonElement12 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content = jsonPrimitive.getContent()) != null) {
            musicBaseStruct.LLIIIL = Integer.valueOf(Integer.parseInt(content));
        }
        return musicBaseStruct;
    }
}
