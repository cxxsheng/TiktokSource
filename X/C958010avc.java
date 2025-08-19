package X;

import com.bytedance.kmp.aweme.AIProfileInfo;
import com.bytedance.kmp.aweme.ActivityStructV2;
import com.bytedance.kmp.aweme.AdCoverTitleV2;
import com.bytedance.kmp.aweme.AnchorInfoStruct;
import com.bytedance.kmp.aweme.AuthorAdmireInfo;
import com.bytedance.kmp.aweme.AvatarDecorationStructV2;
import com.bytedance.kmp.aweme.AvatarFormatModel;
import com.bytedance.kmp.aweme.AwemeAchievementInfo;
import com.bytedance.kmp.aweme.AwemeControlStructV2;
import com.bytedance.kmp.aweme.AwemeLiteUserStruct;
import com.bytedance.kmp.aweme.BioPermissionStruct;
import com.bytedance.kmp.aweme.BizAccountInfoStruct;
import com.bytedance.kmp.aweme.BlueVBrandInfoStructV2;
import com.bytedance.kmp.aweme.CardEntriesInfo;
import com.bytedance.kmp.aweme.CardEntryInfos;
import com.bytedance.kmp.aweme.CardEntryStruct;
import com.bytedance.kmp.aweme.ChallengeGuiderStruct;
import com.bytedance.kmp.aweme.ChallengeStructV2;
import com.bytedance.kmp.aweme.CommerceBubbleStruct;
import com.bytedance.kmp.aweme.CommerceInfoStructV2;
import com.bytedance.kmp.aweme.CommerceLifeOption;
import com.bytedance.kmp.aweme.CommercePermissionStructV2;
import com.bytedance.kmp.aweme.CommerceUserStructV2;
import com.bytedance.kmp.aweme.ComponentNormative;
import com.bytedance.kmp.aweme.CooperationShowForC;
import com.bytedance.kmp.aweme.CoverAndHeadImageInfo;
import com.bytedance.kmp.aweme.CraftsmanRankStruct;
import com.bytedance.kmp.aweme.CreatorUserTag;
import com.bytedance.kmp.aweme.DataLableStruct;
import com.bytedance.kmp.aweme.DogCardInfoStruct;
import com.bytedance.kmp.aweme.DormerGroupStruct;
import com.bytedance.kmp.aweme.DouplusToastStructV2;
import com.bytedance.kmp.aweme.EffectArtistStructV2;
import com.bytedance.kmp.aweme.EndorsementInfo;
import com.bytedance.kmp.aweme.EntShowProfile;
import com.bytedance.kmp.aweme.EverUserInfoStruct;
import com.bytedance.kmp.aweme.ExpandCardInfo;
import com.bytedance.kmp.aweme.FastCommentTexts;
import com.bytedance.kmp.aweme.FollowGuideStructV2;
import com.bytedance.kmp.aweme.FollowListInformationStruct;
import com.bytedance.kmp.aweme.FollowerListSecondaryInformationStruct;
import com.bytedance.kmp.aweme.FollowersDetailV2;
import com.bytedance.kmp.aweme.FollowingListEntranceInfoStruct;
import com.bytedance.kmp.aweme.FollowingListSecondaryInformationStruct;
import com.bytedance.kmp.aweme.GroupAbility;
import com.bytedance.kmp.aweme.HeatFlowInfo;
import com.bytedance.kmp.aweme.HelpDeskInfo;
import com.bytedance.kmp.aweme.HomepageBottomToastStruct;
import com.bytedance.kmp.aweme.HometownStruct;
import com.bytedance.kmp.aweme.HotListStructV2;
import com.bytedance.kmp.aweme.HotsearchSprintStructV2;
import com.bytedance.kmp.aweme.HotsoonXiaoCanSendButtonStruct;
import com.bytedance.kmp.aweme.Im2PigeonInfo;
import com.bytedance.kmp.aweme.InfringementRemindInfo;
import com.bytedance.kmp.aweme.InterestTag;
import com.bytedance.kmp.aweme.JobInformation;
import com.bytedance.kmp.aweme.LifeStoryBlockStructV2;
import com.bytedance.kmp.aweme.LinkItemList;
import com.bytedance.kmp.aweme.LiveHonorStructV2;
import com.bytedance.kmp.aweme.LvideoProfile;
import com.bytedance.kmp.aweme.MateRelationStructV2;
import com.bytedance.kmp.aweme.ModuleDiffConf;
import com.bytedance.kmp.aweme.NeedPointStruct;
import com.bytedance.kmp.aweme.OfflineInfoStructV2;
import com.bytedance.kmp.aweme.OriginalMusicianStructV2;
import com.bytedance.kmp.aweme.PermissionStructV2;
import com.bytedance.kmp.aweme.PersonalTagStruct;
import com.bytedance.kmp.aweme.PlatformSyncStatusStructV2;
import com.bytedance.kmp.aweme.PostFilterStruct;
import com.bytedance.kmp.aweme.PrivateRelationStructV2;
import com.bytedance.kmp.aweme.ProfileContrailStruct;
import com.bytedance.kmp.aweme.ProfileCoverEntrance;
import com.bytedance.kmp.aweme.ProfileInfoStruct;
import com.bytedance.kmp.aweme.ProfileMobParams;
import com.bytedance.kmp.aweme.ProfileNewFollowerNotice;
import com.bytedance.kmp.aweme.ProfileOfficialCooperation;
import com.bytedance.kmp.aweme.ProfileRankLabel;
import com.bytedance.kmp.aweme.ProfileRemind;
import com.bytedance.kmp.aweme.ProfileStoryStruct;
import com.bytedance.kmp.aweme.ProfileTabInfo;
import com.bytedance.kmp.aweme.ProfileUpstairShopEntrance;
import com.bytedance.kmp.aweme.PunishRemindInfo;
import com.bytedance.kmp.aweme.QuickShopStructV2;
import com.bytedance.kmp.aweme.RFansGroupInfoV2;
import com.bytedance.kmp.aweme.RawMapStruct;
import com.bytedance.kmp.aweme.RecommendItemStructV2;
import com.bytedance.kmp.aweme.RecommendReasonData;
import com.bytedance.kmp.aweme.RecommendTemplateStructV2;
import com.bytedance.kmp.aweme.RelationReasonExtraStruct;
import com.bytedance.kmp.aweme.RelativeUserStructV2;
import com.bytedance.kmp.aweme.RiskNoticeStruct;
import com.bytedance.kmp.aweme.ServiceComponentToolBar;
import com.bytedance.kmp.aweme.ShareStructV2;
import com.bytedance.kmp.aweme.ShopCardShowConf;
import com.bytedance.kmp.aweme.SimpleUserStructV2;
import com.bytedance.kmp.aweme.StarActivityEntranceStruct;
import com.bytedance.kmp.aweme.StarBillboardInfo;
import com.bytedance.kmp.aweme.SubTag;
import com.bytedance.kmp.aweme.TabSettingStruct;
import com.bytedance.kmp.aweme.TextExtraStructV2;
import com.bytedance.kmp.aweme.ThemeColors;
import com.bytedance.kmp.aweme.TopFollowUnreadStruct;
import com.bytedance.kmp.aweme.UrgeStruct;
import com.bytedance.kmp.aweme.UserAwemeCoverStruct;
import com.bytedance.kmp.aweme.UserCenterAdjustment;
import com.bytedance.kmp.aweme.UserComponentInfo;
import com.bytedance.kmp.aweme.UserEmotionProfile;
import com.bytedance.kmp.aweme.UserPermissionStruct;
import com.bytedance.kmp.aweme.UserProfileShowStruct;
import com.bytedance.kmp.aweme.UserProfileWeight;
import com.bytedance.kmp.aweme.UserRIPEntryStruct;
import com.bytedance.kmp.aweme.UserRateRemindInfo;
import com.bytedance.kmp.aweme.UserSelectExtraStructV2;
import com.bytedance.kmp.aweme.UserSpecialStateStruct;
import com.bytedance.kmp.aweme.UserStructV2;
import com.bytedance.kmp.aweme.UserTag;
import com.bytedance.kmp.aweme.UserVideoCoverStruct;
import com.bytedance.kmp.aweme.UserVirtualCharacterStructV2;
import com.bytedance.kmp.aweme.UserVirtualEmotionStructV2;
import com.bytedance.kmp.aweme.UserWxInfoStruct;
import com.bytedance.kmp.aweme.VSStruct;
import com.bytedance.kmp.aweme.VideoUnreadStructV2;
import com.bytedance.kmp.aweme.WebcastSpInfo;
import com.bytedance.kmp.aweme.YummeUserStatisticsStructV2;
import com.bytedance.kmp.aweme.ZeroPostUserTask;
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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.IntArraySerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongArraySerializer;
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

