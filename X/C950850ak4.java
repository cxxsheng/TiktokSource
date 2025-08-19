package X;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0ak4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950850ak4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, Aweme aweme) {
        String desc;
        Window window;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("allowScreenRecordIfNeed ");
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        if (C2272281Dq3.LIZIZ.LJIIIZ(aweme) && fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
        }
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, Aweme aweme) {
        String desc;
        Window window;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forbiddenScreenRecordIfNeed ");
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        if (C2272281Dq3.LIZIZ.LJIIIZ(aweme) && fragmentActivity != null && (window = fragmentActivity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8192);
        }
    }
}
