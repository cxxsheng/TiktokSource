package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("awe_image_comment_support_editor_page_config")
/* renamed from: X.0zyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920950zyk {

    @Group(isDefault = true, value = "开启")
    public static final C1920940zyj LIZ;
    public static final C1920940zyj LIZIZ;

    static {
        C1920940zyj c1920940zyj = new C1920940zyj();
        LIZ = c1920940zyj;
        LIZIZ = (C1920940zyj) SettingsManager.getInstance().getValueSafely("awe_image_comment_support_editor_page_config", C1920940zyj.class, c1920940zyj);
    }
}
