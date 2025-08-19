package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1FQG, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQG implements CountDownTimer.CountDownTimerListener, WeakHandler.IHandler {
    public static volatile C1FQG i;
    public static final String j = C1FQF.h;
    public static final long k;
    public static final long l;
    public CountDownTimer b;
    public final WeakHandler c;
    public List<InterfaceC2310711FQc> e;
    public UgAwemeActivitySetting g;
    public long a = k;
    public final List<C1FQO> d = new ArrayList();
    public boolean f = false;
    public final C1FQJ h = new C1FQJ(this);

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j2) {
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        k = timeUnit.toMillis(10L);
        l = timeUnit.toMillis(1L);
    }

    public static C1FQG LIZ() {
        if (i == null) {
            synchronized (C1FQG.class) {
                if (i == null) {
                    i = new C1FQG();
                }
            }
        }
        return i;
    }

    public C1FQG() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "MonitorTimeLimitActivityService_<init>_mHandler");
        this.c = weakHandler;
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        ALog.d(j, "timeLimitActivity onFinish");
        this.f = false;
        List<InterfaceC2310711FQc> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC2310711FQc) it.next()).LIZJ();
            }
        }
        LIZIZ(this.g);
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
        ALog.d(j, "timeLimitActivity onStart");
        this.f = true;
        List<InterfaceC2310711FQc> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC2310711FQc) it.next()).LIZIZ();
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what == 124) {
            this.h.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r15) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FQG.LIZIZ(com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting):void");
    }
}
