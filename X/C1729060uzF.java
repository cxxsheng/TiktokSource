package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple.PineappleVideoRedPacketViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.PineappleRedPacketSetting;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0uzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729060uzF {
    @JvmStatic
    public static PineappleVideoRedPacketViewModel LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || !PineappleRedPacketSetting.LIZ()) {
            return null;
        }
        return (PineappleVideoRedPacketViewModel) C1727890uxM.LIZ(fragmentActivity).get(PineappleVideoRedPacketViewModel.class);
    }
}
