package X;

import android.text.TextUtils;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.CreateSCEngineData;
import com.bytedance.scx.core.CreateXplayEngineData;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19795712Qm {
    public static SCXError LIZ(AbstractC19797012Qz engineData) {
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        SCXError sCXError = null;
        if (engineData instanceof CreateSCEngineData) {
            CreateSCEngineData createSCEngineData = (CreateSCEngineData) engineData;
            if (createSCEngineData.isSinglePkg()) {
                if (TextUtils.isEmpty(createSCEngineData.getPkgDir())) {
                    SCXError.Companion.getClass();
                    sCXError = SCXError.ErrScSinglePkgDirEmpty;
                }
                File file = new File(createSCEngineData.getPkgDir());
                if (!file.isFile() || !file.exists()) {
                    SCXError.Companion.getClass();
                    return SCXError.ErrScSinglePkgFileNotExist;
                }
                return sCXError;
            }
            if (TextUtils.isEmpty(createSCEngineData.getPkgDir()) || TextUtils.isEmpty(createSCEngineData.getGameLibDir()) || TextUtils.isEmpty(createSCEngineData.getCommonLibDir())) {
                SCXError.Companion.getClass();
                sCXError = SCXError.ErrScMultiPkgParamError;
            }
            File file2 = new File(createSCEngineData.getPkgDir());
            File file3 = new File(createSCEngineData.getGameLibDir());
            File file4 = new File(createSCEngineData.getCommonLibDir());
            if (file2.isFile() && file2.exists() && file3.isFile() && file3.exists() && file4.isFile() && file4.exists()) {
                return sCXError;
            }
            SCXError.Companion.getClass();
            return SCXError.ErrScMultiPkgFileNotExist;
        }
        if (engineData instanceof CreateXplayEngineData) {
            CreateXplayEngineData createXplayEngineData = (CreateXplayEngineData) engineData;
            if (!TextUtils.isEmpty(createXplayEngineData.getGameId()) && !TextUtils.isEmpty(createXplayEngineData.getChannelId())) {
                return null;
            }
            SCXError.Companion.getClass();
            return SCXError.ErrXplayParamEmpty;
        }
        SCXError.Companion.getClass();
        return SCXError.ErrCreateEngineUnknownParam;
    }
}
