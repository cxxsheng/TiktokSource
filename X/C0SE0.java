package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniStickerCompileHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.StickerContainerServiceImpl;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SE0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SE0 {
    public final ObjectContainer LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final InterfaceC730710Seg LIZ() {
        return (InterfaceC730710Seg) this.LIZLLL.getValue();
    }

    public final void LIZLLL(List<? extends InterfaceC741680SwN> srcWorkPacks) {
        Intrinsics.checkNotNullParameter(srcWorkPacks, "srcWorkPacks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (InterfaceC741680SwN interfaceC741680SwN : srcWorkPacks) {
            InfiniStickerCompileHelper infiniStickerCompileHelper = InfiniStickerCompileHelper.LIZ;
            InterfaceC730710Seg interfaceC730710SegLIZ = LIZ();
            CreationData creationData = (CreationData) this.LJ.getValue();
            Pair<Integer, Integer> pair = this.LIZIZ;
            infiniStickerCompileHelper.getClass();
            InfiniStickerCompileHelper.LIZJ(interfaceC741680SwN, interfaceC730710SegLIZ, creationData, pair);
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c743850Szs.LJIILIIL("InfiniStickerCompileTask", "runSaveLocal", StringBuilderCache.release(sb));
    }

    public final void LIZJ(InterfaceC756950Tfu infiniProject) {
        InteractStickerStruct liveTagStruct;
        LiveShareInfoStruct liveShareInfoStruct;
        String str;
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL;
        BaseStickerParams baseStickerParamsLJIJI;
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        InterfaceC722080SDz interactCompileApi = LIZ().hf0().getInteractCompileApi();
        if (interactCompileApi != null) {
            interactCompileApi.yN();
        }
        infiniProject.getData().getProjectStickerData().setPreviewSize(this.LIZIZ);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview size first = ");
        sb.append(this.LIZIZ.getFirst().intValue());
        sb.append(", second = ");
        sb.append(this.LIZIZ.getSecond().intValue());
        c743850Szs.LJIILIIL("InfiniStickerCompileTask", "runNextStep", StringBuilderCache.release(sb));
        InfiniStickerCompileHelper infiniStickerCompileHelper = InfiniStickerCompileHelper.LIZ;
        InterfaceC730710Seg interfaceC730710SegLIZ = LIZ();
        InfiniProjectStickerData projectStickerData = infiniProject.getData().getProjectStickerData();
        infiniStickerCompileHelper.getClass();
        InfiniStickerCompileHelper.LIZIZ(interfaceC730710SegLIZ, projectStickerData);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(infiniProject.LJJIJLIJ());
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InfiniStickerCompileHelper infiniStickerCompileHelper2 = InfiniStickerCompileHelper.LIZ;
                InterfaceC730710Seg interfaceC730710SegLIZ2 = LIZ();
                CreationData creationData = (CreationData) this.LJ.getValue();
                Pair<Integer, Integer> pair = this.LIZIZ;
                infiniStickerCompileHelper2.getClass();
                InfiniStickerCompileHelper.LIZJ((InterfaceC741680SwN) next, interfaceC730710SegLIZ2, creationData, pair);
                i = i2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.nex.InfiniStickerCompileTask", "runNextStep", "java/lang/Exception", ProfileManager.VERSION);
            C743850Szs.LIZJ.LJI("InfiniStickerCompileTask", e);
        }
        if (!this.LIZJ && (liveTagStruct = infiniProject.getData().getProjectStickerData().getLiveTagStruct()) != null && (liveShareInfoStruct = liveTagStruct.liveShareInfo) != null && (str = liveShareInfoStruct.uuid) != null && (baseStickerParamsLJIJI = (iNLEStickerEditorRuntimeLJIILJJIL = infiniProject.LJJIJLIJ().get(0).getEditor().LJIILJJIL()).LJIJI(str)) != null) {
            baseStickerParamsLJIJI.setAlpha(0.0f);
            iNLEStickerEditorRuntimeLJIILJJIL.j5(baseStickerParamsLJIJI);
        }
    }

    public final void LIZIZ(InterfaceC756950Tfu infiniProject) {
        List<InterfaceC733950Sju> listAM;
        InteractStickerData interactStickerDataG00;
        Object next;
        StickerItemModel stickerItemModelLIZJ;
        String str;
        StickerContainerServiceImpl stickerContainerServiceImpl;
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC722080SDz interactCompileApi = LIZ().hf0().getInteractCompileApi();
        if (interactCompileApi != null) {
            interactCompileApi.yN();
        }
        infiniProject.getData().getProjectStickerData().setPreviewSize(this.LIZIZ);
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preview size first = ");
        sb.append(this.LIZIZ.getFirst().intValue());
        sb.append(", second = ");
        sb.append(this.LIZIZ.getSecond().intValue());
        c743850Szs.LJIILIIL("InfiniStickerCompileTask", "runNextStep", StringBuilderCache.release(sb));
        InfiniStickerCompileHelper infiniStickerCompileHelper = InfiniStickerCompileHelper.LIZ;
        InterfaceC730710Seg interfaceC730710SegLIZ = LIZ();
        InfiniProjectStickerData projectStickerData = infiniProject.getData().getProjectStickerData();
        infiniStickerCompileHelper.getClass();
        InfiniStickerCompileHelper.LIZIZ(interfaceC730710SegLIZ, projectStickerData);
        int i = 0;
        for (Object obj : infiniProject.LJJIJLIJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC741680SwN pack = (InterfaceC741680SwN) obj;
            InfiniStickerCompileHelper infiniStickerCompileHelper2 = InfiniStickerCompileHelper.LIZ;
            InterfaceC730710Seg editStickerApiV2 = LIZ();
            CreationData creationData = (CreationData) this.LJ.getValue();
            Pair<Integer, Integer> previewSize = this.LIZIZ;
            infiniStickerCompileHelper2.getClass();
            Intrinsics.checkNotNullParameter(pack, "pack");
            Intrinsics.checkNotNullParameter(editStickerApiV2, "editStickerApiV2");
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            Intrinsics.checkNotNullParameter(previewSize, "previewSize");
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            InterfaceC732660Shp editStickerServiceApi = editStickerApiV2.hf0().getEditStickerServiceApi();
            if (editStickerServiceApi != null && (listAM = editStickerServiceApi.AM()) != null) {
                Iterator<T> it = listAM.iterator();
                while (true) {
                    interactStickerDataG00 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        InterfaceC733950Sju interfaceC733950Sju = (InterfaceC733950Sju) next;
                        if ((interfaceC733950Sju instanceof StickerContainerServiceImpl) && (stickerContainerServiceImpl = (StickerContainerServiceImpl) interfaceC733950Sju) != null) {
                            str = stickerContainerServiceImpl.LIZIZ;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, pack.getData().getUuid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                InterfaceC733950Sju interfaceC733950Sju2 = (InterfaceC733950Sju) next;
                if (interfaceC733950Sju2 != null) {
                    List<BaseSticker> listLJLLI = interfaceC733950Sju2.LJLLI();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listLJLLI) {
                        BaseSticker baseSticker = (BaseSticker) obj2;
                        if (!(baseSticker instanceof C733480Sj9) || !C732820Si5.LJ((C733480Sj9) baseSticker)) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (C737090Soy.LIZ((BaseSticker) next2)) {
                            arrayList3.add(next2);
                        }
                    }
                    previewSize.getFirst().intValue();
                    previewSize.getSecond().intValue();
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        BaseSticker baseSticker2 = (BaseSticker) it3.next();
                        if (InfiniPackDataReviewerExtKt.LJJIJIL(pack.getData()) || C760580Tll.LJIIJ(pack) || InfiniPackDataReviewerExtKt.LJJIJLIJ(pack.getData())) {
                            PreviewRenderInfo previewInfo = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo();
                            previewInfo.getCanvasWidthOnSurface();
                            previewInfo.getCanvasHeightOnSurface();
                        }
                        C0SE1 c0se1LIZ = C735480SmN.LIZ(baseSticker2);
                        if (c0se1LIZ != null && (stickerItemModelLIZJ = c0se1LIZ.LIZJ(baseSticker2.LJJJIL())) != null) {
                            arrayList.add(stickerItemModelLIZJ);
                            map.put(stickerItemModelLIZJ, baseSticker2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        InfoStickerModel infoStickerModel = pack.getData().getStickerData().getInfoStickerModel();
                        if (infoStickerModel == null) {
                            infoStickerModel = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(creationData.getEditContextModel().getCreationId(), DraftResourceType.ROOT));
                        }
                        pack.getData().getStickerData().setInfoStickerModel(infoStickerModel);
                        List<StickerItemModel> list = infoStickerModel.stickers;
                        if (list != null) {
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : list) {
                                if (((StickerItemModel) obj3).isSubtitle()) {
                                    arrayList4.add(obj3);
                                }
                            }
                            Iterator it4 = arrayList4.iterator();
                            while (it4.hasNext()) {
                                Object next3 = it4.next();
                                Intrinsics.checkNotNull(next3);
                                arrayList.add(next3);
                            }
                        }
                        InfoStickerModel infoStickerModel2 = pack.getData().getStickerData().getInfoStickerModel();
                        if (infoStickerModel2 != null) {
                            infoStickerModel2.stickers = arrayList;
                        }
                    }
                    InfiniPackStickerData stickerData = pack.getData().getStickerData();
                    InterfaceC722080SDz interactCompileApi2 = editStickerApiV2.hf0().getInteractCompileApi();
                    if (interactCompileApi2 != null) {
                        interactStickerDataG00 = interactCompileApi2.g00(pack.getData().getUuid());
                    }
                    stickerData.setInteractStickerData(interactStickerDataG00);
                    C0SJ5.LIZIZ(creationData, C0SJ5.LIZ(creationData));
                    C743850Szs.LIZJ.LJIILIIL("InfiniStickerCompileHelper", "compileSinglePack", "cost " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                }
            }
            i = i2;
        }
        C743850Szs c743850Szs2 = C743850Szs.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cost:");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c743850Szs2.LJIILIIL("InfiniStickerCompileTask", "runCheckpoint", StringBuilderCache.release(sb2));
    }

    public C0SE0(ObjectContainer objectContainer, Pair previewSize, boolean z, int i) {
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        this.LIZ = objectContainer;
        this.LIZIZ = previewSize;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 662));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 661));
    }
}
