package X;

import cn.everphoto.core.cvinfo.cache.DbAssetCVInfo;
import cn.everphoto.core.cvinfo.logic.recommend.SegmentInfoBean;
import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.AssetCVBean;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.MusicInfo;
import cn.everphoto.model.OptimizeInfo;
import cn.everphoto.model.ReframeBoundingBox;
import cn.everphoto.model.SegmentInfo;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.utils.GsonUtil;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.RollRecoveryEntry;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876370yoq implements InterfaceC1876410you, InterfaceC1876730ypQ {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ = "";
    public final /* synthetic */ C1876420yov LIZLLL;

    @Override // X.InterfaceC1876410you
    public final void release() {
    }

    @Override // X.InterfaceC1876730ypQ
    public final String getLog() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1876730ypQ
    public final int getStatusCode() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1876730ypQ
    public final String getStatusMsg() {
        return this.LIZJ;
    }

    public C1876370yoq(C1876420yov c1876420yov) {
        this.LIZLLL = c1876420yov;
    }

    @Override // X.InterfaceC1876410you
    public final List<EpTemplate> LIZ(C1876490yp2 c1876490yp2, List<? extends Pair<? extends C1876520yp5, ? extends List<AssetCVBean>>> moments) {
        String string;
        String str = "";
        Intrinsics.checkNotNullParameter(moments, "moments");
        C1876420yov c1876420yov = this.LIZLLL;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 1;
        try {
            List<EpTemplate> listLIZIZ = LIZIZ(c1876490yp2, moments);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (listLIZIZ != null) {
                i = 0;
            }
            String strValueOf = String.valueOf(i);
            String strValueOf2 = String.valueOf(jCurrentTimeMillis2);
            if (listLIZIZ != null) {
                string = Integer.valueOf(listLIZIZ.size()).toString();
            } else {
                string = null;
            }
            String str2 = this.LIZ;
            if (str2 != null) {
                str = str2;
            }
            C1876390yos.LIZJ(strValueOf, strValueOf2, string, str, c1876420yov.LIZJ, null);
            return listLIZIZ;
        } catch (Throwable th) {
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            String strValueOf3 = String.valueOf(1);
            String strValueOf4 = String.valueOf(jCurrentTimeMillis3);
            String str3 = this.LIZ;
            if (str3 == null) {
                str3 = "";
            }
            C1876390yos.LIZJ(strValueOf3, strValueOf4, null, str3, c1876420yov.LIZJ, th);
            throw th;
        }
    }

    public final List<EpTemplate> LIZIZ(C1876490yp2 c1876490yp2, List<? extends Pair<? extends C1876520yp5, ? extends List<AssetCVBean>>> moments) {
        long id;
        String nickname;
        UrlModel avatarThumb;
        Music music;
        UrlModel cover;
        String title;
        String description;
        String templateUrl;
        int fragmentCount;
        long usageAmount;
        String extra;
        String sdkVersion;
        int itemType;
        String md5;
        String nleTemplateUrl;
        String[] effectInfo;
        String nleTemplateMd5;
        Video video;
        User author;
        User author2;
        Triple triple;
        VEUtils.VEVideoFileInfo videoFileInfo;
        Intrinsics.checkNotNullParameter(moments, "moments");
        C1876530yp6.LIZ("OneKey", "start net recommend");
        List<AssetCVBean> list = (List) ((Pair) ((ArrayList) moments).get(0)).getSecond();
        InterfaceC1876440yox interfaceC1876440yox = this.LIZLLL.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1876420yov c1876420yov = this.LIZLLL;
        Gson gsonLIZ = GsonUtil.LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (AssetCVBean assetCVBean : list) {
            C1876400yot c1876400yot = new C1876400yot(assetCVBean.getAsset());
            if (c1876420yov.LIZ.LIZJ()) {
                DbAssetCVInfo cvInfo = assetCVBean.getCvInfo();
                Intrinsics.checkNotNullParameter(cvInfo, "cvInfo");
                Map<String, Object> map = c1876400yot.LIZIZ;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                VEMomentsBimResult.MomentTag[] momentTagArr = cvInfo.momentTags;
                if (momentTagArr != null) {
                    ArrayList arrayList2 = new ArrayList(momentTagArr.length);
                    for (VEMomentsBimResult.MomentTag momentTag : momentTagArr) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        linkedHashMap3.put("id", Long.valueOf(momentTag.tagId));
                        linkedHashMap3.put("prob", Float.valueOf(momentTag.confidence));
                        String name = momentTag.name;
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        linkedHashMap3.put("name", name);
                        linkedHashMap3.put("type", Integer.valueOf(momentTag.type));
                        arrayList2.add(linkedHashMap3);
                    }
                    linkedHashMap2.put("tag_infos", arrayList2);
                }
                VEMomentsBimResult.FaceFeature[] faceFeatureArr = cvInfo.faceFeatures;
                if (faceFeatureArr != null) {
                    ArrayList arrayList3 = new ArrayList(faceFeatureArr.length);
                    for (VEMomentsBimResult.FaceFeature faceFeature : faceFeatureArr) {
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.put("boy_prob", Float.valueOf(faceFeature.boyProb));
                        linkedHashMap4.put("age", Float.valueOf(faceFeature.age));
                        linkedHashMap4.put("real_prob", Float.valueOf(faceFeature.realFaceProb));
                        VEMomentsBimResult.Bbox bbox = faceFeature.bbox;
                        Intrinsics.checkNotNullExpressionValue(bbox, "bbox");
                        linkedHashMap4.put("rect", bbox);
                        VEMomentsBimResult.Rect rect = faceFeature.rect;
                        Intrinsics.checkNotNullExpressionValue(rect, "rect");
                        linkedHashMap4.put("norm_rect", rect);
                        linkedHashMap4.put("face_id", Long.valueOf(faceFeature.faceId));
                        linkedHashMap4.put("yaw", Float.valueOf(faceFeature.yaw));
                        linkedHashMap4.put("pitch", Float.valueOf(faceFeature.pitch));
                        linkedHashMap4.put(RollRecoveryEntry.TYPE, Float.valueOf(faceFeature.roll));
                        linkedHashMap4.put("quality", Float.valueOf(faceFeature.quality));
                        linkedHashMap4.put("happy_score", Float.valueOf(faceFeature.happyScore));
                        arrayList3.add(linkedHashMap4);
                    }
                    linkedHashMap2.put("face_infos", arrayList3);
                }
                VEMomentsBimResult.ScoreInfo[] scoreInfoArr = cvInfo.scoreInfos;
                if (scoreInfoArr != null) {
                    ArrayList arrayList4 = new ArrayList(scoreInfoArr.length);
                    for (VEMomentsBimResult.ScoreInfo scoreInfo : scoreInfoArr) {
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                        linkedHashMap5.put("timestamp", Long.valueOf((long) scoreInfo.frameTimestamp));
                        linkedHashMap5.put("score", Float.valueOf(scoreInfo.score));
                        linkedHashMap5.put("face_score", Float.valueOf(scoreInfo.faceScore));
                        linkedHashMap5.put("quality_score", Float.valueOf(scoreInfo.qualityScore));
                        linkedHashMap5.put("sharpness_score", Float.valueOf(scoreInfo.sharpnessScore));
                        linkedHashMap5.put("meaningless_score", Float.valueOf(scoreInfo.meaninglessScore));
                        linkedHashMap5.put("portrait_score", Float.valueOf(scoreInfo.portraitScore));
                        arrayList4.add(linkedHashMap5);
                    }
                    linkedHashMap2.put("score_infos", arrayList4);
                }
                map.put("content_info", linkedHashMap2);
            }
            Map<String, Object> map2 = c1876400yot.LIZIZ;
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            if (c1876400yot.LIZ.isVideo() && (videoFileInfo = VEUtils.getVideoFileInfo(c1876400yot.LIZ.getResourcePath())) != null) {
                triple = new Triple(Integer.valueOf(videoFileInfo.rotation), Integer.valueOf(videoFileInfo.height), Integer.valueOf(videoFileInfo.width));
            } else {
                triple = null;
            }
            if (triple == null) {
                triple = new Triple(Integer.valueOf(c1876400yot.LIZ.getOrientation()), Integer.valueOf(c1876400yot.LIZ.getHeight()), Integer.valueOf(c1876400yot.LIZ.getWidth()));
            }
            int iIntValue = ((Number) triple.getFirst()).intValue();
            int iIntValue2 = ((Number) triple.getSecond()).intValue();
            int iIntValue3 = ((Number) triple.getThird()).intValue();
            if (iIntValue != 90 && iIntValue != 270) {
                linkedHashMap6.put("width", Integer.valueOf(iIntValue3));
                linkedHashMap6.put("height", Integer.valueOf(iIntValue2));
            } else {
                linkedHashMap6.put("width", Integer.valueOf(iIntValue2));
                linkedHashMap6.put("height", Integer.valueOf(iIntValue3));
            }
            linkedHashMap6.put("duration", Integer.valueOf(c1876400yot.LIZ.getVideoDuration()));
            linkedHashMap6.put("shot_time", Long.valueOf(c1876400yot.LIZ.getTakenTime()));
            linkedHashMap6.put("create_time", Long.valueOf(c1876400yot.LIZ.getCreationTime()));
            map2.put("meta_info", linkedHashMap6);
            arrayList.add(c1876400yot.LIZIZ);
        }
        linkedHashMap.put("material_info_list", GsonProtectorUtils.toJson(gsonLIZ, arrayList));
        MusicInfo musicInfo = c1876490yp2.LIZ;
        if (musicInfo != null) {
            String json = GsonProtectorUtils.toJson(GsonUtil.LIZ(), musicInfo);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            linkedHashMap.put("music_info", json);
        }
        linkedHashMap.put("template_source", "2");
        linkedHashMap.put("cut_same_sdk_version", c1876420yov.LIZ.LIZIZ());
        linkedHashMap.put("city_code", c1876420yov.LIZ.LJIIL());
        c1876420yov.LIZ.getEffectSDKVersion();
        linkedHashMap.put("effect_sdk_version", BuildConfig.VERSION_NAME);
        linkedHashMap.put("origin", c1876420yov.LIZJ);
        linkedHashMap.put("feature_bits", c1876420yov.LIZ.cutSameFeatureBits());
        JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), interfaceC1876440yox.LJII(linkedHashMap), JsonObject.class);
        try {
            this.LIZ = jsonObject.getAsJsonObject("log_pb").get("impr_id").getAsString();
            this.LIZIZ = jsonObject.get("status_code").getAsInt();
            String asString = jsonObject.get("status_msg").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            this.LIZJ = asString;
        } catch (Exception unused) {
        }
        if (this.LIZIZ != 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        JsonElement jsonElement = jsonObject.get("template_list");
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList5.add(((AssetCVBean) it.next()).getAsset());
            }
            Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), jsonElement, (Class<Object>) C1378010lr2[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            C1378010lr2[] templateBeans = (C1378010lr2[]) objFromJson;
            String str = this.LIZ;
            Intrinsics.checkNotNullParameter(templateBeans, "templateBeans");
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                Asset asset = (Asset) it2.next();
                String localId = asset.getLocalId();
                Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
                linkedHashMap7.put(localId, asset);
            }
            ArrayList arrayList6 = new ArrayList(templateBeans.length);
            for (C1378010lr2 templateBean : templateBeans) {
                Intrinsics.checkNotNullParameter(templateBean, "templateBean");
                C1876530yp6.LIZ("MomentSDK", "Optimization Template Data");
                long templateId = templateBean.LIZ().getTemplateId();
                int type = templateBean.LIZ().getType();
                TemplateResponseItem cutSameInfo = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo != null) {
                    id = cutSameInfo.getId();
                } else {
                    id = -1;
                }
                User user = new User();
                TemplateResponseItem cutSameInfo2 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo2 != null && (author2 = cutSameInfo2.getAuthor()) != null) {
                    nickname = author2.getNickname();
                } else {
                    nickname = null;
                }
                user.setNickname(nickname);
                TemplateResponseItem cutSameInfo3 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo3 != null && (author = cutSameInfo3.getAuthor()) != null) {
                    avatarThumb = author.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                user.setAvatarThumb(avatarThumb);
                TemplateResponseItem cutSameInfo4 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo4 != null) {
                    music = cutSameInfo4.getMusic();
                } else {
                    music = null;
                }
                Video video2 = new Video();
                TemplateResponseItem cutSameInfo5 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo5 != null && (video = cutSameInfo5.getVideo()) != null) {
                    cover = video.getCover();
                } else {
                    cover = null;
                }
                video2.setCover(cover);
                TemplateResponseItem cutSameInfo6 = templateBean.LIZ().getCutSameInfo();
                String str2 = "not_set";
                if (cutSameInfo6 == null || (title = cutSameInfo6.getTitle()) == null) {
                    title = "not_set";
                }
                TemplateResponseItem cutSameInfo7 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo7 == null || (description = cutSameInfo7.getDescription()) == null) {
                    description = "not_set";
                }
                TemplateResponseItem cutSameInfo8 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo8 == null || (templateUrl = cutSameInfo8.getTemplateUrl()) == null) {
                    templateUrl = "not_set";
                }
                TemplateResponseItem cutSameInfo9 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo9 != null) {
                    fragmentCount = cutSameInfo9.getFragmentCount();
                } else {
                    fragmentCount = 0;
                }
                TemplateResponseItem cutSameInfo10 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo10 != null) {
                    usageAmount = cutSameInfo10.getUsageAmount();
                } else {
                    usageAmount = 0;
                }
                TemplateResponseItem cutSameInfo11 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo11 == null || (extra = cutSameInfo11.getExtra()) == null) {
                    extra = "not_set";
                }
                TemplateResponseItem cutSameInfo12 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo12 == null || (sdkVersion = cutSameInfo12.getSdkVersion()) == null) {
                    sdkVersion = "not_set";
                }
                TemplateResponseItem cutSameInfo13 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo13 != null) {
                    itemType = cutSameInfo13.getItemType();
                } else {
                    itemType = -1;
                }
                TemplateResponseItem cutSameInfo14 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo14 == null || (md5 = cutSameInfo14.getMd5()) == null) {
                    md5 = "not_set";
                }
                TemplateResponseItem cutSameInfo15 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo15 == null || (nleTemplateUrl = cutSameInfo15.getNleTemplateUrl()) == null) {
                    nleTemplateUrl = "not_set";
                }
                TemplateResponseItem cutSameInfo16 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo16 != null && (nleTemplateMd5 = cutSameInfo16.getNleTemplateMd5()) != null) {
                    str2 = nleTemplateMd5;
                }
                TemplateResponseItem cutSameInfo17 = templateBean.LIZ().getCutSameInfo();
                if (cutSameInfo17 != null) {
                    effectInfo = cutSameInfo17.getEffectInfo();
                } else {
                    effectInfo = null;
                }
                MergedTemplateItem mergedTemplateItem = new MergedTemplateItem(templateId, type, new TemplateResponseItem(id, user, music, video2, title, description, templateUrl, fragmentCount, usageAmount, extra, false, sdkVersion, itemType, md5, null, null, nleTemplateUrl, str2, 0, effectInfo), null, null);
                List<SegmentInfoBean> listLIZLLL = templateBean.LIZLLL();
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                for (SegmentInfoBean segmentInfoBean : listLIZLLL) {
                    Object obj = linkedHashMap7.get(segmentInfoBean.getMaterialId());
                    Intrinsics.checkNotNull(obj);
                    Asset asset2 = (Asset) obj;
                    float startTime = segmentInfoBean.getStartTime();
                    float endTime = segmentInfoBean.getEndTime();
                    String fragmentId = segmentInfoBean.getFragmentId();
                    ReframeBoundingBox clip = segmentInfoBean.getClip();
                    if (clip == null) {
                        clip = new ReframeBoundingBox(0.5f, 0.5f, 1.0f, 1.0f, 0.0f);
                    }
                    arrayList7.add(new SegmentInfo(asset2, new OptimizeInfo(startTime, endTime, fragmentId, clip)));
                }
                arrayList6.add(new EpTemplate(mergedTemplateItem, arrayList7, templateBean.LIZJ(), templateBean.LIZIZ(), str, null));
            }
            return arrayList6;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
