package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;

/* renamed from: X.0LDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543620LDp extends C543670LDu {

    @SerializedName("open_id")
    public String LIZIZ;
    public User LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;

    @Override // X.C543670LDu
    public final boolean LIZ() {
        return !TextUtils.isEmpty(this.LIZIZ);
    }

    public final boolean LIZIZ() {
        User user = this.LIZJ;
        if (user == null) {
            return false;
        }
        if (!TextUtils.isEmpty(user.getUserId()) && !TextUtils.isEmpty(this.LIZJ.getSecUserId()) && !TextUtils.isEmpty(this.LIZJ.getNickname())) {
            return true;
        }
        ALog.e("MentionTitleMarker", "user is invalid");
        return false;
    }

    @Override // X.C543670LDu
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionTitleMarker{openId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", checkInvalid=");
        sb.append(LIZIZ());
        sb.append(", distanceOfEnd=");
        sb.append(this.LIZLLL);
        sb.append(", isInsertTitle=");
        sb.append(this.LJ);
        sb.append(", finalStart=");
        sb.append(this.LJFF);
        sb.append(", finalEnd=");
        sb.append(this.LJI);
        sb.append(", start=");
        sb.append(this.LIZ);
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
