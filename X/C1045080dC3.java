package X;

import android.content.Context;
import com.ss.android.ugc.aweme.cmtmanager.CmtReplyDetailActivity;
import com.ss.android.ugc.aweme.cmtmanager.CommentManagerActivity;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045080dC3 {
    @JvmStatic
    public static final boolean LIZ(Context context) {
        if (context == null) {
            return false;
        }
        if (!(context instanceof CommentManagerActivity) && !(context instanceof CmtReplyDetailActivity)) {
            return false;
        }
        return true;
    }
}
