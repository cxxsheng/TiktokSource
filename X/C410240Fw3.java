package X;

import Y.ACallableS396S0100000_9;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;

/* renamed from: X.0Fw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410240Fw3 {
    public static void LIZ(List<Aweme> list) {
        if (list != null && !list.isEmpty()) {
            Task.callInBackground(new ACallableS396S0100000_9(list, (List<? extends MediaModel>) 32));
        }
    }
}
