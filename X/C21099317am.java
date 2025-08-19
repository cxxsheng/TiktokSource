package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21099317am {
    public static final InterfaceC21099417an LIZ() {
        InterfaceC21099417an interfaceC21099417an = (InterfaceC21099417an) C21248617yr.LIZLLL(InterfaceC21099417an.class);
        interfaceC21099417an.setBorderEnterWebp((InterfaceC21099617ap) C21248617yr.LIZLLL(InterfaceC21099617ap.class));
        interfaceC21099417an.setBorderLoopWebp((InterfaceC21099617ap) C21248617yr.LIZLLL(InterfaceC21099617ap.class));
        interfaceC21099417an.setPanelExitWebp((InterfaceC21099617ap) C21248617yr.LIZLLL(InterfaceC21099617ap.class));
        return interfaceC21099417an;
    }

    public static final IImageModel LIZJ(InterfaceC21099617ap interfaceC21099617ap, String path) {
        Intrinsics.checkNotNullParameter(interfaceC21099617ap, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        iImageModel.setUrls(List_jvmAndroidSharedKt.kmpListOf(path));
        iImageModel.setWidth(interfaceC21099617ap.getWidth());
        iImageModel.setHeight(interfaceC21099617ap.getHeight());
        return iImageModel;
    }

    public static final void LIZIZ(C21097817aX c21097817aX, String baseDir, InterfaceC21099417an resource, boolean z) {
        AbstractC21098317ac<? extends IImageModel> c21098517ae;
        AbstractC21098317ac<? extends IImageModel> c21098517ae2;
        AbstractC21098317ac<? extends IImageModel> c21098517ae3;
        Intrinsics.checkNotNullParameter(c21097817aX, "<this>");
        Intrinsics.checkNotNullParameter(baseDir, "baseDir");
        Intrinsics.checkNotNullParameter(resource, "resource");
        InterfaceC21099617ap borderEnterWebp = resource.getBorderEnterWebp();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(baseDir);
        sb.append("/border_begin.webp");
        IImageModel iImageModelLIZJ = LIZJ(borderEnterWebp, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(iImageModelLIZJ, "<this>");
        if (iImageModelLIZJ.getWidth() != 0 && iImageModelLIZJ.getHeight() != 0) {
            c21098517ae = new C21098217ab<>(iImageModelLIZJ, z);
        } else {
            c21098517ae = new C21098517ae<>();
        }
        c21097817aX.LIZLLL(c21098517ae);
        InterfaceC21099617ap borderLoopWebp = resource.getBorderLoopWebp();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("file://");
        sb2.append(baseDir);
        sb2.append("/border_loop.webp");
        IImageModel iImageModelLIZJ2 = LIZJ(borderLoopWebp, StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullParameter(iImageModelLIZJ2, "<this>");
        if (iImageModelLIZJ2.getWidth() != 0 && iImageModelLIZJ2.getHeight() != 0) {
            c21098517ae2 = new C21098217ab<>(iImageModelLIZJ2, z);
        } else {
            c21098517ae2 = new C21098517ae<>();
        }
        c21097817aX.LJ(c21098517ae2);
        InterfaceC21099617ap panelExitWebp = resource.getPanelExitWebp();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("file://");
        sb3.append(baseDir);
        sb3.append("/exit_anim.webp");
        IImageModel iImageModelLIZJ3 = LIZJ(panelExitWebp, StringBuilderCache.release(sb3));
        Intrinsics.checkNotNullParameter(iImageModelLIZJ3, "<this>");
        if (iImageModelLIZJ3.getWidth() != 0 && iImageModelLIZJ3.getHeight() != 0) {
            c21098517ae3 = new C21098217ab<>(iImageModelLIZJ3, z);
        } else {
            c21098517ae3 = new C21098517ae<>();
        }
        c21097817aX.LJFF(c21098517ae3);
    }
}
