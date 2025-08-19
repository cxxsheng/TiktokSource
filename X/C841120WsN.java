package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.following.qa.ask.QuestionAskDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0WsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841120WsN {
    @JvmStatic
    public static QuestionAskDialog LIZ(Long l, Integer num, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        if (l != null) {
            bundle.putLong("asked_user_id", l.longValue());
        }
        bundle.putString("enter_from", str);
        bundle.putString("previous_page", str2);
        if (num != null) {
            bundle.putInt("source", num.intValue());
        }
        bundle.putString("outer_aweme_uid", str3);
        QuestionAskDialog questionAskDialog = new QuestionAskDialog();
        questionAskDialog.setArguments(bundle);
        return questionAskDialog;
    }
}
