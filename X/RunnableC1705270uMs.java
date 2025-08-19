package X;

import Y.ACallableS399S0100000_12;
import Y.ACallableS400S0100000_13;
import Y.ACallableS421S0100000_34;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMDynamicMessageTrackSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0uMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1705270uMs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1705260uMr a;

    public RunnableC1705270uMs(C1705260uMr c1705260uMr) {
        this.a = c1705260uMr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        Handler handler;
        List list2;
        if (!this.a.LJFF.isEmpty()) {
            try {
                Object objClone = this.a.LJFF.clone();
                if (objClone instanceof List) {
                    list = (List) objClone;
                } else {
                    list = null;
                }
                this.a.LJFF.clear();
                ImTask.callInBackground("IMChatManager_mobRunnable", new ACallableS400S0100000_13(list, 7));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.ut.MessageState$mobRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Mob Message Item error");
                sb.append(th);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        }
        if ((!this.a.LJII.isEmpty()) && IMDynamicMessageTrackSettings.LIZ()) {
            try {
                Object objClone2 = this.a.LJII.clone();
                if (objClone2 instanceof List) {
                    list2 = (List) objClone2;
                } else {
                    list2 = null;
                }
                this.a.LJII.clear();
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        C1854630yFm.LJ(Boolean.FALSE, null, (Message) it.next());
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.cha.msgcell.ut.MessageState$mobRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.MOB, "mob dynamic message show error", th2);
            }
        }
        C1705260uMr c1705260uMr = this.a;
        c1705260uMr.getClass();
        if (C226000nH.LIZ && !c1705260uMr.LJIIIIZZ.isEmpty()) {
            ArrayList arrayList = new ArrayList(c1705260uMr.LJIIIIZZ);
            c1705260uMr.LJIIIIZZ.clear();
            ImTask.callInBackground("IMChatManager_mobPetAIMessageShow", new ACallableS421S0100000_34(arrayList, 27));
        }
        C1705260uMr c1705260uMr2 = this.a;
        c1705260uMr2.getClass();
        if (C1705320uMx.LIZIZ && !c1705260uMr2.LJIIJ.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(c1705260uMr2.LJIIJ);
            c1705260uMr2.LJIIJ.clear();
            ImTask.callInBackground("mobReplyEmojiMessageShow", new ACallableS399S0100000_12(arrayList2, 19));
        }
        C1705260uMr c1705260uMr3 = this.a;
        if (c1705260uMr3.LIZLLL && (handler = c1705260uMr3.LJ) != null) {
            handler.postDelayed(c1705260uMr3.LJIILIIL, 500L);
        }
    }
}
