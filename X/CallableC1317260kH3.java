package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0kH3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class CallableC1317260kH3<V> implements Callable {
    public static final CallableC1317260kH3<V> a = new CallableC1317260kH3<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AntiAddictionNoticeComponent.i.LJII(Trigger.AWEME_CHANGED);
        return Unit.INSTANCE;
    }
}
