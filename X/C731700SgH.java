package X;

import android.graphics.RectF;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731700SgH implements InterfaceC737490Spc, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C733040SiR b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737490Spc
    public final boolean LIZJ() {
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null) {
            return interfaceC731710SgILJ.U();
        }
        return false;
    }

    public final InterfaceC731710SgI LJ() {
        return (InterfaceC731710SgI) this.b.getValue(this, d[0]);
    }

    @Override // X.InterfaceC737490Spc
    public final void LJIILL() {
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null) {
            interfaceC731710SgILJ.LJIILL();
        }
    }

    @Override // X.InterfaceC737490Spc
    public final void LJJIFFI() {
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null) {
            interfaceC731710SgILJ.LJJIFFI();
        }
    }

    @Override // X.InterfaceC737490Spc
    public final float getOffsetY() {
        if (LJ() != null) {
            return r0.getMarginTop();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC737490Spc
    public final float getOffsetX() {
        Float offsetX;
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null && (offsetX = interfaceC731710SgILJ.getOffsetX()) != null) {
            return offsetX.floatValue();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC737490Spc
    public final float getScale() {
        Float scale;
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null && (scale = interfaceC731710SgILJ.getScale()) != null) {
            return scale.floatValue();
        }
        return 1.0f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C731700SgH.class, "infiniTemplateApi", "getInfiniTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C731700SgH.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C731700SgH(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C733040SiR(diContainer);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
    }

    @Override // X.InterfaceC737490Spc
    public final RectF LIZ(C733600SjL sticker) {
        float fFloatValue;
        int marginTop;
        Float scale;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Object parent = sticker.L0.LJJIII().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null && (scale = interfaceC731710SgILJ.getScale()) != null) {
            fFloatValue = scale.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        float width = view.getWidth() * fFloatValue;
        float height = view.getHeight() * fFloatValue;
        float fLJIL = (sticker.LJIL() * width) + ((view.getWidth() - width) / 2);
        float fLJJ = sticker.LJJ() * height;
        InterfaceC731710SgI interfaceC731710SgILJ2 = LJ();
        if (interfaceC731710SgILJ2 != null) {
            marginTop = interfaceC731710SgILJ2.getMarginTop();
        } else {
            marginTop = 0;
        }
        float f = fLJJ + marginTop;
        float fLJJLIIIJJI = sticker.LJJLIIIJJI() * width * 0.5f;
        float fLJJIL = sticker.LJJIL() * height * 0.5f;
        return new RectF(fLJIL - fLJJLIIIJJI, f - fLJJIL, fLJIL + fLJJLIIIJJI, f + fLJJIL);
    }

    @Override // X.InterfaceC737490Spc
    public final void LIZIZ(String packUuid) {
        Object next;
        InfiniPackData data;
        InfiniEditStateData editedData;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Iterator<T> it = ((InterfaceC756950Tfu) this.c.getValue(this, d[1])).LJJIJLIJ().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), packUuid));
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editedData = data.getEditedData()) != null) {
            editedData.setHasPixelTemplateEdited(true);
            editedData.setHasPixelTemplateStickerEdited(true);
        }
    }

    @Override // X.InterfaceC737490Spc
    public final void LIZLLL(String packUuid) {
        Object next;
        InfiniPackData data;
        InfiniEditStateData editedData;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Iterator<T> it = ((InterfaceC756950Tfu) this.c.getValue(this, d[1])).LJJIJLIJ().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getUuid(), packUuid));
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
        if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editedData = data.getEditedData()) != null) {
            editedData.setHasPixelTemplateEdited(true);
            editedData.setHasPixelTemplateTextStickerEdited(true);
        }
    }

    @Override // X.InterfaceC737490Spc
    public final void V2(String stickerUuid, String packUuid) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InterfaceC731710SgI interfaceC731710SgILJ = LJ();
        if (interfaceC731710SgILJ != null) {
            interfaceC731710SgILJ.V2(stickerUuid, packUuid);
        }
    }
}
