package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0rpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1607940rpt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1607950rpu<Object, RecyclerView.ViewHolder> a;
    public final /* synthetic */ VSMsgBoardDress b;
    public final /* synthetic */ View c;

    public RunnableC1607940rpt(AbstractC1607950rpu<Object, RecyclerView.ViewHolder> abstractC1607950rpu, VSMsgBoardDress vSMsgBoardDress, View view) {
        this.a = abstractC1607950rpu;
        this.b = vSMsgBoardDress;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.a.b;
        VSMsgBoardDress vSMsgBoardDress = this.b;
        String string = null;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<String> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.equals$default(String.valueOf(vSMsgBoardDress.dressId), it.next(), false, 2, null)) {
                    return;
                }
            }
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.a.b;
        VSMsgBoardDress vSMsgBoardDress2 = this.b;
        if (vSMsgBoardDress2 != null) {
            string = Long.valueOf(vSMsgBoardDress2.dressId).toString();
        }
        copyOnWriteArrayList2.add(string);
        try {
            AbstractC1607950rpu<Object, RecyclerView.ViewHolder> abstractC1607950rpu = this.a;
            View view = this.c;
            VSMsgBoardDress vSMsgBoardDress3 = this.b;
            abstractC1607950rpu.LJII(vSMsgBoardDress3);
            abstractC1607950rpu.LJIIIIZZ(view, vSMsgBoardDress3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.ada.VSMsgBoardBaseItemBinder$addViewLayoutListener$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
