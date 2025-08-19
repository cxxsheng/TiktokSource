package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;

/* renamed from: X.0LDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543630LDq extends C0LE0 {

    @SerializedName("open_id")
    public String LJIIIZ;
    public User LJIIJ;

    public final boolean LIZIZ() {
        User user = this.LJIIJ;
        if (user == null) {
            return false;
        }
        if (!TextUtils.isEmpty(user.getUserId()) && !TextUtils.isEmpty(this.LJIIJ.getSecUserId()) && !TextUtils.isEmpty(this.LJIIJ.getNickname())) {
            return true;
        }
        ALog.e("MentionSticker", "user is invalid");
        return false;
    }

    @Override // X.C0LE0
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionSticker{openId='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", checkInvalid=");
        sb.append(LIZIZ());
        sb.append("} ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
