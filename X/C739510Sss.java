package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739510Sss implements InterfaceC737310SpK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;

    @Override // X.InterfaceC737310SpK
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIJJ() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJJI() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final void LJ() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean Ai() {
        return CreationReviewerExtKt.LLZLLLL(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LIZ() {
        return LJIILJJIL().getEditDuetModel().isImageDuet();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LIZJ() {
        return CreationReviewerExtKt.G0(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LIZLLL() {
        return CreationReviewerExtKt.j(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJI() {
        return CreationReviewerExtKt.LLZZLLIL(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJII() {
        return CreationReviewerExtKt.LLLLLL(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIIIZZ() {
        return CreationReviewerExtKt.LLLILZLLLI(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIIZ() {
        return CreationReviewerExtKt.G(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIJ() {
        Intrinsics.checkNotNullParameter(LJIILJJIL(), "<this>");
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIL() {
        return CreationReviewerExtKt.LJIILJJIL(LJIILJJIL());
    }

    public final CreationData LJIILJJIL() {
        return (CreationData) this.b.getValue(this, d[0]);
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIJ() {
        return LJIILJJIL().fromDraft();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIL() {
        return CreationReviewerExtKt.LLLII(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJJIIJ() {
        return CreationReviewerExtKt.LLLFF(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean isImageEditMode() {
        return CreationReviewerExtKt.LLLJ(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean isMvThemeVideoType() {
        return CreationReviewerExtKt.LLLLLLLLLL(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean tf() {
        return CreationReviewerExtKt.LLZ(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIJJI() {
        if (!ToolsVideoTemplateMainRatio.LIZ()) {
            return false;
        }
        return CreationReviewerExtKt.LLIILII(LJIILJJIL());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C739510Sss.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C739510Sss.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJFF() {
        if (C0TWZ.LIZJ(LJIILJJIL().getLivePhotoModel()) || InfiniPackDataReviewerExtKt.LJJJJLL(((InfiniWindowsPreviewApi) this.c.getValue(this, d[1])).r5().getData())) {
            return true;
        }
        return false;
    }

    public C739510Sss(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }
}
