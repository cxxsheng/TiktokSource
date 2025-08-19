package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.alading.VsLiveInfo;
import com.ss.android.ugc.aweme.discover.alading.VsUserInfo;
import com.ss.android.ugc.aweme.discover.alading.VsVideoInfo;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887840YlX {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("type")
    public Integer LIZIZ;

    @SerializedName("user_list")
    public final List<SearchUser> LIZJ;

    @SerializedName("background_list")
    public final List<Object> LIZLLL;

    @SerializedName("vs_video_info")
    public VsVideoInfo LJ;

    @SerializedName("vs_live_info")
    public VsLiveInfo LJFF;

    @SerializedName("vs_user_info")
    public VsUserInfo LJI;

    public final int hashCode() {
        List<SearchUser> list = this.LIZJ;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C887840YlX.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.SearchRelatedInfo");
        return Intrinsics.areEqual(this.LIZJ, ((C887840YlX) obj).LIZJ);
    }
}
