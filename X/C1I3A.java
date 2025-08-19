package X;

import O.O;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.downloader.pojo.Task;
import org.json.JSONObject;

/* renamed from: X.1I3A, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3A implements WeakHandler.IHandler {
    public int a;
    public final C1I3C b;
    public int c;
    public boolean d;
    public int e;
    public Task f;
    public InterfaceC2381161I3b g;
    public final WeakHandler h;

    public final String LIZ() {
        C1I3C c1i3c = this.b;
        if (c1i3c != null) {
            return c1i3c.LIZ;
        }
        return "";
    }

    public final String toString() {
        C1I3C c1i3c = this.b;
        if (c1i3c == null) {
            return "null";
        }
        return c1i3c.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r3 = this;
            X.1I3C r0 = r3.b
            if (r0 == 0) goto L38
            com.ss.ttvideoengine.model.VideoRef r1 = r0.LJIIIZ
            if (r1 == 0) goto L38
            java.lang.String r0 = r0.LJII
            com.ss.ttvideoengine.model.VideoInfo r1 = X.C0IP0.LIZ(r1, r0)
            r2 = 0
            if (r1 == 0) goto L36
            r0 = 0
            java.lang.String r1 = r1.getValueStr(r0)
        L16:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L38
            java.lang.String r2 = com.ss.ttvideoengine.utils.TTHelper.LIZIZ(r1, r2)
        L20:
            android.os.Message r1 = android.os.Message.obtain()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L3b
            r0 = 12
            r1.what = r0
            r1.obj = r2
            com.bytedance.common.utility.collection.WeakHandler r0 = r3.h
            r0.sendMessage(r1)
            return
        L36:
            r1 = r2
            goto L16
        L38:
            java.lang.String r2 = ""
            goto L20
        L3b:
            r0 = 13
            r1.what = r0
            X.1I3C r0 = r3.b
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.LIZ
        L45:
            r1.obj = r0
            com.bytedance.common.utility.collection.WeakHandler r0 = r3.h
            r0.sendMessage(r1)
            return
        L4d:
            java.lang.String r0 = "-1"
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I3A.LIZIZ():void");
    }

    public final void LIZJ(int i) {
        this.e = i;
        this.b.LJIILIIL.LIZJ = i;
    }

    public C1I3A(C1I3C c1i3c) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "DownloadTask_<init>_mHandler");
        this.h = weakHandler;
        this.b = c1i3c;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        InterfaceC2381161I3b interfaceC2381161I3b;
        this.d = false;
        int i = message.what;
        if (i == 13) {
            InterfaceC2381161I3b interfaceC2381161I3b2 = this.g;
            if (interfaceC2381161I3b2 != null) {
                ((C1I3G) interfaceC2381161I3b2).LIZ();
                try {
                    new JSONObject().put("video_id", (String) message.obj);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rep2.ca.do.dow42", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        if (i == 12 && (interfaceC2381161I3b = this.g) != null) {
            String str = (String) message.obj;
            if (this.b != null) {
                C19848912ea c19848912ea = new C19848912ea();
                new StringBuilder();
                c19848912ea.LIZIZ(O.C(C1I3B.LIZLLL().f, this.b.LIZ));
                c19848912ea.LIZJ(str);
                c19848912ea.LIZJ = false;
                c19848912ea.LIZLLL = false;
                c19848912ea.LJFF = true;
                c19848912ea.LJI = 1000L;
                c19848912ea.LJ = 5;
                this.f = c19848912ea.LIZ();
                C1I3G c1i3g = (C1I3G) this.g;
                C1I3A c1i3a = c1i3g.LIZ;
                if (c1i3a.e != 1) {
                    c1i3g.LJ.LIZLLL[c1i3g.LIZIZ] = null;
                    return;
                } else {
                    if (c1i3a.c != c1i3g.LIZJ) {
                        c1i3g.LJ.LIZLLL[c1i3g.LIZIZ] = null;
                        return;
                    }
                    C19849712ei.LIZLLL().LJ(c1i3g.LIZ.f, c1i3g.LIZLLL);
                    C19849712ei.LIZLLL().LJFF(c1i3g.LIZ.f);
                    Logger.debug();
                    return;
                }
            }
            ((C1I3G) interfaceC2381161I3b).LIZ();
        }
    }
}
