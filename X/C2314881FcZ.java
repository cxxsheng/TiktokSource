package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.cache.KNCKCacheManager;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2314881FcZ {
    public static final C2316081FeV Companion = new Object() { // from class: X.1FeV
    };
    public final C2314921Fcd algorithmModelCache;
    public final C2315271FdC buildInAssetsManager;
    public final InterfaceC2316071FeU eventListener;

    public long getEffectHandle() {
        return 0L;
    }

    public void onModelFound(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
    }

    public final String readAssetFileAsString(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return this.buildInAssetsManager.LJFF(filePath);
    }

    public String getBuiltInResourceUrl(String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2315271FdC c2315271FdC = this.buildInAssetsManager;
        c2315271FdC.getClass();
        return Intrinsics.stringPlus("asset://model/", c2315271FdC.LIZ(nameStr));
    }

    public boolean isExactBuiltInResource(String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2315271FdC c2315271FdC = this.buildInAssetsManager;
        c2315271FdC.getClass();
        return c2315271FdC.LIZIZ(Intrinsics.stringPlus(C1385280m2l.LIZ("model"), c2315271FdC.LIZ(nameStr)));
    }

    public final boolean isResourceAvailable(String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        String strFindResourceUri = findResourceUri(nameStr);
        if (strFindResourceUri != null && !Intrinsics.areEqual(strFindResourceUri, "asset://md5_error") && !Intrinsics.areEqual(strFindResourceUri, "asset://not_found")) {
            return true;
        }
        return false;
    }

    public final void markModelUsed(String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        String strLIZLLL = C2314831FcU.LIZLLL(nameStr);
        if (C2315251FdA.LJIL) {
            strLIZLLL = C028C.LIZ(strLIZLLL);
        }
        this.algorithmModelCache.LJFF(strLIZLLL);
    }

    public final String findResourceUri(String nameStr) {
        boolean z;
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        String name = C2314831FcU.LIZLLL(nameStr);
        C2314871FcY c2314871FcYLJIIL = this.algorithmModelCache.LJIIL(name);
        if (c2314871FcYLJIIL != null) {
            z = true;
        } else {
            z = false;
        }
        String string = null;
        if (z) {
            if (c2314871FcYLJIIL != null) {
                string = c2314871FcYLJIIL.LIZ;
            }
            String filePath = Intrinsics.stringPlus("file://", string);
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            string = Uri.parse(filePath).toString();
            Intrinsics.checkNotNullExpressionValue(string, "parse(filePath).toString()");
            EpABConfig.INSTANCE.getClass();
            CkABConfig.INSTANCE.getClass();
            if (CkABConfig.LIZJ) {
                C2314921Fcd c2314921Fcd = this.algorithmModelCache;
                c2314921Fcd.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                String strLJIIJJI = c2314921Fcd.LJIIJJI(name);
                KNCKCacheManager kNCKCacheManagerLIZ = C2314371Fbk.LIZ(c2314921Fcd.LJIIJJI.LJJIJIIJI);
                if (kNCKCacheManagerLIZ != null) {
                    C2314401Fbn c2314401FbnLIZ = C2314391Fbm.LIZ();
                    Intrinsics.checkNotNullParameter(strLJIIJJI, "<set-?>");
                    c2314401FbnLIZ.LJIIJJI = strLJIIJJI;
                    KNCKCacheManager.LIZJ(kNCKCacheManagerLIZ, c2314401FbnLIZ);
                }
            }
        } else if (isExactBuiltInResource(nameStr)) {
            return getBuiltInResourceUrl(nameStr);
        }
        return string;
    }

    public void onModelNotFound(String modelName, String errorMessage) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        RuntimeException runtimeException = new RuntimeException(Intrinsics.stringPlus("model not found neither in asset nor disk ", errorMessage));
        InterfaceC2316071FeU interfaceC2316071FeU = this.eventListener;
        if (interfaceC2316071FeU != null) {
            interfaceC2316071FeU.onModelNotFound(null, runtimeException);
        }
    }

    public C2314881FcZ(C2314921Fcd algorithmModelCache, C2315271FdC buildInAssetsManager, InterfaceC2316071FeU interfaceC2316071FeU) {
        Intrinsics.checkNotNullParameter(algorithmModelCache, "algorithmModelCache");
        Intrinsics.checkNotNullParameter(buildInAssetsManager, "buildInAssetsManager");
        this.algorithmModelCache = algorithmModelCache;
        this.buildInAssetsManager = buildInAssetsManager;
        this.eventListener = interfaceC2316071FeU;
    }

    private final boolean checkModelMd5(String str, int i, String str2) {
        ExtendedUrlModel file_url;
        if (str2 != null && !isExactBuiltInResource(str)) {
            String strLIZLLL = C2314831FcU.LIZLLL(str);
            String strLIZIZ = C2314831FcU.LIZIZ(str2);
            ModelConfigArbiter.Companion.getClass();
            C2314891Fca c2314891FcaLIZIZ = ModelConfigArbiter.LIZIZ(ModelConfigArbiter.Companion.LIZ(), i);
            String strLJIIJJI = this.algorithmModelCache.LJIIJJI(strLIZLLL);
            if (c2314891FcaLIZIZ != null) {
                try {
                    file_url = c2314891FcaLIZIZ.LIZ(strLJIIJJI);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.AlgorithmResourceFinder", "checkModelMd5", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[模型][查找][失败][服务端热门列表不存在该模型: ");
                    sb.append(str);
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("JKL", strRelease, e);
                    ModelConfigArbiter.Companion.getClass();
                    ModelInfo modelInfoLIZLLL = ModelConfigArbiter.Companion.LIZ().LIZLLL(i, strLJIIJJI, true);
                    if (modelInfoLIZLLL != null) {
                        file_url = modelInfoLIZLLL.getFile_url();
                    }
                }
                if (file_url != null) {
                    String uri = file_url.getUri();
                    if (!C1020003s3.LIZ(strLIZIZ, uri)) {
                        String str3 = "实际MD5 = " + ((Object) strLIZIZ) + " ,预期MD5 = " + ((Object) uri);
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[模型][查找][失败][模型名: ");
                        sb2.append(str);
                        sb2.append("][MD5不匹配][");
                        sb2.append(str3);
                        sb2.append(']');
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                        onModelNotFound(strLIZLLL, str3);
                        return true;
                    }
                }
            }
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("JKL", "[模型][查找][失败][服务端完全不存在该模型: " + str + ']', null);
            return false;
        }
        return false;
    }

    public final String realFindResourceUri(int i, String str, String nameStr) {
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[模型][查找][");
        sb.append(nameStr);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("JKL", strRelease);
        String strFindResourceUri = findResourceUri(nameStr);
        try {
            if (checkModelMd5(nameStr, i, strFindResourceUri)) {
                return "asset://md5_error";
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.alg.AlgorithmResourceFinder", "realFindResourceUri", "java/lang/RuntimeException", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[模型][查找][失败][运行异常][模型名: ");
            sb2.append(nameStr);
            sb2.append(']');
            String strRelease2 = StringBuilderCache.release(sb2);
            c2318031Fhe2.getClass();
            C2318031Fhe.LIZIZ("JKL", strRelease2, e);
        }
        if (strFindResourceUri == null) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("JKL", "[模型][查找][失败][不存在][模型名: " + nameStr + ']', null);
            return "asset://not_found";
        }
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZJ("JKL", "[模型][查找][成功][模型名: " + nameStr + "][路径: " + ((Object) strFindResourceUri) + ']');
        onModelFound(nameStr);
        return strFindResourceUri;
    }
}
