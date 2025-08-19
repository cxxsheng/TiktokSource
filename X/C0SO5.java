package X;

import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SO5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SO5 {
    public final HashMap<String, Object> LIZ;

    public C0SO5(HashMap<String, Object> settingsMap) {
        Intrinsics.checkNotNullParameter(settingsMap, "settingsMap");
        this.LIZ = settingsMap;
    }

    public final <T> void LIZ(SettingsKey key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key.name(), value);
    }
}
