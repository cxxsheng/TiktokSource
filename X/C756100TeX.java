package X;

import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;

/* renamed from: X.0TeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C756100TeX implements InterfaceC695210R8q {
    public final String LIZ(String str) {
        SmartHARService.Companion.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (!iSmartHARService.enable()) {
            return "";
        }
        iSmartHARService.triggerSmartHarPredict(str);
        return String.valueOf(iSmartHARService.getLastStatus());
    }
}
