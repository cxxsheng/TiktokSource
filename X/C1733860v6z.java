package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.ReplyKeyboardViewModel;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733860v6z {
    @JvmStatic
    public static ReplyKeyboardViewModel LIZ(FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ReplyKeyboardViewModel) C1754270vdu.LIZIZ().LJJJLZIJ(ctx, ReplyKeyboardViewModel.class);
    }

    public static boolean LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null) {
            for (Fragment fragment : fragments) {
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                Intrinsics.checkNotNull(fragment);
                if (iChatRoomServiceLIZIZ.LLJILJILJ(fragment)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
