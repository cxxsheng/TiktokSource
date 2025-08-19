package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideRegistryKt$delayAndSetResult$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0cT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1017220cT7 extends AbstractC19824012aZ<DuxPopover> {
    public final long e;

    public AbstractC1017220cT7(long j) {
        this.e = j;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null) {
            return C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ);
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ProfileMateEntranceGuideRegistryKt$delayAndSetResult$1(this.e, context.LIZIZ, this, null), 2, null);
    }
}
