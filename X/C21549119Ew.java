package X;

import android.ss.com.vboost.CapabilityScheduler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMAlphaVideoVibrateExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.19Ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21549119Ew {
    public C21549119Ew() throws JSONException {
        if (IMAlphaVideoVibrateExp.LIZ()) {
            CapabilityScheduler.registerApplication(C1740710vI2.LIZJ());
        }
    }

    public static void LIZ(String str, C21549219Ex fileModel) {
        String strRelease;
        Intrinsics.checkNotNullParameter(fileModel, "fileModel");
        if (!IMAlphaVideoVibrateExp.LIZ()) {
            return;
        }
        String str2 = File.separator;
        if (str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("haptic.ahap");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(str2);
            sb2.append("haptic.ahap");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!C1900090zR6.LIZ(strRelease)) {
            IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("do vibrate but file is not exist ,");
            sb3.append(strRelease);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
            return;
        }
        CapabilityScheduler.requestVibrateCapability(3, 0.0f, 0.0f, 0.0f, strRelease);
        IMLog2.LJIIJ(IMModuleTag.EMOJI, "do vibrate complete", null);
    }
}
