package X;

import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowPublish;
import com.ss.android.ugc.aweme.services.composer.flow.FlowPublishDSL;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorInstancesShowType;
import com.ss.ugc.aweme.canvas.Canvas;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.Area;
import com.ss.ugc.aweme.creation.base.InteractArea;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.images.Image;
import com.ss.ugc.aweme.images.ImageAlbum;
import com.ss.ugc.aweme.importmodel.Import;
import com.ss.ugc.aweme.importmodel.ImportModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7F, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7F {
    public static final void LIZ(Creation creation, EditComposerCompat editComposer) throws IllegalAccessException, IllegalArgumentException {
        BizDataDsl bizDataDsl;
        PublishComposerDsl publishComposerDsl;
        String cover;
        List<Area> areas;
        Boolean notSaveDraft;
        EditorInstance editorInstance;
        EditorInstance editorInstance2;
        Intrinsics.checkNotNullParameter(editComposer, "editComposer");
        Intrinsics.checkNotNullParameter(creation, "creation");
        InfiniComposerDSL infiniComposerDSL = new InfiniComposerDSL();
        Canvas canvas = editComposer.getCanvas();
        if (canvas != null) {
            infiniComposerDSL.instance(new ALambdaS896S0100000_12(canvas, 887));
        }
        ImageAlbum imageAlbum = editComposer.getImageAlbum();
        if (imageAlbum != null) {
            Iterator<T> it = imageAlbum.getContents().iterator();
            while (it.hasNext()) {
                infiniComposerDSL.instance(new ALambdaS896S0100000_12((Image) it.next(), 889));
            }
        }
        Import r0 = editComposer.getImport();
        if (r0 != null) {
            Iterator<T> it2 = r0.getContents().iterator();
            while (it2.hasNext()) {
                infiniComposerDSL.instance(new ALambdaS896S0100000_12((ImportModel) it2.next(), 891));
            }
        }
        if (editComposer.getImageAlbum() != null) {
            infiniComposerDSL.setShowType(EditorInstancesShowType.INSTANCES_TO_SLIDES);
        } else {
            infiniComposerDSL.setShowType(EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO);
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) infiniComposerDSL.getInstances());
        if ((objFirstOrNull instanceof EditorInstanceDSL) && (editorInstance2 = (EditorInstance) objFirstOrNull) != null) {
            editorInstance2.setStickerConfig(editComposer.getStickerConfig());
        }
        Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) infiniComposerDSL.getInstances());
        if ((objFirstOrNull2 instanceof EditorInstanceDSL) && (editorInstance = (EditorInstance) objFirstOrNull2) != null) {
            editorInstance.setFilterConfig(editComposer.getFilterConfig());
        }
        infiniComposerDSL.setMusic(editComposer.getMusic());
        BizData bizData = creation.getBizData();
        if (bizData instanceof BizDataDsl) {
            bizDataDsl = (BizDataDsl) bizData;
        } else if (bizData != null) {
            BizDataDsl bizDataDsl2 = new BizDataDsl();
            bizDataDsl2.copyFrom(bizData);
            bizDataDsl = bizDataDsl2;
        } else {
            bizDataDsl = new BizDataDsl();
        }
        BizData bizData2 = editComposer.getBizData();
        if (bizData2 != null) {
            bizDataDsl.copyFrom(bizData2);
            creation.setBizData(bizDataDsl);
        }
        EditComposerBasicInfo basicInfo = editComposer.getBasicInfo();
        if (basicInfo != null) {
            bizDataDsl.setCreationId(basicInfo.getCreationId());
            bizDataDsl.setStory(basicInfo.isStory());
        }
        PublishComposer publish = creation.getPublish();
        if (publish instanceof PublishComposerDsl) {
            publishComposerDsl = (PublishComposerDsl) publish;
        } else {
            PublishComposerDsl publishComposerDsl2 = new PublishComposerDsl();
            publishComposerDsl2.copyFrom(publish);
            publishComposerDsl = publishComposerDsl2;
        }
        publishComposerDsl.setText(editComposer.getText());
        EditComposerBasicInfo basicInfo2 = editComposer.getBasicInfo();
        if (basicInfo2 != null) {
            cover = basicInfo2.getCover();
        } else {
            cover = null;
        }
        publishComposerDsl.setCover(cover);
        Permission permission = publishComposerDsl.getPermission();
        if (permission == null) {
            permission = publishComposerDsl.permission(new ALambdaS896S0100000_12(editComposer, 893));
        }
        publishComposerDsl.setPermission(permission);
        creation.setPublish(publishComposerDsl);
        FlowConfig flowConfig = creation.getFlowConfig();
        if (flowConfig == null) {
            flowConfig = new FlowConfigDSL();
        }
        FlowPublish flowPublish = flowConfig.getFlowPublish();
        if (flowPublish == null) {
            flowPublish = new FlowPublishDSL();
        }
        EditComposerBasicInfo basicInfo3 = editComposer.getBasicInfo();
        if (basicInfo3 != null && (notSaveDraft = basicInfo3.getNotSaveDraft()) != null) {
            flowPublish.setEnableDraft(Boolean.valueOf(!notSaveDraft.booleanValue()));
        }
        flowConfig.setFlowPublish(flowPublish);
        creation.setFlowConfig(flowConfig);
        InteractArea interactArea = editComposer.getInteractArea();
        if (interactArea != null && (areas = interactArea.getAreas()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(areas, 10));
            Iterator<T> it3 = areas.iterator();
            while (it3.hasNext()) {
                arrayList.add(C0L7J.LIZJ((Area) it3.next()));
            }
            if (!C410370FwG.LIZ(arrayList)) {
                Callback callback = creation.getCallback();
                if (callback == null) {
                    callback = new Callback();
                }
                creation.setCallback(callback);
                EditCallbackDsl editCallbackDsl = new EditCallbackDsl();
                EditCallback editCallback = callback.getEditCallback();
                editCallbackDsl.onNavTransient(new ALambdaS896S0100000_12(editCallback, 892));
                editCallbackDsl.onIntentTransient(new ALambdaS485S0200000_12(editCallback, (EditCallback) arrayList, (List<? extends InteractStickerStruct>) 310));
                callback.setEditCallback(editCallbackDsl);
            }
        }
        creation.setInfiniEditor(infiniComposerDSL);
        creation.setEditor(null);
    }
}
