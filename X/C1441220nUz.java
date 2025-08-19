package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1441220nUz {
    public final User LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public ImageModel LIZ() {
        return this.LIZ.getAvatarMedium();
    }

    public String LIZIZ() {
        return LIZJ();
    }

    public String LIZJ() {
        String nickName = this.LIZ.getNickName();
        if (nickName == null) {
            return "";
        }
        return nickName;
    }

    public int hashCode() {
        return this.LIZ.getIdStr().hashCode();
    }

    public C1441220nUz(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1441220nUz)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ.getIdStr(), ((C1441220nUz) obj).LIZ.getIdString());
    }
}
