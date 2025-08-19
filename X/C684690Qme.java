package X;

import X.C684690Qme;
import Y.ACallableS403S0100000_16;
import bolts.Task;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C684690Qme<T extends C684690Qme<T>> {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public final void LIZLLL() {
        Task.callInBackground(new ACallableS403S0100000_16(this, 12));
    }

    public void LIZ() {
        if (((LinkedHashMap) this.LIZIZ).get("enter_from") == null) {
            Map<String, String> map = this.LIZIZ;
            C684050Qlc.LIZ.getClass();
            map.put("enter_from", C684050Qlc.LIZIZ);
        }
    }

    public C684690Qme(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(boolean z) {
        String str;
        Map<String, String> map = this.LIZIZ;
        if (z) {
            str = "multi_sample";
        } else {
            str = "single_sample";
        }
        map.put("guide_form", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.BaseScanGuideEvent");
    }

    public final void LIZJ(Integer num) {
        String string;
        Map<String, String> map = this.LIZIZ;
        if (num == null || (string = num.toString()) == null) {
            string = "0";
        }
        map.put("guide_version", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.BaseScanGuideEvent");
    }
}
