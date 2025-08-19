package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lT8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1363190lT8 extends C1363370lTQ {
    public final TransmitHandler c;
    public C1362470lRy d;
    public final MutableLiveData<C1234800i83> e;

    public C1362470lRy al1() {
        return this.d;
    }

    public C1363190lT8() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MDLyricsBaseViewModel_<init>_mHandler");
        this.c = transmitHandler;
        this.d = new C1362470lRy();
        this.e = new MutableLiveData<>();
    }

    public void bl1(C1362470lRy c1362470lRy) {
        Intrinsics.checkNotNullParameter(c1362470lRy, "<set-?>");
        this.d = c1362470lRy;
    }

    public final ArrayList<C1362540lS5> Yk1(C0IID c0iid) {
        if (c0iid.LIZLLL.size() <= 0) {
            return null;
        }
        ArrayList<C1362550lS6> arrayList = c0iid.LIZLLL;
        ArrayList<C1362540lS5> arrayList2 = new ArrayList<>();
        Iterator<C1362550lS6> it = arrayList.iterator();
        while (it.hasNext()) {
            C1362550lS6 next = it.next();
            C1362540lS5 c1362540lS5 = new C1362540lS5(3, next);
            c1362540lS5.LIZJ = C1362890lSe.LIZ(al1(), next.LIZ);
            arrayList2.add(c1362540lS5);
        }
        C1362540lS5 c1362540lS52 = new C1362540lS5(1, 2);
        c1362540lS52.LIZJ = al1().LJIIIZ();
        arrayList2.add(0, c1362540lS52);
        C1362540lS5 c1362540lS53 = new C1362540lS5(2, 2);
        c1362540lS53.LIZJ = al1().LIZ();
        arrayList2.add(c1362540lS53);
        return arrayList2;
    }

    public final void Zk1(final C1234800i83 c1234800i83, MDMusic mDMusic) {
        String lrcUrl;
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do result  ->  the lyrics info, musicID is: ");
        sb.append(c1234800i83.LIZIZ);
        sb.append(",  Lyric_url is: ");
        Integer numValueOf = null;
        if (mDMusic != null) {
            lrcUrl = mDMusic.getLrcUrl();
        } else {
            lrcUrl = null;
        }
        sb.append(lrcUrl);
        sb.append(",  Lyric_type is: ");
        if (mDMusic != null) {
            numValueOf = Integer.valueOf(mDMusic.getLrcType());
        }
        sb.append(numValueOf);
        sb.append(",  itemViewInfoList size is: ");
        ArrayList<C1362540lS5> arrayList = c1234800i83.LIZ;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        sb.append(size);
        Logger.d("MDLyricsViewModel", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            this.e.setValue(c1234800i83);
        } else {
            this.c.post(new Runnable() { // from class: X.0lT9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e.setValue(c1234800i83);
                }
            });
        }
    }
}
