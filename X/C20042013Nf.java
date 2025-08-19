package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20042013Nf {
    public final HashMap<String, String> LIZ;
    public boolean LIZIZ;

    public C20042013Nf() {
        HashMap<String, String> map = new HashMap<>();
        map.put("mdl_init_status", ProfileManager.VERSION);
        this.LIZ = map;
    }

    public final void LIZ(String str, String str2) {
        if (!StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            this.LIZ.put(str, str2);
        }
    }
}
