package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.CutoutTemplateEditorVEImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733060SiT extends LogicComponent<InterfaceC718610S0q> implements InterfaceC718610S0q, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final Context a;
    public final ObjectContainer b;
    public final CutoutTemplateEditorVEImpl c;
    public final C680150QfK d;
    public final C680150QfK e;
    public InterfaceC733950Sju f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Lazy i;
    public final String j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C733060SiT.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C733060SiT.class, "editDataDelegate", "getEditDataDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C733060SiT.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C733060SiT.class, "infoStickerApi", "getInfoStickerApi()Lcom/ss/android/ugc/aweme/editSticker/infosticker/InfoStickerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C733060SiT.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C733060SiT.class, "delegate", "getDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC718610S0q
    public final void Lt0(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Iterator<T> it = ((InterfaceC732660Shp) this.d.getValue(this, k[0])).M6(packUuid).LJJIIJZLJL(30).iterator();
        while (it.hasNext()) {
            ((InterfaceC732660Shp) this.d.getValue(this, k[0])).Xw0().LJIIZILJ((BaseSticker) it.next());
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.0SiX] */
    @Override // X.InterfaceC718610S0q
    public final void uL(final String packUuid, List list) {
        C734710Sl8 c734710Sl8LJJIIZI;
        InterfaceC732900SiD editor;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                C680150QfK c680150QfK = this.d;
                KProperty<?>[] kPropertyArr = k;
                boolean z = false;
                this.f = ((InterfaceC732660Shp) c680150QfK.getValue(this, kPropertyArr[0])).M6(packUuid);
                final Context context = this.a;
                C733290Siq c733290SiqLIZIZ = C733080SiV.LIZIZ(stickerItemModel, false);
                c733290SiqLIZIZ.LJIIZILJ = 13;
                c733290SiqLIZIZ.LJIJ = stickerItemModel.layerWeight;
                c733290SiqLIZIZ.LJJIL = true;
                InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
                infoStickerBizModel.setIndex(stickerItemModel.getId());
                String uuid = stickerItemModel.uuid;
                Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
                infoStickerBizModel.setStickerUuid(uuid);
                infoStickerBizModel.setDynamicSticker(stickerItemModel.isDynamicSticker);
                String path = stickerItemModel.path;
                Intrinsics.checkNotNullExpressionValue(path, "path");
                infoStickerBizModel.setPath(path);
                String stickerId = stickerItemModel.stickerId;
                Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
                infoStickerBizModel.setStickerId(stickerId);
                infoStickerBizModel.setInfoStickerType(stickerItemModel.type);
                String str = stickerItemModel.extra;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                infoStickerBizModel.setExtra(str);
                String str3 = stickerItemModel.extra2;
                if (str3 == null) {
                    str3 = "";
                }
                infoStickerBizModel.setExtra2(str3);
                String str4 = stickerItemModel.extra3;
                if (str4 != null) {
                    str2 = str4;
                }
                infoStickerBizModel.setExtra3(str2);
                infoStickerBizModel.setPin(stickerItemModel.isPin);
                infoStickerBizModel.setPinAlgorithmFile(stickerItemModel.pinAlgorithmFile);
                infoStickerBizModel.setSubLayer(stickerItemModel.layerWeight);
                infoStickerBizModel.setIconUrl(stickerItemModel.iconUrl);
                infoStickerBizModel.setInPixelTemplate(stickerItemModel.inPixelTemplate);
                StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
                if (stickerMobParams != null && stickerMobParams.isAigcSlot()) {
                    z = true;
                }
                infoStickerBizModel.setAigcSlot(z);
                final C0SFO c0sfo = new C0SFO(c733290SiqLIZIZ, infoStickerBizModel);
                final CutoutTemplateEditorVEImpl cutoutTemplateEditorVEImpl = this.c;
                final ?? r0 = new InterfaceC733730SjY<C733480Sj9>() { // from class: X.0SiX
                    @Override // X.InterfaceC733730SjY
                    public final boolean L9() {
                        return false;
                    }

                    @Override // X.InterfaceC733730SjY
                    public final boolean LIZ(int i) {
                        return false;
                    }

                    @Override // X.InterfaceC733730SjY
                    public final boolean LIZIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC733730SjY
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LIZLLL(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJFF(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJI(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJII(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIIIZ(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIIJ(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIIJJI(BaseSticker baseSticker) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIILJJIL(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIILL(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIJ(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIJJ(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIJJLI(C733480Sj9 c733480Sj9) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final void LJIILLIIL(C733480Sj9 c733480Sj9) {
                        if (c733480Sj9 != null) {
                            C733060SiT c733060SiT = this.a;
                            StickerItemModel stickerItemModel2 = stickerItemModel;
                            String str5 = packUuid;
                            Function4<BaseSticker, Integer, String, String, Unit> function4 = c733060SiT.c.A;
                            Integer numValueOf = Integer.valueOf(stickerItemModel2.getId());
                            String uuid2 = stickerItemModel2.uuid;
                            Intrinsics.checkNotNullExpressionValue(uuid2, "uuid");
                            function4.invoke(c733480Sj9, numValueOf, uuid2, str5);
                        }
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJ(C733480Sj9 c733480Sj9, BoundingBoxScene boundingBoxScene) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIIIIZZ(C733480Sj9 c733480Sj9, BoundingBoxScene boundingBoxScene) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIIL(C733480Sj9 c733480Sj9, Float f) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final /* bridge */ /* synthetic */ void LJIJI(C733480Sj9 c733480Sj9, boolean z2) {
                    }

                    @Override // X.InterfaceC733730SjY
                    public final void LJIILIIL(BubbleItemType itemType, C733480Sj9 c733480Sj9) {
                        Intrinsics.checkNotNullParameter(itemType, "itemType");
                    }

                    @Override // X.InterfaceC733730SjY
                    public final void LJIIZILJ(BubbleItemType itemType, C733480Sj9 c733480Sj9) {
                        Intrinsics.checkNotNullParameter(itemType, "itemType");
                    }
                };
                C733480Sj9 c733480Sj9 = new C733480Sj9(context, c0sfo, cutoutTemplateEditorVEImpl, r0) { // from class: X.0Sia
                    public final int V;
                    public final InterfaceC734980SlZ W;

                    @Override // X.C733480Sj9, com.ss.android.ugc.tools.sticker.manager.BaseSticker
                    public final int LJJLI() {
                        return this.V;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, 30, c0sfo, cutoutTemplateEditorVEImpl, r0, 32);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(c0sfo, "model");
                        Intrinsics.checkNotNullParameter(cutoutTemplateEditorVEImpl, "editor");
                        this.V = 30;
                        this.W = cutoutTemplateEditorVEImpl;
                    }
                };
                c733480Sj9.S = true;
                c733480Sj9.B = stickerItemModel.startTime;
                c733480Sj9.C = stickerItemModel.endTime;
                c733480Sj9.x = stickerItemModel.uiStartTime;
                c733480Sj9.y = stickerItemModel.uiEndTime;
                c733480Sj9.p = stickerItemModel.createTimeStamp;
                c733480Sj9.D = stickerItemModel.timeRangeType;
                c733480Sj9.E = stickerItemModel.hasEditTime;
                c733480Sj9.i = stickerItemModel.stickerMobParams;
                InterfaceC733950Sju interfaceC733950Sju = this.f;
                if (interfaceC733950Sju != null) {
                    interfaceC733950Sju.LJIJ(c733480Sj9);
                }
                InterfaceC733950Sju interfaceC733950Sju2 = this.f;
                if (interfaceC733950Sju2 != null) {
                    c734710Sl8LJJIIZI = interfaceC733950Sju2.LJJIIZI();
                } else {
                    c734710Sl8LJJIIZI = null;
                }
                c733480Sj9.g = c734710Sl8LJJIIZI;
                IEditPageEventsDelegate iEditPageEventsDelegate = (IEditPageEventsDelegate) this.h.getValue(this, kPropertyArr[5]);
                if (iEditPageEventsDelegate != null && (editor = iEditPageEventsDelegate.getEditor()) != null) {
                    editor.LLIFFJFJJ(packUuid);
                }
            }
        }
    }

    public C733060SiT(FragmentActivity context, ObjectContainer diContainer, CutoutTemplateEditorVEImpl editor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.a = context;
        this.b = diContainer;
        this.c = editor;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.e = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZIZ(diContainer, C0SZ4.class);
        this.g = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.h = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1168));
        this.j = "CutoutTemplateSlotComponent";
    }
}
