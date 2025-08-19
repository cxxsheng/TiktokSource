package X;

import Y.AComparatorS70S0000000_17;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.PixelTemplateEditorVEImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.boundingbox.BoundingBoxScene;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733070SiU extends LogicComponent<InterfaceC731370Sfk> implements InterfaceC731370Sfk, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final Context a;
    public final ObjectContainer b;
    public final InterfaceC735020Sld c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public InterfaceC733950Sju g;
    public final String h;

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
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC732660Shp t0() {
        return (InterfaceC732660Shp) this.d.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C733070SiU.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C733070SiU.class, "editDataDelegate", "getEditDataDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C733070SiU.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC731370Sfk
    public final void RY(String curPackUuid) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Iterator<T> it = t0().M6(curPackUuid).LJJIIJZLJL(29).iterator();
        while (it.hasNext()) {
            t0().Xw0().LJIIZILJ((BaseSticker) it.next());
        }
    }

    @Override // X.InterfaceC731370Sfk
    public final boolean n01(String slotUuid, String curPackUuid) {
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        if (s0(slotUuid, curPackUuid) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC731370Sfk
    public final boolean nS(String slotUuid, String curPackUuid) {
        C733190Sig c733190SigS0;
        boolean z;
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        boolean z2 = false;
        if (C0S4R.LIZ() || (c733190SigS0 = s0(slotUuid, curPackUuid)) == null || !c733190SigS0.l || c733190SigS0.f2231O.LJIIIIZZ()) {
            return false;
        }
        InterfaceC733950Sju interfaceC733950Sju = this.g;
        if (interfaceC733950Sju != null && interfaceC733950Sju.LJIIL()) {
            z = true;
        } else {
            z = false;
        }
        StickerHelpBoxView helpBoxView = c733190SigS0.f2231O.LJJIIZ().getHelpBoxView();
        if (c733190SigS0.L.LIZIZ.isAigcSlot() || z) {
            z2 = true;
        }
        helpBoxView.LJIJI(z2);
        return true;
    }

    public final C733190Sig s0(String str, String str2) {
        Object next;
        String stickerUuid;
        C733480Sj9 c733480Sj9;
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        Iterator<T> it = t0().M6(str2).LJJIIJZLJL(29).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                BaseSticker baseSticker = (BaseSticker) next;
                if ((baseSticker instanceof C733190Sig) && (c733480Sj9 = (C733480Sj9) baseSticker) != null && (c0sfo = c733480Sj9.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
                    stickerUuid = infoStickerBizModel.getStickerUuid();
                } else {
                    stickerUuid = null;
                }
                if (Intrinsics.areEqual(stickerUuid, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C733190Sig)) {
            return null;
        }
        return (C733190Sig) next;
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0SiY] */
    @Override // X.InterfaceC731370Sfk
    public final C733190Sig Qb1(StickerItemModel model, String curPackUuid) {
        C734710Sl8 c734710Sl8LJJIIZI;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        Context context = this.a;
        int i2 = model.layerWeight;
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = i;
        boolean zLLILLIZIL = CreationReviewerExtKt.LLILLIZIL((CreationData) c680150QfK.getValue(this, kPropertyArr[2]));
        InterfaceC733950Sju interfaceC733950Sju = this.g;
        boolean z = false;
        C733290Siq c733290SiqLIZIZ = C733080SiV.LIZIZ(model, false);
        c733290SiqLIZIZ.LJIIZILJ = 1;
        c733290SiqLIZIZ.LJIJ = model.layerWeight;
        c733290SiqLIZIZ.LJIJI = ((IEditDataDelegate) this.e.getValue(this, kPropertyArr[1])).LJLLILLLL().LJIIL();
        c733290SiqLIZIZ.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(C731450Sfs.LIZ, CollectionsKt__CollectionsJVMKt.listOf(C735920Sn5.LIZ))));
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(model.getId());
        String uuid = model.uuid;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        infoStickerBizModel.setStickerUuid(uuid);
        infoStickerBizModel.setDynamicSticker(model.isDynamicSticker);
        String path = model.path;
        Intrinsics.checkNotNullExpressionValue(path, "path");
        infoStickerBizModel.setPath(path);
        String stickerId = model.stickerId;
        Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
        infoStickerBizModel.setStickerId(stickerId);
        infoStickerBizModel.setInfoStickerType(model.type);
        String str = model.extra;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        infoStickerBizModel.setExtra(str);
        String str3 = model.extra2;
        if (str3 == null) {
            str3 = "";
        }
        infoStickerBizModel.setExtra2(str3);
        String str4 = model.extra3;
        if (str4 != null) {
            str2 = str4;
        }
        infoStickerBizModel.setExtra3(str2);
        infoStickerBizModel.setPin(model.isPin);
        infoStickerBizModel.setPinAlgorithmFile(model.pinAlgorithmFile);
        infoStickerBizModel.setSubLayer(model.layerWeight);
        infoStickerBizModel.setIconUrl(model.iconUrl);
        infoStickerBizModel.setInPixelTemplate(model.inPixelTemplate);
        StickerMobParams stickerMobParams = model.stickerMobParams;
        if (stickerMobParams != null && stickerMobParams.isAigcSlot()) {
            z = true;
        }
        infoStickerBizModel.setAigcSlot(z);
        C733190Sig c733190Sig = new C733190Sig(i2, zLLILLIZIL, interfaceC733950Sju, context, new C0SFO(c733290SiqLIZIZ, infoStickerBizModel), this.c, new InterfaceC733730SjY<C733480Sj9>() { // from class: X.0SiY
            @Override // X.InterfaceC733730SjY
            public final boolean L9() {
                return false;
            }

            @Override // X.InterfaceC733730SjY
            public final boolean LIZ(int i3) {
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
            public final /* bridge */ /* synthetic */ void LJIILLIIL(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJ(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final /* bridge */ /* synthetic */ void LJIJJ(C733480Sj9 c733480Sj9) {
            }

            @Override // X.InterfaceC733730SjY
            public final void LJIJJLI(C733480Sj9 c733480Sj9) {
                C733480Sj9 sticker = c733480Sj9;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                C733070SiU c733070SiU = this.a;
                c733070SiU.c.V2(sticker.L.LIZIZ.getStickerUuid(), sticker.j);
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
        });
        c733190Sig.S = true;
        c733190Sig.B = model.startTime;
        c733190Sig.C = model.endTime;
        c733190Sig.x = model.uiStartTime;
        c733190Sig.y = model.uiEndTime;
        c733190Sig.p = model.createTimeStamp;
        c733190Sig.D = model.timeRangeType;
        c733190Sig.E = model.hasEditTime;
        c733190Sig.i = model.stickerMobParams;
        InterfaceC733950Sju interfaceC733950SjuM6 = t0().M6(curPackUuid);
        this.g = interfaceC733950SjuM6;
        if (interfaceC733950SjuM6 != null) {
            interfaceC733950SjuM6.LJIJ(c733190Sig);
        }
        InterfaceC733950Sju interfaceC733950Sju2 = this.g;
        if (interfaceC733950Sju2 != null) {
            c734710Sl8LJJIIZI = interfaceC733950Sju2.LJJIIZI();
        } else {
            c734710Sl8LJJIIZI = null;
        }
        c733190Sig.g = c734710Sl8LJJIIZI;
        return c733190Sig;
    }

    public C733070SiU(FragmentActivity context, ObjectContainer diContainer, PixelTemplateEditorVEImpl editor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.a = context;
        this.b = diContainer;
        this.c = editor;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.e = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = "PixelTemplateResourceSlotComponent";
    }

    @Override // X.InterfaceC731370Sfk
    public final void of0(StickerItemModel model, String slotUuid, String curPackUuid) {
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        t0().Xw0().LJIIZILJ(s0(slotUuid, curPackUuid));
        Qb1(model, curPackUuid);
    }

    @Override // X.InterfaceC731370Sfk
    public final C733190Sig cT(String curPackUuid, float f, float f2) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        List<BaseSticker> listLJJIIJZLJL = t0().M6(curPackUuid).LJJIIJZLJL(29);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJIIJZLJL, 10));
        for (BaseSticker baseSticker : listLJJIIJZLJL) {
            Intrinsics.checkNotNull(baseSticker, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.pixeltemplateresourceslot.PixelTemplateResourceSlot");
            arrayList.add(baseSticker);
        }
        for (C733190Sig c733190Sig : CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS70S0000000_17(49))) {
            if (C0S4R.LIZ()) {
                if (t0().M6(curPackUuid).LJJIIZI().LJI(c733190Sig, f - r1.LJFF(), f2)) {
                    return c733190Sig;
                }
            } else {
                if (C733580SjJ.LIZ(f, f2, c733190Sig.LJJJJLI(), c733190Sig.LJJJJIZL())) {
                    return c733190Sig;
                }
            }
        }
        return null;
    }
}
