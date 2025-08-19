package X;

import android.app.Activity;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Hhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452390Hhq {

    @SerializedName("enable_gif_permission_page")
    public int LIZ;

    @SerializedName("enable_in_landscape_mode")
    public boolean LJI;

    @SerializedName("auto_back_after_user_open_switch")
    public boolean LJII;

    @SerializedName("auto_dismiss_after_user_open_switch")
    public boolean LJIIIIZZ;

    @SerializedName("override_pending_transition")
    public boolean LJIIJ;

    @SerializedName("miui_config")
    public C452400Hhr LJIIJJI;

    @SerializedName("notification_settings_uri")
    public List<String> LJIIL;

    @SerializedName("verify_window_size")
    public boolean LJIILIIL;

    @SerializedName("max_display_duration")
    public long LIZIZ = 2000;

    @SerializedName("auto_dismiss_after_user_touch_screen")
    public boolean LIZJ = true;

    @SerializedName("disable_window_touchable_mode")
    public int LIZLLL = 1;

    @SerializedName("gif_mode")
    public int LJ = 1;

    @SerializedName("window_size_mode")
    public int LJFF = 1;

    @SerializedName("detect_switch_status_interval")
    public long LJIIIZ = 300;

    @SerializedName("settings_page_open_mode")
    public int LJIILJJIL = 1;

    public final boolean LIZ(Activity activity) {
        C0HZA.LIZIZ("GifSysPermissionPageSettingsModel", "[isValid]");
        if (this.LIZ != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isValid]not valid because enableGifPermissionPage:");
            sb.append(this.LIZ);
            C0HZA.LJIIIZ("GifSysPermissionPageSettingsModel", StringBuilderCache.release(sb));
            return false;
        }
        C452400Hhr c452400Hhr = this.LJIIJJI;
        if (c452400Hhr == null) {
            C0HZA.LJIIIZ("GifSysPermissionPageSettingsModel", "[isValid]not valid because miuiGifConfig is null");
            return false;
        }
        if (c452400Hhr.LIZ >= 0.0f && c452400Hhr.LIZIZ >= 0.0f && c452400Hhr.LIZJ >= 0.0f && c452400Hhr.LIZLLL >= 0.0f && c452400Hhr.LJ >= 0.0f) {
            if (this.LJIILIIL) {
                Rect rectLIZ = C446330HVk.LIZ(activity);
                if (rectLIZ == null) {
                    C0HZA.LJIIIZ("GifSysPermissionPageSettingsModel", "[isValid]not valid because verifyWindowSize is true but realRect is null");
                    return false;
                }
                int i = rectLIZ.right - rectLIZ.left;
                int i2 = rectLIZ.bottom - rectLIZ.top;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i3 = displayMetrics.widthPixels;
                int i4 = displayMetrics.heightPixels;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[isValid]screenWidth:");
                sb2.append(i3);
                sb2.append(" realScreenWidth:");
                sb2.append(i);
                sb2.append(" screenHeight:");
                sb2.append(i4);
                sb2.append(" realScreenHeight:");
                sb2.append(i2);
                C0HZA.LJI("GifSysPermissionPageSettingsModel", StringBuilderCache.release(sb2));
                if (i != i3) {
                    return false;
                }
            }
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[isValid]not valid because miuiGifConfig is not valid:");
        sb3.append(C0HW1.LIZIZ(this.LJIIJJI));
        C0HZA.LJIIIZ("GifSysPermissionPageSettingsModel", StringBuilderCache.release(sb3));
        return false;
    }
}
