package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0GND, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GND {
    public static final Keva LIZ = Keva.getRepo("ai_creation_create_lora");

    public static String LIZ() {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        if (keva != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lora_generation_type_");
            sb.append(currentUserID);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            if (string != null) {
                return string;
            }
        }
        return "";
    }
}
