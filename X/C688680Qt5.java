package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.utils.AVChallengeUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688680Qt5 implements InterfaceC672980QLd {
    public List<? extends AVChallenge> LIZ;

    @Override // X.InterfaceC672980QLd
    public final Bundle LJLJL() {
        boolean z;
        List<? extends AVChallenge> list = this.LIZ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Serializable serializable = null;
        if (z) {
            return null;
        }
        Bundle bundle = new Bundle();
        List<? extends AVChallenge> list2 = this.LIZ;
        if (list2 instanceof Serializable) {
            serializable = (Serializable) list2;
        }
        bundle.putSerializable("Key_mv_challenge", serializable);
        return bundle;
    }

    public final void LIZ(Bundle data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<String> stringArrayList = data.getStringArrayList("Key_challenge_id");
        if (stringArrayList == null) {
            return;
        }
        AVChallengeUtils.LIZ(stringArrayList, new ALambdaS900S0100000_16(this, 502));
    }
}
