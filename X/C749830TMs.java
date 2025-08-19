package X;

import com.bytedance.keva.Keva;

/* renamed from: X.0TMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749830TMs {
    public static Boolean LIZ() {
        Keva repo = Keva.getRepo("repo_advanced_settings");
        if (repo.contains("key_images_save_local")) {
            return Boolean.valueOf(repo.getBoolean("key_images_save_local", false));
        }
        return null;
    }
}
