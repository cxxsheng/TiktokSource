package X;

import android.net.Uri;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.dependencies.external.IMusicSettingConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14J3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14J3 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String musicId, String str2) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null) {
            InterfaceC2259851DQm interfaceC2259851DQmLJ = iMusicExternalService.LJ();
            if (interfaceC2259851DQmLJ != null && interfaceC2259851DQmLJ.LIZ()) {
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    String strLIZ = C20063913Vq.LIZ(str2);
                    Intrinsics.checkNotNull(strLIZ);
                    return strLIZ;
                }
                if (iMusicExternalService == null) {
                    return musicId;
                }
            }
            IMusicSettingConfig iMusicSettingConfigLJIIIZ = iMusicExternalService.LJIIIZ();
            if (iMusicSettingConfigLJIIIZ == null || !iMusicSettingConfigLJIIIZ.LJIILIIL() || str == null || str.length() <= 0) {
                return musicId;
            }
            String strLIZ2 = C20063913Vq.LIZ(Uri.parse(str).getPath());
            Intrinsics.checkNotNull(strLIZ2);
            return strLIZ2;
        }
        return musicId;
    }
}
