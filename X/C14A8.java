package X;

import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14A8, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14A8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Aweme aweme, final DiggAction action, String enterFrom, final C14AA callback) {
        int i;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (action == DiggAction.DIGG) {
            i = 1;
        } else {
            i = 0;
        }
        C0W3N c0w3n = new C0W3N();
        c0w3n.bindModel(new C1074380dxJ());
        c0w3n.LJJ(new C0W3M() { // from class: X.14AB
            @Override // X.C0W3M
            public final void onItemDiggSuccess(Pair<String, Integer> pair) {
                callback.LIZIZ(aweme, action);
            }

            @Override // X.C0W3M
            public final void onItemDiggFailed(Exception exc) {
                C14AC.LIZ(C21629519e6.LJFF(aweme));
                callback.LIZ(aweme, action, exc);
            }
        });
        aweme.isAwemeFromXiGua();
        Aweme forwardItem = aweme.getForwardItem();
        if (c0w3n.LJJJJL()) {
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            boolean zIsAwemeFromXiGua = aweme.isAwemeFromXiGua();
            if (forwardItem != null) {
                aid = forwardItem.getAid();
            } else {
                aid = null;
            }
            C817240Vux.LIZ(c0w3n, aid2, i, zIsAwemeFromXiGua, aid, enterFrom, 0, null, null, 448);
            return;
        }
        if (aweme.isForwardAweme() && forwardItem != null) {
            c0w3n.sendRequest(aweme.getAid(), forwardItem.getAid(), Integer.valueOf(i), enterFrom, 0);
        } else {
            c0w3n.sendRequest(aweme.getAid(), Integer.valueOf(i), enterFrom, 0);
        }
    }
}
