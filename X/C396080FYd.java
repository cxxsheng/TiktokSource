package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396080FYd {
    public final AbstractC1832310xfm<?, ? extends ViewGroup.MarginLayoutParams> LIZ;
    public final Context LIZIZ;
    public FragmentActivity LIZJ;
    public Fragment LIZLLL;

    public final void LIZIZ() {
        C396070FYc c396070FYcLIZ = LIZ();
        FragmentActivity fragmentActivity = c396070FYcLIZ.LIZIZ;
        if (fragmentActivity != null) {
            fragmentActivity.getLifecycle().addObserver(c396070FYcLIZ.LIZ);
        }
        Fragment fragment = c396070FYcLIZ.LIZJ;
        if (fragment != null) {
            fragment.getLifecycle().addObserver(c396070FYcLIZ.LIZ);
        }
    }

    public final C396070FYc LIZ() {
        if (this.LIZJ == null) {
            if (this.LIZLLL == null) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("both attachedActivity and attachedFragment is null");
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("attached both null:");
                sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(illegalArgumentException));
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                throw illegalArgumentException;
            }
        } else if (this.LIZLLL != null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("attachedActivity and attachedFragment can not been set at the same time");
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("attached both exist:");
            sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(illegalArgumentException2));
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            throw illegalArgumentException2;
        }
        return new C396070FYc(this);
    }

    public C396080FYd(AbstractC1832310xfm<?, ? extends ViewGroup.MarginLayoutParams> blockGroup, Context activityContext) {
        Intrinsics.checkNotNullParameter(blockGroup, "blockGroup");
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        this.LIZ = blockGroup;
        this.LIZIZ = activityContext;
    }
}
