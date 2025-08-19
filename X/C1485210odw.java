package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* renamed from: X.0odw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485210odw implements IFollowPair {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;

    @SerializedName("follow_status")
    public int LJFF;

    @SerializedName("prompts")
    public String LJI;
    public HashMap<String, String> LJII;
    public boolean LJIIIIZZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair
    public final long getRoomId() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair
    public final String getSecUserId() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair
    public final int getFollowStatus() {
        int i = this.LJFF;
        if (i < 0 || i > 2) {
            this.LJFF = 0;
        }
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair
    public final String getUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.LIZ), this.LIZIZ);
    }
}
