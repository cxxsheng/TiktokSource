package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719680S4t implements InterfaceC718620S0r, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InfiniWindowsPreviewApi LIZIZ() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C719680S4t.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C719680S4t.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C719680S4t.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public C719680S4t(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.InterfaceC718620S0r
    public final void LL(String str) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC734140SkD textStickerApi;
        InterfaceC741680SwN interfaceC741680SwNLIZIZ;
        InfiniPackData data;
        InfiniPackStickerData stickerData;
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list;
        Boolean boolValueOf;
        InfiniPackData data2;
        InfiniEditStateData editedData;
        InfiniPackData data3;
        InfiniEditStateData editedData2;
        InfiniPackData data4;
        InfiniEditStateData editedData3;
        if (str != null) {
            InterfaceC741680SwN interfaceC741680SwNLIZIZ2 = C717730Ryq.LIZIZ(LIZIZ(), str);
            if (interfaceC741680SwNLIZIZ2 != null && (data4 = interfaceC741680SwNLIZIZ2.getData()) != null && (editedData3 = data4.getEditedData()) != null) {
                editedData3.setHasPixelTemplateEdited(false);
            }
            InterfaceC741680SwN interfaceC741680SwNLIZIZ3 = C717730Ryq.LIZIZ(LIZIZ(), str);
            if (interfaceC741680SwNLIZIZ3 != null && (data3 = interfaceC741680SwNLIZIZ3.getData()) != null && (editedData2 = data3.getEditedData()) != null) {
                editedData2.setHasPixelTemplateStickerEdited(false);
            }
            InterfaceC741680SwN interfaceC741680SwNLIZIZ4 = C717730Ryq.LIZIZ(LIZIZ(), str);
            if (interfaceC741680SwNLIZIZ4 != null && (data2 = interfaceC741680SwNLIZIZ4.getData()) != null && (editedData = data2.getEditedData()) != null) {
                editedData.setHasPixelTemplateTextStickerEdited(false);
            }
        }
        if (str != null && (interfaceC741680SwNLIZIZ = C717730Ryq.LIZIZ(LIZIZ(), str)) != null && (data = interfaceC741680SwNLIZIZ.getData()) != null && (stickerData = data.getStickerData()) != null && (infoStickerModel = stickerData.getInfoStickerModel()) != null && (list = infoStickerModel.stickers) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                if (stickerItemModel.isTextTemplateSticker()) {
                    StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
                    if (stickerMobParams != null) {
                        boolValueOf = Boolean.valueOf(stickerMobParams.getInPixelTemplate());
                    } else {
                        boolValueOf = null;
                    }
                    if (C759160TjT.LIZLLL(boolValueOf)) {
                        it.remove();
                    }
                }
            }
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.c.getValue(this, d[1]);
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) != null) {
            textStickerApi.jg1();
        }
    }
}
