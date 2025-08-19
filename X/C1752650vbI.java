package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752650vbI {
    public C1752670vbK LIZ;

    public final void LIZ(Fragment fragment) {
        Boolean boolValueOf;
        AmeActivity ameActivity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.LIZ != null && (fragment.getActivity() instanceof AmeActivity)) {
            FragmentActivity activity = fragment.getActivity();
            if ((activity instanceof AmeActivity) && (ameActivity = (AmeActivity) activity) != null) {
                boolValueOf = Boolean.valueOf(ameActivity.removeAmeActivityResultListener("halfChatRoom_ameOnActivityResult"));
            } else {
                boolValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hashCode());
            sb.append(" remove ");
            sb.append(boolValueOf);
            IMLog.i(StringBuilderCache.release(sb));
            C1752670vbK c1752670vbK = this.LIZ;
            if (c1752670vbK != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1752670vbK.a);
                sb2.append(" ImShootActivityResultExp onDestroy");
                IMLog.i(StringBuilderCache.release(sb2));
                c1752670vbK.b = null;
            }
            this.LIZ = null;
        }
    }
}
