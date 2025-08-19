package X;

import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0Zyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C921610Zyu extends LiveRoomEnterParam {
    public User LJIJJ;

    @Override // com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam, X.AbstractC922680a0d
    public String LIZIZ() {
        String uid;
        User user = this.LJIJJ;
        if (user == null || (uid = user.getUid()) == null) {
            return super.LIZIZ();
        }
        return uid;
    }

    public C921610Zyu(User user) {
        long j;
        super(null);
        this.LJIJJ = user;
        if (user != null) {
            j = user.roomId;
        } else {
            j = 0;
        }
        this.LIZ = j;
        this.LJIJ = C919190Zv0.LIZ(user);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x018b  */
    @Override // com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveRoomEnterParam, X.AbstractC922670a0c, X.AbstractC922680a0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle LIZ(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C921610Zyu.LIZ(android.os.Bundle):android.os.Bundle");
    }
}
