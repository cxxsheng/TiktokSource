package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20684515q4 extends AbstractC20684615q5 {
    @Override // X.AbstractC20684615q5
    public final void Yk1(final C1094720eU7 config, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ShareUtilImpl.LJJJLIIL().LJJIJIL(config, activity, new C1094630eTy() { // from class: X.15q3
            @Override // X.C1094630eTy
            public final void LIZJ(String desc) {
                Intrinsics.checkNotNullParameter(desc, "desc");
                if (config.LJIIL == null) {
                    IMLog.LIZJ("command null");
                }
                this.a.setValue(config.LJIIL);
            }

            @Override // X.C1094630eTy
            public final void LIZ(C1094720eU7 config2, Context context) {
                Intrinsics.checkNotNullParameter(config2, "config");
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.setValue(null);
            }
        });
    }
}
