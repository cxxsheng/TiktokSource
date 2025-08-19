package X;

import O.O;
import Y.AConsumerS109S0100000_22;
import Y.AConsumerS4S0100100_22;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0aUU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC941190aUU implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final Long b;
    public final Long c;
    public Set<Long> d;
    public final List<Consumer<Map<Long, Long>>> e;
    public final String f;
    public final /* synthetic */ C941200aUV g;

    public final void LIZ() {
        this.a = false;
        Map<Long, Long> map = this.g.LIZ;
        if (!CollectionUtils.isEmpty(this.e)) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                try {
                    ((Consumer) it.next()).accept(map);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv641", "ores", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("LiveStateManager", O.C("onResult:", Log.getStackTraceString(e)));
                }
            }
        }
        this.g.LJIIIZ();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Observable<LiveStateResponse> observableLiveStatesWithScene;
        Long l;
        this.a = true;
        Long l2 = this.b;
        if (l2 != null && (l = this.c) != null) {
            this.g.LIZJ.put(l2, l);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = 0;
        if (this.b.longValue() != 0) {
            Long l3 = (Long) ((HashMap) this.g.LIZIZ).get(Long.valueOf(this.b.longValue()));
            if (l3 != null) {
                jLongValue = l3.longValue();
            }
            if (jCurrentTimeMillis - Long.valueOf(jLongValue).longValue() < C941200aUV.LJ()) {
                LIZ();
                return;
            }
        }
        this.d = new HashSet(this.g.LIZJ.snapshot().keySet());
        StringBuilder sb = new StringBuilder();
        this.d.add(this.b);
        if (!CollectionUtils.isEmpty(this.d)) {
            Iterator<Long> it = this.d.iterator();
            while (it.hasNext()) {
                sb.append(String.valueOf(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        if (string.endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            string = string.substring(0, string.length() - 1);
        }
        if (TextUtils.isEmpty(this.f)) {
            observableLiveStatesWithScene = this.g.LJII.liveStates(string);
        } else {
            observableLiveStatesWithScene = this.g.LJII.liveStatesWithScene(this.f, string);
        }
        observableLiveStatesWithScene.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS4S0100100_22(jCurrentTimeMillis, this, 2), new AConsumerS109S0100000_22(this, 227));
    }

    public RunnableC941190aUU(C941200aUV c941200aUV, Long l, Long l2, Consumer consumer) {
        this.g = c941200aUV;
        ArrayList arrayList = new ArrayList(3);
        this.e = arrayList;
        this.b = l;
        this.c = l2;
        arrayList.add(consumer);
        this.f = "";
    }
}
