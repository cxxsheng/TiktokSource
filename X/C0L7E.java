package X;

import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowPublish;
import com.ss.android.ugc.aweme.services.composer.flow.FlowPublishDSL;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Anchor;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Area;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.services.social.composer.slabs.DualCamera;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Filter;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Image;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Import;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImportModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractArea;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Music;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Permission;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Segment;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.android.ugc.aweme.social.util.ComposerTarget;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.EditorInstancesShowType;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creation.publish.PublishSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7E {
    public static final boolean LIZ(VideoComposer videoComposer, ComposerTarget target) {
        String contentType;
        ArrayList<Image> contents;
        ArrayList<Segment> segments;
        Segment segment;
        Intrinsics.checkNotNullParameter(videoComposer, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Mob mob = videoComposer.getMob();
        if (mob != null) {
            contentType = mob.getContentType();
        } else {
            contentType = null;
        }
        if (Intrinsics.areEqual(contentType, "share")) {
            Canvas canvas = videoComposer.getCanvas();
            if (canvas != null && (segments = canvas.getSegments()) != null && (segment = (Segment) CollectionsKt___CollectionsKt.firstOrNull((List) segments)) != null) {
                segment.getPath();
            }
            return true;
        }
        BizData bizData = videoComposer.getBizData();
        if (bizData != null && bizData.getSocialExpress() == 1) {
            return true;
        }
        Images images = videoComposer.getImages();
        if (images == null || (contents = images.getContents()) == null || contents.size() <= 0) {
            return false;
        }
        C0L7M.LIZ(target, videoComposer.getFrom());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.ss.android.ugc.aweme.services.composer.common.BizDataCompat] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.ss.android.ugc.aweme.services.composer.common.Creation, java.lang.Object] */
    public static final void LIZIZ(Creation creation, VideoComposer videoComposer) throws IllegalAccessException, IllegalArgumentException {
        BizDataDsl bizDataDsl;
        PublishComposerDsl publishComposerDsl;
        LandingStrategy landingStrategy;
        EditorInstanceDSL editorInstanceDSL;
        EditorInstanceDSL editorInstanceDSL2;
        ArrayList<ImportModel> contents;
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(creation, "creation");
        InfiniComposerDSL infiniComposerDSL = new InfiniComposerDSL();
        Canvas canvas = videoComposer.getCanvas();
        if (canvas != null) {
            infiniComposerDSL.instance(new ALambdaS896S0100000_12(canvas, 897));
        }
        Import r0 = videoComposer.getImport();
        if (r0 != null && (contents = r0.getContents()) != null) {
            Iterator<ImportModel> it = contents.iterator();
            while (it.hasNext()) {
                infiniComposerDSL.instance(new ALambdaS896S0100000_12(it.next(), 900));
            }
        }
        if (infiniComposerDSL.getInstances().size() > 1) {
            infiniComposerDSL.setShowType(EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO);
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) infiniComposerDSL.getInstances());
        if ((objFirstOrNull instanceof EditorInstanceDSL) && (editorInstanceDSL2 = (EditorInstanceDSL) objFirstOrNull) != null) {
            editorInstanceDSL2.stickers(new ALambdaS896S0100000_12(videoComposer, 911));
        }
        Filter filter = videoComposer.getFilter();
        if (filter != null) {
            Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) infiniComposerDSL.getInstances());
            if ((objFirstOrNull2 instanceof EditorInstanceDSL) && (editorInstanceDSL = (EditorInstanceDSL) objFirstOrNull2) != null) {
                editorInstanceDSL.filter(new ALambdaS896S0100000_12(filter, 898));
            }
        }
        Music music = videoComposer.getMusic();
        if (music != null) {
            infiniComposerDSL.music(new ALambdaS896S0100000_12(music, 902));
        }
        com.ss.ugc.aweme.creation.BizData bizData = creation.getBizData();
        if (bizData instanceof BizDataDsl) {
            bizDataDsl = (BizDataCompat) bizData;
        } else if (creation.getBizData() != null) {
            BizDataDsl bizDataDsl2 = new BizDataDsl();
            bizDataDsl2.copyFrom(creation.getBizData());
            bizDataDsl = bizDataDsl2;
        } else {
            bizDataDsl = new BizDataDsl();
        }
        BizData bizData2 = videoComposer.getBizData();
        if (bizData2 != null) {
            bizDataDsl.setExternalBizData(bizData2.getExternalBizData());
            bizDataDsl.setSocialExpress(bizData2.getSocialExpress());
            bizDataDsl.setShareFrom(bizData2.getShareFrom());
            bizDataDsl.setRelatedReviewContents(bizData2.getRelatedReviewContents());
            bizDataDsl.setCategoryDa(bizData2.getCategoryDA());
            bizDataDsl.setStorySourceType(bizData2.getStorySourceType());
            bizDataDsl.setExtraUploadFrames(bizData2.getExtraUploadFrames());
            bizDataDsl.setExtraUploadMedia(bizData2.getExtraUploadMedia());
            bizDataDsl.setExtraUploadText(bizData2.getExtraUploadText());
            bizDataDsl.setGroupType(bizData2.getGroupType());
            bizDataDsl.setAwemeType(bizData2.getAwemeType());
            bizDataDsl.setMusicPublishFrom(bizData2.getMusicPublishFrom());
            bizDataDsl.setReactId(bizData2.getReactId());
            bizDataDsl.setScanId(bizData2.getScanId());
            bizDataDsl.setScanTosId(bizData2.getScanTosId());
            bizDataDsl.setScanCrops(bizData2.getScanCrops());
            bizDataDsl.setActivity(bizData2.getActivity());
            bizDataDsl.setCreationId(videoComposer.getCreationId());
            bizDataDsl.setStory(Boolean.valueOf(videoComposer.isStory()));
        }
        Mob mob = videoComposer.getMob();
        if (mob != null) {
            bizDataDsl.setEnterFrom(mob.getEnterFrom());
            bizDataDsl.setEnterMethod(mob.getEnterMethod());
            bizDataDsl.setShootWay(mob.getShootWay());
            bizDataDsl.setShootEnterFrom(mob.getShootEnterFrom());
            bizDataDsl.setShootEnterMethod(mob.getShootEnterMethod());
            bizDataDsl.setContentType(mob.getContentType());
            bizDataDsl.setContentSource(mob.getContentSource());
            bizDataDsl.setOwnVideo(Boolean.valueOf(mob.isOwnVideo()));
            Map<String, String> passThrough = mob.getPassThrough();
            if (passThrough != null) {
                bizDataDsl.getPassThrough().putAll(passThrough);
            }
        }
        creation.setBizData(bizDataDsl);
        UiConfig uiConfig = videoComposer.getUiConfig();
        if (uiConfig != null) {
            FlowConfig flowConfig = creation.getFlowConfig();
            if (flowConfig == null) {
                flowConfig = new FlowConfigDSL();
            }
            flowConfig.setUiConfig(uiConfig);
            FlowPublish flowPublish = flowConfig.getFlowPublish();
            if (flowPublish == null) {
                flowPublish = new FlowPublishDSL();
            }
            flowPublish.setEnableDraft(Boolean.valueOf(true ^ videoComposer.getNotSaveDraft()));
            flowConfig.setFlowPublish(flowPublish);
            creation.setFlowConfig(flowConfig);
        }
        PublishConfig publishConfig = videoComposer.getPublishConfig();
        if (publishConfig != null) {
            PublishComposer publish = creation.getPublish();
            if (publish instanceof PublishComposerDsl) {
                publishComposerDsl = (PublishComposerDsl) publish;
            } else if (publish != null) {
                publishComposerDsl = new PublishComposerDsl();
                publishComposerDsl.copyFrom(publish);
            } else {
                publishComposerDsl = new PublishComposerDsl();
            }
            Text text = publishConfig.getText();
            if (text != null) {
                publishComposerDsl.text(new ALambdaS896S0100000_12(text, 906));
            }
            Anchor anchor = publishConfig.getAnchor();
            if (anchor != null) {
                publishComposerDsl.anchor(new ALambdaS896S0100000_12(anchor, 907));
            }
            Permission permission = publishConfig.getPermission();
            if (permission != null) {
                publishComposerDsl.permission(new ALambdaS896S0100000_12(permission, 908));
            }
            DualCamera dualCamera = publishConfig.getDualCamera();
            if (dualCamera != null) {
                publishComposerDsl.dualCamera(new ALambdaS896S0100000_12(dualCamera, 909));
            }
            if (publish != null) {
                landingStrategy = publish.getLandingStrategy();
            } else {
                landingStrategy = null;
            }
            publishComposerDsl.setLandingStrategy(landingStrategy);
            publishComposerDsl.setCover(videoComposer.getCover());
            if (!videoComposer.getLandingBack()) {
                LandingStrategy landingStrategy2 = publishComposerDsl.getLandingStrategy();
                if (landingStrategy2 == null) {
                    landingStrategy2 = publishComposerDsl.landingStrategy(AFLambdaS365S0000000_12.get$arr$(809));
                }
                publishComposerDsl.setLandingStrategy(landingStrategy2);
            }
            PublishSettings settings = publishComposerDsl.getSettings();
            if (settings == null) {
                settings = publishComposerDsl.publishSetting(new ALambdaS896S0100000_12(videoComposer, 910));
            }
            publishComposerDsl.setSettings(settings);
            creation.setPublish(publishComposerDsl);
        }
        InteractArea interactArea = videoComposer.getInteractArea();
        if (interactArea != null) {
            ArrayList<Area> areas = interactArea.getAreas();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(areas, 10));
            Iterator<Area> it2 = areas.iterator();
            while (it2.hasNext()) {
                arrayList.add(C0L7J.LIZIZ(it2.next()));
            }
            if (!C410370FwG.LIZ(arrayList)) {
                Callback callback = creation.getCallback();
                if (callback == null) {
                    callback = new Callback();
                }
                creation.setCallback(callback);
                EditCallbackDsl editCallbackDsl = new EditCallbackDsl();
                EditCallback editCallback = callback.getEditCallback();
                editCallbackDsl.onNavTransient(new ALambdaS896S0100000_12(editCallback, 901));
                editCallbackDsl.onIntentTransient(new ALambdaS485S0200000_12(editCallback, (EditCallback) arrayList, (List<? extends InteractStickerStruct>) 312));
                callback.setEditCallback(editCallbackDsl);
            }
        }
        creation.setInfiniEditor(infiniComposerDSL);
        creation.setOldEditor(null);
    }
}
