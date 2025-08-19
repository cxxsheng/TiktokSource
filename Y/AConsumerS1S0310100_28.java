package Y;

import X.C1311250k7M;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchUserResponse;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes22.dex */
public class AConsumerS1S0310100_28 implements Consumer {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS1S0310100_28 aConsumerS1S0310100_28, Object obj) {
        Throwable th = (Throwable) obj;
        if (aConsumerS1S0310100_28.z3) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aConsumerS1S0310100_28.j4;
            C1311250k7M c1311250k7M = (C1311250k7M) aConsumerS1S0310100_28.l0;
            TeenSearchRequestParam teenSearchRequestParam = (TeenSearchRequestParam) aConsumerS1S0310100_28.l1;
            HashMap map = (HashMap) aConsumerS1S0310100_28.l2;
            c1311250k7M.getClass();
            C1311250k7M.Yk1(teenSearchRequestParam, null, th, jElapsedRealtime, map);
            ((C1311250k7M) aConsumerS1S0310100_28.l0).f.setValue(3);
            return;
        }
        ((C1311250k7M) aConsumerS1S0310100_28.l0).e.setValue(3);
    }

    public static final void accept$0(AConsumerS1S0310100_28 aConsumerS1S0310100_28, Object obj) {
        String imprId;
        TeenSearchUserResponse teenSearchUserResponse = (TeenSearchUserResponse) obj;
        teenSearchUserResponse.setUserListRequestId();
        C1311250k7M c1311250k7M = (C1311250k7M) aConsumerS1S0310100_28.l0;
        LogPbBean logPb = teenSearchUserResponse.getLogPb();
        if (logPb != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        c1311250k7M.d = imprId;
        ((C1311250k7M) aConsumerS1S0310100_28.l0).c = teenSearchUserResponse.getHasMore();
        ((C1311250k7M) aConsumerS1S0310100_28.l0).a = teenSearchUserResponse.getCursor();
        if (aConsumerS1S0310100_28.z3) {
            List<User> userList = teenSearchUserResponse.getUserList();
            if (userList != null && !userList.isEmpty()) {
                ((C1311250k7M) aConsumerS1S0310100_28.l0).g.setValue(teenSearchUserResponse.getUserList());
                ((C1311250k7M) aConsumerS1S0310100_28.l0).f.setValue(1);
            } else {
                ((C1311250k7M) aConsumerS1S0310100_28.l0).f.setValue(2);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aConsumerS1S0310100_28.j4;
            C1311250k7M c1311250k7M2 = (C1311250k7M) aConsumerS1S0310100_28.l0;
            TeenSearchRequestParam teenSearchRequestParam = (TeenSearchRequestParam) aConsumerS1S0310100_28.l1;
            HashMap map = (HashMap) aConsumerS1S0310100_28.l2;
            c1311250k7M2.getClass();
            C1311250k7M.Yk1(teenSearchRequestParam, teenSearchUserResponse, null, jElapsedRealtime, map);
            return;
        }
        List<User> userList2 = teenSearchUserResponse.getUserList();
        if (userList2 != null && !userList2.isEmpty()) {
            List<User> value = ((C1311250k7M) aConsumerS1S0310100_28.l0).g.getValue();
            ArrayList arrayList = new ArrayList();
            if (value != null) {
                arrayList.addAll(value);
            }
            List<User> userList3 = teenSearchUserResponse.getUserList();
            if (userList3 != null) {
                arrayList.addAll(userList3);
            }
            ((C1311250k7M) aConsumerS1S0310100_28.l0).g.setValue(arrayList);
            ((C1311250k7M) aConsumerS1S0310100_28.l0).e.setValue(1);
            return;
        }
        ((C1311250k7M) aConsumerS1S0310100_28.l0).e.setValue(2);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AConsumerS1S0310100_28(long r2, com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam r4, X.C1311250k7M r5, java.util.HashMap r6, boolean r7, int r8) {
        /*
            r1 = this;
            r1.$t = r8
            if (r8 == 0) goto L13
            r0 = r1
            r0.z3 = r7
            r0.j4 = r2
            r0.l0 = r5
            r0.l1 = r4
            r0.l2 = r6
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.l0 = r5
            r0.z3 = r7
            r0.j4 = r2
            r0.l1 = r4
            r0.l2 = r6
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS1S0310100_28.<init>(long, com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam, X.0k7M, java.util.HashMap, boolean, int):void");
    }
}
