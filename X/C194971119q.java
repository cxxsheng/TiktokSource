package X;

import com.ss.android.ugc.aweme.socialnotice.fans.FansDetailActivity;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.119q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final /* synthetic */ class C194971119q implements Function1 {
    public final /* synthetic */ int a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final int i = this.a;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new Function0() { // from class: X.03mR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = i;
                if (i2 == 21) {
                    return C984903mO.LIZIZ.LIZLLL();
                }
                if (i2 == 0) {
                    return FansDetailActivity.class;
                }
                return NotificationDetailActivity.class;
            }
        });
        return callScope.onDefault(new Function0() { // from class: X.119r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                if (i == 0) {
                    return FansDetailActivity.class;
                }
                return NotificationDetailActivity.class;
            }
        });
    }
}
