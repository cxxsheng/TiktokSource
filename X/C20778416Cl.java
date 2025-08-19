package X;

import android.os.Handler;
import android.os.Message;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.16Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20778416Cl implements Continuation<PoiAwemeList, Void> {
    public final Handler a;
    public final int b;
    public final String c;

    @Override // bolts.Continuation
    public final Void then(Task<PoiAwemeList> task) {
        Handler handler = this.a;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(this.b);
            if (task.isCancelled()) {
                messageObtainMessage.obj = new C20778316Ck(this.c);
            } else if (task.isFaulted()) {
                C20778316Ck c20778316Ck = new C20778316Ck(this.c);
                c20778316Ck.LJI = task.getError();
                messageObtainMessage.obj = c20778316Ck;
            } else {
                C20778316Ck c20778316Ck2 = new C20778316Ck(this.c);
                PoiAwemeList result = task.getResult();
                if (result.status_code != 0) {
                    c20778316Ck2.LJI = new Exception("fail request due to wrong status code");
                } else {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    c20778316Ck2.LIZLLL = result.c;
                    long j = result.d;
                    c20778316Ck2.LIZIZ = j;
                    c20778316Ck2.LIZJ = j;
                    c20778316Ck2.LJII = result.g;
                    List<Aweme> list = result.b;
                    if (list != null) {
                        for (Aweme aweme : list) {
                            if (C877450YNo.LJFF(aweme)) {
                                FollowFeed followFeed = new FollowFeed(aweme);
                                followFeed.setRequestId(result.e);
                                arrayList2.add(followFeed);
                            }
                        }
                        arrayList.addAll(arrayList2);
                    }
                    c20778316Ck2.LIZ = arrayList;
                }
                messageObtainMessage.obj = c20778316Ck2;
            }
            this.a.sendMessage(messageObtainMessage);
            return null;
        }
        return null;
    }

    public C20778416Cl(WeakHandler weakHandler, int i, String str) {
        this.a = weakHandler;
        this.b = i;
        this.c = str;
    }
}
