package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_ai_xiaomi_keyboard_height_config")
/* renamed from: X.0hcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215500hcv {
    public static final C1215490hcu LIZ;

    static {
        C1215490hcu c1215490hcu = new C1215490hcu();
        c1215490hcu.LIZLLL();
        c1215490hcu.LJ();
        c1215490hcu.LJFF();
        C1215490hcu c1215490hcu2 = (C1215490hcu) SettingsManager.getInstance().getValueSafely("search_ai_xiaomi_keyboard_height_config", C1215490hcu.class, c1215490hcu);
        if (c1215490hcu2 != null) {
            c1215490hcu = c1215490hcu2;
        }
        LIZ = c1215490hcu;
    }
}
