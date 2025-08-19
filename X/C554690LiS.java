package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554690LiS {

    @SerializedName("dialog_icon")
    public final String LIZ;

    @SerializedName("floater_icon")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C554690LiS) {
            return CheckNpe.checkEqual(((C554690LiS) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThanksDiggIconsConfig:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C554690LiS() {
        this("https://p3.douyinpic.com/aweme-client-static-resource/thanks_digg_dialog_icon.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-client-static-resource/creator_feedback_floater_icon.png~tplv-obj.image");
    }

    public C554690LiS(String dialogIcon, String floaterIcon) {
        Intrinsics.checkNotNullParameter(dialogIcon, "dialogIcon");
        Intrinsics.checkNotNullParameter(floaterIcon, "floaterIcon");
        this.LIZ = dialogIcon;
        this.LIZIZ = floaterIcon;
    }
}
