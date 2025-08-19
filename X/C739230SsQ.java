package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingDataSource;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739230SsQ extends LogicComponent<InterfaceC739240SsR> implements InterfaceC739240SsR, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final boolean checkCanApply() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final boolean checkCanFetch() {
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    public final PublishData s0() {
        return ((PublishPageParams) this.c.getValue(this, d[0])).a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C739230SsQ.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public final void t0() {
        PublishData publishDataS0 = s0();
        if (publishDataS0 instanceof EditModelPublishData) {
            ((EditModelPublishData) publishDataS0).getEditModel();
            return;
        }
        if (publishDataS0 instanceof CreationDataPublishData) {
            CreationData creationData = ((CreationDataPublishData) publishDataS0).getCreationData();
            InteractStickerData interactStickerData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getStickerData().getInteractStickerData();
            ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getStickerData().setInteractStickerData(interactStickerData);
            if (interactStickerData != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(interactStickerData.getPluginStickerStructs());
                ArrayList arrayList = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((InteractStickerStruct) next).getType() != 24) {
                        arrayList.add(next);
                    }
                }
                interactStickerData.setPluginStickerStructs(copyOnWriteArrayList);
            }
            if (creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct() != null) {
                creationData.getEditorData().getProjectStickerData().setFlashMobStickerStruct(null);
            }
            s0().getMobData().getEditReportModel().setFlashMobStruct(null);
            C0SJ5.LIZIZ(creationData, C0SJ5.LIZ(creationData));
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingAllData(MaterialBindingResponse materialBindingResponse) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingAllData(this, materialBindingResponse);
    }

    public C739230SsQ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "PublishFlashMobComponent";
        this.c = C680170QfM.LIZ(diContainer, PublishPageParams.class);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingEffectApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, Effect effect) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingEffectApply(this, str, str2, num, list, effect);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingMusicApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, Music music) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingMusicApply(this, str, str2, num, list, music);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingMvApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, MvModel mvModel) {
        IMaterialBindingDataConsumer.DefaultImpls.onBindingMvApply(this, str, str2, num, list, mvModel);
    }

    @Override // com.ss.android.ugc.aweme.services.binding.IMaterialBindingDataConsumer
    public final void onBindingQuickFlashApply(String str, String str2, Integer num, List<MaterialBindingDataSource> list, InteractStickerStruct interactStickerStruct) {
        FlashMobInfoStruct flashMobInfoStruct;
        String str3;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && (str3 = flashMobInfoStruct.text) != null && str3.length() != 0) {
            PublishData publishDataS0 = s0();
            if (publishDataS0 instanceof EditModelPublishData) {
                ((EditModelPublishData) publishDataS0).getEditModel();
                return;
            }
            if (publishDataS0 instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishDataS0).getCreationData();
                t0();
                if (interactStickerStruct != null) {
                    interactStickerStruct.setTrackList(FlashMobUtils.LIZ.getDefaultTracts());
                    creationData.getEditorData().getProjectStickerData().setFlashMobStickerStruct(interactStickerStruct);
                    s0().getMobData().getEditReportModel().setFlashMobStruct(interactStickerStruct);
                    C0SJ5.LIZIZ(creationData, C0SJ5.LIZ(creationData));
                }
                ToolsLogUtil.d(C418520GMl.LIZIZ, "[PublishFlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, 新增/更新贴纸");
                return;
            }
            throw new IllegalStateException();
        }
        t0();
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[PublishFlashMobStickerComponent.kt onBindingQuickFlashApply] flash bind, text is null, 删除贴纸");
    }
}