/* renamed from: X.0avc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958010avc implements KSerializer<UserStructV2> {
    public static final C958010avc LIZ = new C958010avc();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("UserStructV2JsonSerializer", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    public static void LIZ(JsonDecoder decoder, JsonObject jsonObj, UserStructV2 newObj) {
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
        JsonPrimitive jsonPrimitive68;
        String content68;
        JsonPrimitive jsonPrimitive69;
        String content69;
        JsonPrimitive jsonPrimitive70;
        String content70;
        JsonPrimitive jsonPrimitive71;
        String content71;
        JsonPrimitive jsonPrimitive72;
        String content72;
        JsonPrimitive jsonPrimitive73;
        String content73;
        JsonPrimitive jsonPrimitive74;
        String content74;
        JsonPrimitive jsonPrimitive75;
        String content75;
        JsonPrimitive jsonPrimitive76;
        String content76;
        JsonPrimitive jsonPrimitive77;
        String content77;
        JsonPrimitive jsonPrimitive78;
        String content78;
        JsonPrimitive jsonPrimitive79;
        String content79;
        JsonPrimitive jsonPrimitive80;
        String content80;
        JsonPrimitive jsonPrimitive81;
        String content81;
        JsonPrimitive jsonPrimitive82;
        String content82;
        JsonPrimitive jsonPrimitive83;
        String content83;
        JsonPrimitive jsonPrimitive84;
        String content84;
        JsonPrimitive jsonPrimitive85;
        String content85;
        JsonPrimitive jsonPrimitive86;
        String content86;
        JsonPrimitive jsonPrimitive87;
        String content87;
        JsonPrimitive jsonPrimitive88;
        String content88;
        JsonPrimitive jsonPrimitive89;
        String content89;
        JsonPrimitive jsonPrimitive90;
        String content90;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("uid");
        if (jsonElement != null && (jsonPrimitive90 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content90 = jsonPrimitive90.getContent()) != null) {
            newObj.u4(content90);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("short_id");
        if (jsonElement2 != null && (jsonPrimitive89 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content89 = jsonPrimitive89.getContent()) != null) {
            newObj.f3(content89);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("nickname");
        if (jsonElement3 != null && (jsonPrimitive88 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content88 = jsonPrimitive88.getContent()) != null) {
            newObj.V0(content88);
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("gender");
        if (jsonElement4 != null && (jsonPrimitive87 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content87 = jsonPrimitive87.getContent()) != null) {
            newObj.LLZLI(Integer.valueOf(Integer.parseInt(content87)));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("signature");
        if (jsonElement5 != null && (jsonPrimitive86 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content86 = jsonPrimitive86.getContent()) != null) {
            newObj.H3(content86);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("avatar_larger");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LJJJLIIL((UrlModel) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement6));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("avatar_thumb");
        if (jsonElement7 != null && (jsonElement7 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LJJLIIIJJIZ((UrlModel) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement7));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("avatar_medium");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LJJL((UrlModel) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement8));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("birthday");
        if (jsonElement9 != null && (jsonPrimitive85 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content85 = jsonPrimitive85.getContent()) != null) {
            newObj.LJLJLJ(content85);
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("is_verified");
        if (jsonElement10 != null && (jsonPrimitive84 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content84 = jsonPrimitive84.getContent()) != null) {
            newObj.y6(Boolean.valueOf(Boolean.parseBoolean(content84)));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("allow_status");
        if (jsonElement11 != null && (jsonPrimitive83 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content83 = jsonPrimitive83.getContent()) != null) {
            newObj.LJJIL(Integer.valueOf(Integer.parseInt(content83)));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("follow_status");
        if (jsonElement12 != null && (jsonPrimitive82 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content82 = jsonPrimitive82.getContent()) != null) {
            newObj.LLLLZIL(Integer.valueOf(Integer.parseInt(content82)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("aweme_count");
        if (jsonElement13 != null && (jsonPrimitive81 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content81 = jsonPrimitive81.getContent()) != null) {
            newObj.LJJLIL(Integer.valueOf(Integer.parseInt(content81)));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("following_count");
        if (jsonElement14 != null && (jsonPrimitive80 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content80 = jsonPrimitive80.getContent()) != null) {
            newObj.LLLZLL(Integer.valueOf(Integer.parseInt(content80)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("follower_count");
        if (jsonElement15 != null && (jsonPrimitive79 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content79 = jsonPrimitive79.getContent()) != null) {
            newObj.LLLLZLLLI(Integer.valueOf(Integer.parseInt(content79)));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("favoriting_count");
        if (jsonElement16 != null && (jsonPrimitive78 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content78 = jsonPrimitive78.getContent()) != null) {
            newObj.LLLLLLZZ(Integer.valueOf(Integer.parseInt(content78)));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("total_favorited");
        if (jsonElement17 != null && (jsonPrimitive77 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content77 = jsonPrimitive77.getContent()) != null) {
            newObj.m4(Integer.valueOf(Integer.parseInt(content77)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("is_block");
        if (jsonElement18 != null && (jsonPrimitive76 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content76 = jsonPrimitive76.getContent()) != null) {
            newObj.V5(Boolean.valueOf(Boolean.parseBoolean(content76)));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("third_name");
        if (jsonElement19 != null && (jsonPrimitive75 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content75 = jsonPrimitive75.getContent()) != null) {
            newObj.k4(content75);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("hide_search");
        if (jsonElement20 != null && (jsonPrimitive74 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content74 = jsonPrimitive74.getContent()) != null) {
            newObj.q(Boolean.valueOf(Boolean.parseBoolean(content74)));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("constellation");
        if (jsonElement21 != null && (jsonPrimitive73 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content73 = jsonPrimitive73.getContent()) != null) {
            newObj.LLIZ(Integer.valueOf(Integer.parseInt(content73)));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("location");
        if (jsonElement22 != null && (jsonPrimitive72 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content72 = jsonPrimitive72.getContent()) != null) {
            newObj.n0(content72);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("hide_location");
        if (jsonElement23 != null && (jsonPrimitive71 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content71 = jsonPrimitive71.getContent()) != null) {
            newObj.n(Boolean.valueOf(Boolean.parseBoolean(content71)));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("weibo_verify");
        if (jsonElement24 != null && (jsonPrimitive70 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content70 = jsonPrimitive70.getContent()) != null) {
            newObj.q5(content70);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("custom_verify");
        if (jsonElement25 != null && (jsonPrimitive69 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content69 = jsonPrimitive69.getContent()) != null) {
            newObj.LLJJL(content69);
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("unique_id");
        if (jsonElement26 != null && (jsonPrimitive68 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content68 = jsonPrimitive68.getContent()) != null) {
            newObj.v4(content68);
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("bind_phone");
        if (jsonElement27 != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
            newObj.LJLIL(content67);
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("special_lock");
        if (jsonElement28 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.P3(Integer.valueOf(Integer.parseInt(content66)));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("need_recommend");
        if (jsonElement29 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.L0(Integer.valueOf(Integer.parseInt(content65)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("is_binded_weibo");
        if (jsonElement30 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.U5(Boolean.valueOf(Boolean.parseBoolean(content64)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("weibo_name");
        if (jsonElement31 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.n5(content63);
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("weibo_schema");
        if (jsonElement32 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.o5(content62);
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("weibo_url");
        if (jsonElement33 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.p5(content61);
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("story_open");
        if (jsonElement34 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.b4(Boolean.valueOf(Boolean.parseBoolean(content60)));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("story_count");
        if (jsonElement35 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.Z3(Integer.valueOf(Integer.parseInt(content59)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("recommend_reason");
        if (jsonElement36 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.h2(content58);
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("has_facebook_token");
        if (jsonElement37 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LLZZZZ(Boolean.valueOf(Boolean.parseBoolean(content57)));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("has_twitter_token");
        if (jsonElement38 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.g(Boolean.valueOf(Boolean.parseBoolean(content56)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("fb_expire_time");
        if (jsonElement39 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LLLLLZ(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("tw_expire_time");
        if (jsonElement40 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.p4(Integer.valueOf(Integer.parseInt(content54)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("has_youtube_token");
        if (jsonElement41 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.j(Boolean.valueOf(Boolean.parseBoolean(content53)));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("youtube_expire_time");
        if (jsonElement42 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.L5(Integer.valueOf(Integer.parseInt(content52)));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("room_id");
        if (jsonElement43 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.F2(Long.valueOf(Long.parseLong(content51)));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("live_verify");
        if (jsonElement44 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.j0(Integer.valueOf(Integer.parseInt(content50)));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("authority_status");
        if (jsonElement45 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LJJJJI(Long.valueOf(Long.parseLong(content49)));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("verify_info");
        if (jsonElement46 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.c5(content48);
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("shield_follow_notice");
        if (jsonElement47 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.c3(Integer.valueOf(Integer.parseInt(content47)));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("shield_digg_notice");
        if (jsonElement48 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.b3(Integer.valueOf(Integer.parseInt(content46)));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("shield_comment_notice");
        if (jsonElement49 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.a3(Integer.valueOf(Integer.parseInt(content45)));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("school_name");
        if (jsonElement50 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement50)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.M2(content44);
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("school_poi_id");
        if (jsonElement51 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.N2(content43);
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("school_type");
        if (jsonElement52 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.O2(Integer.valueOf(Integer.parseInt(content42)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("share_info");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.Y2((ShareStructV2) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ShareStructV2.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("with_commerce_entry");
        if (jsonElement54 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.t5(Boolean.valueOf(Boolean.parseBoolean(content41)));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("verification_type");
        if (jsonElement55 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.b5(Integer.valueOf(Integer.parseInt(content40)));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("original_musician");
        if (jsonElement56 != null && (jsonElement56 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.k1((OriginalMusicianStructV2) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(OriginalMusicianStructV2.Companion.serializer()), jsonElement56));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("activity");
        if (jsonElement57 != null && (jsonElement57 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJJ((ActivityStructV2) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ActivityStructV2.Companion.serializer()), jsonElement57));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("enterprise_verify_reason");
        if (jsonElement58 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LLLLLJLJLL(content39);
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("is_ad_fake");
        if (jsonElement59 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.S5(Boolean.valueOf(Boolean.parseBoolean(content38)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("star_use_new_download");
        if (jsonElement60 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.W3(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("mplatform_followers_count");
        if (jsonElement61 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.E0(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("followers_detail");
        if (jsonElement62 != null && (jsonElement62 instanceof JsonArray)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LLLZL((List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(FollowersDetailV2.Companion.serializer())), jsonElement62));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("has_activity_medal");
        if (jsonElement63 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.LLZZ(Boolean.valueOf(Boolean.parseBoolean(content35)));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("region");
        if (jsonElement64 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.p2(content34);
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("account_region");
        if (jsonElement65 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LJIJJLI(content33);
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("sync_to_toutiao");
        if (jsonElement66 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.f4(Integer.valueOf(Integer.parseInt(content32)));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("commerce_user_level");
        if (jsonElement67 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement67)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.LLILZ(Integer.valueOf(Integer.parseInt(content31)));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("commerce_info");
        if (jsonElement68 != null && (jsonElement68 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LLILLIZIL((CommerceInfoStructV2) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceInfoStructV2.Companion.serializer()), jsonElement68));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("live_agreement");
        if (jsonElement69 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.d0(Integer.valueOf(Integer.parseInt(content30)));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("platform_sync_info");
        if (jsonElement70 != null && (jsonElement70 instanceof JsonArray)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.t1((List) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PlatformSyncStatusStructV2.Companion.serializer())), jsonElement70));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("with_shop_entry");
        if (jsonElement71 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.C5(Boolean.valueOf(Boolean.parseBoolean(content29)));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("is_discipline_member");
        if (jsonElement72 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.b6(Boolean.valueOf(Boolean.parseBoolean(content28)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("secret");
        if (jsonElement73 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.S2(Integer.valueOf(Integer.parseInt(content27)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("has_orders");
        if (jsonElement74 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement74)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.d(Boolean.valueOf(Boolean.parseBoolean(content26)));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("prevent_download");
        if (jsonElement75 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.y1(Boolean.valueOf(Boolean.parseBoolean(content25)));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("show_image_bubble");
        if (jsonElement76 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.q3(Boolean.valueOf(Boolean.parseBoolean(content24)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("geofencing");
        if (jsonElement77 != null && (jsonElement77 instanceof JsonArray)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LLZLLIL((List) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement77));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("unique_id_modify_time");
        if (jsonElement78 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.w4(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("video_icon");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.f5((UrlModel) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("ins_id");
        if (jsonElement80 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.M(content22);
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("google_account");
        if (jsonElement81 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LLZLLLL(content21);
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("youtube_channel_id");
        if (jsonElement82 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.J5(content20);
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("youtube_channel_title");
        if (jsonElement83 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.K5(content19);
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("apple_account");
        if (jsonElement84 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LJJJIL(Integer.valueOf(Integer.parseInt(content18)));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("with_dou_entry");
        if (jsonElement85 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.v5(Boolean.valueOf(Boolean.parseBoolean(content17)));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("with_fusion_shop_entry");
        if (jsonElement86 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.y5(Boolean.valueOf(Boolean.parseBoolean(content16)));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("is_phone_binded");
        if (jsonElement87 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.p6(Boolean.valueOf(Boolean.parseBoolean(content15)));
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("login_platform");
        if (jsonElement88 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.p0(Integer.valueOf(Integer.parseInt(content14)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("accept_private_policy");
        if (jsonElement89 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LJIJ(Boolean.valueOf(Boolean.parseBoolean(content13)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("realname_verify_status");
        if (jsonElement90 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement90)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.c2(Integer.valueOf(Integer.parseInt(content12)));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("twitter_id");
        if (jsonElement91 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.q4(content11);
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("twitter_name");
        if (jsonElement92 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.r4(content10);
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("user_canceled");
        if (jsonElement93 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.C4(Boolean.valueOf(Boolean.parseBoolean(content9)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("has_email");
        if (jsonElement94 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LLZZZIL(Boolean.valueOf(Boolean.parseBoolean(content8)));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("is_gov_media_vip");
        if (jsonElement95 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.j6(Boolean.valueOf(Boolean.parseBoolean(content7)));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("dongtai_count");
        if (jsonElement96 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement96)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LLLFF(Integer.valueOf(Integer.parseInt(content6)));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("live_agreement_time");
        if (jsonElement97 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.e0(Integer.valueOf(Integer.parseInt(content5)));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("register_time");
        if (jsonElement98 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.r2(Long.valueOf(Long.parseLong(content4)));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("status");
        if (jsonElement99 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.X3(Integer.valueOf(Integer.parseInt(content3)));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("with_douplus_entry");
        if (jsonElement100 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.w5(Boolean.valueOf(Boolean.parseBoolean(content2)));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("create_time");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LLJJJJ(Long.valueOf(Long.parseLong(content)));
        }
    }

    public static void LIZIZ(JsonDecoder decoder, JsonObject jsonObj, UserStructV2 newObj) {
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
        JsonPrimitive jsonPrimitive68;
        String content68;
        JsonPrimitive jsonPrimitive69;
        String content69;
        JsonPrimitive jsonPrimitive70;
        String content70;
        JsonPrimitive jsonPrimitive71;
        String content71;
        JsonPrimitive jsonPrimitive72;
        String content72;
        JsonPrimitive jsonPrimitive73;
        String content73;
        JsonPrimitive jsonPrimitive74;
        String content74;
        JsonPrimitive jsonPrimitive75;
        String content75;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("avatar_uri");
        if (jsonElement != null && (jsonPrimitive75 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content75 = jsonPrimitive75.getContent()) != null) {
            newObj.LJJLIIIJLJLI(content75);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("follower_status");
        if (jsonElement2 != null && (jsonPrimitive74 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content74 = jsonPrimitive74.getContent()) != null) {
            newObj.LLLZIL(Integer.valueOf(Integer.parseInt(content74)));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("neiguang_shield");
        if (jsonElement3 != null && (jsonPrimitive73 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content73 = jsonPrimitive73.getContent()) != null) {
            newObj.P0(Integer.valueOf(Integer.parseInt(content73)));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("comment_setting");
        if (jsonElement4 != null && (jsonPrimitive72 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content72 = jsonPrimitive72.getContent()) != null) {
            newObj.LLILIL(Integer.valueOf(Integer.parseInt(content72)));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("duet_setting");
        if (jsonElement5 != null && (jsonPrimitive71 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content71 = jsonPrimitive71.getContent()) != null) {
            newObj.LLLIIL(Integer.valueOf(Integer.parseInt(content71)));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("reflow_page_gid");
        if (jsonElement6 != null && (jsonPrimitive70 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content70 = jsonPrimitive70.getContent()) != null) {
            newObj.n2(Long.valueOf(Long.parseLong(content70)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("reflow_page_uid");
        if (jsonElement7 != null && (jsonPrimitive69 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content69 = jsonPrimitive69.getContent()) != null) {
            newObj.o2(Long.valueOf(Long.parseLong(content69)));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("user_rate");
        if (jsonElement8 != null && (jsonPrimitive68 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content68 = jsonPrimitive68.getContent()) != null) {
            newObj.N4(Integer.valueOf(Integer.parseInt(content68)));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("with_new_goods");
        if (jsonElement9 != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
            newObj.B5(Boolean.valueOf(Boolean.parseBoolean(content67)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("is_flowcard_member");
        if (jsonElement10 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.i6(Boolean.valueOf(Boolean.parseBoolean(content66)));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("room_cover");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.D2((UrlModel) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement11));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("download_setting");
        if (jsonElement12 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.LLLIIIIL(Integer.valueOf(Integer.parseInt(content65)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("download_prompt_ts");
        if (jsonElement13 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.LLLIIII(Long.valueOf(Long.parseLong(content64)));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("react_setting");
        if (jsonElement14 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.b2(Integer.valueOf(Integer.parseInt(content63)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("live_commerce");
        if (jsonElement15 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.g0(Boolean.valueOf(Boolean.parseBoolean(content62)));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("college_name");
        if (jsonElement16 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.LLIIL(content61);
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("enroll_year");
        if (jsonElement17 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.LLLLLIL(content60);
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("country");
        if (jsonElement18 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.LLJJI(content59);
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("province");
        if (jsonElement19 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.T1(content58);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("city");
        if (jsonElement20 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LLIIII(content57);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("cover_url");
        if (jsonElement21 != null && (jsonElement21 instanceof JsonArray)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LLJJIJIL((List) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(C0E83.LIZLLL)), jsonElement21));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("recommend_reason_relation");
        if (jsonElement22 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.j2(content56);
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("iso_country_code");
        if (jsonElement23 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.S(content55);
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("show_gender_strategy");
        if (jsonElement24 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.p3(Integer.valueOf(Integer.parseInt(content54)));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("district");
        if (jsonElement25 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LLL(content53);
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("language");
        if (jsonElement26 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.X(content52);
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("room_type_tag");
        if (jsonElement27 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.H2(content51);
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("dou_plus_share_location");
        if (jsonElement28 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LLLFZ(Integer.valueOf(Integer.parseInt(content50)));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("has_insights");
        if (jsonElement29 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.b(Boolean.valueOf(Boolean.parseBoolean(content49)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("remark_name");
        if (jsonElement30 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.x2(content48);
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("video_icon_virtual_URI");
        if (jsonElement31 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.g5(content47);
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("share_qrcode_uri");
        if (jsonElement32 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.Z2(content46);
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("profile_tab_type");
        if (jsonElement33 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.R1(Integer.valueOf(Integer.parseInt(content45)));
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("avatar_decoration");
        if (jsonElement34 != null && (jsonElement34 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LJJJJLI((AvatarDecorationStructV2) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AvatarDecorationStructV2.Companion.serializer()), jsonElement34));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("watch_status");
        if (jsonElement35 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.l5(Boolean.valueOf(Boolean.parseBoolean(content44)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("with_commerce_newbie_task");
        if (jsonElement36 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.u5(Boolean.valueOf(Boolean.parseBoolean(content43)));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("with_item_commerce_entry");
        if (jsonElement37 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.z5(Boolean.valueOf(Boolean.parseBoolean(content42)));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("star_billboard_rank");
        if (jsonElement38 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.V3(Integer.valueOf(Integer.parseInt(content41)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("education");
        if (jsonElement39 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LLLJL(Integer.valueOf(Integer.parseInt(content40)));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("can_modify_school_info");
        if (jsonElement40 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LJLLL(Boolean.valueOf(Boolean.parseBoolean(content39)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("school_visible");
        if (jsonElement41 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.P2(Integer.valueOf(Integer.parseInt(content38)));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("avatar_pendant_larger");
        if (jsonElement42 != null && (jsonElement42 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LJJLI((UrlModel) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement42));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("avatar_pendant_thumb");
        if (jsonElement43 != null && (jsonElement43 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LJJLIIIJ((UrlModel) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement43));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("avatar_pendant_medium");
        if (jsonElement44 != null && (jsonElement44 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJJLIIIIJ((UrlModel) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement44));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("item_list");
        if (jsonElement45 != null && (jsonElement45 instanceof JsonArray)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.T((List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(RecommendItemStructV2.Companion.serializer())), jsonElement45));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("user_mode");
        if (jsonElement46 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.H4(Integer.valueOf(Integer.parseInt(content37)));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("user_period");
        if (jsonElement47 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.K4(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("is_effect_artist");
        if (jsonElement48 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.e6(Boolean.valueOf(Boolean.parseBoolean(content35)));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("effect_detail");
        if (jsonElement49 != null && (jsonElement49 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.LLLL((EffectArtistStructV2) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(EffectArtistStructV2.Companion.serializer()), jsonElement49));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("commerce_permissions");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLILLJJLI((CommercePermissionStructV2) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommercePermissionStructV2.Companion.serializer()), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("life_story_block");
        if (jsonElement51 != null && (jsonElement51 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.b0((LifeStoryBlockStructV2) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LifeStoryBlockStructV2.Companion.serializer()), jsonElement51));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("hide_following_follower_list");
        if (jsonElement52 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.m(Integer.valueOf(Integer.parseInt(content34)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("has_unread_story");
        if (jsonElement53 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement53)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.h(Boolean.valueOf(Boolean.parseBoolean(content33)));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("new_story_cover");
        if (jsonElement54 != null && (jsonElement54 instanceof JsonArray)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.T0((List) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(C0E83.LIZLLL)), jsonElement54));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("user_story_count");
        if (jsonElement55 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.R4(Integer.valueOf(Integer.parseInt(content32)));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("has_story");
        if (jsonElement56 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.e(Boolean.valueOf(Boolean.parseBoolean(content31)));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("is_star");
        if (jsonElement57 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement57)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.v6(Boolean.valueOf(Boolean.parseBoolean(content30)));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("douplus_toast");
        if (jsonElement58 != null && (jsonElement58 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LLLII((DouplusToastStructV2) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DouplusToastStructV2.Companion.serializer()), jsonElement58));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("cv_level");
        if (jsonElement59 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LLJJLIIIJLLLLLLLZ(content29);
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("creator_level");
        if (jsonElement60 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LLJJJJJIL(Integer.valueOf(Integer.parseInt(content28)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("is_mirror");
        if (jsonElement61 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.m6(Boolean.valueOf(Boolean.parseBoolean(content27)));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("pr_exempt");
        if (jsonElement62 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.x1(Integer.valueOf(Integer.parseInt(content26)));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("type_label");
        if (jsonElement63 != null && (jsonElement63 instanceof JsonArray)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.s4((long[]) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LongArraySerializer.INSTANCE), jsonElement63));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("avatar_decoration_id");
        if (jsonElement64 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LJJJJLL(Long.valueOf(Long.parseLong(content25)));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("with_luban_entry");
        if (jsonElement65 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.A5(Boolean.valueOf(Boolean.parseBoolean(content24)));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("ad_cover_url");
        if (jsonElement66 != null && (jsonElement66 instanceof JsonArray)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.LJJII((List) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(C0E83.LIZLLL)), jsonElement66));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("ad_cover_title");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LJJIFFI((AdCoverTitleV2) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AdCoverTitleV2.Companion.serializer()), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("ad_order_id");
        if (jsonElement68 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LJJIII(content23);
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("r_fans_group_info");
        if (jsonElement69 != null && (jsonElement69 instanceof JsonObject)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.Z1((RFansGroupInfoV2) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RFansGroupInfoV2.Companion.serializer()), jsonElement69));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("with_commerce_enterprise_tab_entry");
        if (jsonElement70 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.s5(Boolean.valueOf(Boolean.parseBoolean(content22)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("honor_info");
        if (jsonElement71 != null && (jsonElement71 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.x((LiveHonorStructV2) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LiveHonorStructV2.Companion.serializer()), jsonElement71));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("comment_filter_status");
        if (jsonElement72 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LLIILZL(Integer.valueOf(Integer.parseInt(content21)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("notify_private_account");
        if (jsonElement73 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.c1(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("avatar_168x168");
        if (jsonElement74 != null && (jsonElement74 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LJJJJJ((UrlModel) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement74));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("avatar_300x300");
        if (jsonElement75 != null && (jsonElement75 instanceof JsonObject)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LJJJJJL((UrlModel) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement75));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("is_blocked");
        if (jsonElement76 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.W5(Boolean.valueOf(Boolean.parseBoolean(content19)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("force_private_account");
        if (jsonElement77 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LLLZZIL(Boolean.valueOf(Boolean.parseBoolean(content18)));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("with_star_atlas_entry");
        if (jsonElement78 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.D5(Boolean.valueOf(Boolean.parseBoolean(content17)));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("sprint_support_user_info");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.S3((HotsearchSprintStructV2) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HotsearchSprintStructV2.Companion.serializer()), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("signature_language");
        if (jsonElement80 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.K3(content16);
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("brand_info");
        if (jsonElement81 != null && (jsonElement81 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LJLLI((BlueVBrandInfoStructV2) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BlueVBrandInfoStructV2.Companion.serializer()), jsonElement81));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("display_wvalantine_activity_entry");
        if (jsonElement82 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LLJZIJLIL(Boolean.valueOf(Boolean.parseBoolean(content15)));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("shop_micro_app");
        if (jsonElement83 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.e3(content14);
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("commerce_user_info");
        if (jsonElement84 != null && (jsonElement84 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LLILLL((CommerceUserStructV2) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceUserStructV2.Companion.serializer()), jsonElement84));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("relative_users");
        if (jsonElement85 != null && (jsonElement85 instanceof JsonArray)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.w2((List) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(RelativeUserStructV2.Companion.serializer())), jsonElement85));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("quick_shop_info");
        if (jsonElement86 != null && (jsonElement86 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.Y1((QuickShopStructV2) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(QuickShopStructV2.Companion.serializer()), jsonElement86));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("relation_label");
        if (jsonElement87 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.s2(content13);
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("cha_list");
        if (jsonElement88 != null && (jsonElement88 instanceof JsonArray)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LLIFFJFJJ((List) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ChallengeStructV2.Companion.serializer())), jsonElement88));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("is_minor");
        if (jsonElement89 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.l6(Boolean.valueOf(Boolean.parseBoolean(content12)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("sec_uid");
        if (jsonElement90 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement90)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.R2(content11);
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("recommend_score");
        if (jsonElement91 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.k2(Double.valueOf(Double.parseDouble(content10)));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("wx_tag");
        if (jsonElement92 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.H5(Integer.valueOf(Integer.parseInt(content9)));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("open_insight_time");
        if (jsonElement93 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.j1(Long.valueOf(Long.parseLong(content8)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("general_permission");
        if (jsonElement94 != null && (jsonElement94 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LLZLL((PermissionStructV2) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PermissionStructV2.Companion.serializer()), jsonElement94));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("birthday_hide_level");
        if (jsonElement95 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.LJLJLLL(Integer.valueOf(Integer.parseInt(content7)));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("bio_url");
        if (jsonElement96 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement96)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LJLJL(content6);
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("bio_email");
        if (jsonElement97 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LJLILLLLZI(content5);
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("latest_order_time");
        if (jsonElement98 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.Z(Long.valueOf(Long.parseLong(content4)));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("is_pro_account");
        if (jsonElement99 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.q6(Boolean.valueOf(Boolean.parseBoolean(content3)));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("with_stick_entry");
        if (jsonElement100 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.E5(Boolean.valueOf(Boolean.parseBoolean(content2)));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("email");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LLLLII(content);
        }
    }

    public static void LIZJ(JsonDecoder decoder, JsonObject jsonObj, UserStructV2 newObj) {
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
        JsonPrimitive jsonPrimitive68;
        String content68;
        JsonPrimitive jsonPrimitive69;
        String content69;
        JsonPrimitive jsonPrimitive70;
        String content70;
        JsonPrimitive jsonPrimitive71;
        String content71;
        JsonPrimitive jsonPrimitive72;
        String content72;
        JsonPrimitive jsonPrimitive73;
        String content73;
        JsonPrimitive jsonPrimitive74;
        String content74;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("is_email_verified");
        if (jsonElement != null && (jsonPrimitive74 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content74 = jsonPrimitive74.getContent()) != null) {
            newObj.f6(Boolean.valueOf(Boolean.parseBoolean(content74)));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("bio_secure_url");
        if (jsonElement2 != null && (jsonPrimitive73 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content73 = jsonPrimitive73.getContent()) != null) {
            newObj.LJLJJLL(content73);
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("collect_count");
        if (jsonElement3 != null && (jsonPrimitive72 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content72 = jsonPrimitive72.getContent()) != null) {
            newObj.LLIIJLIL(Integer.valueOf(Integer.parseInt(content72)));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("nickname_update_reminder");
        if (jsonElement4 != null && (jsonPrimitive71 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content71 = jsonPrimitive71.getContent()) != null) {
            newObj.W0(Boolean.valueOf(Boolean.parseBoolean(content71)));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("avatar_update_reminder");
        if (jsonElement5 != null && (jsonPrimitive70 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content70 = jsonPrimitive70.getContent()) != null) {
            newObj.LJJLIIIJL(Boolean.valueOf(Boolean.parseBoolean(content70)));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("is_activity_user");
        if (jsonElement6 != null && (jsonPrimitive69 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content69 = jsonPrimitive69.getContent()) != null) {
            newObj.R5(Boolean.valueOf(Boolean.parseBoolean(content69)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("room_data");
        if (jsonElement7 != null && (jsonPrimitive68 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content68 = jsonPrimitive68.getContent()) != null) {
            newObj.E2(content68);
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("video_unread_info");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.h5((VideoUnreadStructV2) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VideoUnreadStructV2.Companion.serializer()), jsonElement8));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("is_life_style");
        if (jsonElement9 != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
            newObj.k6(Boolean.valueOf(Boolean.parseBoolean(content67)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("stitch_setting");
        if (jsonElement10 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.Y3(Integer.valueOf(Integer.parseInt(content66)));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("is_mix_user");
        if (jsonElement11 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.n6(Boolean.valueOf(Boolean.parseBoolean(content65)));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("show_favorite_list_on_item");
        if (jsonElement12 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.m3(Boolean.valueOf(Boolean.parseBoolean(content64)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("signature_display_lines");
        if (jsonElement13 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.I3(Integer.valueOf(Integer.parseInt(content63)));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("live_status");
        if (jsonElement14 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.i0(Integer.valueOf(Integer.parseInt(content62)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("is_series_user");
        if (jsonElement15 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.s6(Boolean.valueOf(Boolean.parseBoolean(content61)));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("recommend_template");
        if (jsonElement16 != null && (jsonElement16 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.l2((RecommendTemplateStructV2) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RecommendTemplateStructV2.Companion.serializer()), jsonElement16));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("new_friend_type");
        if (jsonElement17 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.S0(Integer.valueOf(Integer.parseInt(content60)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("common_interest");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonArray)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LLILZIL((int[]) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntArraySerializer.INSTANCE), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("mkey");
        if (jsonElement19 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.C0(content59);
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("online_status");
        if (jsonElement20 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.h1(Integer.valueOf(Integer.parseInt(content58)));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("last_active_time");
        if (jsonElement21 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.Y(Long.valueOf(Long.parseLong(content57)));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("total_favorited_new");
        if (jsonElement22 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.o4(Long.valueOf(Long.parseLong(content56)));
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("recommend_reason_data");
        if (jsonElement23 != null && (jsonElement23 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.i2((RecommendReasonData) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RecommendReasonData.Companion.serializer()), jsonElement23));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("user_virtual_character");
        if (jsonElement24 != null && (jsonElement24 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.U4((UserVirtualCharacterStructV2) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserVirtualCharacterStructV2.Companion.serializer()), jsonElement24));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("user_virtual_emotion");
        if (jsonElement25 != null && (jsonElement25 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.V4((UserVirtualEmotionStructV2) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserVirtualEmotionStructV2.Companion.serializer()), jsonElement25));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("not_seen_item_id_list");
        if (jsonElement26 != null && (jsonElement26 instanceof JsonArray)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.Z0((long[]) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LongArraySerializer.INSTANCE), jsonElement26));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("ug_follow_guide");
        if (jsonElement27 != null && (jsonElement27 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.t4((FollowGuideStructV2) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FollowGuideStructV2.Companion.serializer()), jsonElement27));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("yumme_statistics_info");
        if (jsonElement28 != null && (jsonElement28 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.P5((YummeUserStatisticsStructV2) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(YummeUserStatisticsStructV2.Companion.serializer()), jsonElement28));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("special_follow_status");
        if (jsonElement29 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.O3(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("show_special_follow_button");
        if (jsonElement30 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.D3(Integer.valueOf(Integer.parseInt(content54)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("follow_status_err_code");
        if (jsonElement31 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LLLLZLL(Integer.valueOf(Integer.parseInt(content53)));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("is_yumme_follow");
        if (jsonElement32 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement32)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.z6(Boolean.valueOf(Boolean.parseBoolean(content52)));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("format_data");
        if (jsonElement33 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LLZ(content51);
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("hide_rec_follow_button");
        if (jsonElement34 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.o(Boolean.valueOf(Boolean.parseBoolean(content50)));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("rec_user_recall_type");
        if (jsonElement35 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.e2(content49);
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("account_cert_info");
        if (jsonElement36 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement36)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LJIJI(content48);
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("private_relation_list");
        if (jsonElement37 != null && (jsonElement37 instanceof JsonArray)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.C1((List) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PrivateRelationStructV2.Companion.serializer())), jsonElement37));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("user_select_extra");
        if (jsonElement38 != null && (jsonElement38 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.Q4((UserSelectExtraStructV2) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserSelectExtraStructV2.Companion.serializer()), jsonElement38));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("mate_add_permission");
        if (jsonElement39 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.r0(Integer.valueOf(Integer.parseInt(content47)));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("social_negative_user");
        if (jsonElement40 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.L3(Integer.valueOf(Integer.parseInt(content46)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("youtube_refresh_token");
        if (jsonElement41 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.N5(content45);
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("youtube_last_refresh_time");
        if (jsonElement42 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.M5(Long.valueOf(Long.parseLong(content44)));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("content_language_already_popup");
        if (jsonElement43 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LLJI(Integer.valueOf(Integer.parseInt(content43)));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("tab_settings");
        if (jsonElement44 != null && (jsonElement44 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.g4((TabSettingStruct) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TabSettingStruct.Companion.serializer()), jsonElement44));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("aweme_cover");
        if (jsonElement45 != null && (jsonElement45 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.LJJLJLI((UserAwemeCoverStruct) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserAwemeCoverStruct.Companion.serializer()), jsonElement45));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("verification_badge_type");
        if (jsonElement46 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.Y4(Integer.valueOf(Integer.parseInt(content42)));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("user_rate_remind_info");
        if (jsonElement47 != null && (jsonElement47 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.O4((UserRateRemindInfo) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserRateRemindInfo.Companion.serializer()), jsonElement47));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("urge_detail");
        if (jsonElement48 != null && (jsonElement48 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.y4((UrgeStruct) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UrgeStruct.Companion.serializer()), jsonElement48));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("post_default_download_setting");
        if (jsonElement49 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.v1(Boolean.valueOf(Boolean.parseBoolean(content41)));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("hot_list");
        if (jsonElement50 != null && (jsonElement50 instanceof JsonObject)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.y((HotListStructV2) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HotListStructV2.Companion.serializer()), jsonElement50));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("dp_level");
        if (jsonElement51 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LLLIIIL(Boolean.valueOf(Boolean.parseBoolean(content40)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("need_points");
        if (jsonElement52 != null && (jsonElement52 instanceof JsonArray)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.J0((List) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(NeedPointStruct.Companion.serializer())), jsonElement52));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("video_cover");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.e5((UserVideoCoverStruct) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserVideoCoverStruct.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("name_field");
        if (jsonElement54 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.H0(content39);
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("vcd_auth_block");
        if (jsonElement55 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.X4(Integer.valueOf(Integer.parseInt(content38)));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("need_addr_card");
        if (jsonElement56 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.I0(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("homepage_bottom_toast");
        if (jsonElement57 != null && (jsonElement57 instanceof JsonArray)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.t((List) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(HomepageBottomToastStruct.Companion.serializer())), jsonElement57));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("show_favorite_list");
        if (jsonElement58 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.l3(Boolean.valueOf(Boolean.parseBoolean(content36)));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("show_artist_playlist");
        if (jsonElement59 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.h3(Integer.valueOf(Integer.parseInt(content35)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("douplus_old_user");
        if (jsonElement60 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.LLLI(Boolean.valueOf(Boolean.parseBoolean(content34)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("private_aweme_count");
        if (jsonElement61 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement61)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.A1(Integer.valueOf(Integer.parseInt(content33)));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("profile_pv");
        if (jsonElement62 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.K1(Long.valueOf(Long.parseLong(content32)));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("profile_completion");
        if (jsonElement63 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.E1(Float.valueOf(Float.parseFloat(content31)));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("aweme_hotsoon_auth");
        if (jsonElement64 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LJJLL(Integer.valueOf(Integer.parseInt(content30)));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("aweme_hotsoon_auth_relation");
        if (jsonElement65 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LJJZ(Integer.valueOf(Integer.parseInt(content29)));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("register_from");
        if (jsonElement66 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.q2(content28);
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("friend_count");
        if (jsonElement67 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement67)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LLZILL(Integer.valueOf(Integer.parseInt(content27)));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("show_private_tab");
        if (jsonElement68 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.z3(Boolean.valueOf(Boolean.parseBoolean(content26)));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("contact_name");
        if (jsonElement69 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.LLIZLLLIL(content25);
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("pro_account_tcm_red_dot");
        if (jsonElement70 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.D1(Integer.valueOf(Integer.parseInt(content24)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("wx_info");
        if (jsonElement71 != null && (jsonElement71 instanceof JsonObject)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.G5((UserWxInfoStruct) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserWxInfoStruct.Companion.serializer()), jsonElement71));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("anchor_info");
        if (jsonElement72 != null && (jsonElement72 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LJJJ((AnchorInfoStruct) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AnchorInfoStruct.Companion.serializer()), jsonElement72));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("message_chat_entry");
        if (jsonElement73 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.y0(Boolean.valueOf(Boolean.parseBoolean(content23)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("hide_shoot_button");
        if (jsonElement74 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement74)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.r(Boolean.valueOf(Boolean.parseBoolean(content22)));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("star_activity_entrance");
        if (jsonElement75 != null && (jsonElement75 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.T3((StarActivityEntranceStruct) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(StarActivityEntranceStruct.Companion.serializer()), jsonElement75));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("normal_top_comment_permission");
        if (jsonElement76 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.Y0(Integer.valueOf(Integer.parseInt(content21)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("recommend_user_reason_source");
        if (jsonElement77 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.m2(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("bio_phone");
        if (jsonElement78 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.LJLJJL(content19);
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("bio_location");
        if (jsonElement79 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement79)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LJLJI(content18);
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("account_type");
        if (jsonElement80 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LJIL(Integer.valueOf(Integer.parseInt(content17)));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("bio_permission");
        if (jsonElement81 != null && (jsonElement81 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.LJLJJI((BioPermissionStruct) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BioPermissionStruct.Companion.serializer()), jsonElement81));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("relation_ship");
        if (jsonElement82 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.u2(content16);
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("can_set_geofencing");
        if (jsonElement83 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LJLLLL(Boolean.valueOf(Boolean.parseBoolean(content15)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("forward_count");
        if (jsonElement84 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LLZIL(Integer.valueOf(Integer.parseInt(content14)));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("category");
        if (jsonElement85 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.LLFFF(content13);
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("personalized_tag");
        if (jsonElement86 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.p1(content12);
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("room_id_str");
        if (jsonElement87 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.G2(content11);
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("biz_account_info");
        if (jsonElement88 != null && (jsonElement88 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LJLL((BizAccountInfoStruct) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(BizAccountInfoStruct.Companion.serializer()), jsonElement88));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("show_user_ban_dialog");
        if (jsonElement89 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.G3(Boolean.valueOf(Boolean.parseBoolean(content10)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("white_cover_url");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonArray)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.r5((List) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(C0E83.LIZLLL)), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("cancel_type");
        if (jsonElement91 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LJZ(Integer.valueOf(Integer.parseInt(content9)));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("music_compliance_account");
        if (jsonElement92 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.G0(Integer.valueOf(Integer.parseInt(content8)));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("show_effect_list");
        if (jsonElement93 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.j3(Boolean.valueOf(Boolean.parseBoolean(content7)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("enterprise_user_info");
        if (jsonElement94 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LLLLLJIL(content6);
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("anchor_schedule_guide_txt");
        if (jsonElement95 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.LJJJI(content5);
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("user_tags");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonArray)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.T4((List) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(RawMapStruct.Companion.serializer())), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("show_secret_banner");
        if (jsonElement97 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.C3(Integer.valueOf(Integer.parseInt(content4)));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("dormer_group");
        if (jsonElement98 != null && (jsonElement98 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LLLFFI((DormerGroupStruct) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DormerGroupStruct.Companion.serializer()), jsonElement98));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("age_gate_action");
        if (jsonElement99 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LJJIIJ(Integer.valueOf(Integer.parseInt(content3)));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("age_gate_post_action");
        if (jsonElement100 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LJJIIJZLJL(Integer.valueOf(Integer.parseInt(content2)));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("age_gate_time");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.LJJIIZ(Long.valueOf(Long.parseLong(content)));
        }
    }

    public static void LIZLLL(JsonDecoder decoder, JsonObject jsonObj, UserStructV2 newObj) {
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("unique_id_update_reminder");
        if (jsonElement != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.x4(Boolean.valueOf(Boolean.parseBoolean(content66)));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("profile_story");
        if (jsonElement2 != null && (jsonElement2 instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.P1((ProfileStoryStruct) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileStoryStruct.Companion.serializer()), jsonElement2));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("story_expired_guide");
        if (jsonElement3 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.a4(Boolean.valueOf(Boolean.parseBoolean(content65)));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("count_status");
        if (jsonElement4 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.LLJJ(Integer.valueOf(Integer.parseInt(content64)));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("yt_raw_token");
        if (jsonElement5 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.O5(content63);
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("enable_nearby_visible");
        if (jsonElement6 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.LLLLJ(Boolean.valueOf(Boolean.parseBoolean(content62)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("ever_over_1k_follower");
        if (jsonElement7 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.LLLLLLIL(Boolean.valueOf(Boolean.parseBoolean(content61)));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("show_first_avatar_decoration");
        if (jsonElement8 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.n3(Boolean.valueOf(Boolean.parseBoolean(content60)));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("has_help_desk_entrance");
        if (jsonElement9 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.a(Boolean.valueOf(Boolean.parseBoolean(content59)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("im_age_stage");
        if (jsonElement10 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.B(Long.valueOf(Long.parseLong(content58)));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("infringement_report_remind_info");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.K((InfringementRemindInfo) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(InfringementRemindInfo.Companion.serializer()), jsonElement11));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("hometown");
        if (jsonElement12 != null && (jsonElement12 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.u((HometownStruct) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HometownStruct.Companion.serializer()), jsonElement12));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("can_modify_hometown_info");
        if (jsonElement13 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LJLLJ(Boolean.valueOf(Boolean.parseBoolean(content57)));
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("hometown_visible");
        if (jsonElement14 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.w(Integer.valueOf(Integer.parseInt(content56)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("hometown_fellowship");
        if (jsonElement15 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.v(content55);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("ban_user_functions");
        if (jsonElement16 != null && (jsonElement16 instanceof JsonArray)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LJL((long[]) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LongArraySerializer.INSTANCE), jsonElement16));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("show_avatar_decoration_entrance");
        if (jsonElement17 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.i3(Boolean.valueOf(Boolean.parseBoolean(content54)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("aweme_control");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.LJJLIIJ((AwemeControlStructV2) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeControlStructV2.Companion.serializer()), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("is_equal_query");
        if (jsonElement19 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement19)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.g6(Boolean.valueOf(Boolean.parseBoolean(content53)));
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("user_not_show");
        if (jsonElement20 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.J4(Integer.valueOf(Integer.parseInt(content52)));
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("versatile_display");
        if (jsonElement21 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.d5(content51);
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("ky_only_predict");
        if (jsonElement22 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.W(Float.valueOf(Float.parseFloat(content50)));
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("school_auth");
        if (jsonElement23 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.I2(Integer.valueOf(Integer.parseInt(content49)));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("follow_verify_status");
        if (jsonElement24 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LLLLZLLIL(Integer.valueOf(Integer.parseInt(content48)));
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("cover_colour");
        if (jsonElement25 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LLJJIJI(content47);
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("user_not_see");
        if (jsonElement26 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.I4(Integer.valueOf(Integer.parseInt(content46)));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("show_privacy_banner");
        if (jsonElement27 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.y3(Integer.valueOf(Integer.parseInt(content45)));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("show_relation_banner");
        if (jsonElement28 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.B3(Integer.valueOf(Integer.parseInt(content44)));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("show_tel_book_banner");
        if (jsonElement29 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.F3(Integer.valueOf(Integer.parseInt(content43)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("show_following_follower_banner");
        if (jsonElement30 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.o3(Integer.valueOf(Integer.parseInt(content42)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("show_located_banner");
        if (jsonElement31 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.s3(Integer.valueOf(Integer.parseInt(content41)));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("activity_label");
        if (jsonElement32 != null && (jsonElement32 instanceof JsonObject)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJJI((RawMapStruct) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement32));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("can_show_group_card");
        if (jsonElement33 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.LJLZ(Integer.valueOf(Integer.parseInt(content40)));
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("card_entries");
        if (jsonElement34 != null && (jsonElement34 instanceof JsonArray)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LJZI((List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(CardEntryStruct.Companion.serializer())), jsonElement34));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("play_count");
        if (jsonElement35 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.u1(Long.valueOf(Long.parseLong(content39)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("vs_personal");
        if (jsonElement36 != null && (jsonElement36 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.j5((VSStruct) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(VSStruct.Companion.serializer()), jsonElement36));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("following_list_secondary_information_struct");
        if (jsonElement37 != null && (jsonElement37 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLLZZ((FollowingListSecondaryInformationStruct) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FollowingListSecondaryInformationStruct.Companion.serializer()), jsonElement37));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("with_ecp_entry");
        if (jsonElement38 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.x5(Integer.valueOf(Integer.parseInt(content38)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("enable_wish");
        if (jsonElement39 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LLLLJI(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("display_info");
        if (jsonElement40 != null && (jsonElement40 instanceof JsonArray)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LLJZ((List) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(RawMapStruct.Companion.serializer())), jsonElement40));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("follower_request_status");
        if (jsonElement41 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LLLZIIL(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("minor_mode");
        if (jsonElement42 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.z0(Boolean.valueOf(Boolean.parseBoolean(content35)));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("is_not_show");
        if (jsonElement43 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.o6(Boolean.valueOf(Boolean.parseBoolean(content34)));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("dog_card_info");
        if (jsonElement44 != null && (jsonElement44 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.LLLF((DogCardInfoStruct) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DogCardInfoStruct.Companion.serializer()), jsonElement44));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("card_entries_not_display");
        if (jsonElement45 != null && (jsonElement45 instanceof JsonArray)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.LLD((List) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(CardEntryStruct.Companion.serializer())), jsonElement45));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("has_card_edit_page_entrance");
        if (jsonElement46 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LLZZJLIL(Integer.valueOf(Integer.parseInt(content33)));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("user_rip_entry");
        if (jsonElement47 != null && (jsonElement47 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.P4((UserRIPEntryStruct) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserRIPEntryStruct.Companion.serializer()), jsonElement47));
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("is_dou_manager");
        if (jsonElement48 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.c6(Boolean.valueOf(Boolean.parseBoolean(content32)));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("with_visitor_shop_entry");
        if (jsonElement49 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.F5(Boolean.valueOf(Boolean.parseBoolean(content31)));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("follow_as_subscription");
        if (jsonElement50 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement50)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLLLLZIL(Integer.valueOf(Integer.parseInt(content30)));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("im_subscription_publisher");
        if (jsonElement51 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.H(Integer.valueOf(Integer.parseInt(content29)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("private_account_review_reminder");
        if (jsonElement52 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.z1(Boolean.valueOf(Boolean.parseBoolean(content28)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("star_billboard_info");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.U3((StarBillboardInfo) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(StarBillboardInfo.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("clean_following_reason");
        if (jsonElement54 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.LLIIIILZ(content27);
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("rec_age_stage");
        if (jsonElement55 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.d2(Integer.valueOf(Integer.parseInt(content26)));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("im_examination_info");
        if (jsonElement56 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.D(content25);
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("show_subscription");
        if (jsonElement57 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement57)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.E3(Boolean.valueOf(Boolean.parseBoolean(content24)));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("has_subscription");
        if (jsonElement58 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement58)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.f(Boolean.valueOf(Boolean.parseBoolean(content23)));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("is_top");
        if (jsonElement59 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.x6(Integer.valueOf(Integer.parseInt(content22)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("punish_remind_info");
        if (jsonElement60 != null && (jsonElement60 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.X1((PunishRemindInfo) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PunishRemindInfo.Companion.serializer()), jsonElement60));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("card_sort_priority");
        if (jsonElement61 != null && (jsonElement61 instanceof JsonArray)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LLFF((int[]) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntArraySerializer.INSTANCE), jsonElement61));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("show_nearby_active");
        if (jsonElement62 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement62)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.x3(Boolean.valueOf(Boolean.parseBoolean(content21)));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("commerce_bubble");
        if (jsonElement63 != null && (jsonElement63 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LLILL((CommerceBubbleStruct) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceBubbleStruct.Companion.serializer()), jsonElement63));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("publish_landing_tab");
        if (jsonElement64 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.V1(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("user_deleted");
        if (jsonElement65 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement65)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.E4(Boolean.valueOf(Boolean.parseBoolean(content19)));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("special_state_info");
        if (jsonElement66 != null && (jsonElement66 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.R3((UserSpecialStateStruct) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserSpecialStateStruct.Companion.serializer()), jsonElement66));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("new_visitor_count");
        if (jsonElement67 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement67)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.U0(Long.valueOf(Long.parseLong(content18)));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("interest_tags");
        if (jsonElement68 != null && (jsonElement68 instanceof JsonArray)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.P((List) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(InterestTag.Companion.serializer())), jsonElement68));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("fast_comment_texts");
        if (jsonElement69 != null && (jsonElement69 instanceof JsonObject)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LLLLLLLLLL((FastCommentTexts) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FastCommentTexts.Companion.serializer()), jsonElement69));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("vxe_tag");
        if (jsonElement70 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.k5(Integer.valueOf(Integer.parseInt(content17)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("cover_jump_url");
        if (jsonElement71 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.LLJJIJIIJIL(content16);
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("follow_guide");
        if (jsonElement72 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.LLLLLZL(Boolean.valueOf(Boolean.parseBoolean(content15)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("zero_post_user_task");
        if (jsonElement73 != null && (jsonElement73 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.Q5((ZeroPostUserTask) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ZeroPostUserTask.Companion.serializer()), jsonElement73));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("card_entries_info");
        if (jsonElement74 != null && (jsonElement74 instanceof JsonObject)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LJZL((CardEntriesInfo) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CardEntriesInfo.Companion.serializer()), jsonElement74));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("school_id");
        if (jsonElement75 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.L2(content14);
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("school_category");
        if (jsonElement76 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.K2(Integer.valueOf(Integer.parseInt(content13)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("show_musician_card");
        if (jsonElement77 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.v3(Integer.valueOf(Integer.parseInt(content12)));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("search_impr");
        if (jsonElement78 != null && (jsonElement78 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.Q2((RawMapStruct) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement78));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("series_count");
        if (jsonElement79 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement79)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.V2(Integer.valueOf(Integer.parseInt(content11)));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("series_cert");
        if (jsonElement80 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.U2(Integer.valueOf(Integer.parseInt(content10)));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("pigeon_daren_status");
        if (jsonElement81 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.r1(content9);
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("mix_create_permission");
        if (jsonElement82 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement82)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.B0(Integer.valueOf(Integer.parseInt(content8)));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("mix_count");
        if (jsonElement83 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.A0(Integer.valueOf(Integer.parseInt(content7)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("link_item_list");
        if (jsonElement84 != null && (jsonElement84 instanceof JsonArray)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.c0((List) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(LinkItemList.Companion.serializer())), jsonElement84));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("allow_share");
        if (jsonElement85 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.LJJIJLIJ(Boolean.valueOf(Boolean.parseBoolean(content6)));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("sub_tag");
        if (jsonElement86 != null && (jsonElement86 instanceof JsonObject)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.e4((SubTag) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(SubTag.Companion.serializer()), jsonElement86));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("user_tag");
        if (jsonElement87 != null && (jsonElement87 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.S4((UserTag) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserTag.Companion.serializer()), jsonElement87));
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("new_friend_count");
        if (jsonElement88 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.R0(Long.valueOf(Long.parseLong(content5)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("webcast_sp_info");
        if (jsonElement89 != null && (jsonElement89 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.m5((WebcastSpInfo) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(WebcastSpInfo.Companion.serializer()), jsonElement89));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("author_admire_info");
        if (jsonElement90 != null && (jsonElement90 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.LJJJJ((AuthorAdmireInfo) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AuthorAdmireInfo.Companion.serializer()), jsonElement90));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("close_follow_list_guide");
        if (jsonElement91 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LLIIIL(Boolean.valueOf(Boolean.parseBoolean(content4)));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("avatar_auditing");
        if (jsonElement92 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LJJJJL(Boolean.valueOf(Boolean.parseBoolean(content3)));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("challenge_guider");
        if (jsonElement93 != null && (jsonElement93 instanceof JsonObject)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LLII((ChallengeGuiderStruct) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ChallengeGuiderStruct.Companion.serializer()), jsonElement93));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("template_count");
        if (jsonElement94 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.h4(Integer.valueOf(Integer.parseInt(content2)));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("profile_tab_info");
        if (jsonElement95 != null && (jsonElement95 instanceof JsonObject)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.Q1((ProfileTabInfo) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileTabInfo.Companion.serializer()), jsonElement95));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("heat_flow_info");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonObject)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.k((HeatFlowInfo) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HeatFlowInfo.Companion.serializer()), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("recommend_icon_type");
        if (jsonElement97 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.f2(Integer.valueOf(Integer.parseInt(content)));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("user_permissions");
        if (jsonElement98 != null && (jsonElement98 instanceof JsonArray)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.L4((List) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(UserPermissionStruct.Companion.serializer())), jsonElement98));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("help_desk_info");
        if (jsonElement99 != null && (jsonElement99 instanceof JsonObject)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.l((HelpDeskInfo) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HelpDeskInfo.Companion.serializer()), jsonElement99));
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("card_entry_infos");
        if (jsonElement100 != null && (jsonElement100 instanceof JsonObject)) {
            Json json34 = decoder.getJson();
            json34.getSerializersModule();
            newObj.LLF((CardEntryInfos) json34.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CardEntryInfos.Companion.serializer()), jsonElement100));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("cover_and_head_image_info");
        if (jsonElement101 != null && (jsonElement101 instanceof JsonObject)) {
            Json json35 = decoder.getJson();
            json35.getSerializersModule();
            newObj.LLJJIII((CoverAndHeadImageInfo) json35.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CoverAndHeadImageInfo.Companion.serializer()), jsonElement101));
        }
    }

    public static void LJ(JsonDecoder decoder, JsonObject jsonObj, UserStructV2 newObj) {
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
        JsonPrimitive jsonPrimitive68;
        String content68;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("theme_colors");
        if (jsonElement != null && (jsonElement instanceof JsonObject)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.j4((ThemeColors) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ThemeColors.Companion.serializer()), jsonElement));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("comment_rune_count_limit");
        if (jsonElement2 != null && (jsonPrimitive68 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content68 = jsonPrimitive68.getContent()) != null) {
            newObj.LLILII(Integer.valueOf(Integer.parseInt(content68)));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("offline_info_list");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonArray)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.g1((List) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(OfflineInfoStructV2.Companion.serializer())), jsonElement3));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("following_list_entrance_info");
        if (jsonElement4 != null && (jsonElement4 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.LLLZLZ((FollowingListEntranceInfoStruct) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FollowingListEntranceInfoStruct.Companion.serializer()), jsonElement4));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("no_recommend_user");
        if (jsonElement5 != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
            newObj.X0(Boolean.valueOf(Boolean.parseBoolean(content67)));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("disable_operate_offline_info");
        if (jsonElement6 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.LLJLL(Boolean.valueOf(Boolean.parseBoolean(content66)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("not_show_base_tag");
        if (jsonElement7 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.b1(Boolean.valueOf(Boolean.parseBoolean(content65)));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("is_cf");
        if (jsonElement8 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.Z5(Integer.valueOf(Integer.parseInt(content64)));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("im_realname_rebind");
        if (jsonElement9 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.F(Integer.valueOf(Integer.parseInt(content63)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("avatar_is_digged");
        if (jsonElement10 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.LJJJJZI(Boolean.valueOf(Boolean.parseBoolean(content62)));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("auto_mix_count");
        if (jsonElement11 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.LJJJJIZL(Integer.valueOf(Integer.parseInt(content61)));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("is_fans_tool_basic_mode");
        if (jsonElement12 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.h6(Integer.valueOf(Integer.parseInt(content60)));
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("ecom_entrance_schema");
        if (jsonElement13 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.LLLIZZ(content59);
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("is_blocking_v2");
        if (jsonElement14 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement14)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.Y5(Boolean.valueOf(Boolean.parseBoolean(content58)));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("is_blocked_v2");
        if (jsonElement15 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.X5(Boolean.valueOf(Boolean.parseBoolean(content57)));
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("max_aweme_follower_count");
        if (jsonElement16 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.u0(Long.valueOf(Long.parseLong(content56)));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("close_friend_type");
        if (jsonElement17 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LLIIIZ(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("user_emotion_profile");
        if (jsonElement18 != null && (jsonElement18 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.F4((UserEmotionProfile) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserEmotionProfile.Companion.serializer()), jsonElement18));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("signature_extra");
        if (jsonElement19 != null && (jsonElement19 instanceof JsonArray)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.J3((List) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(TextExtraStructV2.Companion.serializer())), jsonElement19));
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("pigeon_daren_warn_tag");
        if (jsonElement20 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.s1(content54);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("is_show_fans_lucky_draw");
        if (jsonElement21 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement21)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.u6(Integer.valueOf(Integer.parseInt(content53)));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("max_follower_count");
        if (jsonElement22 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement22)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.v0(Integer.valueOf(Integer.parseInt(content52)));
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("image_send_exempt");
        if (jsonElement23 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.J(Boolean.valueOf(Boolean.parseBoolean(content51)));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("role_tag");
        if (jsonElement24 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.C2(content50);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("personal_tag_list");
        if (jsonElement25 != null && (jsonElement25 instanceof JsonArray)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.o1((List) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(PersonalTagStruct.Companion.serializer())), jsonElement25));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("cf_list");
        if (jsonElement26 != null && (jsonElement26 instanceof JsonArray)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.LLI((List) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement26));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("ip_location");
        if (jsonElement27 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.R(content49);
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("user_profile_weight");
        if (jsonElement28 != null && (jsonElement28 instanceof JsonObject)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.M4((UserProfileWeight) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserProfileWeight.Companion.serializer()), jsonElement28));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("dynamic_display_frequency");
        if (jsonElement29 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement29)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.LLLILZJ(Integer.valueOf(Integer.parseInt(content48)));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("banner_display_frequency");
        if (jsonElement30 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.LJLI(Integer.valueOf(Integer.parseInt(content47)));
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("profile_notice_frequency");
        if (jsonElement31 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.J1(Integer.valueOf(Integer.parseInt(content46)));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("follow_list_information_struct");
        if (jsonElement32 != null && (jsonElement32 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLLLZ((FollowListInformationStruct) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(FollowListInformationStruct.Companion.serializer()), jsonElement32));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("follow_list_shop_url");
        if (jsonElement33 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.LLLLZI(content45);
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("profile_is_digged");
        if (jsonElement34 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement34)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.H1(Boolean.valueOf(Boolean.parseBoolean(content44)));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("display_common_relation_type");
        if (jsonElement35 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.LLJLLL(Integer.valueOf(Integer.parseInt(content43)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("im_role_ids");
        if (jsonElement36 != null && (jsonElement36 instanceof JsonArray)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.G((long[]) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LongArraySerializer.INSTANCE), jsonElement36));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("im_primary_role_id");
        if (jsonElement37 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement37)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.E(Long.valueOf(Long.parseLong(content42)));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("relation_reason_extra");
        if (jsonElement38 != null && (jsonElement38 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.t2((RelationReasonExtraStruct) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RelationReasonExtraStruct.Companion.serializer()), jsonElement38));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("location_for_show");
        if (jsonElement39 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.o0(content41);
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("user_wish");
        if (jsonElement40 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.W4(Integer.valueOf(Integer.parseInt(content40)));
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("is_sharing_profile_user");
        if (jsonElement41 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.t6(Integer.valueOf(Integer.parseInt(content39)));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("has_e_account_role");
        if (jsonElement42 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LLZZLLIL(Boolean.valueOf(Boolean.parseBoolean(content38)));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("show_account_info_h5");
        if (jsonElement43 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.g3(Boolean.valueOf(Boolean.parseBoolean(content37)));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("account_info_url");
        if (jsonElement44 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LJIJJ(content36);
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("user_age");
        if (jsonElement45 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.B4(Integer.valueOf(Integer.parseInt(content35)));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("profile_cover_entrance");
        if (jsonElement46 != null && (jsonElement46 instanceof JsonObject)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.F1((ProfileCoverEntrance) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileCoverEntrance.Companion.serializer()), jsonElement46));
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("im_button_text");
        if (jsonElement47 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.C(content34);
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("is_risk_comment_user");
        if (jsonElement48 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement48)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.r6(Boolean.valueOf(Boolean.parseBoolean(content33)));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("moment_tab_count");
        if (jsonElement49 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.D0(Long.valueOf(Long.parseLong(content32)));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("mcn_name");
        if (jsonElement50 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement50)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.w0(content31);
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("contacts_status");
        if (jsonElement51 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLJ(Integer.valueOf(Integer.parseInt(content30)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("is_clonex_special_allow_user");
        if (jsonElement52 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.a6(Boolean.valueOf(Boolean.parseBoolean(content29)));
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("top_follow_unread");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.l4((TopFollowUnreadStruct) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(TopFollowUnreadStruct.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("emotional_friends_count");
        if (jsonElement54 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.LLLLIIIILLL(Long.valueOf(Long.parseLong(content28)));
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("has_virtual_avatar");
        if (jsonElement55 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement55)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.i(Boolean.valueOf(Boolean.parseBoolean(content27)));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("risk_notice_text");
        if (jsonElement56 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement56)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.A2(content26);
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("show_recommend_user_card");
        if (jsonElement57 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement57)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.A3(Boolean.valueOf(Boolean.parseBoolean(content25)));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("post_filter_info");
        if (jsonElement58 != null && (jsonElement58 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.w1((PostFilterStruct) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(PostFilterStruct.Companion.serializer()), jsonElement58));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("shop_card_show_conf");
        if (jsonElement59 != null && (jsonElement59 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.d3((ShopCardShowConf) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ShopCardShowConf.Companion.serializer()), jsonElement59));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("follower_list_secondary_information_struct");
        if (jsonElement60 != null && (jsonElement60 instanceof JsonArray)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LLLZI((List) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(FollowerListSecondaryInformationStruct.Companion.serializer())), jsonElement60));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("endorsement_info_list");
        if (jsonElement61 != null && (jsonElement61 instanceof JsonArray)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.LLLLL((List) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(EndorsementInfo.Companion.serializer())), jsonElement61));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("text_extra");
        if (jsonElement62 != null && (jsonElement62 instanceof JsonArray)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.i4((List) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(TextExtraStructV2.Companion.serializer())), jsonElement62));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("is_ecom_shop_guide");
        if (jsonElement63 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement63)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.d6(Boolean.valueOf(Boolean.parseBoolean(content24)));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("knowledge_author");
        if (jsonElement64 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.V(Integer.valueOf(Integer.parseInt(content23)));
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("contrail_list");
        if (jsonElement65 != null && (jsonElement65 instanceof JsonArray)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LLJILJILJ((List) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ProfileContrailStruct.Companion.serializer())), jsonElement65));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("life_commerce");
        if (jsonElement66 != null && (jsonElement66 instanceof JsonObject)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.a0((CommerceLifeOption) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CommerceLifeOption.Companion.serializer()), jsonElement66));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("ever_info");
        if (jsonElement67 != null && (jsonElement67 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LLLLLL((EverUserInfoStruct) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(EverUserInfoStruct.Companion.serializer()), jsonElement67));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("data_label_list");
        if (jsonElement68 != null && (jsonElement68 instanceof JsonArray)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LLJL((List) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(DataLableStruct.Companion.serializer())), jsonElement68));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("public_collects_count");
        if (jsonElement69 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.U1(Integer.valueOf(Integer.parseInt(content22)));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("disable_set_remark_name");
        if (jsonElement70 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LLJLLIL(Boolean.valueOf(Boolean.parseBoolean(content21)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("local_ads_user_entry");
        if (jsonElement71 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.k0(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("local_ads_user_tag");
        if (jsonElement72 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.m0(Boolean.valueOf(Boolean.parseBoolean(content19)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("user_had_local_ads");
        if (jsonElement73 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement73)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.G4(Boolean.valueOf(Boolean.parseBoolean(content18)));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("not_seen_item_id_list_v2");
        if (jsonElement74 != null && (jsonElement74 instanceof JsonArray)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.a1((List) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement74));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("need_special_show_follower_count");
        if (jsonElement75 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement75)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.M0(Boolean.valueOf(Boolean.parseBoolean(content17)));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("is_ban");
        if (jsonElement76 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement76)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.T5(Boolean.valueOf(Boolean.parseBoolean(content16)));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("total_favorited_correction_threshold");
        if (jsonElement77 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.n4(Integer.valueOf(Integer.parseInt(content15)));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("aweme_count_correction_threshold");
        if (jsonElement78 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement78)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LJJLJ(Integer.valueOf(Integer.parseInt(content14)));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("show_musician_card_in_sidebar");
        if (jsonElement79 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement79)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.w3(Integer.valueOf(Integer.parseInt(content13)));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("now_icon");
        if (jsonElement80 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.d1(Long.valueOf(Long.parseLong(content12)));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("user_center_adjustment");
        if (jsonElement81 != null && (jsonElement81 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.D4((UserCenterAdjustment) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserCenterAdjustment.Companion.serializer()), jsonElement81));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("special_people_labels");
        if (jsonElement82 != null && (jsonElement82 instanceof JsonArray)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.Q3((List) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement82));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("can_set_item_cover");
        if (jsonElement83 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.LJLLLLLL(Boolean.valueOf(Boolean.parseBoolean(content11)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("dynamic_cover");
        if (jsonElement84 != null && (jsonElement84 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.LLLILZ((UserAwemeCoverStruct) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserAwemeCoverStruct.Companion.serializer()), jsonElement84));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("aweme_lite");
        if (jsonElement85 != null && (jsonElement85 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.LJJZZI((AwemeLiteUserStruct) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeLiteUserStruct.Companion.serializer()), jsonElement85));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("profile_upstair_shop_entrance");
        if (jsonElement86 != null && (jsonElement86 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.S1((ProfileUpstairShopEntrance) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileUpstairShopEntrance.Companion.serializer()), jsonElement86));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("show_mentioned_settings");
        if (jsonElement87 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.u3(Boolean.valueOf(Boolean.parseBoolean(content10)));
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("ever_register_time");
        if (jsonElement88 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.LLLLLLJ(Long.valueOf(Long.parseLong(content9)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("ambassador_status");
        if (jsonElement89 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.LJJIZ(Integer.valueOf(Integer.parseInt(content8)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("invited_code");
        if (jsonElement90 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement90)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.Q(content7);
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("interest_group_status");
        if (jsonElement91 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement91)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.O(Integer.valueOf(Integer.parseInt(content6)));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("avatar_mask_larger");
        if (jsonElement92 != null && (jsonElement92 instanceof JsonObject)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LJJJLL((UrlModel) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement92));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("avatar_mask_thumb");
        if (jsonElement93 != null && (jsonElement93 instanceof JsonObject)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.LJJJZ((UrlModel) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement93));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("avatar_mask_medium");
        if (jsonElement94 != null && (jsonElement94 instanceof JsonObject)) {
            Json json31 = decoder.getJson();
            json31.getSerializersModule();
            newObj.LJJJLZIJ((UrlModel) json31.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement94));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("aweme_achievement_info");
        if (jsonElement95 != null && (jsonElement95 instanceof JsonObject)) {
            Json json32 = decoder.getJson();
            json32.getSerializersModule();
            newObj.LJJLIIIJLLLLLLLZ((AwemeAchievementInfo) json32.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AwemeAchievementInfo.Companion.serializer()), jsonElement95));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("risk_notice_info");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonObject)) {
            Json json33 = decoder.getJson();
            json33.getSerializersModule();
            newObj.z2((RiskNoticeStruct) json33.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RiskNoticeStruct.Companion.serializer()), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("role_id");
        if (jsonElement97 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.B2(content5);
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("content_paid_record");
        if (jsonElement98 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.LLJIJIL(Integer.valueOf(Integer.parseInt(content4)));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("interest_group_label");
        if (jsonElement99 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.N(content3);
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("ecom_im_custom_bar_switch");
        if (jsonElement100 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.LLLJ(Boolean.valueOf(Boolean.parseBoolean(content2)));
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("open_id");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.i1(content);
        }
    }

    public static void LJFF(JsonDecoder decoder, JsonObject jsonObj, UserStructV2 newObj) {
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
        JsonPrimitive jsonPrimitive68;
        String content68;
        JsonPrimitive jsonPrimitive69;
        String content69;
        JsonPrimitive jsonPrimitive70;
        String content70;
        JsonPrimitive jsonPrimitive71;
        String content71;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(newObj, "newObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get("familiar_visitor_user");
        if (jsonElement != null && (jsonElement instanceof JsonArray)) {
            Json json = decoder.getJson();
            json.getSerializersModule();
            newObj.LLLLLLLLL((List) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(SimpleUserStructV2.Companion.serializer())), jsonElement));
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get("craftsman_rank_tag");
        if (jsonElement2 != null && (jsonElement2 instanceof JsonObject)) {
            Json json2 = decoder.getJson();
            json2.getSerializersModule();
            newObj.LLJJJ((DogCardInfoStruct) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(DogCardInfoStruct.Companion.serializer()), jsonElement2));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get("lvideo_profile");
        if (jsonElement3 != null && (jsonElement3 instanceof JsonObject)) {
            Json json3 = decoder.getJson();
            json3.getSerializersModule();
            newObj.q0((LvideoProfile) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LvideoProfile.Companion.serializer()), jsonElement3));
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get("craftsman_rank_tag_v1");
        if (jsonElement4 != null && (jsonElement4 instanceof JsonObject)) {
            Json json4 = decoder.getJson();
            json4.getSerializersModule();
            newObj.LLJJJIL((CraftsmanRankStruct) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CraftsmanRankStruct.Companion.serializer()), jsonElement4));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get("comment_group_share_block");
        if (jsonElement5 != null && (jsonPrimitive71 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content71 = jsonPrimitive71.getContent()) != null) {
            newObj.LLIIZ(Boolean.valueOf(Boolean.parseBoolean(content71)));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get("school_authed_type");
        if (jsonElement6 != null && (jsonPrimitive70 = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (content70 = jsonPrimitive70.getContent()) != null) {
            newObj.J2(Long.valueOf(Long.parseLong(content70)));
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get("recommend_mix_count");
        if (jsonElement7 != null && (jsonPrimitive69 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content69 = jsonPrimitive69.getContent()) != null) {
            newObj.g2(Integer.valueOf(Integer.parseInt(content69)));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get("live_high_value");
        if (jsonElement8 != null && (jsonPrimitive68 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null && (content68 = jsonPrimitive68.getContent()) != null) {
            newObj.h0(Integer.valueOf(Integer.parseInt(content68)));
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get("media_comment_count");
        if (jsonElement9 != null && (jsonPrimitive67 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content67 = jsonPrimitive67.getContent()) != null) {
            newObj.x0(Integer.valueOf(Integer.parseInt(content67)));
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get("has_membership");
        if (jsonElement10 != null && (jsonPrimitive66 = JsonElementKt.getJsonPrimitive(jsonElement10)) != null && (content66 = jsonPrimitive66.getContent()) != null) {
            newObj.c(Boolean.valueOf(Boolean.parseBoolean(content66)));
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get("enable_inner_live");
        if (jsonElement11 != null && (jsonPrimitive65 = JsonElementKt.getJsonPrimitive(jsonElement11)) != null && (content65 = jsonPrimitive65.getContent()) != null) {
            newObj.LLLLIL(Boolean.valueOf(Boolean.parseBoolean(content65)));
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get("inner_live_type");
        if (jsonElement12 != null && (jsonPrimitive64 = JsonElementKt.getJsonPrimitive(jsonElement12)) != null && (content64 = jsonPrimitive64.getContent()) != null) {
            newObj.L(content64);
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get("live_card_type");
        if (jsonElement13 != null && (jsonPrimitive63 = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content63 = jsonPrimitive63.getContent()) != null) {
            newObj.f0(content63);
        }
        JsonElement jsonElement14 = (JsonElement) jsonObj.get("profile_info");
        if (jsonElement14 != null && (jsonElement14 instanceof JsonObject)) {
            Json json5 = decoder.getJson();
            json5.getSerializersModule();
            newObj.G1((ProfileInfoStruct) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileInfoStruct.Companion.serializer()), jsonElement14));
        }
        JsonElement jsonElement15 = (JsonElement) jsonObj.get("awemehts_greet_info");
        if (jsonElement15 != null && (jsonPrimitive62 = JsonElementKt.getJsonPrimitive(jsonElement15)) != null && (content62 = jsonPrimitive62.getContent()) != null) {
            newObj.LJJZZIII(content62);
        }
        JsonElement jsonElement16 = (JsonElement) jsonObj.get("favorite_on_item_permission");
        if (jsonElement16 != null && (jsonPrimitive61 = JsonElementKt.getJsonPrimitive(jsonElement16)) != null && (content61 = jsonPrimitive61.getContent()) != null) {
            newObj.LLLLLLLZIL(Integer.valueOf(Integer.parseInt(content61)));
        }
        JsonElement jsonElement17 = (JsonElement) jsonObj.get("new_awemehts_greet_count");
        if (jsonElement17 != null && (jsonPrimitive60 = JsonElementKt.getJsonPrimitive(jsonElement17)) != null && (content60 = jsonPrimitive60.getContent()) != null) {
            newObj.Q0(Long.valueOf(Long.parseLong(content60)));
        }
        JsonElement jsonElement18 = (JsonElement) jsonObj.get("url_optimize_status");
        if (jsonElement18 != null && (jsonPrimitive59 = JsonElementKt.getJsonPrimitive(jsonElement18)) != null && (content59 = jsonPrimitive59.getContent()) != null) {
            newObj.A4(Boolean.valueOf(Boolean.parseBoolean(content59)));
        }
        JsonElement jsonElement19 = (JsonElement) jsonObj.get("avatar_schema_list");
        if (jsonElement19 != null && (jsonElement19 instanceof JsonArray)) {
            Json json6 = decoder.getJson();
            json6.getSerializersModule();
            newObj.LJJLIIIJILLIZJL((List) json6.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), jsonElement19));
        }
        JsonElement jsonElement20 = (JsonElement) jsonObj.get("url_common_data");
        if (jsonElement20 != null && (jsonPrimitive58 = JsonElementKt.getJsonPrimitive(jsonElement20)) != null && (content58 = jsonPrimitive58.getContent()) != null) {
            newObj.z4(content58);
        }
        JsonElement jsonElement21 = (JsonElement) jsonObj.get("hotsoon_xiao_can_send_button");
        if (jsonElement21 != null && (jsonElement21 instanceof JsonObject)) {
            Json json7 = decoder.getJson();
            json7.getSerializersModule();
            newObj.z((HotsoonXiaoCanSendButtonStruct) json7.decodeFromJsonElement(BuiltinSerializersKt.getNullable(HotsoonXiaoCanSendButtonStruct.Companion.serializer()), jsonElement21));
        }
        JsonElement jsonElement22 = (JsonElement) jsonObj.get("profile_mob_params");
        if (jsonElement22 != null && (jsonElement22 instanceof JsonArray)) {
            Json json8 = decoder.getJson();
            json8.getSerializersModule();
            newObj.I1((List) json8.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(ProfileMobParams.Companion.serializer())), jsonElement22));
        }
        JsonElement jsonElement23 = (JsonElement) jsonObj.get("enable_mobile_search_setting");
        if (jsonElement23 != null && (jsonPrimitive57 = JsonElementKt.getJsonPrimitive(jsonElement23)) != null && (content57 = jsonPrimitive57.getContent()) != null) {
            newObj.LLLLILI(Boolean.valueOf(Boolean.parseBoolean(content57)));
        }
        JsonElement jsonElement24 = (JsonElement) jsonObj.get("server_feature_for_client_ai");
        if (jsonElement24 != null && (jsonPrimitive56 = JsonElementKt.getJsonPrimitive(jsonElement24)) != null && (content56 = jsonPrimitive56.getContent()) != null) {
            newObj.W2(content56);
        }
        JsonElement jsonElement25 = (JsonElement) jsonObj.get("dx_upgraded");
        if (jsonElement25 != null && (jsonPrimitive55 = JsonElementKt.getJsonPrimitive(jsonElement25)) != null && (content55 = jsonPrimitive55.getContent()) != null) {
            newObj.LLLIILIL(Integer.valueOf(Integer.parseInt(content55)));
        }
        JsonElement jsonElement26 = (JsonElement) jsonObj.get("xg_user_id");
        if (jsonElement26 != null && (jsonPrimitive54 = JsonElementKt.getJsonPrimitive(jsonElement26)) != null && (content54 = jsonPrimitive54.getContent()) != null) {
            newObj.I5(Long.valueOf(Long.parseLong(content54)));
        }
        JsonElement jsonElement27 = (JsonElement) jsonObj.get("dx_visible_set_permission");
        if (jsonElement27 != null && (jsonPrimitive53 = JsonElementKt.getJsonPrimitive(jsonElement27)) != null && (content53 = jsonPrimitive53.getContent()) != null) {
            newObj.LLLIL(Integer.valueOf(Integer.parseInt(content53)));
        }
        JsonElement jsonElement28 = (JsonElement) jsonObj.get("disable_image_comment_saved");
        if (jsonElement28 != null && (jsonPrimitive52 = JsonElementKt.getJsonPrimitive(jsonElement28)) != null && (content52 = jsonPrimitive52.getContent()) != null) {
            newObj.LLJLILLLLZIIL(Integer.valueOf(Integer.parseInt(content52)));
        }
        JsonElement jsonElement29 = (JsonElement) jsonObj.get("cert_data_map");
        if (jsonElement29 != null && (jsonElement29 instanceof JsonObject)) {
            Json json9 = decoder.getJson();
            json9.getSerializersModule();
            newObj.LLFII((RawMapStruct) json9.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement29));
        }
        JsonElement jsonElement30 = (JsonElement) jsonObj.get("comment_common_data");
        if (jsonElement30 != null && (jsonPrimitive51 = JsonElementKt.getJsonPrimitive(jsonElement30)) != null && (content51 = jsonPrimitive51.getContent()) != null) {
            newObj.LLIILII(content51);
        }
        JsonElement jsonElement31 = (JsonElement) jsonObj.get("enable_ai_double");
        if (jsonElement31 != null && (jsonPrimitive50 = JsonElementKt.getJsonPrimitive(jsonElement31)) != null && (content50 = jsonPrimitive50.getContent()) != null) {
            newObj.LLLLIILL(Integer.valueOf(Integer.parseInt(content50)));
        }
        JsonElement jsonElement32 = (JsonElement) jsonObj.get("ai_double_avatar");
        if (jsonElement32 != null && (jsonElement32 instanceof JsonObject)) {
            Json json10 = decoder.getJson();
            json10.getSerializersModule();
            newObj.LJJIJIIJI((UrlModel) json10.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement32));
        }
        JsonElement jsonElement33 = (JsonElement) jsonObj.get("comment_input_guide");
        if (jsonElement33 != null && (jsonPrimitive49 = JsonElementKt.getJsonPrimitive(jsonElement33)) != null && (content49 = jsonPrimitive49.getContent()) != null) {
            newObj.LLIL(content49);
        }
        JsonElement jsonElement34 = (JsonElement) jsonObj.get("job_information");
        if (jsonElement34 != null && (jsonElement34 instanceof JsonObject)) {
            Json json11 = decoder.getJson();
            json11.getSerializersModule();
            newObj.U((JobInformation) json11.decodeFromJsonElement(BuiltinSerializersKt.getNullable(JobInformation.Companion.serializer()), jsonElement34));
        }
        JsonElement jsonElement35 = (JsonElement) jsonObj.get("odin_user_type");
        if (jsonElement35 != null && (jsonPrimitive48 = JsonElementKt.getJsonPrimitive(jsonElement35)) != null && (content48 = jsonPrimitive48.getContent()) != null) {
            newObj.e1(Integer.valueOf(Integer.parseInt(content48)));
        }
        JsonElement jsonElement36 = (JsonElement) jsonObj.get("verification_permission_ids");
        if (jsonElement36 != null && (jsonElement36 instanceof JsonArray)) {
            Json json12 = decoder.getJson();
            json12.getSerializersModule();
            newObj.Z4((long[]) json12.decodeFromJsonElement(BuiltinSerializersKt.getNullable(LongArraySerializer.INSTANCE), jsonElement36));
        }
        JsonElement jsonElement37 = (JsonElement) jsonObj.get("photo_fx_img");
        if (jsonElement37 != null && (jsonElement37 instanceof JsonObject)) {
            Json json13 = decoder.getJson();
            json13.getSerializersModule();
            newObj.q1((UrlModel) json13.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement37));
        }
        JsonElement jsonElement38 = (JsonElement) jsonObj.get("verification_permission_type");
        if (jsonElement38 != null && (jsonPrimitive47 = JsonElementKt.getJsonPrimitive(jsonElement38)) != null && (content47 = jsonPrimitive47.getContent()) != null) {
            newObj.a5(Integer.valueOf(Integer.parseInt(content47)));
        }
        JsonElement jsonElement39 = (JsonElement) jsonObj.get("other_nickname");
        if (jsonElement39 != null && (jsonPrimitive46 = JsonElementKt.getJsonPrimitive(jsonElement39)) != null && (content46 = jsonPrimitive46.getContent()) != null) {
            newObj.m1(content46);
        }
        JsonElement jsonElement40 = (JsonElement) jsonObj.get("other_avatar_uri");
        if (jsonElement40 != null && (jsonPrimitive45 = JsonElementKt.getJsonPrimitive(jsonElement40)) != null && (content45 = jsonPrimitive45.getContent()) != null) {
            newObj.l1(content45);
        }
        JsonElement jsonElement41 = (JsonElement) jsonObj.get("favorite_permission");
        if (jsonElement41 != null && (jsonPrimitive44 = JsonElementKt.getJsonPrimitive(jsonElement41)) != null && (content44 = jsonPrimitive44.getContent()) != null) {
            newObj.LLLLLLZ(Integer.valueOf(Integer.parseInt(content44)));
        }
        JsonElement jsonElement42 = (JsonElement) jsonObj.get("view_history_permission");
        if (jsonElement42 != null && (jsonPrimitive43 = JsonElementKt.getJsonPrimitive(jsonElement42)) != null && (content43 = jsonPrimitive43.getContent()) != null) {
            newObj.i5(Integer.valueOf(Integer.parseInt(content43)));
        }
        JsonElement jsonElement43 = (JsonElement) jsonObj.get("continuation_state");
        if (jsonElement43 != null && (jsonPrimitive42 = JsonElementKt.getJsonPrimitive(jsonElement43)) != null && (content42 = jsonPrimitive42.getContent()) != null) {
            newObj.LLJILJIL(Integer.valueOf(Integer.parseInt(content42)));
        }
        JsonElement jsonElement44 = (JsonElement) jsonObj.get("friend_recommend_cnt");
        if (jsonElement44 != null && (jsonPrimitive41 = JsonElementKt.getJsonPrimitive(jsonElement44)) != null && (content41 = jsonPrimitive41.getContent()) != null) {
            newObj.LLZL(Integer.valueOf(Integer.parseInt(content41)));
        }
        JsonElement jsonElement45 = (JsonElement) jsonObj.get("show_empty_profile");
        if (jsonElement45 != null && (jsonPrimitive40 = JsonElementKt.getJsonPrimitive(jsonElement45)) != null && (content40 = jsonPrimitive40.getContent()) != null) {
            newObj.k3(Boolean.valueOf(Boolean.parseBoolean(content40)));
        }
        JsonElement jsonElement46 = (JsonElement) jsonObj.get("ai_double_ascription_sec_uid");
        if (jsonElement46 != null && (jsonPrimitive39 = JsonElementKt.getJsonPrimitive(jsonElement46)) != null && (content39 = jsonPrimitive39.getContent()) != null) {
            newObj.LJJIJ(content39);
        }
        JsonElement jsonElement47 = (JsonElement) jsonObj.get("ai_double_sec_uid");
        if (jsonElement47 != null && (jsonPrimitive38 = JsonElementKt.getJsonPrimitive(jsonElement47)) != null && (content38 = jsonPrimitive38.getContent()) != null) {
            newObj.LJJIJIIJIL(content38);
        }
        JsonElement jsonElement48 = (JsonElement) jsonObj.get("profile_show");
        if (jsonElement48 != null && (jsonElement48 instanceof JsonObject)) {
            Json json14 = decoder.getJson();
            json14.getSerializersModule();
            newObj.O1((UserProfileShowStruct) json14.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserProfileShowStruct.Companion.serializer()), jsonElement48));
        }
        JsonElement jsonElement49 = (JsonElement) jsonObj.get("cf_checkin_days");
        if (jsonElement49 != null && (jsonPrimitive37 = JsonElementKt.getJsonPrimitive(jsonElement49)) != null && (content37 = jsonPrimitive37.getContent()) != null) {
            newObj.LLFZ(Long.valueOf(Long.parseLong(content37)));
        }
        JsonElement jsonElement50 = (JsonElement) jsonObj.get("close_consecutive_chat");
        if (jsonElement50 != null && (jsonPrimitive36 = JsonElementKt.getJsonPrimitive(jsonElement50)) != null && (content36 = jsonPrimitive36.getContent()) != null) {
            newObj.LLIIIJ(Integer.valueOf(Integer.parseInt(content36)));
        }
        JsonElement jsonElement51 = (JsonElement) jsonObj.get("is_subscribe_member");
        if (jsonElement51 != null && (jsonPrimitive35 = JsonElementKt.getJsonPrimitive(jsonElement51)) != null && (content35 = jsonPrimitive35.getContent()) != null) {
            newObj.w6(Boolean.valueOf(Boolean.parseBoolean(content35)));
        }
        JsonElement jsonElement52 = (JsonElement) jsonObj.get("profile_record_params");
        if (jsonElement52 != null && (jsonPrimitive34 = JsonElementKt.getJsonPrimitive(jsonElement52)) != null && (content34 = jsonPrimitive34.getContent()) != null) {
            newObj.M1(content34);
        }
        JsonElement jsonElement53 = (JsonElement) jsonObj.get("ent_show_info");
        if (jsonElement53 != null && (jsonElement53 instanceof JsonObject)) {
            Json json15 = decoder.getJson();
            json15.getSerializersModule();
            newObj.LLLLLILLIL((EntShowProfile) json15.decodeFromJsonElement(BuiltinSerializersKt.getNullable(EntShowProfile.Companion.serializer()), jsonElement53));
        }
        JsonElement jsonElement54 = (JsonElement) jsonObj.get("ecom_business_data");
        if (jsonElement54 != null && (jsonPrimitive33 = JsonElementKt.getJsonPrimitive(jsonElement54)) != null && (content33 = jsonPrimitive33.getContent()) != null) {
            newObj.LLLILZLLLI(content33);
        }
        JsonElement jsonElement55 = (JsonElement) jsonObj.get("dcm_info");
        if (jsonElement55 != null && (jsonElement55 instanceof JsonObject)) {
            Json json16 = decoder.getJson();
            json16.getSerializersModule();
            newObj.LLJLIL((RawMapStruct) json16.decodeFromJsonElement(BuiltinSerializersKt.getNullable(RawMapStruct.Companion.serializer()), jsonElement55));
        }
        JsonElement jsonElement56 = (JsonElement) jsonObj.get("official_cooperation");
        if (jsonElement56 != null && (jsonElement56 instanceof JsonObject)) {
            Json json17 = decoder.getJson();
            json17.getSerializersModule();
            newObj.f1((ProfileOfficialCooperation) json17.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileOfficialCooperation.Companion.serializer()), jsonElement56));
        }
        JsonElement jsonElement57 = (JsonElement) jsonObj.get("enable_ai_clone");
        if (jsonElement57 != null && (jsonPrimitive32 = JsonElementKt.getJsonPrimitive(jsonElement57)) != null && (content32 = jsonPrimitive32.getContent()) != null) {
            newObj.LLLLIIL(Integer.valueOf(Integer.parseInt(content32)));
        }
        JsonElement jsonElement58 = (JsonElement) jsonObj.get("ai_profile_info");
        if (jsonElement58 != null && (jsonElement58 instanceof JsonObject)) {
            Json json18 = decoder.getJson();
            json18.getSerializersModule();
            newObj.LJJIJIL((AIProfileInfo) json18.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AIProfileInfo.Companion.serializer()), jsonElement58));
        }
        JsonElement jsonElement59 = (JsonElement) jsonObj.get("negative_tag");
        if (jsonElement59 != null && (jsonPrimitive31 = JsonElementKt.getJsonPrimitive(jsonElement59)) != null && (content31 = jsonPrimitive31.getContent()) != null) {
            newObj.O0(Integer.valueOf(Integer.parseInt(content31)));
        }
        JsonElement jsonElement60 = (JsonElement) jsonObj.get("co_allow_list_type");
        if (jsonElement60 != null && (jsonPrimitive30 = JsonElementKt.getJsonPrimitive(jsonElement60)) != null && (content30 = jsonPrimitive30.getContent()) != null) {
            newObj.LLIIJI(Integer.valueOf(Integer.parseInt(content30)));
        }
        JsonElement jsonElement61 = (JsonElement) jsonObj.get("batch_unfollow_relation_desc");
        if (jsonElement61 != null && (jsonElement61 instanceof JsonArray)) {
            Json json19 = decoder.getJson();
            json19.getSerializersModule();
            newObj.LJLIIL((int[]) json19.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntArraySerializer.INSTANCE), jsonElement61));
        }
        JsonElement jsonElement62 = (JsonElement) jsonObj.get("batch_unfollow_contain_tabs");
        if (jsonElement62 != null && (jsonElement62 instanceof JsonArray)) {
            Json json20 = decoder.getJson();
            json20.getSerializersModule();
            newObj.LJLIIIL((int[]) json20.decodeFromJsonElement(BuiltinSerializersKt.getNullable(IntArraySerializer.INSTANCE), jsonElement62));
        }
        JsonElement jsonElement63 = (JsonElement) jsonObj.get("avatar_format");
        if (jsonElement63 != null && (jsonElement63 instanceof JsonObject)) {
            Json json21 = decoder.getJson();
            json21.getSerializersModule();
            newObj.LJJJJZ((AvatarFormatModel) json21.decodeFromJsonElement(BuiltinSerializersKt.getNullable(AvatarFormatModel.Companion.serializer()), jsonElement63));
        }
        JsonElement jsonElement64 = (JsonElement) jsonObj.get("avatar_signature");
        if (jsonElement64 != null && (jsonPrimitive29 = JsonElementKt.getJsonPrimitive(jsonElement64)) != null && (content29 = jsonPrimitive29.getContent()) != null) {
            newObj.LJJLIIIJJI(content29);
        }
        JsonElement jsonElement65 = (JsonElement) jsonObj.get("creator_tag_list");
        if (jsonElement65 != null && (jsonElement65 instanceof JsonArray)) {
            Json json22 = decoder.getJson();
            json22.getSerializersModule();
            newObj.LLJJJJLIIL((List) json22.decodeFromJsonElement(BuiltinSerializersKt.getNullable(new ArrayListSerializer(CreatorUserTag.Companion.serializer())), jsonElement65));
        }
        JsonElement jsonElement66 = (JsonElement) jsonObj.get("hide_reflow");
        if (jsonElement66 != null && (jsonPrimitive28 = JsonElementKt.getJsonPrimitive(jsonElement66)) != null && (content28 = jsonPrimitive28.getContent()) != null) {
            newObj.p(Integer.valueOf(Integer.parseInt(content28)));
        }
        JsonElement jsonElement67 = (JsonElement) jsonObj.get("show_local_rec_logo");
        if (jsonElement67 != null && (jsonPrimitive27 = JsonElementKt.getJsonPrimitive(jsonElement67)) != null && (content27 = jsonPrimitive27.getContent()) != null) {
            newObj.r3(Boolean.valueOf(Boolean.parseBoolean(content27)));
        }
        JsonElement jsonElement68 = (JsonElement) jsonObj.get("social_relation_type");
        if (jsonElement68 != null && (jsonPrimitive26 = JsonElementKt.getJsonPrimitive(jsonElement68)) != null && (content26 = jsonPrimitive26.getContent()) != null) {
            newObj.N3(Integer.valueOf(Integer.parseInt(content26)));
        }
        JsonElement jsonElement69 = (JsonElement) jsonObj.get("social_relation_sub_type");
        if (jsonElement69 != null && (jsonPrimitive25 = JsonElementKt.getJsonPrimitive(jsonElement69)) != null && (content25 = jsonPrimitive25.getContent()) != null) {
            newObj.M3(Integer.valueOf(Integer.parseInt(content25)));
        }
        JsonElement jsonElement70 = (JsonElement) jsonObj.get("can_create_group_with_public_ability");
        if (jsonElement70 != null && (jsonPrimitive24 = JsonElementKt.getJsonPrimitive(jsonElement70)) != null && (content24 = jsonPrimitive24.getContent()) != null) {
            newObj.LJLLILLLL(Integer.valueOf(Integer.parseInt(content24)));
        }
        JsonElement jsonElement71 = (JsonElement) jsonObj.get("ecom_im_schema");
        if (jsonElement71 != null && (jsonPrimitive23 = JsonElementKt.getJsonPrimitive(jsonElement71)) != null && (content23 = jsonPrimitive23.getContent()) != null) {
            newObj.LLLJIL(content23);
        }
        JsonElement jsonElement72 = (JsonElement) jsonObj.get("local_ads_user_identity");
        if (jsonElement72 != null && (jsonPrimitive22 = JsonElementKt.getJsonPrimitive(jsonElement72)) != null && (content22 = jsonPrimitive22.getContent()) != null) {
            newObj.l0(Integer.valueOf(Integer.parseInt(content22)));
        }
        JsonElement jsonElement73 = (JsonElement) jsonObj.get("profile_rank_label");
        if (jsonElement73 != null && (jsonElement73 instanceof JsonObject)) {
            Json json23 = decoder.getJson();
            json23.getSerializersModule();
            newObj.L1((ProfileRankLabel) json23.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileRankLabel.Companion.serializer()), jsonElement73));
        }
        JsonElement jsonElement74 = (JsonElement) jsonObj.get("ai_cmt_exposure");
        if (jsonElement74 != null && (jsonPrimitive21 = JsonElementKt.getJsonPrimitive(jsonElement74)) != null && (content21 = jsonPrimitive21.getContent()) != null) {
            newObj.LJJIIZI(Integer.valueOf(Integer.parseInt(content21)));
        }
        JsonElement jsonElement75 = (JsonElement) jsonObj.get("card_entries_info_v3");
        if (jsonElement75 != null && (jsonElement75 instanceof JsonObject)) {
            Json json24 = decoder.getJson();
            json24.getSerializersModule();
            newObj.LL((ExpandCardInfo) json24.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ExpandCardInfo.Companion.serializer()), jsonElement75));
        }
        JsonElement jsonElement76 = (JsonElement) jsonObj.get("component_normative");
        if (jsonElement76 != null && (jsonElement76 instanceof JsonObject)) {
            Json json25 = decoder.getJson();
            json25.getSerializersModule();
            newObj.LLILZLL((ComponentNormative) json25.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ComponentNormative.Companion.serializer()), jsonElement76));
        }
        JsonElement jsonElement77 = (JsonElement) jsonObj.get("personal_page_detail_bottom_bar_post_diagnosis_style");
        if (jsonElement77 != null && (jsonPrimitive20 = JsonElementKt.getJsonPrimitive(jsonElement77)) != null && (content20 = jsonPrimitive20.getContent()) != null) {
            newObj.n1(Integer.valueOf(Integer.parseInt(content20)));
        }
        JsonElement jsonElement78 = (JsonElement) jsonObj.get("profile_remind");
        if (jsonElement78 != null && (jsonElement78 instanceof JsonObject)) {
            Json json26 = decoder.getJson();
            json26.getSerializersModule();
            newObj.N1((ProfileRemind) json26.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileRemind.Companion.serializer()), jsonElement78));
        }
        JsonElement jsonElement79 = (JsonElement) jsonObj.get("service_component_tool_bar");
        if (jsonElement79 != null && (jsonElement79 instanceof JsonObject)) {
            Json json27 = decoder.getJson();
            json27.getSerializersModule();
            newObj.X2((ServiceComponentToolBar) json27.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ServiceComponentToolBar.Companion.serializer()), jsonElement79));
        }
        JsonElement jsonElement80 = (JsonElement) jsonObj.get("reach_module_label_order");
        if (jsonElement80 != null && (jsonPrimitive19 = JsonElementKt.getJsonPrimitive(jsonElement80)) != null && (content19 = jsonPrimitive19.getContent()) != null) {
            newObj.a2(Integer.valueOf(Integer.parseInt(content19)));
        }
        JsonElement jsonElement81 = (JsonElement) jsonObj.get("enable_comment_protection_mode");
        if (jsonElement81 != null && (jsonPrimitive18 = JsonElementKt.getJsonPrimitive(jsonElement81)) != null && (content18 = jsonPrimitive18.getContent()) != null) {
            newObj.LLLLIILLL(Integer.valueOf(Integer.parseInt(content18)));
        }
        JsonElement jsonElement82 = (JsonElement) jsonObj.get("mate_relation");
        if (jsonElement82 != null && (jsonElement82 instanceof JsonObject)) {
            Json json28 = decoder.getJson();
            json28.getSerializersModule();
            newObj.t0((MateRelationStructV2) json28.decodeFromJsonElement(BuiltinSerializersKt.getNullable(MateRelationStructV2.Companion.serializer()), jsonElement82));
        }
        JsonElement jsonElement83 = (JsonElement) jsonObj.get("familiar_confidence");
        if (jsonElement83 != null && (jsonPrimitive17 = JsonElementKt.getJsonPrimitive(jsonElement83)) != null && (content17 = jsonPrimitive17.getContent()) != null) {
            newObj.LLLLLLL(Integer.valueOf(Integer.parseInt(content17)));
        }
        JsonElement jsonElement84 = (JsonElement) jsonObj.get("story_tab_empty");
        if (jsonElement84 != null && (jsonPrimitive16 = JsonElementKt.getJsonPrimitive(jsonElement84)) != null && (content16 = jsonPrimitive16.getContent()) != null) {
            newObj.c4(Boolean.valueOf(Boolean.parseBoolean(content16)));
        }
        JsonElement jsonElement85 = (JsonElement) jsonObj.get("story_tab_hint");
        if (jsonElement85 != null && (jsonPrimitive15 = JsonElementKt.getJsonPrimitive(jsonElement85)) != null && (content15 = jsonPrimitive15.getContent()) != null) {
            newObj.d4(Integer.valueOf(Integer.parseInt(content15)));
        }
        JsonElement jsonElement86 = (JsonElement) jsonObj.get("ai_single_chat");
        if (jsonElement86 != null && (jsonPrimitive14 = JsonElementKt.getJsonPrimitive(jsonElement86)) != null && (content14 = jsonPrimitive14.getContent()) != null) {
            newObj.LJJIJL(Integer.valueOf(Integer.parseInt(content14)));
        }
        JsonElement jsonElement87 = (JsonElement) jsonObj.get("select_data_centor_permission");
        if (jsonElement87 != null && (jsonPrimitive13 = JsonElementKt.getJsonPrimitive(jsonElement87)) != null && (content13 = jsonPrimitive13.getContent()) != null) {
            newObj.T2(Integer.valueOf(Integer.parseInt(content13)));
        }
        JsonElement jsonElement88 = (JsonElement) jsonObj.get("im_activeness");
        if (jsonElement88 != null && (jsonPrimitive12 = JsonElementKt.getJsonPrimitive(jsonElement88)) != null && (content12 = jsonPrimitive12.getContent()) != null) {
            newObj.A(Integer.valueOf(Integer.parseInt(content12)));
        }
        JsonElement jsonElement89 = (JsonElement) jsonObj.get("repined_count_strategy");
        if (jsonElement89 != null && (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement89)) != null && (content11 = jsonPrimitive11.getContent()) != null) {
            newObj.y2(Integer.valueOf(Integer.parseInt(content11)));
        }
        JsonElement jsonElement90 = (JsonElement) jsonObj.get("negative_social_user_type");
        if (jsonElement90 != null && (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement90)) != null && (content10 = jsonPrimitive10.getContent()) != null) {
            newObj.N0(Integer.valueOf(Integer.parseInt(content10)));
        }
        JsonElement jsonElement91 = (JsonElement) jsonObj.get("cooperation_show_for_c");
        if (jsonElement91 != null && (jsonElement91 instanceof JsonObject)) {
            Json json29 = decoder.getJson();
            json29.getSerializersModule();
            newObj.LLJILLL((CooperationShowForC) json29.decodeFromJsonElement(BuiltinSerializersKt.getNullable(CooperationShowForC.Companion.serializer()), jsonElement91));
        }
        JsonElement jsonElement92 = (JsonElement) jsonObj.get("private_combine");
        if (jsonElement92 != null && (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement92)) != null && (content9 = jsonPrimitive9.getContent()) != null) {
            newObj.B1(Integer.valueOf(Integer.parseInt(content9)));
        }
        JsonElement jsonElement93 = (JsonElement) jsonObj.get("publish_tips_move_up");
        if (jsonElement93 != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement93)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            newObj.W1(Integer.valueOf(Integer.parseInt(content8)));
        }
        JsonElement jsonElement94 = (JsonElement) jsonObj.get("need_private_aweme_count");
        if (jsonElement94 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement94)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            newObj.K0(Integer.valueOf(Integer.parseInt(content7)));
        }
        JsonElement jsonElement95 = (JsonElement) jsonObj.get("mate_count");
        if (jsonElement95 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement95)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            newObj.s0(Long.valueOf(Long.parseLong(content6)));
        }
        JsonElement jsonElement96 = (JsonElement) jsonObj.get("im_to_pigeon_info");
        if (jsonElement96 != null && (jsonElement96 instanceof JsonObject)) {
            Json json30 = decoder.getJson();
            json30.getSerializersModule();
            newObj.I((Im2PigeonInfo) json30.decodeFromJsonElement(BuiltinSerializersKt.getNullable(Im2PigeonInfo.Companion.serializer()), jsonElement96));
        }
        JsonElement jsonElement97 = (JsonElement) jsonObj.get("show_mate_list_entry");
        if (jsonElement97 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement97)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            newObj.t3(Long.valueOf(Long.parseLong(content5)));
        }
        JsonElement jsonElement98 = (JsonElement) jsonObj.get("relation_tab_order_enum");
        if (jsonElement98 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement98)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            newObj.v2(Long.valueOf(Long.parseLong(content4)));
        }
        JsonElement jsonElement99 = (JsonElement) jsonObj.get("follower_count_str");
        if (jsonElement99 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement99)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            newObj.LLLZ(content3);
        }
        JsonElement jsonElement100 = (JsonElement) jsonObj.get("mplatform_followers_count_str");
        if (jsonElement100 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement100)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            newObj.F0(content2);
        }
        JsonElement jsonElement101 = (JsonElement) jsonObj.get("hide_total_favorited");
        if (jsonElement101 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement101)) != null && (content = jsonPrimitive.getContent()) != null) {
            newObj.s(Integer.valueOf(Integer.parseInt(content)));
        }
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        UserStructV2 value = (UserStructV2) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonEncoder jsonEncoder = (JsonEncoder) encoder;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        String str = value.LIZ;
        if (str != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            linkedHashMap.put("uid", json.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        String str2 = value.LIZIZ;
        if (str2 != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            linkedHashMap.put("short_id", json2.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        String str3 = value.LIZJ;
        if (str3 != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            linkedHashMap.put("nickname", json3.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        Integer num = value.LIZLLL;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json4 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json4.getSerializersModule();
            linkedHashMap.put("gender", json4.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        String str4 = value.LJ;
        if (str4 != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            linkedHashMap.put("signature", json5.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        UrlModel urlModel = value.LJFF;
        if (urlModel != null) {
            Json json6 = jsonEncoder.getJson();
            json6.getSerializersModule();
            linkedHashMap.put("avatar_larger", json6.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        UrlModel urlModel2 = value.LJI;
        if (urlModel2 != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            linkedHashMap.put("avatar_thumb", json7.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        UrlModel urlModel3 = value.LJII;
        if (urlModel3 != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            linkedHashMap.put("avatar_medium", json8.encodeToJsonElement(C0E83.LIZLLL, urlModel3));
        }
        String str5 = value.LJIIIIZZ;
        if (str5 != null) {
            Json json9 = jsonEncoder.getJson();
            json9.getSerializersModule();
            linkedHashMap.put("birthday", json9.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        Boolean bool = value.LJIIIZ;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json10 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json10.getSerializersModule();
            linkedHashMap.put("is_verified", json10.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        Integer num2 = value.LJIIJ;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json11 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json11.getSerializersModule();
            linkedHashMap.put("allow_status", json11.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Integer num3 = value.LJIIJJI;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json12.getSerializersModule();
            linkedHashMap.put("follow_status", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Integer num4 = value.LJIIL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json13 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json13.getSerializersModule();
            linkedHashMap.put("aweme_count", json13.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Integer num5 = value.LJIILIIL;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json14 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json14.getSerializersModule();
            linkedHashMap.put("following_count", json14.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        Integer num6 = value.LJIILJJIL;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json15 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json15.getSerializersModule();
            linkedHashMap.put("follower_count", json15.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        Integer num7 = value.LJIILL;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json16 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json16.getSerializersModule();
            linkedHashMap.put("favoriting_count", json16.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Integer num8 = value.LJIILLIIL;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json17.getSerializersModule();
            linkedHashMap.put("total_favorited", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        Boolean bool2 = value.LJIIZILJ;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json18 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json18.getSerializersModule();
            linkedHashMap.put("is_block", json18.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        String str6 = value.LJIJ;
        if (str6 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            linkedHashMap.put("third_name", json19.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Boolean bool3 = value.LJIJI;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json20 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json20.getSerializersModule();
            linkedHashMap.put("hide_search", json20.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Integer num9 = value.LJIJJ;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json21 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json21.getSerializersModule();
            linkedHashMap.put("constellation", json21.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        String str7 = value.LJIJJLI;
        if (str7 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            linkedHashMap.put("location", json22.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        Boolean bool4 = value.LJIL;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json23 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json23.getSerializersModule();
            linkedHashMap.put("hide_location", json23.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        String str8 = value.LJJ;
        if (str8 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            linkedHashMap.put("weibo_verify", json24.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        String str9 = value.LJJI;
        if (str9 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            linkedHashMap.put("custom_verify", json25.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        String str10 = value.LJJIFFI;
        if (str10 != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            linkedHashMap.put("unique_id", json26.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        String str11 = value.LJJII;
        if (str11 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            linkedHashMap.put("bind_phone", json27.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        Integer num10 = value.LJJIII;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json28 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json28.getSerializersModule();
            linkedHashMap.put("special_lock", json28.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        Integer num11 = value.LJJIIJ;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json29 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json29.getSerializersModule();
            linkedHashMap.put("need_recommend", json29.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        Boolean bool5 = value.LJJIIJZLJL;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json30 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json30.getSerializersModule();
            linkedHashMap.put("is_binded_weibo", json30.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        String str12 = value.LJJIIZ;
        if (str12 != null) {
            Json json31 = jsonEncoder.getJson();
            json31.getSerializersModule();
            linkedHashMap.put("weibo_name", json31.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        String str13 = value.LJJIIZI;
        if (str13 != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            linkedHashMap.put("weibo_schema", json32.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        String str14 = value.LJJIJ;
        if (str14 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            linkedHashMap.put("weibo_url", json33.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        Boolean bool6 = value.LJJIJIIJI;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json34 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json34.getSerializersModule();
            linkedHashMap.put("story_open", json34.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Integer num12 = value.LJJIJIIJIL;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json35 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json35.getSerializersModule();
            linkedHashMap.put("story_count", json35.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        String str15 = value.LJJIJIL;
        if (str15 != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            linkedHashMap.put("recommend_reason", json36.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        Boolean bool7 = value.LJJIJL;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json37 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json37.getSerializersModule();
            linkedHashMap.put("has_facebook_token", json37.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Boolean bool8 = value.LJJIJLIJ;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json38 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json38.getSerializersModule();
            linkedHashMap.put("has_twitter_token", json38.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        Integer num13 = value.LJJIL;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json39 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json39.getSerializersModule();
            linkedHashMap.put("fb_expire_time", json39.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Integer num14 = value.LJJIZ;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json40 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json40.getSerializersModule();
            linkedHashMap.put("tw_expire_time", json40.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        Boolean bool9 = value.LJJJ;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json41 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json41.getSerializersModule();
            linkedHashMap.put("has_youtube_token", json41.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        Integer num15 = value.LJJJI;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json42 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json42.getSerializersModule();
            linkedHashMap.put("youtube_expire_time", json42.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        Long l = value.LJJJIL;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json43 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json43.getSerializersModule();
            linkedHashMap.put("room_id", json43.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Integer num16 = value.LJJJJ;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json44 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json44.getSerializersModule();
            linkedHashMap.put("live_verify", json44.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Long l2 = value.LJJJJI;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json45 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json45.getSerializersModule();
            linkedHashMap.put("authority_status", json45.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        String str16 = value.LJJJJIZL;
        if (str16 != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            linkedHashMap.put("verify_info", json46.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        Integer num17 = value.LJJJJJ;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json47 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json47.getSerializersModule();
            linkedHashMap.put("shield_follow_notice", json47.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        Integer num18 = value.LJJJJJL;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json48 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json48.getSerializersModule();
            linkedHashMap.put("shield_digg_notice", json48.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        Integer num19 = value.LJJJJL;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json49 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json49.getSerializersModule();
            linkedHashMap.put("shield_comment_notice", json49.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        String str17 = value.LJJJJLI;
        if (str17 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            linkedHashMap.put("school_name", json50.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        String str18 = value.LJJJJLL;
        if (str18 != null) {
            Json json51 = jsonEncoder.getJson();
            json51.getSerializersModule();
            linkedHashMap.put("school_poi_id", json51.encodeToJsonElement(StringSerializer.INSTANCE, str18));
        }
        Integer num20 = value.LJJJJZ;
        if (num20 != null) {
            int iIntValue20 = num20.intValue();
            Json json52 = jsonEncoder.getJson();
            Integer numValueOf20 = Integer.valueOf(iIntValue20);
            json52.getSerializersModule();
            linkedHashMap.put("school_type", json52.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf20));
        }
        ShareStructV2 shareStructV2 = value.LJJJJZI;
        if (shareStructV2 != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            linkedHashMap.put("share_info", json53.encodeToJsonElement(ShareStructV2.Companion.serializer(), shareStructV2));
        }
        Boolean bool10 = value.LJJJLIIL;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json54 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json54.getSerializersModule();
            linkedHashMap.put("with_commerce_entry", json54.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        Integer num21 = value.LJJJLL;
        if (num21 != null) {
            int iIntValue21 = num21.intValue();
            Json json55 = jsonEncoder.getJson();
            Integer numValueOf21 = Integer.valueOf(iIntValue21);
            json55.getSerializersModule();
            linkedHashMap.put("verification_type", json55.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf21));
        }
        OriginalMusicianStructV2 originalMusicianStructV2 = value.LJJJLZIJ;
        if (originalMusicianStructV2 != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            linkedHashMap.put("original_musician", json56.encodeToJsonElement(OriginalMusicianStructV2.Companion.serializer(), originalMusicianStructV2));
        }
        ActivityStructV2 activityStructV2 = value.LJJJZ;
        if (activityStructV2 != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            linkedHashMap.put("activity", json57.encodeToJsonElement(ActivityStructV2.Companion.serializer(), activityStructV2));
        }
        String str19 = value.LJJL;
        if (str19 != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            linkedHashMap.put("enterprise_verify_reason", json58.encodeToJsonElement(StringSerializer.INSTANCE, str19));
        }
        Boolean bool11 = value.LJJLI;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json59 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json59.getSerializersModule();
            linkedHashMap.put("is_ad_fake", json59.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Boolean bool12 = value.LJJLIIIIJ;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json60 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json60.getSerializersModule();
            linkedHashMap.put("star_use_new_download", json60.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        Integer num22 = value.LJJLIIIJ;
        if (num22 != null) {
            int iIntValue22 = num22.intValue();
            Json json61 = jsonEncoder.getJson();
            Integer numValueOf22 = Integer.valueOf(iIntValue22);
            json61.getSerializersModule();
            linkedHashMap.put("mplatform_followers_count", json61.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf22));
        }
        List<FollowersDetailV2> list = value.LJJLIIIJILLIZJL;
        if (list != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            linkedHashMap.put("followers_detail", json62.encodeToJsonElement(new ArrayListSerializer(FollowersDetailV2.Companion.serializer()), list));
        }
        Boolean bool13 = value.LJJLIIIJJI;
        if (bool13 != null) {
            boolean zBooleanValue13 = bool13.booleanValue();
            Json json63 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json63.getSerializersModule();
            linkedHashMap.put("has_activity_medal", json63.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        String str20 = value.LJJLIIIJJIZ;
        if (str20 != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            linkedHashMap.put("region", json64.encodeToJsonElement(StringSerializer.INSTANCE, str20));
        }
        String str21 = value.LJJLIIIJL;
        if (str21 != null) {
            Json json65 = jsonEncoder.getJson();
            json65.getSerializersModule();
            linkedHashMap.put("account_region", json65.encodeToJsonElement(StringSerializer.INSTANCE, str21));
        }
        Integer num23 = value.LJJLIIIJLJLI;
        if (num23 != null) {
            int iIntValue23 = num23.intValue();
            Json json66 = jsonEncoder.getJson();
            Integer numValueOf23 = Integer.valueOf(iIntValue23);
            json66.getSerializersModule();
            linkedHashMap.put("sync_to_toutiao", json66.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf23));
        }
        Integer num24 = value.LJJLIIIJLLLLLLLZ;
        if (num24 != null) {
            int iIntValue24 = num24.intValue();
            Json json67 = jsonEncoder.getJson();
            Integer numValueOf24 = Integer.valueOf(iIntValue24);
            json67.getSerializersModule();
            linkedHashMap.put("commerce_user_level", json67.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf24));
        }
        CommerceInfoStructV2 commerceInfoStructV2 = value.LJJLIIJ;
        if (commerceInfoStructV2 != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            linkedHashMap.put("commerce_info", json68.encodeToJsonElement(CommerceInfoStructV2.Companion.serializer(), commerceInfoStructV2));
        }
        Integer num25 = value.LJJLIL;
        if (num25 != null) {
            int iIntValue25 = num25.intValue();
            Json json69 = jsonEncoder.getJson();
            Integer numValueOf25 = Integer.valueOf(iIntValue25);
            json69.getSerializersModule();
            linkedHashMap.put("live_agreement", json69.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf25));
        }
        List<PlatformSyncStatusStructV2> list2 = value.LJJLJ;
        if (list2 != null) {
            Json json70 = jsonEncoder.getJson();
            json70.getSerializersModule();
            linkedHashMap.put("platform_sync_info", json70.encodeToJsonElement(new ArrayListSerializer(PlatformSyncStatusStructV2.Companion.serializer()), list2));
        }
        Boolean bool14 = value.LJJLJLI;
        if (bool14 != null) {
            boolean zBooleanValue14 = bool14.booleanValue();
            Json json71 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json71.getSerializersModule();
            linkedHashMap.put("with_shop_entry", json71.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        Boolean bool15 = value.LJJLL;
        if (bool15 != null) {
            boolean zBooleanValue15 = bool15.booleanValue();
            Json json72 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json72.getSerializersModule();
            linkedHashMap.put("is_discipline_member", json72.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        Integer num26 = value.LJJZ;
        if (num26 != null) {
            int iIntValue26 = num26.intValue();
            Json json73 = jsonEncoder.getJson();
            Integer numValueOf26 = Integer.valueOf(iIntValue26);
            json73.getSerializersModule();
            linkedHashMap.put("secret", json73.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf26));
        }
        Boolean bool16 = value.LJJZZI;
        if (bool16 != null) {
            boolean zBooleanValue16 = bool16.booleanValue();
            Json json74 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json74.getSerializersModule();
            linkedHashMap.put("has_orders", json74.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        Boolean bool17 = value.LJJZZIII;
        if (bool17 != null) {
            boolean zBooleanValue17 = bool17.booleanValue();
            Json json75 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json75.getSerializersModule();
            linkedHashMap.put("prevent_download", json75.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        Boolean bool18 = value.LJL;
        if (bool18 != null) {
            boolean zBooleanValue18 = bool18.booleanValue();
            Json json76 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json76.getSerializersModule();
            linkedHashMap.put("show_image_bubble", json76.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        List<String> list3 = value.LJLI;
        if (list3 != null) {
            Json json77 = jsonEncoder.getJson();
            json77.getSerializersModule();
            linkedHashMap.put("geofencing", json77.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list3));
        }
        Integer num27 = value.LJLIIIL;
        if (num27 != null) {
            int iIntValue27 = num27.intValue();
            Json json78 = jsonEncoder.getJson();
            Integer numValueOf27 = Integer.valueOf(iIntValue27);
            json78.getSerializersModule();
            linkedHashMap.put("unique_id_modify_time", json78.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf27));
        }
        UrlModel urlModel4 = value.LJLIIL;
        if (urlModel4 != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            linkedHashMap.put("video_icon", json79.encodeToJsonElement(C0E83.LIZLLL, urlModel4));
        }
        String str22 = value.LJLIL;
        if (str22 != null) {
            Json json80 = jsonEncoder.getJson();
            json80.getSerializersModule();
            linkedHashMap.put("ins_id", json80.encodeToJsonElement(StringSerializer.INSTANCE, str22));
        }
        String str23 = value.LJLILLLLZI;
        if (str23 != null) {
            Json json81 = jsonEncoder.getJson();
            json81.getSerializersModule();
            linkedHashMap.put("google_account", json81.encodeToJsonElement(StringSerializer.INSTANCE, str23));
        }
        String str24 = value.LJLJI;
        if (str24 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            linkedHashMap.put("youtube_channel_id", json82.encodeToJsonElement(StringSerializer.INSTANCE, str24));
        }
        String str25 = value.LJLJJI;
        if (str25 != null) {
            Json json83 = jsonEncoder.getJson();
            json83.getSerializersModule();
            linkedHashMap.put("youtube_channel_title", json83.encodeToJsonElement(StringSerializer.INSTANCE, str25));
        }
        Integer numLIZIZ = value.LIZIZ();
        if (numLIZIZ != null) {
            int iIntValue28 = numLIZIZ.intValue();
            Json json84 = jsonEncoder.getJson();
            Integer numValueOf28 = Integer.valueOf(iIntValue28);
            json84.getSerializersModule();
            linkedHashMap.put("apple_account", json84.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf28));
        }
        Boolean boolLJIILIIL = value.LJIILIIL();
        if (boolLJIILIIL != null) {
            boolean zBooleanValue19 = boolLJIILIIL.booleanValue();
            Json json85 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json85.getSerializersModule();
            linkedHashMap.put("with_dou_entry", json85.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        Boolean boolLJIILL = value.LJIILL();
        if (boolLJIILL != null) {
            boolean zBooleanValue20 = boolLJIILL.booleanValue();
            Json json86 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json86.getSerializersModule();
            linkedHashMap.put("with_fusion_shop_entry", json86.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        Boolean boolLJIIZILJ = value.LJIIZILJ();
        if (boolLJIIZILJ != null) {
            boolean zBooleanValue21 = boolLJIIZILJ.booleanValue();
            Json json87 = jsonEncoder.getJson();
            Boolean boolValueOf21 = Boolean.valueOf(zBooleanValue21);
            json87.getSerializersModule();
            linkedHashMap.put("is_phone_binded", json87.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf21));
        }
        Integer numLJI = value.LJI();
        if (numLJI != null) {
            int iIntValue29 = numLJI.intValue();
            Json json88 = jsonEncoder.getJson();
            Integer numValueOf29 = Integer.valueOf(iIntValue29);
            json88.getSerializersModule();
            linkedHashMap.put("login_platform", json88.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf29));
        }
        Boolean boolLIZ = value.LIZ();
        if (boolLIZ != null) {
            boolean zBooleanValue22 = boolLIZ.booleanValue();
            Json json89 = jsonEncoder.getJson();
            Boolean boolValueOf22 = Boolean.valueOf(zBooleanValue22);
            json89.getSerializersModule();
            linkedHashMap.put("accept_private_policy", json89.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf22));
        }
        Integer numLJII = value.LJII();
        if (numLJII != null) {
            int iIntValue30 = numLJII.intValue();
            Json json90 = jsonEncoder.getJson();
            Integer numValueOf30 = Integer.valueOf(iIntValue30);
            json90.getSerializersModule();
            linkedHashMap.put("realname_verify_status", json90.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf30));
        }
        String strLJIIJ = value.LJIIJ();
        if (strLJIIJ != null) {
            Json json91 = jsonEncoder.getJson();
            json91.getSerializersModule();
            linkedHashMap.put("twitter_id", json91.encodeToJsonElement(StringSerializer.INSTANCE, strLJIIJ));
        }
        String strLJIIJJI = value.LJIIJJI();
        if (strLJIIJJI != null) {
            Json json92 = jsonEncoder.getJson();
            json92.getSerializersModule();
            linkedHashMap.put("twitter_name", json92.encodeToJsonElement(StringSerializer.INSTANCE, strLJIIJJI));
        }
        Boolean boolLJIIL = value.LJIIL();
        if (boolLJIIL != null) {
            boolean zBooleanValue23 = boolLJIIL.booleanValue();
            Json json93 = jsonEncoder.getJson();
            Boolean boolValueOf23 = Boolean.valueOf(zBooleanValue23);
            json93.getSerializersModule();
            linkedHashMap.put("user_canceled", json93.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf23));
        }
        Boolean boolLJ = value.LJ();
        if (boolLJ != null) {
            boolean zBooleanValue24 = boolLJ.booleanValue();
            Json json94 = jsonEncoder.getJson();
            Boolean boolValueOf24 = Boolean.valueOf(zBooleanValue24);
            json94.getSerializersModule();
            linkedHashMap.put("has_email", json94.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf24));
        }
        Boolean boolLJIILLIIL = value.LJIILLIIL();
        if (boolLJIILLIIL != null) {
            boolean zBooleanValue25 = boolLJIILLIIL.booleanValue();
            Json json95 = jsonEncoder.getJson();
            Boolean boolValueOf25 = Boolean.valueOf(zBooleanValue25);
            json95.getSerializersModule();
            linkedHashMap.put("is_gov_media_vip", json95.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf25));
        }
        Integer numLIZLLL = value.LIZLLL();
        if (numLIZLLL != null) {
            int iIntValue31 = numLIZLLL.intValue();
            Json json96 = jsonEncoder.getJson();
            Integer numValueOf31 = Integer.valueOf(iIntValue31);
            json96.getSerializersModule();
            linkedHashMap.put("dongtai_count", json96.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf31));
        }
        Integer numLJFF = value.LJFF();
        if (numLJFF != null) {
            int iIntValue32 = numLJFF.intValue();
            Json json97 = jsonEncoder.getJson();
            Integer numValueOf32 = Integer.valueOf(iIntValue32);
            json97.getSerializersModule();
            linkedHashMap.put("live_agreement_time", json97.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf32));
        }
        Long lLJIIIIZZ = value.LJIIIIZZ();
        if (lLJIIIIZZ != null) {
            long jLongValue3 = lLJIIIIZZ.longValue();
            Json json98 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json98.getSerializersModule();
            linkedHashMap.put("register_time", json98.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        Integer numLJIIIZ = value.LJIIIZ();
        if (numLJIIIZ != null) {
            int iIntValue33 = numLJIIIZ.intValue();
            Json json99 = jsonEncoder.getJson();
            Integer numValueOf33 = Integer.valueOf(iIntValue33);
            json99.getSerializersModule();
            linkedHashMap.put("status", json99.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf33));
        }
        Boolean boolLJIILJJIL = value.LJIILJJIL();
        if (boolLJIILJJIL != null) {
            boolean zBooleanValue26 = boolLJIILJJIL.booleanValue();
            Json json100 = jsonEncoder.getJson();
            Boolean boolValueOf26 = Boolean.valueOf(zBooleanValue26);
            json100.getSerializersModule();
            linkedHashMap.put("with_douplus_entry", json100.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf26));
        }
        Long lLIZJ = value.LIZJ();
        if (lLIZJ != null) {
            long jLongValue4 = lLIZJ.longValue();
            Json json101 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json101.getSerializersModule();
            linkedHashMap.put("create_time", json101.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        LJI(jsonEncoder, linkedHashMap, value);
        LJII(jsonEncoder, linkedHashMap, value);
        LJIIIIZZ(jsonEncoder, linkedHashMap, value);
        LJIIIZ(jsonEncoder, linkedHashMap, value);
        LJIIJ(jsonEncoder, linkedHashMap, value);
        String str26 = value.i6;
        if (str26 != null) {
            Json json102 = jsonEncoder.getJson();
            json102.getSerializersModule();
            linkedHashMap.put("total_favorited_str", json102.encodeToJsonElement(StringSerializer.INSTANCE, str26));
        }
        Integer num28 = value.j6;
        if (num28 != null) {
            int iIntValue34 = num28.intValue();
            Json json103 = jsonEncoder.getJson();
            Integer numValueOf34 = Integer.valueOf(iIntValue34);
            json103.getSerializersModule();
            linkedHashMap.put("social_real_relation_type", json103.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf34));
        }
        String str27 = value.k6;
        if (str27 != null) {
            Json json104 = jsonEncoder.getJson();
            json104.getSerializersModule();
            linkedHashMap.put("cert_label", json104.encodeToJsonElement(StringSerializer.INSTANCE, str27));
        }
        Integer num29 = value.l6;
        if (num29 != null) {
            int iIntValue35 = num29.intValue();
            Json json105 = jsonEncoder.getJson();
            Integer numValueOf35 = Integer.valueOf(iIntValue35);
            json105.getSerializersModule();
            linkedHashMap.put("story_subtab_version", json105.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf35));
        }
        Integer num30 = value.m6;
        if (num30 != null) {
            int iIntValue36 = num30.intValue();
            Json json106 = jsonEncoder.getJson();
            Integer numValueOf36 = Integer.valueOf(iIntValue36);
            json106.getSerializersModule();
            linkedHashMap.put("im_to_pigeon_switch", json106.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf36));
        }
        GroupAbility groupAbility = value.n6;
        if (groupAbility != null) {
            Json json107 = jsonEncoder.getJson();
            json107.getSerializersModule();
            linkedHashMap.put("group_ability", json107.encodeToJsonElement(GroupAbility.Companion.serializer(), groupAbility));
        }
        Integer num31 = value.o6;
        if (num31 != null) {
            int iIntValue37 = num31.intValue();
            Json json108 = jsonEncoder.getJson();
            Integer numValueOf37 = Integer.valueOf(iIntValue37);
            json108.getSerializersModule();
            linkedHashMap.put("is_im_oversea_user", json108.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf37));
        }
        ModuleDiffConf moduleDiffConf = value.p6;
        if (moduleDiffConf != null) {
            Json json109 = jsonEncoder.getJson();
            json109.getSerializersModule();
            linkedHashMap.put("module_diff_conf", json109.encodeToJsonElement(ModuleDiffConf.Companion.serializer(), moduleDiffConf));
        }
        String str28 = value.q6;
        if (str28 != null) {
            Json json110 = jsonEncoder.getJson();
            json110.getSerializersModule();
            linkedHashMap.put("im_pigeon_user_type", json110.encodeToJsonElement(StringSerializer.INSTANCE, str28));
        }
        UserComponentInfo userComponentInfo = value.r6;
        if (userComponentInfo != null) {
            Json json111 = jsonEncoder.getJson();
            json111.getSerializersModule();
            linkedHashMap.put("component_info", json111.encodeToJsonElement(UserComponentInfo.Companion.serializer(), userComponentInfo));
        }
        UrlModel urlModel5 = value.s6;
        if (urlModel5 != null) {
            Json json112 = jsonEncoder.getJson();
            json112.getSerializersModule();
            linkedHashMap.put("nickname_icon", json112.encodeToJsonElement(C0E83.LIZLLL, urlModel5));
        }
        ProfileNewFollowerNotice profileNewFollowerNotice = value.t6;
        if (profileNewFollowerNotice != null) {
            Json json113 = jsonEncoder.getJson();
            json113.getSerializersModule();
            linkedHashMap.put("new_follower_notice", json113.encodeToJsonElement(ProfileNewFollowerNotice.Companion.serializer(), profileNewFollowerNotice));
        }
        Integer num32 = value.u6;
        if (num32 != null) {
            int iIntValue38 = num32.intValue();
            Json json114 = jsonEncoder.getJson();
            Integer numValueOf38 = Integer.valueOf(iIntValue38);
            json114.getSerializersModule();
            linkedHashMap.put("show_ad_feedback_point", json114.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf38));
        }
        jsonEncoder.encodeJsonElement(new JsonObject(linkedHashMap));
    }

    public static void LJI(JsonEncoder jsonEncoder, Map encodeMap, UserStructV2 value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = value.LLF;
        if (str != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("avatar_uri", json.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        Integer num = value.LLFF;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json2 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json2.getSerializersModule();
            encodeMap.put("follower_status", json2.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Integer num2 = value.LLFFF;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json3 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json3.getSerializersModule();
            encodeMap.put("neiguang_shield", json3.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Integer num3 = value.LLFII;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json4 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json4.getSerializersModule();
            encodeMap.put("comment_setting", json4.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Integer num4 = value.LLFZ;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json5 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json5.getSerializersModule();
            encodeMap.put("duet_setting", json5.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Long l = value.LLI;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json6 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json6.getSerializersModule();
            encodeMap.put("reflow_page_gid", json6.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Long l2 = value.LLIFFJFJJ;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json7 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json7.getSerializersModule();
            encodeMap.put("reflow_page_uid", json7.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        Integer num5 = value.LLII;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json8 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json8.getSerializersModule();
            encodeMap.put("user_rate", json8.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        Boolean bool = value.LLIIII;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json9 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json9.getSerializersModule();
            encodeMap.put("with_new_goods", json9.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        Boolean bool2 = value.LLIIIILZ;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json10 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json10.getSerializersModule();
            encodeMap.put("is_flowcard_member", json10.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        UrlModel urlModel = value.LLIIIJ;
        if (urlModel != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            encodeMap.put("room_cover", json11.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        Integer num6 = value.LLIIIL;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json12.getSerializersModule();
            encodeMap.put("download_setting", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        Long l3 = value.LLIIIZ;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json13 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json13.getSerializersModule();
            encodeMap.put("download_prompt_ts", json13.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        Integer num7 = value.LLIIJI;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json14 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json14.getSerializersModule();
            encodeMap.put("react_setting", json14.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Boolean bool3 = value.LLIIJLIL;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json15 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json15.getSerializersModule();
            encodeMap.put("live_commerce", json15.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        String str2 = value.LLIIL;
        if (str2 != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            encodeMap.put("college_name", json16.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        String str3 = value.LLIILII;
        if (str3 != null) {
            Json json17 = jsonEncoder.getJson();
            json17.getSerializersModule();
            encodeMap.put("enroll_year", json17.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        String str4 = value.LLIILZL;
        if (str4 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("country", json18.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        String str5 = value.LLIIZ;
        if (str5 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("province", json19.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        String str6 = value.LLIL;
        if (str6 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            encodeMap.put("city", json20.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        List<? extends UrlModel> list = value.LLILII;
        if (list != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            encodeMap.put("cover_url", json21.encodeToJsonElement(new ArrayListSerializer(C0E83.LIZLLL), list));
        }
        String str7 = value.LLILIL;
        if (str7 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            encodeMap.put("recommend_reason_relation", json22.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        String str8 = value.LLILL;
        if (str8 != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            encodeMap.put("iso_country_code", json23.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        Integer num8 = value.LLILLIZIL;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json24 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json24.getSerializersModule();
            encodeMap.put("show_gender_strategy", json24.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        String str9 = value.LLILLJJLI;
        if (str9 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("district", json25.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        String str10 = value.LLILLL;
        if (str10 != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            encodeMap.put("language", json26.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        String str11 = value.LLILZ;
        if (str11 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            encodeMap.put("room_type_tag", json27.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        Integer num9 = value.LLILZIL;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json28 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json28.getSerializersModule();
            encodeMap.put("dou_plus_share_location", json28.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        Boolean bool4 = value.LLILZLL;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json29 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json29.getSerializersModule();
            encodeMap.put("has_insights", json29.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        String str12 = value.LLIZ;
        if (str12 != null) {
            Json json30 = jsonEncoder.getJson();
            json30.getSerializersModule();
            encodeMap.put("remark_name", json30.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        String str13 = value.LLIZLLLIL;
        if (str13 != null) {
            Json json31 = jsonEncoder.getJson();
            json31.getSerializersModule();
            encodeMap.put("video_icon_virtual_URI", json31.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        String str14 = value.LLJ;
        if (str14 != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            encodeMap.put("share_qrcode_uri", json32.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        Integer num10 = value.LLJI;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json33 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json33.getSerializersModule();
            encodeMap.put("profile_tab_type", json33.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        AvatarDecorationStructV2 avatarDecorationStructV2 = value.LLJIJIL;
        if (avatarDecorationStructV2 != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            encodeMap.put("avatar_decoration", json34.encodeToJsonElement(AvatarDecorationStructV2.Companion.serializer(), avatarDecorationStructV2));
        }
        Boolean bool5 = value.LLJILJIL;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json35 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json35.getSerializersModule();
            encodeMap.put("watch_status", json35.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        Boolean bool6 = value.LLJILJILJ;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json36 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json36.getSerializersModule();
            encodeMap.put("with_commerce_newbie_task", json36.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Boolean bool7 = value.LLJILLL;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json37 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json37.getSerializersModule();
            encodeMap.put("with_item_commerce_entry", json37.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Integer num11 = value.LLJJ;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json38 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json38.getSerializersModule();
            encodeMap.put("star_billboard_rank", json38.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        Integer num12 = value.LLJJI;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json39 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json39.getSerializersModule();
            encodeMap.put("education", json39.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        Boolean bool8 = value.LLJJIII;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json40 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json40.getSerializersModule();
            encodeMap.put("can_modify_school_info", json40.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        Integer num13 = value.LLJJIJI;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json41 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json41.getSerializersModule();
            encodeMap.put("school_visible", json41.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        UrlModel urlModel2 = value.LLJJIJIIJIL;
        if (urlModel2 != null) {
            Json json42 = jsonEncoder.getJson();
            json42.getSerializersModule();
            encodeMap.put("avatar_pendant_larger", json42.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        UrlModel urlModel3 = value.LLJJIJIL;
        if (urlModel3 != null) {
            Json json43 = jsonEncoder.getJson();
            json43.getSerializersModule();
            encodeMap.put("avatar_pendant_thumb", json43.encodeToJsonElement(C0E83.LIZLLL, urlModel3));
        }
        UrlModel urlModel4 = value.LLJJJ;
        if (urlModel4 != null) {
            Json json44 = jsonEncoder.getJson();
            json44.getSerializersModule();
            encodeMap.put("avatar_pendant_medium", json44.encodeToJsonElement(C0E83.LIZLLL, urlModel4));
        }
        List<RecommendItemStructV2> list2 = value.LLJJJIL;
        if (list2 != null) {
            Json json45 = jsonEncoder.getJson();
            json45.getSerializersModule();
            encodeMap.put("item_list", json45.encodeToJsonElement(new ArrayListSerializer(RecommendItemStructV2.Companion.serializer()), list2));
        }
        Integer num14 = value.LLJJJJ;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json46 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json46.getSerializersModule();
            encodeMap.put("user_mode", json46.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        Integer num15 = value.LLJJJJJIL;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json47 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json47.getSerializersModule();
            encodeMap.put("user_period", json47.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        Boolean bool9 = value.LLJJJJLIIL;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json48 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json48.getSerializersModule();
            encodeMap.put("is_effect_artist", json48.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        EffectArtistStructV2 effectArtistStructV2 = value.LLJJL;
        if (effectArtistStructV2 != null) {
            Json json49 = jsonEncoder.getJson();
            json49.getSerializersModule();
            encodeMap.put("effect_detail", json49.encodeToJsonElement(EffectArtistStructV2.Companion.serializer(), effectArtistStructV2));
        }
        CommercePermissionStructV2 commercePermissionStructV2 = value.LLJJLIIIJLLLLLLLZ;
        if (commercePermissionStructV2 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            encodeMap.put("commerce_permissions", json50.encodeToJsonElement(CommercePermissionStructV2.Companion.serializer(), commercePermissionStructV2));
        }
        LifeStoryBlockStructV2 lifeStoryBlockStructV2 = value.LLJL;
        if (lifeStoryBlockStructV2 != null) {
            Json json51 = jsonEncoder.getJson();
            json51.getSerializersModule();
            encodeMap.put("life_story_block", json51.encodeToJsonElement(LifeStoryBlockStructV2.Companion.serializer(), lifeStoryBlockStructV2));
        }
        Integer num16 = value.LLJLIL;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json52 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json52.getSerializersModule();
            encodeMap.put("hide_following_follower_list", json52.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Boolean bool10 = value.LLJLILLLLZIIL;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json53 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json53.getSerializersModule();
            encodeMap.put("has_unread_story", json53.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        List<? extends UrlModel> list3 = value.LLJLL;
        if (list3 != null) {
            Json json54 = jsonEncoder.getJson();
            json54.getSerializersModule();
            encodeMap.put("new_story_cover", json54.encodeToJsonElement(new ArrayListSerializer(C0E83.LIZLLL), list3));
        }
        Integer num17 = value.LLJLLIL;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json55 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json55.getSerializersModule();
            encodeMap.put("user_story_count", json55.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        Boolean bool11 = value.LLJLLL;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json56 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json56.getSerializersModule();
            encodeMap.put("has_story", json56.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Boolean bool12 = value.LLJZ;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json57 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json57.getSerializersModule();
            encodeMap.put("is_star", json57.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        DouplusToastStructV2 douplusToastStructV2 = value.LLJZIJLIL;
        if (douplusToastStructV2 != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            encodeMap.put("douplus_toast", json58.encodeToJsonElement(DouplusToastStructV2.Companion.serializer(), douplusToastStructV2));
        }
        String str15 = value.LLL;
        if (str15 != null) {
            Json json59 = jsonEncoder.getJson();
            json59.getSerializersModule();
            encodeMap.put("cv_level", json59.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        Integer num18 = value.LLLF;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json60 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json60.getSerializersModule();
            encodeMap.put("creator_level", json60.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        Boolean bool13 = value.LLLFF;
        if (bool13 != null) {
            boolean zBooleanValue13 = bool13.booleanValue();
            Json json61 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json61.getSerializersModule();
            encodeMap.put("is_mirror", json61.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        Integer num19 = value.LLLFFI;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json62 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json62.getSerializersModule();
            encodeMap.put("pr_exempt", json62.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        long[] jArr = value.LLLFZ;
        if (jArr != null) {
            Json json63 = jsonEncoder.getJson();
            json63.getSerializersModule();
            encodeMap.put("type_label", json63.encodeToJsonElement(LongArraySerializer.INSTANCE, jArr));
        }
        Long l4 = value.LLLI;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json64 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json64.getSerializersModule();
            encodeMap.put("avatar_decoration_id", json64.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Boolean bool14 = value.LLLII;
        if (bool14 != null) {
            boolean zBooleanValue14 = bool14.booleanValue();
            Json json65 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json65.getSerializersModule();
            encodeMap.put("with_luban_entry", json65.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        List<? extends UrlModel> list4 = value.LLLIIII;
        if (list4 != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            encodeMap.put("ad_cover_url", json66.encodeToJsonElement(new ArrayListSerializer(C0E83.LIZLLL), list4));
        }
        AdCoverTitleV2 adCoverTitleV2 = value.LLLIIIIL;
        if (adCoverTitleV2 != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            encodeMap.put("ad_cover_title", json67.encodeToJsonElement(AdCoverTitleV2.Companion.serializer(), adCoverTitleV2));
        }
        String str16 = value.LLLIIIL;
        if (str16 != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            encodeMap.put("ad_order_id", json68.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        RFansGroupInfoV2 rFansGroupInfoV2 = value.LLLIIL;
        if (rFansGroupInfoV2 != null) {
            Json json69 = jsonEncoder.getJson();
            json69.getSerializersModule();
            encodeMap.put("r_fans_group_info", json69.encodeToJsonElement(RFansGroupInfoV2.Companion.serializer(), rFansGroupInfoV2));
        }
        Boolean bool15 = value.LLLIILIL;
        if (bool15 != null) {
            boolean zBooleanValue15 = bool15.booleanValue();
            Json json70 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json70.getSerializersModule();
            encodeMap.put("with_commerce_enterprise_tab_entry", json70.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        LiveHonorStructV2 liveHonorStructV2 = value.LLLIL;
        if (liveHonorStructV2 != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            encodeMap.put("honor_info", json71.encodeToJsonElement(LiveHonorStructV2.Companion.serializer(), liveHonorStructV2));
        }
        Integer num20 = value.LLLILZ;
        if (num20 != null) {
            int iIntValue20 = num20.intValue();
            Json json72 = jsonEncoder.getJson();
            Integer numValueOf20 = Integer.valueOf(iIntValue20);
            json72.getSerializersModule();
            encodeMap.put("comment_filter_status", json72.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf20));
        }
        Integer num21 = value.LLLILZJ;
        if (num21 != null) {
            int iIntValue21 = num21.intValue();
            Json json73 = jsonEncoder.getJson();
            Integer numValueOf21 = Integer.valueOf(iIntValue21);
            json73.getSerializersModule();
            encodeMap.put("notify_private_account", json73.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf21));
        }
        UrlModel urlModel5 = value.LLLILZLLLI;
        if (urlModel5 != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            encodeMap.put("avatar_168x168", json74.encodeToJsonElement(C0E83.LIZLLL, urlModel5));
        }
        UrlModel urlModel6 = value.LLLIZZ;
        if (urlModel6 != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            encodeMap.put("avatar_300x300", json75.encodeToJsonElement(C0E83.LIZLLL, urlModel6));
        }
        Boolean bool16 = value.LLLJ;
        if (bool16 != null) {
            boolean zBooleanValue16 = bool16.booleanValue();
            Json json76 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json76.getSerializersModule();
            encodeMap.put("is_blocked", json76.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        Boolean bool17 = value.LLLJIL;
        if (bool17 != null) {
            boolean zBooleanValue17 = bool17.booleanValue();
            Json json77 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json77.getSerializersModule();
            encodeMap.put("force_private_account", json77.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        Boolean bool18 = value.LLLJL;
        if (bool18 != null) {
            boolean zBooleanValue18 = bool18.booleanValue();
            Json json78 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json78.getSerializersModule();
            encodeMap.put("with_star_atlas_entry", json78.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        HotsearchSprintStructV2 hotsearchSprintStructV2 = value.LLLL;
        if (hotsearchSprintStructV2 != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            encodeMap.put("sprint_support_user_info", json79.encodeToJsonElement(HotsearchSprintStructV2.Companion.serializer(), hotsearchSprintStructV2));
        }
        String str17 = value.LLLLII;
        if (str17 != null) {
            Json json80 = jsonEncoder.getJson();
            json80.getSerializersModule();
            encodeMap.put("signature_language", json80.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        BlueVBrandInfoStructV2 blueVBrandInfoStructV2 = value.LLLLIIIILLL;
        if (blueVBrandInfoStructV2 != null) {
            Json json81 = jsonEncoder.getJson();
            json81.getSerializersModule();
            encodeMap.put("brand_info", json81.encodeToJsonElement(BlueVBrandInfoStructV2.Companion.serializer(), blueVBrandInfoStructV2));
        }
        Boolean bool19 = value.LLLLIIL;
        if (bool19 != null) {
            boolean zBooleanValue19 = bool19.booleanValue();
            Json json82 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json82.getSerializersModule();
            encodeMap.put("display_wvalantine_activity_entry", json82.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        String str18 = value.LLLLIILL;
        if (str18 != null) {
            Json json83 = jsonEncoder.getJson();
            json83.getSerializersModule();
            encodeMap.put("shop_micro_app", json83.encodeToJsonElement(StringSerializer.INSTANCE, str18));
        }
        CommerceUserStructV2 commerceUserStructV2 = value.LLLLIILLL;
        if (commerceUserStructV2 != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            encodeMap.put("commerce_user_info", json84.encodeToJsonElement(CommerceUserStructV2.Companion.serializer(), commerceUserStructV2));
        }
        List<RelativeUserStructV2> list5 = value.LLLLIL;
        if (list5 != null) {
            Json json85 = jsonEncoder.getJson();
            json85.getSerializersModule();
            encodeMap.put("relative_users", json85.encodeToJsonElement(new ArrayListSerializer(RelativeUserStructV2.Companion.serializer()), list5));
        }
        QuickShopStructV2 quickShopStructV2 = value.LLLLILI;
        if (quickShopStructV2 != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            encodeMap.put("quick_shop_info", json86.encodeToJsonElement(QuickShopStructV2.Companion.serializer(), quickShopStructV2));
        }
        String str19 = value.LLLLJ;
        if (str19 != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            encodeMap.put("relation_label", json87.encodeToJsonElement(StringSerializer.INSTANCE, str19));
        }
        List<ChallengeStructV2> list6 = value.LLLLJI;
        if (list6 != null) {
            Json json88 = jsonEncoder.getJson();
            json88.getSerializersModule();
            encodeMap.put("cha_list", json88.encodeToJsonElement(new ArrayListSerializer(ChallengeStructV2.Companion.serializer()), list6));
        }
        Boolean bool20 = value.LLLLL;
        if (bool20 != null) {
            boolean zBooleanValue20 = bool20.booleanValue();
            Json json89 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json89.getSerializersModule();
            encodeMap.put("is_minor", json89.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        String str20 = value.LLLLLIL;
        if (str20 != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            encodeMap.put("sec_uid", json90.encodeToJsonElement(StringSerializer.INSTANCE, str20));
        }
        Double d = value.LLLLLILLIL;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            Json json91 = jsonEncoder.getJson();
            Double dValueOf = Double.valueOf(dDoubleValue);
            json91.getSerializersModule();
            encodeMap.put("recommend_score", json91.encodeToJsonElement(DoubleSerializer.INSTANCE, dValueOf));
        }
        Integer num22 = value.LLLLLJIL;
        if (num22 != null) {
            int iIntValue22 = num22.intValue();
            Json json92 = jsonEncoder.getJson();
            Integer numValueOf22 = Integer.valueOf(iIntValue22);
            json92.getSerializersModule();
            encodeMap.put("wx_tag", json92.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf22));
        }
        Long l5 = value.LLLLLJLJLL;
        if (l5 != null) {
            long jLongValue5 = l5.longValue();
            Json json93 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json93.getSerializersModule();
            encodeMap.put("open_insight_time", json93.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        PermissionStructV2 permissionStructV2 = value.LLLLLL;
        if (permissionStructV2 != null) {
            Json json94 = jsonEncoder.getJson();
            json94.getSerializersModule();
            encodeMap.put("general_permission", json94.encodeToJsonElement(PermissionStructV2.Companion.serializer(), permissionStructV2));
        }
        Integer num23 = value.LLLLLLIL;
        if (num23 != null) {
            int iIntValue23 = num23.intValue();
            Json json95 = jsonEncoder.getJson();
            Integer numValueOf23 = Integer.valueOf(iIntValue23);
            json95.getSerializersModule();
            encodeMap.put("birthday_hide_level", json95.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf23));
        }
        String str21 = value.LLLLLLJ;
        if (str21 != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            encodeMap.put("bio_url", json96.encodeToJsonElement(StringSerializer.INSTANCE, str21));
        }
        String str22 = value.LLLLLLL;
        if (str22 != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            encodeMap.put("bio_email", json97.encodeToJsonElement(StringSerializer.INSTANCE, str22));
        }
        Long l6 = value.LLLLLLLLL;
        if (l6 != null) {
            long jLongValue6 = l6.longValue();
            Json json98 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json98.getSerializersModule();
            encodeMap.put("latest_order_time", json98.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        Boolean bool21 = value.LLLLLLLLLL;
        if (bool21 != null) {
            boolean zBooleanValue21 = bool21.booleanValue();
            Json json99 = jsonEncoder.getJson();
            Boolean boolValueOf21 = Boolean.valueOf(zBooleanValue21);
            json99.getSerializersModule();
            encodeMap.put("is_pro_account", json99.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf21));
        }
        Boolean bool22 = value.LLLLLLLZIL;
        if (bool22 != null) {
            boolean zBooleanValue22 = bool22.booleanValue();
            Json json100 = jsonEncoder.getJson();
            Boolean boolValueOf22 = Boolean.valueOf(zBooleanValue22);
            json100.getSerializersModule();
            encodeMap.put("with_stick_entry", json100.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf22));
        }
        String str23 = value.LLLLLLZ;
        if (str23 != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            encodeMap.put("email", json101.encodeToJsonElement(StringSerializer.INSTANCE, str23));
        }
    }

    public static void LJII(JsonEncoder jsonEncoder, Map encodeMap, UserStructV2 value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        Boolean bool = value.LLLLLLZZ;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json.getSerializersModule();
            encodeMap.put("is_email_verified", json.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        String str = value.LLLLLZ;
        if (str != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            encodeMap.put("bio_secure_url", json2.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        Integer num = value.LLLLLZIL;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json3 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json3.getSerializersModule();
            encodeMap.put("collect_count", json3.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Boolean bool2 = value.LLLLLZL;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json4 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json4.getSerializersModule();
            encodeMap.put("nickname_update_reminder", json4.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Boolean bool3 = value.LLLLZ;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json5 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json5.getSerializersModule();
            encodeMap.put("avatar_update_reminder", json5.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Boolean bool4 = value.LLLLZI;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json6 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json6.getSerializersModule();
            encodeMap.put("is_activity_user", json6.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        String str2 = value.LLLLZIL;
        if (str2 != null) {
            Json json7 = jsonEncoder.getJson();
            json7.getSerializersModule();
            encodeMap.put("room_data", json7.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        VideoUnreadStructV2 videoUnreadStructV2 = value.LLLLZLL;
        if (videoUnreadStructV2 != null) {
            Json json8 = jsonEncoder.getJson();
            json8.getSerializersModule();
            encodeMap.put("video_unread_info", json8.encodeToJsonElement(VideoUnreadStructV2.Companion.serializer(), videoUnreadStructV2));
        }
        Boolean bool5 = value.LLLLZLLIL;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json9 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json9.getSerializersModule();
            encodeMap.put("is_life_style", json9.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        Integer num2 = value.LLLLZLLLI;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json10 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json10.getSerializersModule();
            encodeMap.put("stitch_setting", json10.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Boolean bool6 = value.LLLZ;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json11 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json11.getSerializersModule();
            encodeMap.put("is_mix_user", json11.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Boolean bool7 = value.LLLZI;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json12 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json12.getSerializersModule();
            encodeMap.put("show_favorite_list_on_item", json12.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Integer num3 = value.LLLZIIL;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json13 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json13.getSerializersModule();
            encodeMap.put("signature_display_lines", json13.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Integer num4 = value.LLLZIL;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json14 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json14.getSerializersModule();
            encodeMap.put("live_status", json14.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Boolean bool8 = value.LLLZL;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json15 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json15.getSerializersModule();
            encodeMap.put("is_series_user", json15.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        RecommendTemplateStructV2 recommendTemplateStructV2 = value.LLLZLL;
        if (recommendTemplateStructV2 != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            encodeMap.put("recommend_template", json16.encodeToJsonElement(RecommendTemplateStructV2.Companion.serializer(), recommendTemplateStructV2));
        }
        Integer num5 = value.LLLZLZ;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json17.getSerializersModule();
            encodeMap.put("new_friend_type", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        int[] iArr = value.LLLZZ;
        if (iArr != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("common_interest", json18.encodeToJsonElement(IntArraySerializer.INSTANCE, iArr));
        }
        String str3 = value.LLLZZIL;
        if (str3 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("mkey", json19.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        Integer num6 = value.LLZ;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json20 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json20.getSerializersModule();
            encodeMap.put("online_status", json20.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        Long l = value.LLZIL;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json21 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json21.getSerializersModule();
            encodeMap.put("last_active_time", json21.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Long l2 = value.LLZILL;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json22 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json22.getSerializersModule();
            encodeMap.put("total_favorited_new", json22.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        RecommendReasonData recommendReasonData = value.LLZL;
        if (recommendReasonData != null) {
            Json json23 = jsonEncoder.getJson();
            json23.getSerializersModule();
            encodeMap.put("recommend_reason_data", json23.encodeToJsonElement(RecommendReasonData.Companion.serializer(), recommendReasonData));
        }
        UserVirtualCharacterStructV2 userVirtualCharacterStructV2 = value.LLZLI;
        if (userVirtualCharacterStructV2 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            encodeMap.put("user_virtual_character", json24.encodeToJsonElement(UserVirtualCharacterStructV2.Companion.serializer(), userVirtualCharacterStructV2));
        }
        UserVirtualEmotionStructV2 userVirtualEmotionStructV2 = value.LLZLL;
        if (userVirtualEmotionStructV2 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("user_virtual_emotion", json25.encodeToJsonElement(UserVirtualEmotionStructV2.Companion.serializer(), userVirtualEmotionStructV2));
        }
        long[] jArr = value.LLZLLIL;
        if (jArr != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            encodeMap.put("not_seen_item_id_list", json26.encodeToJsonElement(LongArraySerializer.INSTANCE, jArr));
        }
        FollowGuideStructV2 followGuideStructV2 = value.LLZLLLL;
        if (followGuideStructV2 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            encodeMap.put("ug_follow_guide", json27.encodeToJsonElement(FollowGuideStructV2.Companion.serializer(), followGuideStructV2));
        }
        YummeUserStatisticsStructV2 yummeUserStatisticsStructV2 = value.LLZZ;
        if (yummeUserStatisticsStructV2 != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            encodeMap.put("yumme_statistics_info", json28.encodeToJsonElement(YummeUserStatisticsStructV2.Companion.serializer(), yummeUserStatisticsStructV2));
        }
        Integer num7 = value.LLZZJLIL;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json29 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json29.getSerializersModule();
            encodeMap.put("special_follow_status", json29.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Integer num8 = value.LLZZLLIL;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json30 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json30.getSerializersModule();
            encodeMap.put("show_special_follow_button", json30.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        Integer num9 = value.LLZZZIL;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json31 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json31.getSerializersModule();
            encodeMap.put("follow_status_err_code", json31.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        Boolean bool9 = value.LLZZZZ;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json32 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json32.getSerializersModule();
            encodeMap.put("is_yumme_follow", json32.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        String str4 = value.a;
        if (str4 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            encodeMap.put("format_data", json33.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        Boolean bool10 = value.b;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json34 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json34.getSerializersModule();
            encodeMap.put("hide_rec_follow_button", json34.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        String str5 = value.c;
        if (str5 != null) {
            Json json35 = jsonEncoder.getJson();
            json35.getSerializersModule();
            encodeMap.put("rec_user_recall_type", json35.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        String str6 = value.d;
        if (str6 != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            encodeMap.put("account_cert_info", json36.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        List<PrivateRelationStructV2> list = value.e;
        if (list != null) {
            Json json37 = jsonEncoder.getJson();
            json37.getSerializersModule();
            encodeMap.put("private_relation_list", json37.encodeToJsonElement(new ArrayListSerializer(PrivateRelationStructV2.Companion.serializer()), list));
        }
        UserSelectExtraStructV2 userSelectExtraStructV2 = value.f;
        if (userSelectExtraStructV2 != null) {
            Json json38 = jsonEncoder.getJson();
            json38.getSerializersModule();
            encodeMap.put("user_select_extra", json38.encodeToJsonElement(UserSelectExtraStructV2.Companion.serializer(), userSelectExtraStructV2));
        }
        Integer num10 = value.g;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json39 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json39.getSerializersModule();
            encodeMap.put("mate_add_permission", json39.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        Integer num11 = value.h;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json40 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json40.getSerializersModule();
            encodeMap.put("social_negative_user", json40.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        String str7 = value.i;
        if (str7 != null) {
            Json json41 = jsonEncoder.getJson();
            json41.getSerializersModule();
            encodeMap.put("youtube_refresh_token", json41.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        Long l3 = value.j;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json42 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json42.getSerializersModule();
            encodeMap.put("youtube_last_refresh_time", json42.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        Integer num12 = value.k;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json43 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json43.getSerializersModule();
            encodeMap.put("content_language_already_popup", json43.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        TabSettingStruct tabSettingStruct = value.l;
        if (tabSettingStruct != null) {
            Json json44 = jsonEncoder.getJson();
            json44.getSerializersModule();
            encodeMap.put("tab_settings", json44.encodeToJsonElement(TabSettingStruct.Companion.serializer(), tabSettingStruct));
        }
        UserAwemeCoverStruct userAwemeCoverStruct = value.f7888m;
        if (userAwemeCoverStruct != null) {
            Json json45 = jsonEncoder.getJson();
            json45.getSerializersModule();
            encodeMap.put("aweme_cover", json45.encodeToJsonElement(UserAwemeCoverStruct.Companion.serializer(), userAwemeCoverStruct));
        }
        Integer num13 = value.n;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json46 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json46.getSerializersModule();
            encodeMap.put("verification_badge_type", json46.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        UserRateRemindInfo userRateRemindInfo = value.o;
        if (userRateRemindInfo != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            encodeMap.put("user_rate_remind_info", json47.encodeToJsonElement(UserRateRemindInfo.Companion.serializer(), userRateRemindInfo));
        }
        UrgeStruct urgeStruct = value.p;
        if (urgeStruct != null) {
            Json json48 = jsonEncoder.getJson();
            json48.getSerializersModule();
            encodeMap.put("urge_detail", json48.encodeToJsonElement(UrgeStruct.Companion.serializer(), urgeStruct));
        }
        Boolean bool11 = value.q;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json49 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json49.getSerializersModule();
            encodeMap.put("post_default_download_setting", json49.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        HotListStructV2 hotListStructV2 = value.r;
        if (hotListStructV2 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            encodeMap.put("hot_list", json50.encodeToJsonElement(HotListStructV2.Companion.serializer(), hotListStructV2));
        }
        Boolean bool12 = value.s;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json51 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json51.getSerializersModule();
            encodeMap.put("dp_level", json51.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        List<NeedPointStruct> list2 = value.f7889t;
        if (list2 != null) {
            Json json52 = jsonEncoder.getJson();
            json52.getSerializersModule();
            encodeMap.put("need_points", json52.encodeToJsonElement(new ArrayListSerializer(NeedPointStruct.Companion.serializer()), list2));
        }
        UserVideoCoverStruct userVideoCoverStruct = value.u;
        if (userVideoCoverStruct != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            encodeMap.put("video_cover", json53.encodeToJsonElement(UserVideoCoverStruct.Companion.serializer(), userVideoCoverStruct));
        }
        String str8 = value.v;
        if (str8 != null) {
            Json json54 = jsonEncoder.getJson();
            json54.getSerializersModule();
            encodeMap.put("name_field", json54.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        Integer num14 = value.w;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json55 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json55.getSerializersModule();
            encodeMap.put("vcd_auth_block", json55.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        Boolean bool13 = value.x;
        if (bool13 != null) {
            boolean zBooleanValue13 = bool13.booleanValue();
            Json json56 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json56.getSerializersModule();
            encodeMap.put("need_addr_card", json56.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        List<HomepageBottomToastStruct> list3 = value.y;
        if (list3 != null) {
            Json json57 = jsonEncoder.getJson();
            json57.getSerializersModule();
            encodeMap.put("homepage_bottom_toast", json57.encodeToJsonElement(new ArrayListSerializer(HomepageBottomToastStruct.Companion.serializer()), list3));
        }
        Boolean bool14 = value.z;
        if (bool14 != null) {
            boolean zBooleanValue14 = bool14.booleanValue();
            Json json58 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json58.getSerializersModule();
            encodeMap.put("show_favorite_list", json58.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        Integer num15 = value.A;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json59 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json59.getSerializersModule();
            encodeMap.put("show_artist_playlist", json59.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        Boolean bool15 = value.B;
        if (bool15 != null) {
            boolean zBooleanValue15 = bool15.booleanValue();
            Json json60 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json60.getSerializersModule();
            encodeMap.put("douplus_old_user", json60.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        Integer num16 = value.C;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json61 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json61.getSerializersModule();
            encodeMap.put("private_aweme_count", json61.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Long l4 = value.D;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json62 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json62.getSerializersModule();
            encodeMap.put("profile_pv", json62.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Float f = value.E;
        if (f != null) {
            float fFloatValue = f.floatValue();
            Json json63 = jsonEncoder.getJson();
            Float fValueOf = Float.valueOf(fFloatValue);
            json63.getSerializersModule();
            encodeMap.put("profile_completion", json63.encodeToJsonElement(FloatSerializer.INSTANCE, fValueOf));
        }
        Integer num17 = value.F;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json64 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json64.getSerializersModule();
            encodeMap.put("aweme_hotsoon_auth", json64.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        Integer num18 = value.G;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json65 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json65.getSerializersModule();
            encodeMap.put("aweme_hotsoon_auth_relation", json65.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        String str9 = value.H;
        if (str9 != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            encodeMap.put("register_from", json66.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        Integer num19 = value.I;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json67 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json67.getSerializersModule();
            encodeMap.put("friend_count", json67.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        Boolean bool16 = value.f7884J;
        if (bool16 != null) {
            boolean zBooleanValue16 = bool16.booleanValue();
            Json json68 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json68.getSerializersModule();
            encodeMap.put("show_private_tab", json68.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        String str10 = value.K;
        if (str10 != null) {
            Json json69 = jsonEncoder.getJson();
            json69.getSerializersModule();
            encodeMap.put("contact_name", json69.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        Integer num20 = value.L;
        if (num20 != null) {
            int iIntValue20 = num20.intValue();
            Json json70 = jsonEncoder.getJson();
            Integer numValueOf20 = Integer.valueOf(iIntValue20);
            json70.getSerializersModule();
            encodeMap.put("pro_account_tcm_red_dot", json70.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf20));
        }
        UserWxInfoStruct userWxInfoStruct = value.M;
        if (userWxInfoStruct != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            encodeMap.put("wx_info", json71.encodeToJsonElement(UserWxInfoStruct.Companion.serializer(), userWxInfoStruct));
        }
        AnchorInfoStruct anchorInfoStruct = value.N;
        if (anchorInfoStruct != null) {
            Json json72 = jsonEncoder.getJson();
            json72.getSerializersModule();
            encodeMap.put("anchor_info", json72.encodeToJsonElement(AnchorInfoStruct.Companion.serializer(), anchorInfoStruct));
        }
        Boolean bool17 = value.f7885O;
        if (bool17 != null) {
            boolean zBooleanValue17 = bool17.booleanValue();
            Json json73 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json73.getSerializersModule();
            encodeMap.put("message_chat_entry", json73.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        Boolean bool18 = value.P;
        if (bool18 != null) {
            boolean zBooleanValue18 = bool18.booleanValue();
            Json json74 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json74.getSerializersModule();
            encodeMap.put("hide_shoot_button", json74.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        StarActivityEntranceStruct starActivityEntranceStruct = value.Q;
        if (starActivityEntranceStruct != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            encodeMap.put("star_activity_entrance", json75.encodeToJsonElement(StarActivityEntranceStruct.Companion.serializer(), starActivityEntranceStruct));
        }
        Integer num21 = value.R;
        if (num21 != null) {
            int iIntValue21 = num21.intValue();
            Json json76 = jsonEncoder.getJson();
            Integer numValueOf21 = Integer.valueOf(iIntValue21);
            json76.getSerializersModule();
            encodeMap.put("normal_top_comment_permission", json76.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf21));
        }
        Integer num22 = value.S;
        if (num22 != null) {
            int iIntValue22 = num22.intValue();
            Json json77 = jsonEncoder.getJson();
            Integer numValueOf22 = Integer.valueOf(iIntValue22);
            json77.getSerializersModule();
            encodeMap.put("recommend_user_reason_source", json77.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf22));
        }
        String str11 = value.T;
        if (str11 != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            encodeMap.put("bio_phone", json78.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        String str12 = value.U;
        if (str12 != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            encodeMap.put("bio_location", json79.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        Integer num23 = value.V;
        if (num23 != null) {
            int iIntValue23 = num23.intValue();
            Json json80 = jsonEncoder.getJson();
            Integer numValueOf23 = Integer.valueOf(iIntValue23);
            json80.getSerializersModule();
            encodeMap.put("account_type", json80.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf23));
        }
        BioPermissionStruct bioPermissionStruct = value.W;
        if (bioPermissionStruct != null) {
            Json json81 = jsonEncoder.getJson();
            json81.getSerializersModule();
            encodeMap.put("bio_permission", json81.encodeToJsonElement(BioPermissionStruct.Companion.serializer(), bioPermissionStruct));
        }
        String str13 = value.f7886X;
        if (str13 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            encodeMap.put("relation_ship", json82.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        Boolean bool19 = value.f7887Y;
        if (bool19 != null) {
            boolean zBooleanValue19 = bool19.booleanValue();
            Json json83 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json83.getSerializersModule();
            encodeMap.put("can_set_geofencing", json83.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        Integer num24 = value.Z;
        if (num24 != null) {
            int iIntValue24 = num24.intValue();
            Json json84 = jsonEncoder.getJson();
            Integer numValueOf24 = Integer.valueOf(iIntValue24);
            json84.getSerializersModule();
            encodeMap.put("forward_count", json84.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf24));
        }
        String str14 = value.a0;
        if (str14 != null) {
            Json json85 = jsonEncoder.getJson();
            json85.getSerializersModule();
            encodeMap.put("category", json85.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        String str15 = value.b0;
        if (str15 != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            encodeMap.put("personalized_tag", json86.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        String str16 = value.c0;
        if (str16 != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            encodeMap.put("room_id_str", json87.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        BizAccountInfoStruct bizAccountInfoStruct = value.d0;
        if (bizAccountInfoStruct != null) {
            Json json88 = jsonEncoder.getJson();
            json88.getSerializersModule();
            encodeMap.put("biz_account_info", json88.encodeToJsonElement(BizAccountInfoStruct.Companion.serializer(), bizAccountInfoStruct));
        }
        Boolean bool20 = value.e0;
        if (bool20 != null) {
            boolean zBooleanValue20 = bool20.booleanValue();
            Json json89 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json89.getSerializersModule();
            encodeMap.put("show_user_ban_dialog", json89.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        List<? extends UrlModel> list4 = value.f0;
        if (list4 != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            encodeMap.put("white_cover_url", json90.encodeToJsonElement(new ArrayListSerializer(C0E83.LIZLLL), list4));
        }
        Integer num25 = value.g0;
        if (num25 != null) {
            int iIntValue25 = num25.intValue();
            Json json91 = jsonEncoder.getJson();
            Integer numValueOf25 = Integer.valueOf(iIntValue25);
            json91.getSerializersModule();
            encodeMap.put("cancel_type", json91.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf25));
        }
        Integer num26 = value.h0;
        if (num26 != null) {
            int iIntValue26 = num26.intValue();
            Json json92 = jsonEncoder.getJson();
            Integer numValueOf26 = Integer.valueOf(iIntValue26);
            json92.getSerializersModule();
            encodeMap.put("music_compliance_account", json92.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf26));
        }
        Boolean bool21 = value.i0;
        if (bool21 != null) {
            boolean zBooleanValue21 = bool21.booleanValue();
            Json json93 = jsonEncoder.getJson();
            Boolean boolValueOf21 = Boolean.valueOf(zBooleanValue21);
            json93.getSerializersModule();
            encodeMap.put("show_effect_list", json93.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf21));
        }
        String str17 = value.j0;
        if (str17 != null) {
            Json json94 = jsonEncoder.getJson();
            json94.getSerializersModule();
            encodeMap.put("enterprise_user_info", json94.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        String str18 = value.k0;
        if (str18 != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            encodeMap.put("anchor_schedule_guide_txt", json95.encodeToJsonElement(StringSerializer.INSTANCE, str18));
        }
        List<RawMapStruct> list5 = value.l0;
        if (list5 != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            encodeMap.put("user_tags", json96.encodeToJsonElement(new ArrayListSerializer(RawMapStruct.Companion.serializer()), list5));
        }
        Integer num27 = value.m0;
        if (num27 != null) {
            int iIntValue27 = num27.intValue();
            Json json97 = jsonEncoder.getJson();
            Integer numValueOf27 = Integer.valueOf(iIntValue27);
            json97.getSerializersModule();
            encodeMap.put("show_secret_banner", json97.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf27));
        }
        DormerGroupStruct dormerGroupStruct = value.n0;
        if (dormerGroupStruct != null) {
            Json json98 = jsonEncoder.getJson();
            json98.getSerializersModule();
            encodeMap.put("dormer_group", json98.encodeToJsonElement(DormerGroupStruct.Companion.serializer(), dormerGroupStruct));
        }
        Integer num28 = value.o0;
        if (num28 != null) {
            int iIntValue28 = num28.intValue();
            Json json99 = jsonEncoder.getJson();
            Integer numValueOf28 = Integer.valueOf(iIntValue28);
            json99.getSerializersModule();
            encodeMap.put("age_gate_action", json99.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf28));
        }
        Integer num29 = value.p0;
        if (num29 != null) {
            int iIntValue29 = num29.intValue();
            Json json100 = jsonEncoder.getJson();
            Integer numValueOf29 = Integer.valueOf(iIntValue29);
            json100.getSerializersModule();
            encodeMap.put("age_gate_post_action", json100.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf29));
        }
        Long l5 = value.q0;
        if (l5 != null) {
            long jLongValue5 = l5.longValue();
            Json json101 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json101.getSerializersModule();
            encodeMap.put("age_gate_time", json101.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
    }

    public static void LJIIIIZZ(JsonEncoder jsonEncoder, Map encodeMap, UserStructV2 value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        Boolean bool = value.r0;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json.getSerializersModule();
            encodeMap.put("unique_id_update_reminder", json.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        ProfileStoryStruct profileStoryStruct = value.s0;
        if (profileStoryStruct != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            encodeMap.put("profile_story", json2.encodeToJsonElement(ProfileStoryStruct.Companion.serializer(), profileStoryStruct));
        }
        Boolean bool2 = value.t0;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json3 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json3.getSerializersModule();
            encodeMap.put("story_expired_guide", json3.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Integer num = value.u0;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json4 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json4.getSerializersModule();
            encodeMap.put("count_status", json4.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        String str = value.v0;
        if (str != null) {
            Json json5 = jsonEncoder.getJson();
            json5.getSerializersModule();
            encodeMap.put("yt_raw_token", json5.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        Boolean bool3 = value.w0;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json6 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json6.getSerializersModule();
            encodeMap.put("enable_nearby_visible", json6.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Boolean bool4 = value.x0;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json7 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json7.getSerializersModule();
            encodeMap.put("ever_over_1k_follower", json7.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        Boolean bool5 = value.y0;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json8 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json8.getSerializersModule();
            encodeMap.put("show_first_avatar_decoration", json8.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        Boolean bool6 = value.z0;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json9 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json9.getSerializersModule();
            encodeMap.put("has_help_desk_entrance", json9.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Long l = value.A0;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json10 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json10.getSerializersModule();
            encodeMap.put("im_age_stage", json10.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        InfringementRemindInfo infringementRemindInfo = value.B0;
        if (infringementRemindInfo != null) {
            Json json11 = jsonEncoder.getJson();
            json11.getSerializersModule();
            encodeMap.put("infringement_report_remind_info", json11.encodeToJsonElement(InfringementRemindInfo.Companion.serializer(), infringementRemindInfo));
        }
        HometownStruct hometownStruct = value.C0;
        if (hometownStruct != null) {
            Json json12 = jsonEncoder.getJson();
            json12.getSerializersModule();
            encodeMap.put("hometown", json12.encodeToJsonElement(HometownStruct.Companion.serializer(), hometownStruct));
        }
        Boolean bool7 = value.D0;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json13 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json13.getSerializersModule();
            encodeMap.put("can_modify_hometown_info", json13.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        Integer num2 = value.E0;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json14 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json14.getSerializersModule();
            encodeMap.put("hometown_visible", json14.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        String str2 = value.F0;
        if (str2 != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            encodeMap.put("hometown_fellowship", json15.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        long[] jArr = value.G0;
        if (jArr != null) {
            Json json16 = jsonEncoder.getJson();
            json16.getSerializersModule();
            encodeMap.put("ban_user_functions", json16.encodeToJsonElement(LongArraySerializer.INSTANCE, jArr));
        }
        Boolean bool8 = value.H0;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json17 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json17.getSerializersModule();
            encodeMap.put("show_avatar_decoration_entrance", json17.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        AwemeControlStructV2 awemeControlStructV2 = value.I0;
        if (awemeControlStructV2 != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("aweme_control", json18.encodeToJsonElement(AwemeControlStructV2.Companion.serializer(), awemeControlStructV2));
        }
        Boolean bool9 = value.J0;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json19 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json19.getSerializersModule();
            encodeMap.put("is_equal_query", json19.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        Integer num3 = value.K0;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json20 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json20.getSerializersModule();
            encodeMap.put("user_not_show", json20.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        String str3 = value.L0;
        if (str3 != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            encodeMap.put("versatile_display", json21.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        Float f = value.M0;
        if (f != null) {
            float fFloatValue = f.floatValue();
            Json json22 = jsonEncoder.getJson();
            Float fValueOf = Float.valueOf(fFloatValue);
            json22.getSerializersModule();
            encodeMap.put("ky_only_predict", json22.encodeToJsonElement(FloatSerializer.INSTANCE, fValueOf));
        }
        Integer num4 = value.N0;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json23 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json23.getSerializersModule();
            encodeMap.put("school_auth", json23.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Integer num5 = value.O0;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json24 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json24.getSerializersModule();
            encodeMap.put("follow_verify_status", json24.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        String str4 = value.P0;
        if (str4 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("cover_colour", json25.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        Integer num6 = value.Q0;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json26 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json26.getSerializersModule();
            encodeMap.put("user_not_see", json26.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        Integer num7 = value.R0;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json27 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json27.getSerializersModule();
            encodeMap.put("show_privacy_banner", json27.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Integer num8 = value.S0;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json28 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json28.getSerializersModule();
            encodeMap.put("show_relation_banner", json28.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        Integer num9 = value.T0;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json29 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json29.getSerializersModule();
            encodeMap.put("show_tel_book_banner", json29.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        Integer num10 = value.U0;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json30 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json30.getSerializersModule();
            encodeMap.put("show_following_follower_banner", json30.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        Integer num11 = value.V0;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json31 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json31.getSerializersModule();
            encodeMap.put("show_located_banner", json31.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        RawMapStruct rawMapStruct = value.W0;
        if (rawMapStruct != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            encodeMap.put("activity_label", json32.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct));
        }
        Integer num12 = value.X0;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json33 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json33.getSerializersModule();
            encodeMap.put("can_show_group_card", json33.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        List<CardEntryStruct> list = value.Y0;
        if (list != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            encodeMap.put("card_entries", json34.encodeToJsonElement(new ArrayListSerializer(CardEntryStruct.Companion.serializer()), list));
        }
        Long l2 = value.Z0;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json35 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json35.getSerializersModule();
            encodeMap.put("play_count", json35.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        VSStruct vSStruct = value.a1;
        if (vSStruct != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            encodeMap.put("vs_personal", json36.encodeToJsonElement(VSStruct.Companion.serializer(), vSStruct));
        }
        FollowingListSecondaryInformationStruct followingListSecondaryInformationStruct = value.b1;
        if (followingListSecondaryInformationStruct != null) {
            Json json37 = jsonEncoder.getJson();
            json37.getSerializersModule();
            encodeMap.put("following_list_secondary_information_struct", json37.encodeToJsonElement(FollowingListSecondaryInformationStruct.Companion.serializer(), followingListSecondaryInformationStruct));
        }
        Integer num13 = value.c1;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json38 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json38.getSerializersModule();
            encodeMap.put("with_ecp_entry", json38.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Boolean bool10 = value.d1;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json39 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json39.getSerializersModule();
            encodeMap.put("enable_wish", json39.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        List<RawMapStruct> list2 = value.e1;
        if (list2 != null) {
            Json json40 = jsonEncoder.getJson();
            json40.getSerializersModule();
            encodeMap.put("display_info", json40.encodeToJsonElement(new ArrayListSerializer(RawMapStruct.Companion.serializer()), list2));
        }
        Integer num14 = value.f1;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json41 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json41.getSerializersModule();
            encodeMap.put("follower_request_status", json41.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        Boolean bool11 = value.g1;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json42 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json42.getSerializersModule();
            encodeMap.put("minor_mode", json42.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Boolean bool12 = value.h1;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json43 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json43.getSerializersModule();
            encodeMap.put("is_not_show", json43.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        DogCardInfoStruct dogCardInfoStruct = value.i1;
        if (dogCardInfoStruct != null) {
            Json json44 = jsonEncoder.getJson();
            json44.getSerializersModule();
            encodeMap.put("dog_card_info", json44.encodeToJsonElement(DogCardInfoStruct.Companion.serializer(), dogCardInfoStruct));
        }
        List<CardEntryStruct> list3 = value.j1;
        if (list3 != null) {
            Json json45 = jsonEncoder.getJson();
            json45.getSerializersModule();
            encodeMap.put("card_entries_not_display", json45.encodeToJsonElement(new ArrayListSerializer(CardEntryStruct.Companion.serializer()), list3));
        }
        Integer num15 = value.k1;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json46 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json46.getSerializersModule();
            encodeMap.put("has_card_edit_page_entrance", json46.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        UserRIPEntryStruct userRIPEntryStruct = value.l1;
        if (userRIPEntryStruct != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            encodeMap.put("user_rip_entry", json47.encodeToJsonElement(UserRIPEntryStruct.Companion.serializer(), userRIPEntryStruct));
        }
        Boolean bool13 = value.m1;
        if (bool13 != null) {
            boolean zBooleanValue13 = bool13.booleanValue();
            Json json48 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json48.getSerializersModule();
            encodeMap.put("is_dou_manager", json48.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        Boolean bool14 = value.n1;
        if (bool14 != null) {
            boolean zBooleanValue14 = bool14.booleanValue();
            Json json49 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json49.getSerializersModule();
            encodeMap.put("with_visitor_shop_entry", json49.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        Integer num16 = value.o1;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json50 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json50.getSerializersModule();
            encodeMap.put("follow_as_subscription", json50.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Integer num17 = value.p1;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json51 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json51.getSerializersModule();
            encodeMap.put("im_subscription_publisher", json51.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        Boolean bool15 = value.q1;
        if (bool15 != null) {
            boolean zBooleanValue15 = bool15.booleanValue();
            Json json52 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json52.getSerializersModule();
            encodeMap.put("private_account_review_reminder", json52.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        StarBillboardInfo starBillboardInfo = value.r1;
        if (starBillboardInfo != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            encodeMap.put("star_billboard_info", json53.encodeToJsonElement(StarBillboardInfo.Companion.serializer(), starBillboardInfo));
        }
        String str5 = value.s1;
        if (str5 != null) {
            Json json54 = jsonEncoder.getJson();
            json54.getSerializersModule();
            encodeMap.put("clean_following_reason", json54.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        Integer num18 = value.t1;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json55 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json55.getSerializersModule();
            encodeMap.put("rec_age_stage", json55.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        String str6 = value.u1;
        if (str6 != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            encodeMap.put("im_examination_info", json56.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Boolean bool16 = value.v1;
        if (bool16 != null) {
            boolean zBooleanValue16 = bool16.booleanValue();
            Json json57 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json57.getSerializersModule();
            encodeMap.put("show_subscription", json57.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        Boolean bool17 = value.w1;
        if (bool17 != null) {
            boolean zBooleanValue17 = bool17.booleanValue();
            Json json58 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json58.getSerializersModule();
            encodeMap.put("has_subscription", json58.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        Integer num19 = value.x1;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json59 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json59.getSerializersModule();
            encodeMap.put("is_top", json59.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        PunishRemindInfo punishRemindInfo = value.y1;
        if (punishRemindInfo != null) {
            Json json60 = jsonEncoder.getJson();
            json60.getSerializersModule();
            encodeMap.put("punish_remind_info", json60.encodeToJsonElement(PunishRemindInfo.Companion.serializer(), punishRemindInfo));
        }
        int[] iArr = value.z1;
        if (iArr != null) {
            Json json61 = jsonEncoder.getJson();
            json61.getSerializersModule();
            encodeMap.put("card_sort_priority", json61.encodeToJsonElement(IntArraySerializer.INSTANCE, iArr));
        }
        Boolean bool18 = value.A1;
        if (bool18 != null) {
            boolean zBooleanValue18 = bool18.booleanValue();
            Json json62 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json62.getSerializersModule();
            encodeMap.put("show_nearby_active", json62.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        CommerceBubbleStruct commerceBubbleStruct = value.B1;
        if (commerceBubbleStruct != null) {
            Json json63 = jsonEncoder.getJson();
            json63.getSerializersModule();
            encodeMap.put("commerce_bubble", json63.encodeToJsonElement(CommerceBubbleStruct.Companion.serializer(), commerceBubbleStruct));
        }
        Integer num20 = value.C1;
        if (num20 != null) {
            int iIntValue20 = num20.intValue();
            Json json64 = jsonEncoder.getJson();
            Integer numValueOf20 = Integer.valueOf(iIntValue20);
            json64.getSerializersModule();
            encodeMap.put("publish_landing_tab", json64.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf20));
        }
        Boolean bool19 = value.D1;
        if (bool19 != null) {
            boolean zBooleanValue19 = bool19.booleanValue();
            Json json65 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json65.getSerializersModule();
            encodeMap.put("user_deleted", json65.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        UserSpecialStateStruct userSpecialStateStruct = value.E1;
        if (userSpecialStateStruct != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            encodeMap.put("special_state_info", json66.encodeToJsonElement(UserSpecialStateStruct.Companion.serializer(), userSpecialStateStruct));
        }
        Long l3 = value.F1;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json67 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json67.getSerializersModule();
            encodeMap.put("new_visitor_count", json67.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        List<InterestTag> list4 = value.G1;
        if (list4 != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            encodeMap.put("interest_tags", json68.encodeToJsonElement(new ArrayListSerializer(InterestTag.Companion.serializer()), list4));
        }
        FastCommentTexts fastCommentTexts = value.H1;
        if (fastCommentTexts != null) {
            Json json69 = jsonEncoder.getJson();
            json69.getSerializersModule();
            encodeMap.put("fast_comment_texts", json69.encodeToJsonElement(FastCommentTexts.Companion.serializer(), fastCommentTexts));
        }
        Integer num21 = value.I1;
        if (num21 != null) {
            int iIntValue21 = num21.intValue();
            Json json70 = jsonEncoder.getJson();
            Integer numValueOf21 = Integer.valueOf(iIntValue21);
            json70.getSerializersModule();
            encodeMap.put("vxe_tag", json70.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf21));
        }
        String str7 = value.J1;
        if (str7 != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            encodeMap.put("cover_jump_url", json71.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        Boolean bool20 = value.K1;
        if (bool20 != null) {
            boolean zBooleanValue20 = bool20.booleanValue();
            Json json72 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json72.getSerializersModule();
            encodeMap.put("follow_guide", json72.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        ZeroPostUserTask zeroPostUserTask = value.L1;
        if (zeroPostUserTask != null) {
            Json json73 = jsonEncoder.getJson();
            json73.getSerializersModule();
            encodeMap.put("zero_post_user_task", json73.encodeToJsonElement(ZeroPostUserTask.Companion.serializer(), zeroPostUserTask));
        }
        CardEntriesInfo cardEntriesInfo = value.M1;
        if (cardEntriesInfo != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            encodeMap.put("card_entries_info", json74.encodeToJsonElement(CardEntriesInfo.Companion.serializer(), cardEntriesInfo));
        }
        String str8 = value.N1;
        if (str8 != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            encodeMap.put("school_id", json75.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        Integer num22 = value.O1;
        if (num22 != null) {
            int iIntValue22 = num22.intValue();
            Json json76 = jsonEncoder.getJson();
            Integer numValueOf22 = Integer.valueOf(iIntValue22);
            json76.getSerializersModule();
            encodeMap.put("school_category", json76.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf22));
        }
        Integer num23 = value.P1;
        if (num23 != null) {
            int iIntValue23 = num23.intValue();
            Json json77 = jsonEncoder.getJson();
            Integer numValueOf23 = Integer.valueOf(iIntValue23);
            json77.getSerializersModule();
            encodeMap.put("show_musician_card", json77.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf23));
        }
        RawMapStruct rawMapStruct2 = value.Q1;
        if (rawMapStruct2 != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            encodeMap.put("search_impr", json78.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct2));
        }
        Integer num24 = value.R1;
        if (num24 != null) {
            int iIntValue24 = num24.intValue();
            Json json79 = jsonEncoder.getJson();
            Integer numValueOf24 = Integer.valueOf(iIntValue24);
            json79.getSerializersModule();
            encodeMap.put("series_count", json79.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf24));
        }
        Integer num25 = value.S1;
        if (num25 != null) {
            int iIntValue25 = num25.intValue();
            Json json80 = jsonEncoder.getJson();
            Integer numValueOf25 = Integer.valueOf(iIntValue25);
            json80.getSerializersModule();
            encodeMap.put("series_cert", json80.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf25));
        }
        String str9 = value.T1;
        if (str9 != null) {
            Json json81 = jsonEncoder.getJson();
            json81.getSerializersModule();
            encodeMap.put("pigeon_daren_status", json81.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        Integer num26 = value.U1;
        if (num26 != null) {
            int iIntValue26 = num26.intValue();
            Json json82 = jsonEncoder.getJson();
            Integer numValueOf26 = Integer.valueOf(iIntValue26);
            json82.getSerializersModule();
            encodeMap.put("mix_create_permission", json82.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf26));
        }
        Integer num27 = value.V1;
        if (num27 != null) {
            int iIntValue27 = num27.intValue();
            Json json83 = jsonEncoder.getJson();
            Integer numValueOf27 = Integer.valueOf(iIntValue27);
            json83.getSerializersModule();
            encodeMap.put("mix_count", json83.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf27));
        }
        List<LinkItemList> list5 = value.W1;
        if (list5 != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            encodeMap.put("link_item_list", json84.encodeToJsonElement(new ArrayListSerializer(LinkItemList.Companion.serializer()), list5));
        }
        Boolean bool21 = value.X1;
        if (bool21 != null) {
            boolean zBooleanValue21 = bool21.booleanValue();
            Json json85 = jsonEncoder.getJson();
            Boolean boolValueOf21 = Boolean.valueOf(zBooleanValue21);
            json85.getSerializersModule();
            encodeMap.put("allow_share", json85.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf21));
        }
        SubTag subTag = value.Y1;
        if (subTag != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            encodeMap.put("sub_tag", json86.encodeToJsonElement(SubTag.Companion.serializer(), subTag));
        }
        UserTag userTag = value.Z1;
        if (userTag != null) {
            Json json87 = jsonEncoder.getJson();
            json87.getSerializersModule();
            encodeMap.put("user_tag", json87.encodeToJsonElement(UserTag.Companion.serializer(), userTag));
        }
        Long l4 = value.a2;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json88 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json88.getSerializersModule();
            encodeMap.put("new_friend_count", json88.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        WebcastSpInfo webcastSpInfo = value.b2;
        if (webcastSpInfo != null) {
            Json json89 = jsonEncoder.getJson();
            json89.getSerializersModule();
            encodeMap.put("webcast_sp_info", json89.encodeToJsonElement(WebcastSpInfo.Companion.serializer(), webcastSpInfo));
        }
        AuthorAdmireInfo authorAdmireInfo = value.c2;
        if (authorAdmireInfo != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            encodeMap.put("author_admire_info", json90.encodeToJsonElement(AuthorAdmireInfo.Companion.serializer(), authorAdmireInfo));
        }
        Boolean bool22 = value.d2;
        if (bool22 != null) {
            boolean zBooleanValue22 = bool22.booleanValue();
            Json json91 = jsonEncoder.getJson();
            Boolean boolValueOf22 = Boolean.valueOf(zBooleanValue22);
            json91.getSerializersModule();
            encodeMap.put("close_follow_list_guide", json91.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf22));
        }
        Boolean bool23 = value.e2;
        if (bool23 != null) {
            boolean zBooleanValue23 = bool23.booleanValue();
            Json json92 = jsonEncoder.getJson();
            Boolean boolValueOf23 = Boolean.valueOf(zBooleanValue23);
            json92.getSerializersModule();
            encodeMap.put("avatar_auditing", json92.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf23));
        }
        ChallengeGuiderStruct challengeGuiderStruct = value.f2;
        if (challengeGuiderStruct != null) {
            Json json93 = jsonEncoder.getJson();
            json93.getSerializersModule();
            encodeMap.put("challenge_guider", json93.encodeToJsonElement(ChallengeGuiderStruct.Companion.serializer(), challengeGuiderStruct));
        }
        Integer num28 = value.g2;
        if (num28 != null) {
            int iIntValue28 = num28.intValue();
            Json json94 = jsonEncoder.getJson();
            Integer numValueOf28 = Integer.valueOf(iIntValue28);
            json94.getSerializersModule();
            encodeMap.put("template_count", json94.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf28));
        }
        ProfileTabInfo profileTabInfo = value.h2;
        if (profileTabInfo != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            encodeMap.put("profile_tab_info", json95.encodeToJsonElement(ProfileTabInfo.Companion.serializer(), profileTabInfo));
        }
        HeatFlowInfo heatFlowInfo = value.i2;
        if (heatFlowInfo != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            encodeMap.put("heat_flow_info", json96.encodeToJsonElement(HeatFlowInfo.Companion.serializer(), heatFlowInfo));
        }
        Integer num29 = value.j2;
        if (num29 != null) {
            int iIntValue29 = num29.intValue();
            Json json97 = jsonEncoder.getJson();
            Integer numValueOf29 = Integer.valueOf(iIntValue29);
            json97.getSerializersModule();
            encodeMap.put("recommend_icon_type", json97.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf29));
        }
        List<UserPermissionStruct> list6 = value.k2;
        if (list6 != null) {
            Json json98 = jsonEncoder.getJson();
            json98.getSerializersModule();
            encodeMap.put("user_permissions", json98.encodeToJsonElement(new ArrayListSerializer(UserPermissionStruct.Companion.serializer()), list6));
        }
        HelpDeskInfo helpDeskInfo = value.l2;
        if (helpDeskInfo != null) {
            Json json99 = jsonEncoder.getJson();
            json99.getSerializersModule();
            encodeMap.put("help_desk_info", json99.encodeToJsonElement(HelpDeskInfo.Companion.serializer(), helpDeskInfo));
        }
        CardEntryInfos cardEntryInfos = value.m2;
        if (cardEntryInfos != null) {
            Json json100 = jsonEncoder.getJson();
            json100.getSerializersModule();
            encodeMap.put("card_entry_infos", json100.encodeToJsonElement(CardEntryInfos.Companion.serializer(), cardEntryInfos));
        }
        CoverAndHeadImageInfo coverAndHeadImageInfo = value.n2;
        if (coverAndHeadImageInfo != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            encodeMap.put("cover_and_head_image_info", json101.encodeToJsonElement(CoverAndHeadImageInfo.Companion.serializer(), coverAndHeadImageInfo));
        }
    }

    public static void LJIIIZ(JsonEncoder jsonEncoder, Map encodeMap, UserStructV2 value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        ThemeColors themeColors = value.o2;
        if (themeColors != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("theme_colors", json.encodeToJsonElement(ThemeColors.Companion.serializer(), themeColors));
        }
        Integer num = value.p2;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json2 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json2.getSerializersModule();
            encodeMap.put("comment_rune_count_limit", json2.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        List<OfflineInfoStructV2> list = value.q2;
        if (list != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            encodeMap.put("offline_info_list", json3.encodeToJsonElement(new ArrayListSerializer(OfflineInfoStructV2.Companion.serializer()), list));
        }
        FollowingListEntranceInfoStruct followingListEntranceInfoStruct = value.r2;
        if (followingListEntranceInfoStruct != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            encodeMap.put("following_list_entrance_info", json4.encodeToJsonElement(FollowingListEntranceInfoStruct.Companion.serializer(), followingListEntranceInfoStruct));
        }
        Boolean bool = value.s2;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json5 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json5.getSerializersModule();
            encodeMap.put("no_recommend_user", json5.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        Boolean bool2 = value.t2;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json6 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json6.getSerializersModule();
            encodeMap.put("disable_operate_offline_info", json6.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Boolean bool3 = value.u2;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json7 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json7.getSerializersModule();
            encodeMap.put("not_show_base_tag", json7.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        Integer num2 = value.v2;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json8 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json8.getSerializersModule();
            encodeMap.put("is_cf", json8.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Integer num3 = value.w2;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json9 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json9.getSerializersModule();
            encodeMap.put("im_realname_rebind", json9.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Boolean bool4 = value.x2;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json10 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json10.getSerializersModule();
            encodeMap.put("avatar_is_digged", json10.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        Integer num4 = value.y2;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json11 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json11.getSerializersModule();
            encodeMap.put("auto_mix_count", json11.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Integer num5 = value.z2;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json12 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json12.getSerializersModule();
            encodeMap.put("is_fans_tool_basic_mode", json12.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        String str = value.A2;
        if (str != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            encodeMap.put("ecom_entrance_schema", json13.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        Boolean bool5 = value.B2;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json14 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json14.getSerializersModule();
            encodeMap.put("is_blocking_v2", json14.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        Boolean bool6 = value.C2;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json15 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json15.getSerializersModule();
            encodeMap.put("is_blocked_v2", json15.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        Long l = value.D2;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json16 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json16.getSerializersModule();
            encodeMap.put("max_aweme_follower_count", json16.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Integer num6 = value.E2;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json17 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json17.getSerializersModule();
            encodeMap.put("close_friend_type", json17.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        UserEmotionProfile userEmotionProfile = value.F2;
        if (userEmotionProfile != null) {
            Json json18 = jsonEncoder.getJson();
            json18.getSerializersModule();
            encodeMap.put("user_emotion_profile", json18.encodeToJsonElement(UserEmotionProfile.Companion.serializer(), userEmotionProfile));
        }
        List<TextExtraStructV2> list2 = value.G2;
        if (list2 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("signature_extra", json19.encodeToJsonElement(new ArrayListSerializer(TextExtraStructV2.Companion.serializer()), list2));
        }
        String str2 = value.H2;
        if (str2 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            encodeMap.put("pigeon_daren_warn_tag", json20.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        Integer num7 = value.I2;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json21 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json21.getSerializersModule();
            encodeMap.put("is_show_fans_lucky_draw", json21.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        Integer num8 = value.J2;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json22 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json22.getSerializersModule();
            encodeMap.put("max_follower_count", json22.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        Boolean bool7 = value.K2;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json23 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json23.getSerializersModule();
            encodeMap.put("image_send_exempt", json23.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        String str3 = value.L2;
        if (str3 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            encodeMap.put("role_tag", json24.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        List<PersonalTagStruct> list3 = value.M2;
        if (list3 != null) {
            Json json25 = jsonEncoder.getJson();
            json25.getSerializersModule();
            encodeMap.put("personal_tag_list", json25.encodeToJsonElement(new ArrayListSerializer(PersonalTagStruct.Companion.serializer()), list3));
        }
        List<String> list4 = value.N2;
        if (list4 != null) {
            Json json26 = jsonEncoder.getJson();
            json26.getSerializersModule();
            encodeMap.put("cf_list", json26.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list4));
        }
        String str4 = value.O2;
        if (str4 != null) {
            Json json27 = jsonEncoder.getJson();
            json27.getSerializersModule();
            encodeMap.put("ip_location", json27.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        UserProfileWeight userProfileWeight = value.P2;
        if (userProfileWeight != null) {
            Json json28 = jsonEncoder.getJson();
            json28.getSerializersModule();
            encodeMap.put("user_profile_weight", json28.encodeToJsonElement(UserProfileWeight.Companion.serializer(), userProfileWeight));
        }
        Integer num9 = value.Q2;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json29 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json29.getSerializersModule();
            encodeMap.put("dynamic_display_frequency", json29.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        Integer num10 = value.R2;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json30 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json30.getSerializersModule();
            encodeMap.put("banner_display_frequency", json30.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        Integer num11 = value.S2;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json31 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json31.getSerializersModule();
            encodeMap.put("profile_notice_frequency", json31.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        FollowListInformationStruct followListInformationStruct = value.T2;
        if (followListInformationStruct != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            encodeMap.put("follow_list_information_struct", json32.encodeToJsonElement(FollowListInformationStruct.Companion.serializer(), followListInformationStruct));
        }
        String str5 = value.U2;
        if (str5 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            encodeMap.put("follow_list_shop_url", json33.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        Boolean bool8 = value.V2;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json34 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json34.getSerializersModule();
            encodeMap.put("profile_is_digged", json34.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        Integer num12 = value.W2;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json35 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json35.getSerializersModule();
            encodeMap.put("display_common_relation_type", json35.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        long[] jArr = value.X2;
        if (jArr != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            encodeMap.put("im_role_ids", json36.encodeToJsonElement(LongArraySerializer.INSTANCE, jArr));
        }
        Long l2 = value.Y2;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json37 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json37.getSerializersModule();
            encodeMap.put("im_primary_role_id", json37.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        RelationReasonExtraStruct relationReasonExtraStruct = value.Z2;
        if (relationReasonExtraStruct != null) {
            Json json38 = jsonEncoder.getJson();
            json38.getSerializersModule();
            encodeMap.put("relation_reason_extra", json38.encodeToJsonElement(RelationReasonExtraStruct.Companion.serializer(), relationReasonExtraStruct));
        }
        String str6 = value.a3;
        if (str6 != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            encodeMap.put("location_for_show", json39.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Integer num13 = value.b3;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json40 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json40.getSerializersModule();
            encodeMap.put("user_wish", json40.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Integer num14 = value.c3;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json41 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json41.getSerializersModule();
            encodeMap.put("is_sharing_profile_user", json41.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        Boolean bool9 = value.d3;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json42 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json42.getSerializersModule();
            encodeMap.put("has_e_account_role", json42.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        Boolean bool10 = value.e3;
        if (bool10 != null) {
            boolean zBooleanValue10 = bool10.booleanValue();
            Json json43 = jsonEncoder.getJson();
            Boolean boolValueOf10 = Boolean.valueOf(zBooleanValue10);
            json43.getSerializersModule();
            encodeMap.put("show_account_info_h5", json43.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf10));
        }
        String str7 = value.f3;
        if (str7 != null) {
            Json json44 = jsonEncoder.getJson();
            json44.getSerializersModule();
            encodeMap.put("account_info_url", json44.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        Integer num15 = value.g3;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json45 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json45.getSerializersModule();
            encodeMap.put("user_age", json45.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        ProfileCoverEntrance profileCoverEntrance = value.h3;
        if (profileCoverEntrance != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            encodeMap.put("profile_cover_entrance", json46.encodeToJsonElement(ProfileCoverEntrance.Companion.serializer(), profileCoverEntrance));
        }
        String str8 = value.i3;
        if (str8 != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            encodeMap.put("im_button_text", json47.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        Boolean bool11 = value.j3;
        if (bool11 != null) {
            boolean zBooleanValue11 = bool11.booleanValue();
            Json json48 = jsonEncoder.getJson();
            Boolean boolValueOf11 = Boolean.valueOf(zBooleanValue11);
            json48.getSerializersModule();
            encodeMap.put("is_risk_comment_user", json48.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf11));
        }
        Long l3 = value.k3;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json49 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json49.getSerializersModule();
            encodeMap.put("moment_tab_count", json49.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        String str9 = value.l3;
        if (str9 != null) {
            Json json50 = jsonEncoder.getJson();
            json50.getSerializersModule();
            encodeMap.put("mcn_name", json50.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        Integer num16 = value.m3;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json51 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json51.getSerializersModule();
            encodeMap.put("contacts_status", json51.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        Boolean bool12 = value.n3;
        if (bool12 != null) {
            boolean zBooleanValue12 = bool12.booleanValue();
            Json json52 = jsonEncoder.getJson();
            Boolean boolValueOf12 = Boolean.valueOf(zBooleanValue12);
            json52.getSerializersModule();
            encodeMap.put("is_clonex_special_allow_user", json52.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf12));
        }
        TopFollowUnreadStruct topFollowUnreadStruct = value.o3;
        if (topFollowUnreadStruct != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            encodeMap.put("top_follow_unread", json53.encodeToJsonElement(TopFollowUnreadStruct.Companion.serializer(), topFollowUnreadStruct));
        }
        Long l4 = value.p3;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json54 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json54.getSerializersModule();
            encodeMap.put("emotional_friends_count", json54.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Boolean bool13 = value.q3;
        if (bool13 != null) {
            boolean zBooleanValue13 = bool13.booleanValue();
            Json json55 = jsonEncoder.getJson();
            Boolean boolValueOf13 = Boolean.valueOf(zBooleanValue13);
            json55.getSerializersModule();
            encodeMap.put("has_virtual_avatar", json55.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf13));
        }
        String str10 = value.r3;
        if (str10 != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            encodeMap.put("risk_notice_text", json56.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        Boolean bool14 = value.s3;
        if (bool14 != null) {
            boolean zBooleanValue14 = bool14.booleanValue();
            Json json57 = jsonEncoder.getJson();
            Boolean boolValueOf14 = Boolean.valueOf(zBooleanValue14);
            json57.getSerializersModule();
            encodeMap.put("show_recommend_user_card", json57.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf14));
        }
        PostFilterStruct postFilterStruct = value.t3;
        if (postFilterStruct != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            encodeMap.put("post_filter_info", json58.encodeToJsonElement(PostFilterStruct.Companion.serializer(), postFilterStruct));
        }
        ShopCardShowConf shopCardShowConf = value.u3;
        if (shopCardShowConf != null) {
            Json json59 = jsonEncoder.getJson();
            json59.getSerializersModule();
            encodeMap.put("shop_card_show_conf", json59.encodeToJsonElement(ShopCardShowConf.Companion.serializer(), shopCardShowConf));
        }
        List<FollowerListSecondaryInformationStruct> list5 = value.v3;
        if (list5 != null) {
            Json json60 = jsonEncoder.getJson();
            json60.getSerializersModule();
            encodeMap.put("follower_list_secondary_information_struct", json60.encodeToJsonElement(new ArrayListSerializer(FollowerListSecondaryInformationStruct.Companion.serializer()), list5));
        }
        List<EndorsementInfo> list6 = value.w3;
        if (list6 != null) {
            Json json61 = jsonEncoder.getJson();
            json61.getSerializersModule();
            encodeMap.put("endorsement_info_list", json61.encodeToJsonElement(new ArrayListSerializer(EndorsementInfo.Companion.serializer()), list6));
        }
        List<TextExtraStructV2> list7 = value.x3;
        if (list7 != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            encodeMap.put("text_extra", json62.encodeToJsonElement(new ArrayListSerializer(TextExtraStructV2.Companion.serializer()), list7));
        }
        Boolean bool15 = value.y3;
        if (bool15 != null) {
            boolean zBooleanValue15 = bool15.booleanValue();
            Json json63 = jsonEncoder.getJson();
            Boolean boolValueOf15 = Boolean.valueOf(zBooleanValue15);
            json63.getSerializersModule();
            encodeMap.put("is_ecom_shop_guide", json63.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf15));
        }
        Integer num17 = value.z3;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json64 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json64.getSerializersModule();
            encodeMap.put("knowledge_author", json64.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        List<ProfileContrailStruct> list8 = value.A3;
        if (list8 != null) {
            Json json65 = jsonEncoder.getJson();
            json65.getSerializersModule();
            encodeMap.put("contrail_list", json65.encodeToJsonElement(new ArrayListSerializer(ProfileContrailStruct.Companion.serializer()), list8));
        }
        CommerceLifeOption commerceLifeOption = value.B3;
        if (commerceLifeOption != null) {
            Json json66 = jsonEncoder.getJson();
            json66.getSerializersModule();
            encodeMap.put("life_commerce", json66.encodeToJsonElement(CommerceLifeOption.Companion.serializer(), commerceLifeOption));
        }
        EverUserInfoStruct everUserInfoStruct = value.C3;
        if (everUserInfoStruct != null) {
            Json json67 = jsonEncoder.getJson();
            json67.getSerializersModule();
            encodeMap.put("ever_info", json67.encodeToJsonElement(EverUserInfoStruct.Companion.serializer(), everUserInfoStruct));
        }
        List<DataLableStruct> list9 = value.D3;
        if (list9 != null) {
            Json json68 = jsonEncoder.getJson();
            json68.getSerializersModule();
            encodeMap.put("data_label_list", json68.encodeToJsonElement(new ArrayListSerializer(DataLableStruct.Companion.serializer()), list9));
        }
        Integer num18 = value.E3;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json69 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json69.getSerializersModule();
            encodeMap.put("public_collects_count", json69.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        Boolean bool16 = value.F3;
        if (bool16 != null) {
            boolean zBooleanValue16 = bool16.booleanValue();
            Json json70 = jsonEncoder.getJson();
            Boolean boolValueOf16 = Boolean.valueOf(zBooleanValue16);
            json70.getSerializersModule();
            encodeMap.put("disable_set_remark_name", json70.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf16));
        }
        Integer num19 = value.G3;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json71 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json71.getSerializersModule();
            encodeMap.put("local_ads_user_entry", json71.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        Boolean bool17 = value.H3;
        if (bool17 != null) {
            boolean zBooleanValue17 = bool17.booleanValue();
            Json json72 = jsonEncoder.getJson();
            Boolean boolValueOf17 = Boolean.valueOf(zBooleanValue17);
            json72.getSerializersModule();
            encodeMap.put("local_ads_user_tag", json72.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf17));
        }
        Boolean bool18 = value.I3;
        if (bool18 != null) {
            boolean zBooleanValue18 = bool18.booleanValue();
            Json json73 = jsonEncoder.getJson();
            Boolean boolValueOf18 = Boolean.valueOf(zBooleanValue18);
            json73.getSerializersModule();
            encodeMap.put("user_had_local_ads", json73.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf18));
        }
        List<String> list10 = value.J3;
        if (list10 != null) {
            Json json74 = jsonEncoder.getJson();
            json74.getSerializersModule();
            encodeMap.put("not_seen_item_id_list_v2", json74.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list10));
        }
        Boolean bool19 = value.K3;
        if (bool19 != null) {
            boolean zBooleanValue19 = bool19.booleanValue();
            Json json75 = jsonEncoder.getJson();
            Boolean boolValueOf19 = Boolean.valueOf(zBooleanValue19);
            json75.getSerializersModule();
            encodeMap.put("need_special_show_follower_count", json75.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf19));
        }
        Boolean bool20 = value.L3;
        if (bool20 != null) {
            boolean zBooleanValue20 = bool20.booleanValue();
            Json json76 = jsonEncoder.getJson();
            Boolean boolValueOf20 = Boolean.valueOf(zBooleanValue20);
            json76.getSerializersModule();
            encodeMap.put("is_ban", json76.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf20));
        }
        Integer num20 = value.M3;
        if (num20 != null) {
            int iIntValue20 = num20.intValue();
            Json json77 = jsonEncoder.getJson();
            Integer numValueOf20 = Integer.valueOf(iIntValue20);
            json77.getSerializersModule();
            encodeMap.put("total_favorited_correction_threshold", json77.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf20));
        }
        Integer num21 = value.N3;
        if (num21 != null) {
            int iIntValue21 = num21.intValue();
            Json json78 = jsonEncoder.getJson();
            Integer numValueOf21 = Integer.valueOf(iIntValue21);
            json78.getSerializersModule();
            encodeMap.put("aweme_count_correction_threshold", json78.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf21));
        }
        Integer num22 = value.O3;
        if (num22 != null) {
            int iIntValue22 = num22.intValue();
            Json json79 = jsonEncoder.getJson();
            Integer numValueOf22 = Integer.valueOf(iIntValue22);
            json79.getSerializersModule();
            encodeMap.put("show_musician_card_in_sidebar", json79.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf22));
        }
        Long l5 = value.P3;
        if (l5 != null) {
            long jLongValue5 = l5.longValue();
            Json json80 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json80.getSerializersModule();
            encodeMap.put("now_icon", json80.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        UserCenterAdjustment userCenterAdjustment = value.Q3;
        if (userCenterAdjustment != null) {
            Json json81 = jsonEncoder.getJson();
            json81.getSerializersModule();
            encodeMap.put("user_center_adjustment", json81.encodeToJsonElement(UserCenterAdjustment.Companion.serializer(), userCenterAdjustment));
        }
        List<String> list11 = value.R3;
        if (list11 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            encodeMap.put("special_people_labels", json82.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list11));
        }
        Boolean bool21 = value.S3;
        if (bool21 != null) {
            boolean zBooleanValue21 = bool21.booleanValue();
            Json json83 = jsonEncoder.getJson();
            Boolean boolValueOf21 = Boolean.valueOf(zBooleanValue21);
            json83.getSerializersModule();
            encodeMap.put("can_set_item_cover", json83.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf21));
        }
        UserAwemeCoverStruct userAwemeCoverStruct = value.T3;
        if (userAwemeCoverStruct != null) {
            Json json84 = jsonEncoder.getJson();
            json84.getSerializersModule();
            encodeMap.put("dynamic_cover", json84.encodeToJsonElement(UserAwemeCoverStruct.Companion.serializer(), userAwemeCoverStruct));
        }
        AwemeLiteUserStruct awemeLiteUserStruct = value.U3;
        if (awemeLiteUserStruct != null) {
            Json json85 = jsonEncoder.getJson();
            json85.getSerializersModule();
            encodeMap.put("aweme_lite", json85.encodeToJsonElement(AwemeLiteUserStruct.Companion.serializer(), awemeLiteUserStruct));
        }
        ProfileUpstairShopEntrance profileUpstairShopEntrance = value.V3;
        if (profileUpstairShopEntrance != null) {
            Json json86 = jsonEncoder.getJson();
            json86.getSerializersModule();
            encodeMap.put("profile_upstair_shop_entrance", json86.encodeToJsonElement(ProfileUpstairShopEntrance.Companion.serializer(), profileUpstairShopEntrance));
        }
        Boolean bool22 = value.W3;
        if (bool22 != null) {
            boolean zBooleanValue22 = bool22.booleanValue();
            Json json87 = jsonEncoder.getJson();
            Boolean boolValueOf22 = Boolean.valueOf(zBooleanValue22);
            json87.getSerializersModule();
            encodeMap.put("show_mentioned_settings", json87.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf22));
        }
        Long l6 = value.X3;
        if (l6 != null) {
            long jLongValue6 = l6.longValue();
            Json json88 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json88.getSerializersModule();
            encodeMap.put("ever_register_time", json88.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        Integer num23 = value.Y3;
        if (num23 != null) {
            int iIntValue23 = num23.intValue();
            Json json89 = jsonEncoder.getJson();
            Integer numValueOf23 = Integer.valueOf(iIntValue23);
            json89.getSerializersModule();
            encodeMap.put("ambassador_status", json89.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf23));
        }
        String str11 = value.Z3;
        if (str11 != null) {
            Json json90 = jsonEncoder.getJson();
            json90.getSerializersModule();
            encodeMap.put("invited_code", json90.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        Integer num24 = value.a4;
        if (num24 != null) {
            int iIntValue24 = num24.intValue();
            Json json91 = jsonEncoder.getJson();
            Integer numValueOf24 = Integer.valueOf(iIntValue24);
            json91.getSerializersModule();
            encodeMap.put("interest_group_status", json91.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf24));
        }
        UrlModel urlModel = value.b4;
        if (urlModel != null) {
            Json json92 = jsonEncoder.getJson();
            json92.getSerializersModule();
            encodeMap.put("avatar_mask_larger", json92.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        UrlModel urlModel2 = value.c4;
        if (urlModel2 != null) {
            Json json93 = jsonEncoder.getJson();
            json93.getSerializersModule();
            encodeMap.put("avatar_mask_thumb", json93.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        UrlModel urlModel3 = value.d4;
        if (urlModel3 != null) {
            Json json94 = jsonEncoder.getJson();
            json94.getSerializersModule();
            encodeMap.put("avatar_mask_medium", json94.encodeToJsonElement(C0E83.LIZLLL, urlModel3));
        }
        AwemeAchievementInfo awemeAchievementInfo = value.e4;
        if (awemeAchievementInfo != null) {
            Json json95 = jsonEncoder.getJson();
            json95.getSerializersModule();
            encodeMap.put("aweme_achievement_info", json95.encodeToJsonElement(AwemeAchievementInfo.Companion.serializer(), awemeAchievementInfo));
        }
        RiskNoticeStruct riskNoticeStruct = value.f4;
        if (riskNoticeStruct != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            encodeMap.put("risk_notice_info", json96.encodeToJsonElement(RiskNoticeStruct.Companion.serializer(), riskNoticeStruct));
        }
        String str12 = value.g4;
        if (str12 != null) {
            Json json97 = jsonEncoder.getJson();
            json97.getSerializersModule();
            encodeMap.put("role_id", json97.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        Integer num25 = value.h4;
        if (num25 != null) {
            int iIntValue25 = num25.intValue();
            Json json98 = jsonEncoder.getJson();
            Integer numValueOf25 = Integer.valueOf(iIntValue25);
            json98.getSerializersModule();
            encodeMap.put("content_paid_record", json98.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf25));
        }
        String str13 = value.i4;
        if (str13 != null) {
            Json json99 = jsonEncoder.getJson();
            json99.getSerializersModule();
            encodeMap.put("interest_group_label", json99.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        Boolean bool23 = value.j4;
        if (bool23 != null) {
            boolean zBooleanValue23 = bool23.booleanValue();
            Json json100 = jsonEncoder.getJson();
            Boolean boolValueOf23 = Boolean.valueOf(zBooleanValue23);
            json100.getSerializersModule();
            encodeMap.put("ecom_im_custom_bar_switch", json100.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf23));
        }
        String str14 = value.k4;
        if (str14 != null) {
            Json json101 = jsonEncoder.getJson();
            json101.getSerializersModule();
            encodeMap.put("open_id", json101.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
    }

    public static void LJIIJ(JsonEncoder jsonEncoder, Map encodeMap, UserStructV2 value) {
        Intrinsics.checkNotNullParameter(jsonEncoder, "jsonEncoder");
        Intrinsics.checkNotNullParameter(encodeMap, "encodeMap");
        Intrinsics.checkNotNullParameter(value, "value");
        List<SimpleUserStructV2> list = value.l4;
        if (list != null) {
            Json json = jsonEncoder.getJson();
            json.getSerializersModule();
            encodeMap.put("familiar_visitor_user", json.encodeToJsonElement(new ArrayListSerializer(SimpleUserStructV2.Companion.serializer()), list));
        }
        DogCardInfoStruct dogCardInfoStruct = value.m4;
        if (dogCardInfoStruct != null) {
            Json json2 = jsonEncoder.getJson();
            json2.getSerializersModule();
            encodeMap.put("craftsman_rank_tag", json2.encodeToJsonElement(DogCardInfoStruct.Companion.serializer(), dogCardInfoStruct));
        }
        LvideoProfile lvideoProfile = value.n4;
        if (lvideoProfile != null) {
            Json json3 = jsonEncoder.getJson();
            json3.getSerializersModule();
            encodeMap.put("lvideo_profile", json3.encodeToJsonElement(LvideoProfile.Companion.serializer(), lvideoProfile));
        }
        CraftsmanRankStruct craftsmanRankStruct = value.o4;
        if (craftsmanRankStruct != null) {
            Json json4 = jsonEncoder.getJson();
            json4.getSerializersModule();
            encodeMap.put("craftsman_rank_tag_v1", json4.encodeToJsonElement(CraftsmanRankStruct.Companion.serializer(), craftsmanRankStruct));
        }
        Boolean bool = value.p4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Json json5 = jsonEncoder.getJson();
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            json5.getSerializersModule();
            encodeMap.put("comment_group_share_block", json5.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf));
        }
        Long l = value.q4;
        if (l != null) {
            long jLongValue = l.longValue();
            Json json6 = jsonEncoder.getJson();
            Long lValueOf = Long.valueOf(jLongValue);
            json6.getSerializersModule();
            encodeMap.put("school_authed_type", json6.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf));
        }
        Integer num = value.r4;
        if (num != null) {
            int iIntValue = num.intValue();
            Json json7 = jsonEncoder.getJson();
            Integer numValueOf = Integer.valueOf(iIntValue);
            json7.getSerializersModule();
            encodeMap.put("recommend_mix_count", json7.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf));
        }
        Integer num2 = value.s4;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            Json json8 = jsonEncoder.getJson();
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            json8.getSerializersModule();
            encodeMap.put("live_high_value", json8.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf2));
        }
        Integer num3 = value.t4;
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            Json json9 = jsonEncoder.getJson();
            Integer numValueOf3 = Integer.valueOf(iIntValue3);
            json9.getSerializersModule();
            encodeMap.put("media_comment_count", json9.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf3));
        }
        Boolean bool2 = value.u4;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            Json json10 = jsonEncoder.getJson();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            json10.getSerializersModule();
            encodeMap.put("has_membership", json10.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf2));
        }
        Boolean bool3 = value.v4;
        if (bool3 != null) {
            boolean zBooleanValue3 = bool3.booleanValue();
            Json json11 = jsonEncoder.getJson();
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue3);
            json11.getSerializersModule();
            encodeMap.put("enable_inner_live", json11.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf3));
        }
        String str = value.w4;
        if (str != null) {
            Json json12 = jsonEncoder.getJson();
            json12.getSerializersModule();
            encodeMap.put("inner_live_type", json12.encodeToJsonElement(StringSerializer.INSTANCE, str));
        }
        String str2 = value.x4;
        if (str2 != null) {
            Json json13 = jsonEncoder.getJson();
            json13.getSerializersModule();
            encodeMap.put("live_card_type", json13.encodeToJsonElement(StringSerializer.INSTANCE, str2));
        }
        ProfileInfoStruct profileInfoStruct = value.y4;
        if (profileInfoStruct != null) {
            Json json14 = jsonEncoder.getJson();
            json14.getSerializersModule();
            encodeMap.put("profile_info", json14.encodeToJsonElement(ProfileInfoStruct.Companion.serializer(), profileInfoStruct));
        }
        String str3 = value.z4;
        if (str3 != null) {
            Json json15 = jsonEncoder.getJson();
            json15.getSerializersModule();
            encodeMap.put("awemehts_greet_info", json15.encodeToJsonElement(StringSerializer.INSTANCE, str3));
        }
        Integer num4 = value.A4;
        if (num4 != null) {
            int iIntValue4 = num4.intValue();
            Json json16 = jsonEncoder.getJson();
            Integer numValueOf4 = Integer.valueOf(iIntValue4);
            json16.getSerializersModule();
            encodeMap.put("favorite_on_item_permission", json16.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf4));
        }
        Long l2 = value.B4;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            Json json17 = jsonEncoder.getJson();
            Long lValueOf2 = Long.valueOf(jLongValue2);
            json17.getSerializersModule();
            encodeMap.put("new_awemehts_greet_count", json17.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf2));
        }
        Boolean bool4 = value.C4;
        if (bool4 != null) {
            boolean zBooleanValue4 = bool4.booleanValue();
            Json json18 = jsonEncoder.getJson();
            Boolean boolValueOf4 = Boolean.valueOf(zBooleanValue4);
            json18.getSerializersModule();
            encodeMap.put("url_optimize_status", json18.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf4));
        }
        List<String> list2 = value.D4;
        if (list2 != null) {
            Json json19 = jsonEncoder.getJson();
            json19.getSerializersModule();
            encodeMap.put("avatar_schema_list", json19.encodeToJsonElement(new ArrayListSerializer(StringSerializer.INSTANCE), list2));
        }
        String str4 = value.E4;
        if (str4 != null) {
            Json json20 = jsonEncoder.getJson();
            json20.getSerializersModule();
            encodeMap.put("url_common_data", json20.encodeToJsonElement(StringSerializer.INSTANCE, str4));
        }
        HotsoonXiaoCanSendButtonStruct hotsoonXiaoCanSendButtonStruct = value.F4;
        if (hotsoonXiaoCanSendButtonStruct != null) {
            Json json21 = jsonEncoder.getJson();
            json21.getSerializersModule();
            encodeMap.put("hotsoon_xiao_can_send_button", json21.encodeToJsonElement(HotsoonXiaoCanSendButtonStruct.Companion.serializer(), hotsoonXiaoCanSendButtonStruct));
        }
        List<ProfileMobParams> list3 = value.G4;
        if (list3 != null) {
            Json json22 = jsonEncoder.getJson();
            json22.getSerializersModule();
            encodeMap.put("profile_mob_params", json22.encodeToJsonElement(new ArrayListSerializer(ProfileMobParams.Companion.serializer()), list3));
        }
        Boolean bool5 = value.H4;
        if (bool5 != null) {
            boolean zBooleanValue5 = bool5.booleanValue();
            Json json23 = jsonEncoder.getJson();
            Boolean boolValueOf5 = Boolean.valueOf(zBooleanValue5);
            json23.getSerializersModule();
            encodeMap.put("enable_mobile_search_setting", json23.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf5));
        }
        String str5 = value.I4;
        if (str5 != null) {
            Json json24 = jsonEncoder.getJson();
            json24.getSerializersModule();
            encodeMap.put("server_feature_for_client_ai", json24.encodeToJsonElement(StringSerializer.INSTANCE, str5));
        }
        Integer num5 = value.J4;
        if (num5 != null) {
            int iIntValue5 = num5.intValue();
            Json json25 = jsonEncoder.getJson();
            Integer numValueOf5 = Integer.valueOf(iIntValue5);
            json25.getSerializersModule();
            encodeMap.put("dx_upgraded", json25.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf5));
        }
        Long l3 = value.K4;
        if (l3 != null) {
            long jLongValue3 = l3.longValue();
            Json json26 = jsonEncoder.getJson();
            Long lValueOf3 = Long.valueOf(jLongValue3);
            json26.getSerializersModule();
            encodeMap.put("xg_user_id", json26.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf3));
        }
        Integer num6 = value.L4;
        if (num6 != null) {
            int iIntValue6 = num6.intValue();
            Json json27 = jsonEncoder.getJson();
            Integer numValueOf6 = Integer.valueOf(iIntValue6);
            json27.getSerializersModule();
            encodeMap.put("dx_visible_set_permission", json27.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf6));
        }
        Integer num7 = value.M4;
        if (num7 != null) {
            int iIntValue7 = num7.intValue();
            Json json28 = jsonEncoder.getJson();
            Integer numValueOf7 = Integer.valueOf(iIntValue7);
            json28.getSerializersModule();
            encodeMap.put("disable_image_comment_saved", json28.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf7));
        }
        RawMapStruct rawMapStruct = value.N4;
        if (rawMapStruct != null) {
            Json json29 = jsonEncoder.getJson();
            json29.getSerializersModule();
            encodeMap.put("cert_data_map", json29.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct));
        }
        String str6 = value.O4;
        if (str6 != null) {
            Json json30 = jsonEncoder.getJson();
            json30.getSerializersModule();
            encodeMap.put("comment_common_data", json30.encodeToJsonElement(StringSerializer.INSTANCE, str6));
        }
        Integer num8 = value.P4;
        if (num8 != null) {
            int iIntValue8 = num8.intValue();
            Json json31 = jsonEncoder.getJson();
            Integer numValueOf8 = Integer.valueOf(iIntValue8);
            json31.getSerializersModule();
            encodeMap.put("enable_ai_double", json31.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf8));
        }
        UrlModel urlModel = value.Q4;
        if (urlModel != null) {
            Json json32 = jsonEncoder.getJson();
            json32.getSerializersModule();
            encodeMap.put("ai_double_avatar", json32.encodeToJsonElement(C0E83.LIZLLL, urlModel));
        }
        String str7 = value.R4;
        if (str7 != null) {
            Json json33 = jsonEncoder.getJson();
            json33.getSerializersModule();
            encodeMap.put("comment_input_guide", json33.encodeToJsonElement(StringSerializer.INSTANCE, str7));
        }
        JobInformation jobInformation = value.S4;
        if (jobInformation != null) {
            Json json34 = jsonEncoder.getJson();
            json34.getSerializersModule();
            encodeMap.put("job_information", json34.encodeToJsonElement(JobInformation.Companion.serializer(), jobInformation));
        }
        Integer num9 = value.T4;
        if (num9 != null) {
            int iIntValue9 = num9.intValue();
            Json json35 = jsonEncoder.getJson();
            Integer numValueOf9 = Integer.valueOf(iIntValue9);
            json35.getSerializersModule();
            encodeMap.put("odin_user_type", json35.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf9));
        }
        long[] jArr = value.U4;
        if (jArr != null) {
            Json json36 = jsonEncoder.getJson();
            json36.getSerializersModule();
            encodeMap.put("verification_permission_ids", json36.encodeToJsonElement(LongArraySerializer.INSTANCE, jArr));
        }
        UrlModel urlModel2 = value.V4;
        if (urlModel2 != null) {
            Json json37 = jsonEncoder.getJson();
            json37.getSerializersModule();
            encodeMap.put("photo_fx_img", json37.encodeToJsonElement(C0E83.LIZLLL, urlModel2));
        }
        Integer num10 = value.W4;
        if (num10 != null) {
            int iIntValue10 = num10.intValue();
            Json json38 = jsonEncoder.getJson();
            Integer numValueOf10 = Integer.valueOf(iIntValue10);
            json38.getSerializersModule();
            encodeMap.put("verification_permission_type", json38.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf10));
        }
        String str8 = value.X4;
        if (str8 != null) {
            Json json39 = jsonEncoder.getJson();
            json39.getSerializersModule();
            encodeMap.put("other_nickname", json39.encodeToJsonElement(StringSerializer.INSTANCE, str8));
        }
        String str9 = value.Y4;
        if (str9 != null) {
            Json json40 = jsonEncoder.getJson();
            json40.getSerializersModule();
            encodeMap.put("other_avatar_uri", json40.encodeToJsonElement(StringSerializer.INSTANCE, str9));
        }
        Integer num11 = value.Z4;
        if (num11 != null) {
            int iIntValue11 = num11.intValue();
            Json json41 = jsonEncoder.getJson();
            Integer numValueOf11 = Integer.valueOf(iIntValue11);
            json41.getSerializersModule();
            encodeMap.put("favorite_permission", json41.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf11));
        }
        Integer num12 = value.a5;
        if (num12 != null) {
            int iIntValue12 = num12.intValue();
            Json json42 = jsonEncoder.getJson();
            Integer numValueOf12 = Integer.valueOf(iIntValue12);
            json42.getSerializersModule();
            encodeMap.put("view_history_permission", json42.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf12));
        }
        Integer num13 = value.b5;
        if (num13 != null) {
            int iIntValue13 = num13.intValue();
            Json json43 = jsonEncoder.getJson();
            Integer numValueOf13 = Integer.valueOf(iIntValue13);
            json43.getSerializersModule();
            encodeMap.put("continuation_state", json43.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf13));
        }
        Integer num14 = value.c5;
        if (num14 != null) {
            int iIntValue14 = num14.intValue();
            Json json44 = jsonEncoder.getJson();
            Integer numValueOf14 = Integer.valueOf(iIntValue14);
            json44.getSerializersModule();
            encodeMap.put("friend_recommend_cnt", json44.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf14));
        }
        Boolean bool6 = value.d5;
        if (bool6 != null) {
            boolean zBooleanValue6 = bool6.booleanValue();
            Json json45 = jsonEncoder.getJson();
            Boolean boolValueOf6 = Boolean.valueOf(zBooleanValue6);
            json45.getSerializersModule();
            encodeMap.put("show_empty_profile", json45.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf6));
        }
        String str10 = value.e5;
        if (str10 != null) {
            Json json46 = jsonEncoder.getJson();
            json46.getSerializersModule();
            encodeMap.put("ai_double_ascription_sec_uid", json46.encodeToJsonElement(StringSerializer.INSTANCE, str10));
        }
        String str11 = value.f5;
        if (str11 != null) {
            Json json47 = jsonEncoder.getJson();
            json47.getSerializersModule();
            encodeMap.put("ai_double_sec_uid", json47.encodeToJsonElement(StringSerializer.INSTANCE, str11));
        }
        UserProfileShowStruct userProfileShowStruct = value.g5;
        if (userProfileShowStruct != null) {
            Json json48 = jsonEncoder.getJson();
            json48.getSerializersModule();
            encodeMap.put("profile_show", json48.encodeToJsonElement(UserProfileShowStruct.Companion.serializer(), userProfileShowStruct));
        }
        Long l4 = value.h5;
        if (l4 != null) {
            long jLongValue4 = l4.longValue();
            Json json49 = jsonEncoder.getJson();
            Long lValueOf4 = Long.valueOf(jLongValue4);
            json49.getSerializersModule();
            encodeMap.put("cf_checkin_days", json49.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf4));
        }
        Integer num15 = value.i5;
        if (num15 != null) {
            int iIntValue15 = num15.intValue();
            Json json50 = jsonEncoder.getJson();
            Integer numValueOf15 = Integer.valueOf(iIntValue15);
            json50.getSerializersModule();
            encodeMap.put("close_consecutive_chat", json50.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf15));
        }
        Boolean bool7 = value.j5;
        if (bool7 != null) {
            boolean zBooleanValue7 = bool7.booleanValue();
            Json json51 = jsonEncoder.getJson();
            Boolean boolValueOf7 = Boolean.valueOf(zBooleanValue7);
            json51.getSerializersModule();
            encodeMap.put("is_subscribe_member", json51.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf7));
        }
        String str12 = value.k5;
        if (str12 != null) {
            Json json52 = jsonEncoder.getJson();
            json52.getSerializersModule();
            encodeMap.put("profile_record_params", json52.encodeToJsonElement(StringSerializer.INSTANCE, str12));
        }
        EntShowProfile entShowProfile = value.l5;
        if (entShowProfile != null) {
            Json json53 = jsonEncoder.getJson();
            json53.getSerializersModule();
            encodeMap.put("ent_show_info", json53.encodeToJsonElement(EntShowProfile.Companion.serializer(), entShowProfile));
        }
        String str13 = value.m5;
        if (str13 != null) {
            Json json54 = jsonEncoder.getJson();
            json54.getSerializersModule();
            encodeMap.put("ecom_business_data", json54.encodeToJsonElement(StringSerializer.INSTANCE, str13));
        }
        RawMapStruct rawMapStruct2 = value.n5;
        if (rawMapStruct2 != null) {
            Json json55 = jsonEncoder.getJson();
            json55.getSerializersModule();
            encodeMap.put("dcm_info", json55.encodeToJsonElement(RawMapStruct.Companion.serializer(), rawMapStruct2));
        }
        ProfileOfficialCooperation profileOfficialCooperation = value.o5;
        if (profileOfficialCooperation != null) {
            Json json56 = jsonEncoder.getJson();
            json56.getSerializersModule();
            encodeMap.put("official_cooperation", json56.encodeToJsonElement(ProfileOfficialCooperation.Companion.serializer(), profileOfficialCooperation));
        }
        Integer num16 = value.p5;
        if (num16 != null) {
            int iIntValue16 = num16.intValue();
            Json json57 = jsonEncoder.getJson();
            Integer numValueOf16 = Integer.valueOf(iIntValue16);
            json57.getSerializersModule();
            encodeMap.put("enable_ai_clone", json57.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf16));
        }
        AIProfileInfo aIProfileInfo = value.q5;
        if (aIProfileInfo != null) {
            Json json58 = jsonEncoder.getJson();
            json58.getSerializersModule();
            encodeMap.put("ai_profile_info", json58.encodeToJsonElement(AIProfileInfo.Companion.serializer(), aIProfileInfo));
        }
        Integer num17 = value.r5;
        if (num17 != null) {
            int iIntValue17 = num17.intValue();
            Json json59 = jsonEncoder.getJson();
            Integer numValueOf17 = Integer.valueOf(iIntValue17);
            json59.getSerializersModule();
            encodeMap.put("negative_tag", json59.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf17));
        }
        Integer num18 = value.s5;
        if (num18 != null) {
            int iIntValue18 = num18.intValue();
            Json json60 = jsonEncoder.getJson();
            Integer numValueOf18 = Integer.valueOf(iIntValue18);
            json60.getSerializersModule();
            encodeMap.put("co_allow_list_type", json60.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf18));
        }
        int[] iArr = value.t5;
        if (iArr != null) {
            Json json61 = jsonEncoder.getJson();
            json61.getSerializersModule();
            encodeMap.put("batch_unfollow_relation_desc", json61.encodeToJsonElement(IntArraySerializer.INSTANCE, iArr));
        }
        int[] iArr2 = value.u5;
        if (iArr2 != null) {
            Json json62 = jsonEncoder.getJson();
            json62.getSerializersModule();
            encodeMap.put("batch_unfollow_contain_tabs", json62.encodeToJsonElement(IntArraySerializer.INSTANCE, iArr2));
        }
        AvatarFormatModel avatarFormatModel = value.v5;
        if (avatarFormatModel != null) {
            Json json63 = jsonEncoder.getJson();
            json63.getSerializersModule();
            encodeMap.put("avatar_format", json63.encodeToJsonElement(AvatarFormatModel.Companion.serializer(), avatarFormatModel));
        }
        String str14 = value.w5;
        if (str14 != null) {
            Json json64 = jsonEncoder.getJson();
            json64.getSerializersModule();
            encodeMap.put("avatar_signature", json64.encodeToJsonElement(StringSerializer.INSTANCE, str14));
        }
        List<CreatorUserTag> list4 = value.x5;
        if (list4 != null) {
            Json json65 = jsonEncoder.getJson();
            json65.getSerializersModule();
            encodeMap.put("creator_tag_list", json65.encodeToJsonElement(new ArrayListSerializer(CreatorUserTag.Companion.serializer()), list4));
        }
        Integer num19 = value.y5;
        if (num19 != null) {
            int iIntValue19 = num19.intValue();
            Json json66 = jsonEncoder.getJson();
            Integer numValueOf19 = Integer.valueOf(iIntValue19);
            json66.getSerializersModule();
            encodeMap.put("hide_reflow", json66.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf19));
        }
        Boolean bool8 = value.z5;
        if (bool8 != null) {
            boolean zBooleanValue8 = bool8.booleanValue();
            Json json67 = jsonEncoder.getJson();
            Boolean boolValueOf8 = Boolean.valueOf(zBooleanValue8);
            json67.getSerializersModule();
            encodeMap.put("show_local_rec_logo", json67.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf8));
        }
        Integer num20 = value.A5;
        if (num20 != null) {
            int iIntValue20 = num20.intValue();
            Json json68 = jsonEncoder.getJson();
            Integer numValueOf20 = Integer.valueOf(iIntValue20);
            json68.getSerializersModule();
            encodeMap.put("social_relation_type", json68.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf20));
        }
        Integer num21 = value.B5;
        if (num21 != null) {
            int iIntValue21 = num21.intValue();
            Json json69 = jsonEncoder.getJson();
            Integer numValueOf21 = Integer.valueOf(iIntValue21);
            json69.getSerializersModule();
            encodeMap.put("social_relation_sub_type", json69.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf21));
        }
        Integer num22 = value.C5;
        if (num22 != null) {
            int iIntValue22 = num22.intValue();
            Json json70 = jsonEncoder.getJson();
            Integer numValueOf22 = Integer.valueOf(iIntValue22);
            json70.getSerializersModule();
            encodeMap.put("can_create_group_with_public_ability", json70.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf22));
        }
        String str15 = value.D5;
        if (str15 != null) {
            Json json71 = jsonEncoder.getJson();
            json71.getSerializersModule();
            encodeMap.put("ecom_im_schema", json71.encodeToJsonElement(StringSerializer.INSTANCE, str15));
        }
        Integer num23 = value.E5;
        if (num23 != null) {
            int iIntValue23 = num23.intValue();
            Json json72 = jsonEncoder.getJson();
            Integer numValueOf23 = Integer.valueOf(iIntValue23);
            json72.getSerializersModule();
            encodeMap.put("local_ads_user_identity", json72.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf23));
        }
        ProfileRankLabel profileRankLabel = value.F5;
        if (profileRankLabel != null) {
            Json json73 = jsonEncoder.getJson();
            json73.getSerializersModule();
            encodeMap.put("profile_rank_label", json73.encodeToJsonElement(ProfileRankLabel.Companion.serializer(), profileRankLabel));
        }
        Integer num24 = value.G5;
        if (num24 != null) {
            int iIntValue24 = num24.intValue();
            Json json74 = jsonEncoder.getJson();
            Integer numValueOf24 = Integer.valueOf(iIntValue24);
            json74.getSerializersModule();
            encodeMap.put("ai_cmt_exposure", json74.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf24));
        }
        ExpandCardInfo expandCardInfo = value.H5;
        if (expandCardInfo != null) {
            Json json75 = jsonEncoder.getJson();
            json75.getSerializersModule();
            encodeMap.put("card_entries_info_v3", json75.encodeToJsonElement(ExpandCardInfo.Companion.serializer(), expandCardInfo));
        }
        ComponentNormative componentNormative = value.I5;
        if (componentNormative != null) {
            Json json76 = jsonEncoder.getJson();
            json76.getSerializersModule();
            encodeMap.put("component_normative", json76.encodeToJsonElement(ComponentNormative.Companion.serializer(), componentNormative));
        }
        Integer num25 = value.J5;
        if (num25 != null) {
            int iIntValue25 = num25.intValue();
            Json json77 = jsonEncoder.getJson();
            Integer numValueOf25 = Integer.valueOf(iIntValue25);
            json77.getSerializersModule();
            encodeMap.put("personal_page_detail_bottom_bar_post_diagnosis_style", json77.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf25));
        }
        ProfileRemind profileRemind = value.K5;
        if (profileRemind != null) {
            Json json78 = jsonEncoder.getJson();
            json78.getSerializersModule();
            encodeMap.put("profile_remind", json78.encodeToJsonElement(ProfileRemind.Companion.serializer(), profileRemind));
        }
        ServiceComponentToolBar serviceComponentToolBar = value.L5;
        if (serviceComponentToolBar != null) {
            Json json79 = jsonEncoder.getJson();
            json79.getSerializersModule();
            encodeMap.put("service_component_tool_bar", json79.encodeToJsonElement(ServiceComponentToolBar.Companion.serializer(), serviceComponentToolBar));
        }
        Integer num26 = value.M5;
        if (num26 != null) {
            int iIntValue26 = num26.intValue();
            Json json80 = jsonEncoder.getJson();
            Integer numValueOf26 = Integer.valueOf(iIntValue26);
            json80.getSerializersModule();
            encodeMap.put("reach_module_label_order", json80.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf26));
        }
        Integer num27 = value.N5;
        if (num27 != null) {
            int iIntValue27 = num27.intValue();
            Json json81 = jsonEncoder.getJson();
            Integer numValueOf27 = Integer.valueOf(iIntValue27);
            json81.getSerializersModule();
            encodeMap.put("enable_comment_protection_mode", json81.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf27));
        }
        MateRelationStructV2 mateRelationStructV2 = value.O5;
        if (mateRelationStructV2 != null) {
            Json json82 = jsonEncoder.getJson();
            json82.getSerializersModule();
            encodeMap.put("mate_relation", json82.encodeToJsonElement(MateRelationStructV2.Companion.serializer(), mateRelationStructV2));
        }
        Integer num28 = value.P5;
        if (num28 != null) {
            int iIntValue28 = num28.intValue();
            Json json83 = jsonEncoder.getJson();
            Integer numValueOf28 = Integer.valueOf(iIntValue28);
            json83.getSerializersModule();
            encodeMap.put("familiar_confidence", json83.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf28));
        }
        Boolean bool9 = value.Q5;
        if (bool9 != null) {
            boolean zBooleanValue9 = bool9.booleanValue();
            Json json84 = jsonEncoder.getJson();
            Boolean boolValueOf9 = Boolean.valueOf(zBooleanValue9);
            json84.getSerializersModule();
            encodeMap.put("story_tab_empty", json84.encodeToJsonElement(BooleanSerializer.INSTANCE, boolValueOf9));
        }
        Integer num29 = value.R5;
        if (num29 != null) {
            int iIntValue29 = num29.intValue();
            Json json85 = jsonEncoder.getJson();
            Integer numValueOf29 = Integer.valueOf(iIntValue29);
            json85.getSerializersModule();
            encodeMap.put("story_tab_hint", json85.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf29));
        }
        Integer num30 = value.S5;
        if (num30 != null) {
            int iIntValue30 = num30.intValue();
            Json json86 = jsonEncoder.getJson();
            Integer numValueOf30 = Integer.valueOf(iIntValue30);
            json86.getSerializersModule();
            encodeMap.put("ai_single_chat", json86.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf30));
        }
        Integer num31 = value.T5;
        if (num31 != null) {
            int iIntValue31 = num31.intValue();
            Json json87 = jsonEncoder.getJson();
            Integer numValueOf31 = Integer.valueOf(iIntValue31);
            json87.getSerializersModule();
            encodeMap.put("select_data_centor_permission", json87.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf31));
        }
        Integer num32 = value.U5;
        if (num32 != null) {
            int iIntValue32 = num32.intValue();
            Json json88 = jsonEncoder.getJson();
            Integer numValueOf32 = Integer.valueOf(iIntValue32);
            json88.getSerializersModule();
            encodeMap.put("im_activeness", json88.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf32));
        }
        Integer num33 = value.V5;
        if (num33 != null) {
            int iIntValue33 = num33.intValue();
            Json json89 = jsonEncoder.getJson();
            Integer numValueOf33 = Integer.valueOf(iIntValue33);
            json89.getSerializersModule();
            encodeMap.put("repined_count_strategy", json89.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf33));
        }
        Integer num34 = value.W5;
        if (num34 != null) {
            int iIntValue34 = num34.intValue();
            Json json90 = jsonEncoder.getJson();
            Integer numValueOf34 = Integer.valueOf(iIntValue34);
            json90.getSerializersModule();
            encodeMap.put("negative_social_user_type", json90.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf34));
        }
        CooperationShowForC cooperationShowForC = value.X5;
        if (cooperationShowForC != null) {
            Json json91 = jsonEncoder.getJson();
            json91.getSerializersModule();
            encodeMap.put("cooperation_show_for_c", json91.encodeToJsonElement(CooperationShowForC.Companion.serializer(), cooperationShowForC));
        }
        Integer num35 = value.Y5;
        if (num35 != null) {
            int iIntValue35 = num35.intValue();
            Json json92 = jsonEncoder.getJson();
            Integer numValueOf35 = Integer.valueOf(iIntValue35);
            json92.getSerializersModule();
            encodeMap.put("private_combine", json92.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf35));
        }
        Integer num36 = value.Z5;
        if (num36 != null) {
            int iIntValue36 = num36.intValue();
            Json json93 = jsonEncoder.getJson();
            Integer numValueOf36 = Integer.valueOf(iIntValue36);
            json93.getSerializersModule();
            encodeMap.put("publish_tips_move_up", json93.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf36));
        }
        Integer num37 = value.a6;
        if (num37 != null) {
            int iIntValue37 = num37.intValue();
            Json json94 = jsonEncoder.getJson();
            Integer numValueOf37 = Integer.valueOf(iIntValue37);
            json94.getSerializersModule();
            encodeMap.put("need_private_aweme_count", json94.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf37));
        }
        Long l5 = value.b6;
        if (l5 != null) {
            long jLongValue5 = l5.longValue();
            Json json95 = jsonEncoder.getJson();
            Long lValueOf5 = Long.valueOf(jLongValue5);
            json95.getSerializersModule();
            encodeMap.put("mate_count", json95.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf5));
        }
        Im2PigeonInfo im2PigeonInfo = value.c6;
        if (im2PigeonInfo != null) {
            Json json96 = jsonEncoder.getJson();
            json96.getSerializersModule();
            encodeMap.put("im_to_pigeon_info", json96.encodeToJsonElement(Im2PigeonInfo.Companion.serializer(), im2PigeonInfo));
        }
        Long l6 = value.d6;
        if (l6 != null) {
            long jLongValue6 = l6.longValue();
            Json json97 = jsonEncoder.getJson();
            Long lValueOf6 = Long.valueOf(jLongValue6);
            json97.getSerializersModule();
            encodeMap.put("show_mate_list_entry", json97.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf6));
        }
        Long l7 = value.e6;
        if (l7 != null) {
            long jLongValue7 = l7.longValue();
            Json json98 = jsonEncoder.getJson();
            Long lValueOf7 = Long.valueOf(jLongValue7);
            json98.getSerializersModule();
            encodeMap.put("relation_tab_order_enum", json98.encodeToJsonElement(LongSerializer.INSTANCE, lValueOf7));
        }
        String str16 = value.f6;
        if (str16 != null) {
            Json json99 = jsonEncoder.getJson();
            json99.getSerializersModule();
            encodeMap.put("follower_count_str", json99.encodeToJsonElement(StringSerializer.INSTANCE, str16));
        }
        String str17 = value.g6;
        if (str17 != null) {
            Json json100 = jsonEncoder.getJson();
            json100.getSerializersModule();
            encodeMap.put("mplatform_followers_count_str", json100.encodeToJsonElement(StringSerializer.INSTANCE, str17));
        }
        Integer num38 = value.h6;
        if (num38 != null) {
            int iIntValue38 = num38.intValue();
            Json json101 = jsonEncoder.getJson();
            Integer numValueOf38 = Integer.valueOf(iIntValue38);
            json101.getSerializersModule();
            encodeMap.put("hide_total_favorited", json101.encodeToJsonElement(IntSerializer.INSTANCE, numValueOf38));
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
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonDecoder jsonDecoder = (JsonDecoder) decoder;
        JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
        Intrinsics.checkNotNull(jsonElementDecodeJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        JsonObject jsonObj = (JsonObject) jsonElementDecodeJsonElement;
        UserStructV2 userStructV2 = new UserStructV2();
        LIZ(jsonDecoder, jsonObj, userStructV2);
        LIZIZ(jsonDecoder, jsonObj, userStructV2);
        LIZJ(jsonDecoder, jsonObj, userStructV2);
        LIZLLL(jsonDecoder, jsonObj, userStructV2);
        LJ(jsonDecoder, jsonObj, userStructV2);
        LJFF(jsonDecoder, jsonObj, userStructV2);
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JsonElement jsonElement = (JsonElement) jsonObj.get((Object) "total_favorited_str");
        if (jsonElement != null && (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (content8 = jsonPrimitive8.getContent()) != null) {
            userStructV2.i6 = content8;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObj.get((Object) "social_real_relation_type");
        if (jsonElement2 != null && (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement2)) != null && (content7 = jsonPrimitive7.getContent()) != null) {
            userStructV2.j6 = Integer.valueOf(Integer.parseInt(content7));
        }
        JsonElement jsonElement3 = (JsonElement) jsonObj.get((Object) "cert_label");
        if (jsonElement3 != null && (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content6 = jsonPrimitive6.getContent()) != null) {
            userStructV2.k6 = content6;
        }
        JsonElement jsonElement4 = (JsonElement) jsonObj.get((Object) "story_subtab_version");
        if (jsonElement4 != null && (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content5 = jsonPrimitive5.getContent()) != null) {
            userStructV2.l6 = Integer.valueOf(Integer.parseInt(content5));
        }
        JsonElement jsonElement5 = (JsonElement) jsonObj.get((Object) "im_to_pigeon_switch");
        if (jsonElement5 != null && (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement5)) != null && (content4 = jsonPrimitive4.getContent()) != null) {
            userStructV2.m6 = Integer.valueOf(Integer.parseInt(content4));
        }
        JsonElement jsonElement6 = (JsonElement) jsonObj.get((Object) "group_ability");
        if (jsonElement6 != null && (jsonElement6 instanceof JsonObject)) {
            Json json = jsonDecoder.getJson();
            json.getSerializersModule();
            userStructV2.n6 = (GroupAbility) json.decodeFromJsonElement(BuiltinSerializersKt.getNullable(GroupAbility.Companion.serializer()), jsonElement6);
        }
        JsonElement jsonElement7 = (JsonElement) jsonObj.get((Object) "is_im_oversea_user");
        if (jsonElement7 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (content3 = jsonPrimitive3.getContent()) != null) {
            userStructV2.o6 = Integer.valueOf(Integer.parseInt(content3));
        }
        JsonElement jsonElement8 = (JsonElement) jsonObj.get((Object) "module_diff_conf");
        if (jsonElement8 != null && (jsonElement8 instanceof JsonObject)) {
            Json json2 = jsonDecoder.getJson();
            json2.getSerializersModule();
            userStructV2.p6 = (ModuleDiffConf) json2.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ModuleDiffConf.Companion.serializer()), jsonElement8);
        }
        JsonElement jsonElement9 = (JsonElement) jsonObj.get((Object) "im_pigeon_user_type");
        if (jsonElement9 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement9)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
            userStructV2.q6 = content2;
        }
        JsonElement jsonElement10 = (JsonElement) jsonObj.get((Object) "component_info");
        if (jsonElement10 != null && (jsonElement10 instanceof JsonObject)) {
            Json json3 = jsonDecoder.getJson();
            json3.getSerializersModule();
            userStructV2.r6 = (UserComponentInfo) json3.decodeFromJsonElement(BuiltinSerializersKt.getNullable(UserComponentInfo.Companion.serializer()), jsonElement10);
        }
        JsonElement jsonElement11 = (JsonElement) jsonObj.get((Object) "nickname_icon");
        if (jsonElement11 != null && (jsonElement11 instanceof JsonObject)) {
            Json json4 = jsonDecoder.getJson();
            json4.getSerializersModule();
            userStructV2.s6 = (UrlModel) json4.decodeFromJsonElement(BuiltinSerializersKt.getNullable(C0E83.LIZLLL), jsonElement11);
        }
        JsonElement jsonElement12 = (JsonElement) jsonObj.get((Object) "new_follower_notice");
        if (jsonElement12 != null && (jsonElement12 instanceof JsonObject)) {
            Json json5 = jsonDecoder.getJson();
            json5.getSerializersModule();
            userStructV2.t6 = (ProfileNewFollowerNotice) json5.decodeFromJsonElement(BuiltinSerializersKt.getNullable(ProfileNewFollowerNotice.Companion.serializer()), jsonElement12);
        }
        JsonElement jsonElement13 = (JsonElement) jsonObj.get((Object) "show_ad_feedback_point");
        if (jsonElement13 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement13)) != null && (content = jsonPrimitive.getContent()) != null) {
            userStructV2.u6 = Integer.valueOf(Integer.parseInt(content));
        }
        return userStructV2;
    }
}
