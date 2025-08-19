package X;

import android.content.Context;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.entities.VERecorderContext;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762250vqm {
    public static final VEPreviewSettings LIZ(InterfaceC1764460vuL recorderContext) {
        VEPreviewSettings.Builder builder;
        VEDisplaySettings vEDisplaySettingsLJ;
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        if (recorderContext.LIZ() && (vEDisplaySettingsLJ = recorderContext.getCameraContext().LJ()) != null) {
            builder = new VEPreviewSettings.Builder(C1762120vqZ.LIZ(vEDisplaySettingsLJ));
        } else {
            builder = new VEPreviewSettings.Builder();
        }
        int[] cameraRenderSize = recorderContext.getCameraContext().getCameraRenderSize();
        if (cameraRenderSize.length == 2) {
            builder.LIZ.j = new VESize(cameraRenderSize[0], cameraRenderSize[1]);
            C705720RfT.LJ(cameraRenderSize[0], cameraRenderSize[1]);
        }
        int[] iArrLJIIZILJ = recorderContext.getCameraContext().LJIIZILJ();
        if (iArrLJIIZILJ.length == 2) {
            int i = iArrLJIIZILJ[0];
            VEPreviewSettings vEPreviewSettings = builder.LIZ;
            vEPreviewSettings.a = i;
            vEPreviewSettings.b = iArrLJIIZILJ[1];
        }
        VEPreviewSettings vEPreviewSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEPreviewSettingsBuild, "build(...)");
        return vEPreviewSettingsBuild;
    }

    public static final VERecorderContext LIZIZ(Context context, InterfaceC1764460vuL recorderContext, VEPreviewSettings previewSettings) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(previewSettings, "previewSettings");
        VERecorderContext.Builder builder = new VERecorderContext.Builder();
        builder.setContext(context);
        String absolutePath = recorderContext.LJIIIZ().LIZ().getAbsolutePath();
        new File(absolutePath).mkdirs();
        builder.setWorkSpace(absolutePath);
        long j2 = 0;
        if (recorderContext.LJIILIIL() && recorderContext.LJIL() != 0) {
            builder.LIZ.LJIILIIL = true;
            builder.LIZ.LIZJ = recorderContext.LJIL();
        }
        builder.LIZ.LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        if (recorderContext.LIZLLL()) {
            builder.LIZ.LJFF = VERecorderContext.VERecordGraphType.QR_CODE_GRAPH;
        }
        if (!recorderContext.LIZLLL() && recorderContext.LJIJJLI()) {
            VERecorderContext.VERecordGraphType vERecordGraphType = VERecorderContext.VERecordGraphType.QR_CODE_GRAPH;
            VERecorderContext vERecorderContext = builder.LIZ;
            vERecorderContext.LJFF = vERecordGraphType;
            vERecorderContext.LJIIIZ = false;
        }
        builder.LIZ.LJII = recorderContext.LJIIZILJ();
        builder.LIZ.LJI = recorderContext.LJJII().invoke().booleanValue();
        boolean zLJIIIIZZ = recorderContext.LJIIIIZZ();
        VERecorderContext vERecorderContext2 = builder.LIZ;
        vERecorderContext2.LJIIJ = zLJIIIIZZ;
        vERecorderContext2.LJIIJJI = true;
        vERecorderContext2.LJIIIIZZ = true;
        VESize vESize = previewSettings.j;
        if (vESize != null) {
            j = vESize.width;
        } else {
            j = 0;
        }
        vERecorderContext2.LJIILJJIL = j;
        if (vESize != null) {
            j2 = vESize.height;
        }
        vERecorderContext2.LJIILL = j2;
        builder.LIZ.LJIIL = recorderContext.LJII();
        VERecorderContext vERecorderContextBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vERecorderContextBuild, "build(...)");
        return vERecorderContextBuild;
    }
}
