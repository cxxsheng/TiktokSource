package X;

import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702220RZp {
    public static final TaskAnchorInfo LIZ(AVChallenge aVChallenge) {
        if (aVChallenge != null) {
            return LIZJ(aVChallenge).getAnchor();
        }
        return null;
    }

    public static final List<TaskMentionedUser> LIZIZ(AVChallenge aVChallenge) {
        if (aVChallenge != null) {
            return LIZJ(aVChallenge).getMentionedUsers();
        }
        return null;
    }

    public static final String LIZLLL(AVChallenge aVChallenge) {
        if (aVChallenge != null) {
            return LIZJ(aVChallenge).getTaskId();
        }
        return null;
    }

    public static final Integer LJ(AVChallenge aVChallenge) {
        if (aVChallenge != null) {
            return LIZJ(aVChallenge).getTaskType();
        }
        return null;
    }

    public static final NationalTask LIZJ(AVChallenge aVChallenge) {
        Intrinsics.checkNotNullParameter(aVChallenge, "<this>");
        NationalTask nationalTask = (NationalTask) aVChallenge.getFromExtra("extra_key_national_task");
        if (nationalTask == null) {
            NationalTask nationalTask2 = new NationalTask(null, null, null, 0, null, null, null);
            Map<String, Serializable> extras = aVChallenge.getExtras();
            Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
            extras.put("extra_key_national_task", nationalTask2);
            return nationalTask2;
        }
        return nationalTask;
    }
}
