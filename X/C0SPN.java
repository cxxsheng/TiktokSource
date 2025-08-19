package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SPN, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SPN implements InterfaceC732710Shu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InfiniSubtitleApi LIZJ() {
        return (InfiniSubtitleApi) this.b.getValue(this, d[0]);
    }

    @Override // X.InterfaceC732710Shu
    public final void show() {
        InfiniSubtitleApi infiniSubtitleApiLIZJ = LIZJ();
        if (infiniSubtitleApiLIZJ != null) {
            infiniSubtitleApiLIZJ.w81(false, false);
        }
        InfiniSubtitleApi infiniSubtitleApiLIZJ2 = LIZJ();
        if (infiniSubtitleApiLIZJ2 != null) {
            infiniSubtitleApiLIZJ2.Vb();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SPN.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SPN.class, "previewWindowApi", "getPreviewWindowApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C0SPN(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // X.InterfaceC732710Shu
    public final void LIZ(C733600SjL sticker) {
        C732290ShE c732290ShELLILIL;
        TextTemplateStickerModel textTemplateStickerModel;
        String uuid;
        InfiniSubtitleApi infiniSubtitleApiLIZJ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if ((sticker instanceof C733610SjM) && (c732290ShELLILIL = ((C733610SjM) sticker).LLILIL(((int) ((InfiniWindowsPreviewApi) this.c.getValue(this, d[1])).fc1()) / 1000)) != null && (textTemplateStickerModel = c732290ShELLILIL.LIZIZ) != null && (uuid = textTemplateStickerModel.getUuid()) != null && (infiniSubtitleApiLIZJ = LIZJ()) != null) {
            infiniSubtitleApiLIZJ.jc(uuid);
        }
    }

    @Override // X.InterfaceC732710Shu
    public final void LIZIZ(C733600SjL sticker) {
        String uuid;
        TextTemplateStickerModel textTemplateStickerModel;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker instanceof C733610SjM) {
            C732290ShE c732290ShELLILIL = ((C733610SjM) sticker).LLILIL(((int) ((InfiniWindowsPreviewApi) this.c.getValue(this, d[1])).fc1()) / 1000);
            InfiniSubtitleApi infiniSubtitleApiLIZJ = LIZJ();
            if (infiniSubtitleApiLIZJ != null) {
                if (c732290ShELLILIL != null && (textTemplateStickerModel = c732290ShELLILIL.LIZIZ) != null) {
                    uuid = textTemplateStickerModel.getUuid();
                } else {
                    uuid = null;
                }
                infiniSubtitleApiLIZJ.yR(uuid);
            }
        }
    }

    @Override // X.InterfaceC732710Shu
    public final void a9(int i, int i2, String str, String packUUID) {
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        InfiniSubtitleApi infiniSubtitleApiLIZJ = LIZJ();
        if (infiniSubtitleApiLIZJ != null) {
            infiniSubtitleApiLIZJ.a9(i, i2, str, packUUID);
        }
    }
}
