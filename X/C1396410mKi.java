package X;

import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.bduploader.BDUploadResolver;
import com.ss.bduploader.BDUploadUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396410mKi {
    public static final /* synthetic */ int LIZ = 0;

    static {
        C1G59.LIZJ(C530450KkS.LIZIZ, "init BDUploader Dir");
        BDUploadUtil.setSDKConfigDir(C2268221DjV.LIZ().LIZ().getFileProvider().LIZ());
    }

    @JvmStatic
    public static final void LIZ(UploadAuthKeyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        UploadSettingConfig uploadSettingConfig = config.b;
        BDUploadResolver.setEnableDNSParserThreadPool(1);
        BDUploadResolver.setEnableTTNetDNS(config.a.o);
        BDUploadResolver.setDNSType(uploadSettingConfig.f, uploadSettingConfig.g, uploadSettingConfig.h, uploadSettingConfig.i, uploadSettingConfig.j);
        BDUploadResolver.setDNSServer(uploadSettingConfig.k, uploadSettingConfig.l);
    }
}
