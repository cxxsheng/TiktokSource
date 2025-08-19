package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniPreviewWindowSizeManager;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736160SnT implements InterfaceC741270Svi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C694510R5y<Unit> b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C736160SnT.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC741270Svi
    public final void LIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.b.LJI(Unit.INSTANCE);
    }

    public C736160SnT(ObjectContainer diContainer, C694510R5y<Unit> mNativeTextOnClickEvent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(mNativeTextOnClickEvent, "mNativeTextOnClickEvent");
        this.a = diContainer;
        this.b = mNativeTextOnClickEvent;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC741270Svi
    public final boolean LIZIZ(InterfaceC741680SwN pack, int i, int i2) {
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager;
        C736570So8 c736570So8;
        C736460Snx c736460Snx;
        InfiniPreviewWindowSizeManager infiniPreviewWindowSizeManager2;
        C736570So8 c736570So82;
        C736460Snx c736460Snx2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = d;
        C736560So7 fullScreenHelper = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).FW0().getFullScreenHelper();
        if (fullScreenHelper != null && (infiniPreviewWindowSizeManager = fullScreenHelper.LIZJ) != null && (c736570So8 = infiniPreviewWindowSizeManager.LIZLLL) != null && (c736460Snx = (C736460Snx) c736570So8.getValue()) != null) {
            int i3 = c736460Snx.LIZLLL;
            C736560So7 fullScreenHelper2 = ((InfiniWindowsPreviewApi) this.c.getValue(this, kPropertyArr[0])).FW0().getFullScreenHelper();
            if (fullScreenHelper2 != null && (infiniPreviewWindowSizeManager2 = fullScreenHelper2.LIZJ) != null && (c736570So82 = infiniPreviewWindowSizeManager2.LIZLLL) != null && (c736460Snx2 = (C736460Snx) c736570So82.getValue()) != null) {
                return C738980Ss1.LIZ(pack, c736460Snx2.LIZJ, i3).contains(i, i2);
            }
        }
        return false;
    }
}
