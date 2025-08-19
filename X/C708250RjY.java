package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708250RjY {
    public final Keva LIZ;

    public C708250RjY() {
        Keva repo = Keva.getRepo("pic_mv_theme_data_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public final void LIZ(MvThemeData mvThemeData) {
        this.LIZ.storeBoolean("photo_mv_is1080p", SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false));
        this.LIZ.storeString("single_mv", GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, mvThemeData));
    }

    public final void LIZIZ(MvThemeData mvThemeData) {
        this.LIZ.storeBoolean("photo_mv_is1080p", SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false));
        this.LIZ.storeString("slideshow_mv", GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, mvThemeData));
    }
}
