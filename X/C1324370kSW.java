package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import com.ss.android.ugc.aweme.sticker.vote.VoteBottomSheetDialogFragment;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0kSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324370kSW {
    @JvmStatic
    public static VoteBottomSheetDialogFragment LIZ(VoteStruct voteStruct, Aweme aweme, String str, Long l) {
        List<OptionsBean> options;
        long jLongValue;
        if (voteStruct != null && (options = voteStruct.getOptions()) != null && options.size() >= 2) {
            VoteBottomSheetDialogFragment voteBottomSheetDialogFragment = new VoteBottomSheetDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_vote", voteStruct);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            bundle.putLong("initial_option_id", jLongValue);
            bundle.putSerializable("aweme", aweme);
            bundle.putString("enter_from", str);
            voteBottomSheetDialogFragment.setArguments(bundle);
            return voteBottomSheetDialogFragment;
        }
        return null;
    }
}
