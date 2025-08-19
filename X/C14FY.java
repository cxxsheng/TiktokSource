package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14FY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14FY {

    @SerializedName("normal_screen")
    public final C2172108We LIZ;

    @SerializedName("foldabledevice_screen_fold")
    public final C2172108We LIZIZ;

    @SerializedName("foldabledevice_screen_unfold")
    public final C2172108We LIZJ;

    @SerializedName("pad_screen_portrait")
    public final C2172108We LIZLLL;

    @SerializedName("pad_screen_landscape")
    public final C2172108We LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14FY) {
            return CheckNpe.checkEqual(((C14FY) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScreenConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final C2172108We LIZ() {
        return this.LIZIZ;
    }

    public final C2172108We LIZIZ() {
        return this.LIZJ;
    }

    public final C2172108We LIZJ() {
        return this.LIZ;
    }

    public final C2172108We LJ() {
        return this.LJ;
    }

    public final C2172108We LJFF() {
        return this.LIZLLL;
    }

    public C14FY() {
        this(C2172308Wg.LIZ(null, "bottom", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&gravity=bottom&height=150&resize_duration=0&loading_center=0.1", "&gravity=bottom&height=150&resize_duration=0&loading_center=0.1", "&gravity=bottom&height=150&resize_duration=0&loading_center=0.1"}), Boolean.TRUE, 7), C2172308Wg.LIZ(null, "bottom", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&gravity=bottom&height=150&resize_duration=0&loading_center=0.1", "&gravity=bottom&height=150&resize_duration=0&loading_center=0.1", "&gravity=bottom&height=150&resize_duration=0&loading_center=0.1"}), null, 39), C2172308Wg.LIZ(420, "center", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&gravity=center&height=200&resize_duration=0", "&gravity=center&height=200&resize_duration=0", "&gravity=center&height=200&resize_duration=0"}), null, 38), C2172308Wg.LIZ(420, "center", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&gravity=center&width=300&height=300&resize_duration=0", "&gravity=center&width=300&height=300&resize_duration=0", "&gravity=center&width=300&height=300&resize_duration=0"}), null, 38), C2172308Wg.LIZ(Integer.valueOf(LivePhotoEditExperiments.DEFAULT), "center", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&gravity=center&width=300&height=300&resize_duration=0", "&gravity=center&width=300&height=300&resize_duration=0", "&gravity=center&width=300&height=300&resize_duration=0"}), null, 38));
    }

    public C14FY(C2172108We normalScreen, C2172108We foldableDeviceScreenFold, C2172108We foldableDeviceScreenUnfold, C2172108We padScreenPortrait, C2172108We padScreenLandscape) {
        Intrinsics.checkNotNullParameter(normalScreen, "normalScreen");
        Intrinsics.checkNotNullParameter(foldableDeviceScreenFold, "foldableDeviceScreenFold");
        Intrinsics.checkNotNullParameter(foldableDeviceScreenUnfold, "foldableDeviceScreenUnfold");
        Intrinsics.checkNotNullParameter(padScreenPortrait, "padScreenPortrait");
        Intrinsics.checkNotNullParameter(padScreenLandscape, "padScreenLandscape");
        this.LIZ = normalScreen;
        this.LIZIZ = foldableDeviceScreenFold;
        this.LIZJ = foldableDeviceScreenUnfold;
        this.LIZLLL = padScreenPortrait;
        this.LJ = padScreenLandscape;
    }
}
