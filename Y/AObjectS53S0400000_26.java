package Y;

import X.C0ZHL;
import X.C1180500giT;
import X.C1180540giX;
import X.C1184710gpG;
import X.C1184720gpH;
import X.C898510Z6o;
import X.InterfaceC897950Z4k;
import X.RunnableC1180460giP;
import android.os.MessageQueue;
import androidx.activity.result.ActivityResultCaller;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab.DynamicTabDelayIdleExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab.DynamicTabModule;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class AObjectS53S0400000_26 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$0(AObjectS53S0400000_26 aObjectS53S0400000_26, Object obj) {
        C1184710gpG c1184710gpG;
        C898510Z6o c898510Z6o;
        String string;
        InterfaceC897950Z4k interfaceC897950Z4k;
        Object obj2;
        C1184720gpH c1184720gpH = (C1184720gpH) obj;
        if (c1184720gpH.LIZLLL == ResponseType.CHUNK_STREAM) {
            Integer numValueOf = null;
            if ((c1184720gpH instanceof C1184710gpG) && (c1184710gpG = (C1184710gpG) c1184720gpH) != null && c1184710gpG.LJ == ChunkStreamSignal.ON_GLOBAL_DATA_RECEIVED && (c898510Z6o = (C898510Z6o) c1184710gpG.LIZIZ) != null) {
                C0ZHL c0zhl = (C0ZHL) aObjectS53S0400000_26.l0;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS53S0400000_26.l1;
                DynamicTabModule dynamicTabModule = (DynamicTabModule) aObjectS53S0400000_26.l2;
                C1180540giX c1180540giX = (C1180540giX) aObjectS53S0400000_26.l3;
                SearchDynamicTabResponse searchDynamicTabResponseLJ = c898510Z6o.LJ();
                if (searchDynamicTabResponseLJ != null) {
                    Map<String, ? extends Object> map = c898510Z6o.f;
                    if (map != null && (obj2 = map.get("keyword")) != null) {
                        string = obj2.toString();
                    } else {
                        string = null;
                    }
                    Intrinsics.checkNotNullParameter(c0zhl, "<this>");
                    ActivityResultCaller activityResultCaller = c0zhl.LIZIZ;
                    if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                        numValueOf = Integer.valueOf(interfaceC897950Z4k.getPageIndex());
                    }
                    if (string != null && numValueOf != null) {
                        C1180500giT c1180500giT = (C1180500giT) objectRef.element;
                        if (c1180500giT != null) {
                            c1180500giT.LIZIZ = c898510Z6o.LIZIZ().LIZLLL;
                        }
                        final RunnableC1180460giP runnableC1180460giP = new RunnableC1180460giP(objectRef, dynamicTabModule, c1180540giX, searchDynamicTabResponseLJ, string, numValueOf);
                        Lazy lazy = DynamicTabDelayIdleExp.LIZIZ;
                        if (((DynamicTabDelayIdleExp.Config) lazy.getValue()).getEnable()) {
                            CachalotALog.LJ("DynamicTabModule", "dynamicTabData received, post to idle");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0giU
                                @Override // android.os.MessageQueue.IdleHandler
                                public final boolean queueIdle() {
                                    runnableC1180460giP.run();
                                    return false;
                                }
                            });
                            long maxDelay = ((DynamicTabDelayIdleExp.Config) lazy.getValue()).getMaxDelay();
                            if (maxDelay >= 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("dynamicTabData received, postdelayed: ");
                                sb.append(maxDelay);
                                CachalotALog.LJ("DynamicTabModule", StringBuilderCache.release(sb));
                                ThreadUtils.LIZJ(maxDelay, runnableC1180460giP);
                                return;
                            }
                            return;
                        }
                        CachalotALog.LJ("DynamicTabModule", "dynamicTabData received");
                        runnableC1180460giP.run();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$1(Y.AObjectS53S0400000_26 r26, java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS53S0400000_26.onChanged$1(Y.AObjectS53S0400000_26, java.lang.Object):void");
    }

    public AObjectS53S0400000_26(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
