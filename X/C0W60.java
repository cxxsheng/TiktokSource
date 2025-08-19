package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W60, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W60 implements InterfaceC770902sy {
    public static final C0W60 LIZ = new C0W60();

    public final void LIZ(PushSettings pushSettings, String from) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        C1725560utb c1725560utb = C1727590uws.LIZIZ;
        c1725560utb.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTickleSettingByPushSetting start from: ");
        sb.append(from);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        String str = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        if (pushSettings != null) {
            numValueOf = Integer.valueOf(pushSettings.E6);
            str = pushSettings.F6;
        } else {
            numValueOf = null;
        }
        c1725560utb.LIZIZ(numValueOf, str);
    }
}
