package X;

import Y.AObjectS124S0000000_31;
import android.content.Context;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.BaseAd;

/* renamed from: X.0qrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570530qrY {
    public static void LIZ(Context context, String str, BaseAd baseAd) {
        if (baseAd == null) {
            return;
        }
        AdLog.Log log = AdLog.get(baseAd);
        log.tag("landing_ad");
        log.label(str);
        log.isDynamicStyle(true);
        log.fill(new AObjectS124S0000000_31(3));
        log.sendV1(context);
    }
}
