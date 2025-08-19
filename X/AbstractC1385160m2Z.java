package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1385160m2Z<T> implements WeakHandler.IHandler {
    public final WeakHandler a;
    public boolean b;
    public T c;
    public final List<InterfaceC1385180m2b> d;

    public AbstractC1385160m2Z() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseModel_<init>_handler");
        this.a = weakHandler;
        this.d = new LinkedList();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.friends.model.SummonFriendList] */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.b = false;
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            Exception exc = (Exception) obj;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
            List<InterfaceC1385180m2b> list = this.d;
            if (list != null) {
                Iterator<InterfaceC1385180m2b> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed(exc);
                }
                return;
            }
            return;
        }
        C1385150m2Y c1385150m2Y = (C1385150m2Y) this;
        ?? r3 = (T) ((SummonFriendList) obj);
        if (r3 != 0) {
            SummonFriendList summonFriendList = (SummonFriendList) c1385150m2Y.c;
            if (summonFriendList == null) {
                c1385150m2Y.c = r3;
            } else {
                summonFriendList.setCursor(r3.getCursor());
                ((SummonFriendList) c1385150m2Y.c).setHasMore(r3.isHasMore());
                ((SummonFriendList) c1385150m2Y.c).setKeyword(r3.getKeyword());
                ((SummonFriendList) c1385150m2Y.c).setRequestId(r3.getRequestId());
                ((SummonFriendList) c1385150m2Y.c).sugMonitorBean = r3.sugMonitorBean;
            }
            if (c1385150m2Y.e || ((SummonFriendList) c1385150m2Y.c).getItems() == null) {
                ((SummonFriendList) c1385150m2Y.c).setItems(r3.getItems());
            } else {
                List<SummonFriendItem> items = r3.getItems();
                if (!CollectionUtils.isEmpty(items)) {
                    ((SummonFriendList) c1385150m2Y.c).getItems().addAll(items);
                }
            }
        }
        List<InterfaceC1385180m2b> list2 = this.d;
        if (list2 != null) {
            Iterator<InterfaceC1385180m2b> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess();
            }
        }
    }
}
