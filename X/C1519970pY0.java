package X;

import com.bytedance.android.annie.lynx.LynxComponent;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0pY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519970pY0 implements IMethodInvocationListener {
    public List<? extends IMethodInvocationListener> LIZ;
    public final /* synthetic */ LynxComponent LIZIZ;

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
        IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
    }

    public C1519970pY0(LynxComponent lynxComponent) {
        this.LIZIZ = lynxComponent;
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, String str2) {
        List<? extends IMethodInvocationListener> list = this.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IMethodInvocationListener) it.next()).onInvoked(str, str2);
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary) {
        List<? extends IMethodInvocationListener> list = this.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IMethodInvocationListener) it.next()).onInvoked(str, str2, timeLineEventSummary);
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i) {
        List<? extends IMethodInvocationListener> list = this.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IMethodInvocationListener) it.next()).onRejected(str, str2, i);
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i, String str3) {
        List<? extends IMethodInvocationListener> list = this.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IMethodInvocationListener) it.next()).onRejected(str, str2, i, str3);
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
    public final void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) {
        List<? extends IMethodInvocationListener> list = this.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((IMethodInvocationListener) it.next()).onRejected(str, str2, i, str3, timeLineEventSummary);
            }
        }
    }
}
