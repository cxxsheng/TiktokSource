package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.comment.services.CommentListState;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dVU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057130dVU {
    public static final MutableLiveData<CommentListState> LIZ = new MutableLiveData<>();
    public static int LIZIZ = 100;

    @JvmStatic
    public static final void LIZ(CommentListState commentListState) {
        if (commentListState.LIZ == 0) {
            commentListState.LJ = LIZIZ;
            LIZIZ = 100;
        }
        LIZ.setValue(commentListState);
    }
}
