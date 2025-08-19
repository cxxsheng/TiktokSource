package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405200Fnv {
    public static PoiStruct LIZ(AnchorInfo anchorInfo) {
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        if (anchorInfo.getType() != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.POI.getTYPE();
            if (type != null && type.intValue() == type2 && !TextUtils.isEmpty(anchorInfo.getExtra())) {
                try {
                    return (PoiStruct) C09E0.LIZ().fromJson(anchorInfo.getExtra(), PoiStruct.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.poi147", "gpoistr5", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        }
        return null;
    }
}
