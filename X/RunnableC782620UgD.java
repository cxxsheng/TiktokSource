package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreCreateViewOptHolderManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC782620UgD implements Runnable {
    public CallbackRunnable _d_p;
    public final int a;
    public final int b;
    public final Function1<Integer, Unit> c;
    public final boolean d;
    public final /* synthetic */ CommentPreCreateViewOptHolderManager e;

    @Override // java.lang.Runnable
    public final void run() {
        int size;
        int i;
        if (this.d) {
            i = this.b;
        } else {
            int i2 = this.b;
            List list = (List) ((LinkedHashMap) this.e.LIZLLL).get(Integer.valueOf(this.a));
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            i = i2 - size;
        }
        CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager = this.e;
        for (int i3 = 0; i3 < i; i3++) {
            try {
                RecyclerView.ViewHolder viewHolderLIZ = commentPreCreateViewOptHolderManager.LIZ.LIZ(this.a, commentPreCreateViewOptHolderManager.LIZIZ);
                if (viewHolderLIZ != null) {
                    int i4 = this.a;
                    commentPreCreateViewOptHolderManager.getClass();
                    synchronized (commentPreCreateViewOptHolderManager.LIZLLL) {
                        if (((LinkedHashMap) commentPreCreateViewOptHolderManager.LIZLLL).get(Integer.valueOf(i4)) == null) {
                            commentPreCreateViewOptHolderManager.LIZLLL.put(Integer.valueOf(i4), CollectionsKt__CollectionsKt.mutableListOf(viewHolderLIZ));
                        } else {
                            List list2 = (List) ((LinkedHashMap) commentPreCreateViewOptHolderManager.LIZLLL).get(Integer.valueOf(i4));
                            if (list2 != null) {
                                list2.add(viewHolderLIZ);
                            }
                        }
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.com346", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.c.invoke(Integer.valueOf(this.a));
    }

    public RunnableC782620UgD(int i, int i2, CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager, Function1 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.e = commentPreCreateViewOptHolderManager;
        this.a = i;
        this.b = i2;
        this.c = callback;
        this.d = z;
    }
}
