package Y;

import com.bytedance.bdp.app.interactgame.biz.jsruntime.TMPRuntime;
import com.bytedance.bdp.app.interactgame.webview.WebViewManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ACallableS0S2101000_11 implements Callable {
    public final int $t;
    public int i3;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2101000_11 aCallableS0S2101000_11) {
        try {
            ((WebViewManager) ((TMPRuntime) aCallableS0S2101000_11.l2).LIZ.getService(WebViewManager.class)).publish(aCallableS0S2101000_11.i3, aCallableS0S2101000_11.s0, String.valueOf(aCallableS0S2101000_11.s1));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.jsr2.TMPRuntime$publish$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return null;
        }
    }

    public static final Object call$1(ACallableS0S2101000_11 aCallableS0S2101000_11) {
        try {
            BdpAppContext bdpAppContext = ((TMGRuntime) aCallableS0S2101000_11.l2).LJIIIZ;
            Intrinsics.checkNotNull(bdpAppContext);
            ((com.minigame.merge.miniapp.WebViewManager) bdpAppContext.getService(com.minigame.merge.miniapp.WebViewManager.class)).publish(aCallableS0S2101000_11.i3, aCallableS0S2101000_11.s0, aCallableS0S2101000_11.s1);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.j.TMGRuntime$publish$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x020c, code lost:
    
        if (r0 != null) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS0S2101000_11 r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S2101000_11.call$2(Y.ACallableS0S2101000_11):java.lang.Object");
    }

    public ACallableS0S2101000_11(Object obj, int i, String str, String str2, int i2) {
        this.$t = i2;
        this.l2 = obj;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
