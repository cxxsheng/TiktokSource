package X;

import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ANI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ANI {
    public static ROTATE_DEGREE LIZJ(int i) {
        int i2 = (i + 360) % 360;
        if (i2 != 90) {
            if (i2 != 180) {
                if (i2 != 270) {
                    return ROTATE_DEGREE.ROTATE_NONE;
                }
                return ROTATE_DEGREE.ROTATE_270;
            }
            return ROTATE_DEGREE.ROTATE_180;
        }
        return ROTATE_DEGREE.ROTATE_90;
    }

    public static VEVideoEncodeSettings LIZIZ(C1ANJ settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setSupportHwEnc(settings.LJI);
        builder.setEncodeStandard(settings.LJII);
        builder.setEncodeProfile(settings.LJIIIIZZ);
        builder.setVideoRes(settings.LIZLLL, settings.LJ);
        builder.setSWCRF(settings.LJIIJ);
        builder.setResizeMode(settings.LJIIJJI);
        builder.setVideoBitrateMode(settings.LJIIIZ);
        builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_MP4);
        builder.setFps(settings.LJFF);
        builder.setRotate(settings.LJIIL);
        builder.enableReEncodeOpt(settings.LJIILIIL);
        builder.setEnableAvInterLeave(false);
        if (settings.LJIILJJIL.length() > 0) {
            builder.setExternalSettings(settings.LJIILJJIL);
        }
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        return vEVideoEncodeSettingsBuild;
    }

    public static void LIZ(C0S1H veEditor, List videoList) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        if (!videoList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            Iterator it = videoList.iterator();
            while (it.hasNext()) {
                EditVideoSegment editVideoSegment = (EditVideoSegment) it.next();
                String strLIZ = C1280240jJL.LIZ(new File(editVideoSegment.getVideoPath()));
                arrayList2.add(Integer.valueOf((int) editVideoSegment.getVideoFileInfo().getDuration()));
                arrayList.add(editVideoSegment.getVideoPath());
                arrayList3.add(Integer.valueOf(editVideoSegment.getVideoFileInfo().getWidth()));
                arrayList4.add(Integer.valueOf(editVideoSegment.getVideoFileInfo().getHeight()));
                arrayList5.add(strLIZ);
            }
            C2268221DjV.LIZIZ();
            String strLIZIZ = C1280490jJk.LIZIZ(false, true, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, null);
            Intrinsics.checkNotNull(strLIZIZ);
            veEditor.LJJJIL(MiPushMessage.KEY_DESC, strLIZIZ);
        }
    }
}
