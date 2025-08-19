package X;

import android.content.Context;
import com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.minigame.merge.miniapp.service.AbsImageXRequester;
import java.io.File;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473940IbV {
    public static String LIZ(TTCode tTCode, String str) {
        String strAESDecrypt;
        if (str == null || (strAESDecrypt = SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, str)) == null) {
            return "";
        }
        return strAESDecrypt;
    }

    public static void LIZIZ(Context context, File snapshotFile, C481570Ino uploadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snapshotFile, "snapshotFile");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        TTCode code = TTCodeHolder.getCode(context);
        AbsImageXRequester absImageXRequester = new AbsImageXRequester();
        String str = code.code;
        Intrinsics.checkNotNullExpressionValue(str, "ttCode.code");
        absImageXRequester.LIZ(new C473920IbT(str)).map(new ALambdaS50S0310000_11(code, snapshotFile, true, (BdpHostImageXUploadListener) uploadCallback, 7)).start();
    }
}
