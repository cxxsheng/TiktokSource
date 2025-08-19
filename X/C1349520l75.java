package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "feed_privacy_tag")
/* renamed from: X.0l75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349520l75 extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1349520l75) {
            return CheckNpe.checkEqual(((C1349520l75) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionSceneData$FeedPrivacyTag:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1349520l75(String text, String icon) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.LIZ = text;
        this.LIZIZ = icon;
    }
}
