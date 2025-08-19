package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064220dgv {
    public static final /* synthetic */ int LIZ = 0;

    public static Bundle LIZ() {
        Bundle bundle = new Bundle();
        bundle.putString("reflowtime", "im");
        bundle.putBoolean("support_backflow_self", true);
        bundle.putBoolean("backflow_check_isdeeplink", false);
        bundle.putBoolean("backflow_check_iscanshow", false);
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("group_chat");
        bundle.putStringArrayList("support_backflow_type", arrayList);
        return bundle;
    }

    public static String LIZIZ(FragmentActivity fragmentActivity, Comment comment) {
        String uid;
        String text = comment.getText();
        if (text == null) {
            text = "";
        }
        String string = fragmentActivity.getString(R.string.__res_0x7f112da8, C10W6.LIZIZ(comment.getUser()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        User user = comment.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (C10W6.LJJ(uid)) {
            if (text.length() == 0) {
                return string;
            }
            return text;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(text);
        return StringBuilderCache.release(sb);
    }
}
