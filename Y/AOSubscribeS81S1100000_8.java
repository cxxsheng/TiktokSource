package Y;

import X.C1053630dPq;
import X.C397360FbH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AOSubscribeS81S1100000_8 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Aweme> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS81S1100000_8 aOSubscribeS81S1100000_8, ObservableEmitter emitter) {
        Aweme awemeQueryAweme;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1053630dPq c1053630dPq = (C1053630dPq) aOSubscribeS81S1100000_8.l1;
        String str = aOSubscribeS81S1100000_8.s0;
        try {
            if (StringUtilsKt.isNonNullOrEmpty(str) && c1053630dPq.LIZLLL.containsKey(str)) {
                Object obj = ((LinkedHashMap) c1053630dPq.LIZLLL).get(str);
                Intrinsics.checkNotNull(obj);
                awemeQueryAweme = (Aweme) obj;
            } else {
                awemeQueryAweme = DetailFeedServiceImpl.LIZ().queryAweme(str, "");
                c1053630dPq.LIZLLL.put(str, awemeQueryAweme);
            }
            emitter.onNext(awemeQueryAweme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.man.Live520RoomCommentManager$requestAwemeModel$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            emitter.onError(e);
        }
    }

    public static final void subscribe$1(AOSubscribeS81S1100000_8 aOSubscribeS81S1100000_8, ObservableEmitter source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aOSubscribeS81S1100000_8.l1;
        String str = aOSubscribeS81S1100000_8.s0;
        c397360FbHLJFF.getClass();
        List listLJI = C397360FbH.LJI(str, list, true, true, false);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJI).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!arrayList.contains(next)) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        source.onNext(arrayList);
        source.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS81S1100000_8 aOSubscribeS81S1100000_8, ObservableEmitter source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
        List list = (List) aOSubscribeS81S1100000_8.l1;
        String str = aOSubscribeS81S1100000_8.s0;
        c397360FbHLJFF.getClass();
        List listLJI = C397360FbH.LJI(str, list, true, true, false);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLJI).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!arrayList.contains(next)) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        source.onNext(arrayList);
        source.onComplete();
    }

    public AOSubscribeS81S1100000_8(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
