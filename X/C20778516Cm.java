package X;

import android.os.Handler;
import android.os.Message;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.poi.bean.PoiRateItem;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20778516Cm implements Continuation<PoiRateAwemeResponse, Void> {
    public final Handler a;
    public final int b;
    public final String c;
    public final boolean d;
    public final Function0<Unit> e;

    @Override // bolts.Continuation
    public final Void then(Task<PoiRateAwemeResponse> task) {
        Handler handler = this.a;
        if (handler != null && task != null) {
            Message messageObtainMessage = handler.obtainMessage(this.b);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            if (task.isCancelled()) {
                messageObtainMessage.obj = null;
            } else if (task.isFaulted()) {
                messageObtainMessage.obj = task.getError();
            } else {
                C20778316Ck c20778316Ck = new C20778316Ck(this.c);
                PoiRateAwemeResponse result = task.getResult();
                ArrayList arrayList = new ArrayList();
                c20778316Ck.LIZLLL = result.getHasMore();
                c20778316Ck.LIZIZ = result.getCursor();
                c20778316Ck.LIZJ = result.getCursor();
                c20778316Ck.LJ = result.LJJLIIIJLJLI();
                if (result.LJJLIIJ() != null) {
                    boolean z = false;
                    for (C411310Fxm c411310Fxm : result.LJJLIIJ()) {
                        if (c411310Fxm.LIZ() != null) {
                            Aweme awemeLIZ = c411310Fxm.LIZ();
                            Intrinsics.checkNotNull(awemeLIZ);
                            awemeLIZ.setRateScore(c411310Fxm.LIZLLL());
                            if (C877450YNo.LJFF(c411310Fxm.LIZ())) {
                                arrayList.add(new FollowFeed(c411310Fxm.LIZ()));
                            }
                        } else {
                            if (!this.d && !z) {
                                C20778616Cn c20778616Cn = new C20778616Cn();
                                c20778616Cn.LIZIZ = result.LJJLIIIJLLLLLLLZ();
                                c20778616Cn.LIZJ = 2;
                                arrayList.add(new PoiRateItem(c20778616Cn));
                                this.e.invoke();
                                z = true;
                            }
                            C20778616Cn c20778616Cn2 = new C20778616Cn();
                            c20778616Cn2.LIZ = c411310Fxm;
                            c20778616Cn2.LIZJ = 1;
                            arrayList.add(new PoiRateItem(c20778616Cn2));
                        }
                    }
                }
                c20778316Ck.LIZ = arrayList;
                messageObtainMessage.obj = c20778316Ck;
            }
            this.a.sendMessage(messageObtainMessage);
        }
        return null;
    }

    public C20778516Cm(WeakHandler handler, String requestKey, boolean z, Function0 callback) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = handler;
        this.b = 65282;
        this.c = requestKey;
        this.d = z;
        this.e = callback;
    }
}
