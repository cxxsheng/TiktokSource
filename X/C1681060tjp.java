package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.following.model.QuestionInfo;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailBottomSheet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0tjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681060tjp {
    @JvmStatic
    public static QuestionAnswerDetailBottomSheet LIZ(QuestionInfo questionInfo, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("sticker_info", questionInfo);
        bundle.putString("enter_from", str);
        bundle.putString("outer_aweme_gid", str2);
        bundle.putString("outer_aweme_uid", str3);
        QuestionAnswerDetailBottomSheet questionAnswerDetailBottomSheet = new QuestionAnswerDetailBottomSheet();
        questionAnswerDetailBottomSheet.setArguments(bundle);
        return questionAnswerDetailBottomSheet;
    }
}
