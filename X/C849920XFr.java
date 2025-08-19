package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849920XFr {

    @SerializedName("end_ratio")
    public final float LIZ;

    @SerializedName("badge_ui_config")
    public final C849950XFu LIZIZ;

    @SerializedName("weather_ui_config")
    public final C470980ISf LIZJ;

    @SerializedName("top_pure_text_ui_config")
    public final C470990ISg LIZLLL;

    @SerializedName("capsule_ui_config")
    public final C829690WZw LJ;

    @SerializedName("impartial_ui_config")
    public final C829730Wa0 LJFF;

    @SerializedName("banner_ui_config")
    public final C471020ISj LJI;

    @SerializedName("header_ui_config")
    public final C829720WZz LJII;

    @SerializedName("notification_ui_config")
    public final C849970XFw LJIIIIZZ;

    @SerializedName("recently_visited_app_ui_config")
    public final C850000XFz LJIIIZ;

    @SerializedName("recently_visited_user_ui_config")
    public final C849960XFv LJIIJ;

    @SerializedName("grid_ui_config")
    public final C829710WZy LJIIJJI;

    @SerializedName("list_ui_config")
    public final C829700WZx LJIIL;

    @SerializedName("login_ui_config")
    public final C471000ISh LJIILIIL;

    @SerializedName("back_button_config")
    public final C471010ISi LJIILJJIL;

    public final Object[] LJIIJ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C849920XFr) {
            return CheckNpe.checkEqual(((C849920XFr) obj).LJIIJ(), LJIIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJ());
    }

    public final C471010ISi LIZ() {
        return this.LJIILJJIL;
    }

    public final C849950XFu LIZIZ() {
        return this.LIZIZ;
    }

    public final C471020ISj LIZJ() {
        return this.LJI;
    }

    public final C829690WZw LIZLLL() {
        return this.LJ;
    }

    public final float LJ() {
        return this.LIZ;
    }

    public final C829710WZy LJFF() {
        return this.LJIIJJI;
    }

    public final C829720WZz LJI() {
        return this.LJII;
    }

    public final C829730Wa0 LJII() {
        return this.LJFF;
    }

    public final C829700WZx LJIIIIZZ() {
        return this.LJIIL;
    }

    public final C849970XFw LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final C850000XFz LJIIJJI() {
        return this.LJIIIZ;
    }

    public final C849960XFv LJIIL() {
        return this.LJIIJ;
    }

    public final C470990ISg LJIILIIL() {
        return this.LIZLLL;
    }

    public C849920XFr(float f, C849950XFu badgeUiConfig, C470980ISf weatherUiConfig, C470990ISg topPureTextUiConfig, C829690WZw capsuleUiConfig, C829730Wa0 impartialUiConfig, C471020ISj bannerUiConfig, C829720WZz headerUiConfig, C849970XFw notificationUiConfig, C850000XFz recentlyVisitedAppUiConfig, C849960XFv recentlyVisitedUserUiConfig, C829710WZy gridUiConfig, C829700WZx listUiConfig, C471000ISh loginUiConfig, C471010ISi backButtonConfig) {
        Intrinsics.checkNotNullParameter(badgeUiConfig, "badgeUiConfig");
        Intrinsics.checkNotNullParameter(weatherUiConfig, "weatherUiConfig");
        Intrinsics.checkNotNullParameter(topPureTextUiConfig, "topPureTextUiConfig");
        Intrinsics.checkNotNullParameter(capsuleUiConfig, "capsuleUiConfig");
        Intrinsics.checkNotNullParameter(impartialUiConfig, "impartialUiConfig");
        Intrinsics.checkNotNullParameter(bannerUiConfig, "bannerUiConfig");
        Intrinsics.checkNotNullParameter(headerUiConfig, "headerUiConfig");
        Intrinsics.checkNotNullParameter(notificationUiConfig, "notificationUiConfig");
        Intrinsics.checkNotNullParameter(recentlyVisitedAppUiConfig, "recentlyVisitedAppUiConfig");
        Intrinsics.checkNotNullParameter(recentlyVisitedUserUiConfig, "recentlyVisitedUserUiConfig");
        Intrinsics.checkNotNullParameter(gridUiConfig, "gridUiConfig");
        Intrinsics.checkNotNullParameter(listUiConfig, "listUiConfig");
        Intrinsics.checkNotNullParameter(loginUiConfig, "loginUiConfig");
        Intrinsics.checkNotNullParameter(backButtonConfig, "backButtonConfig");
        this.LIZ = f;
        this.LIZIZ = badgeUiConfig;
        this.LIZJ = weatherUiConfig;
        this.LIZLLL = topPureTextUiConfig;
        this.LJ = capsuleUiConfig;
        this.LJFF = impartialUiConfig;
        this.LJI = bannerUiConfig;
        this.LJII = headerUiConfig;
        this.LJIIIIZZ = notificationUiConfig;
        this.LJIIIZ = recentlyVisitedAppUiConfig;
        this.LJIIJ = recentlyVisitedUserUiConfig;
        this.LJIIJJI = gridUiConfig;
        this.LJIIL = listUiConfig;
        this.LJIILIIL = loginUiConfig;
        this.LJIILJJIL = backButtonConfig;
    }
}
