package X;

import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074350dxG extends C1074340dxF implements InterfaceC889230Ynm {
    public Function0<String> g;

    public C1074350dxG() {
        super("search_experience", 9);
    }

    @Override // X.C1074340dxF, X.InterfaceC872790Y5q
    public final String LLILLL() {
        Function0<String> function0 = this.g;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // X.InterfaceC889230Ynm
    public final void LJIIIIZZ(String enterMethod, Aweme aweme, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        K k = this.mView;
        if (k != 0 && ((h) k).isViewValid()) {
            this.e = aweme;
            DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
            T t2 = this.mModel;
            if (t2 != 0 && (t2 instanceof C1074380dxJ)) {
                z = true;
            } else {
                z = false;
            }
            String aid = null;
            if (z) {
                Object[] objArr = new Object[1];
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                objArr[0] = new DiggRequestParams(aid, false, i, this.b, null, 0, 0, null, false, null, 65520);
                sendRequest(objArr);
                return;
            }
            Object[] objArr2 = new Object[3];
            if (aweme != null) {
                aid = aweme.getAid();
            }
            objArr2[0] = aid;
            objArr2[1] = Integer.valueOf(i);
            objArr2[2] = this.b;
            sendRequest(objArr2);
        }
    }
}
