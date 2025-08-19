package X;

import android.os.Message;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579610r6C implements IMessageListManager, WeakHandler.IHandler {
    public final InterfaceC1579480r5z a;
    public final WeakHandler b;
    public boolean c;
    public final PropertyOwner<C1579670r6I> d;
    public final List<InterfaceC1579640r6F> e;
    public final Deque<InterfaceC1579640r6F> f;
    public final CompositeDisposable g;
    public final AtomicBoolean h;

    @Override // com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager
    public final InterfaceC1579480r5z getConfig() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager
    public final List<InterfaceC1579640r6F> getMessageList() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager
    public final PropertyOwner LIZIZ() {
        PropertyOwner<C1579670r6I> propertyOwner = this.d;
        propertyOwner.getClass();
        return propertyOwner;
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager
    public final PublishSubject LIZ() {
        C1579620r6D c1579620r6DLIZJ = this.a.LIZJ();
        if (c1579620r6DLIZJ != null) {
            return c1579620r6DLIZJ.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager
    public final int LIZJ() {
        C1579620r6D c1579620r6DLIZJ = this.a.LIZJ();
        if (c1579620r6DLIZJ != null) {
            return c1579620r6DLIZJ.LIZ;
        }
        return 0;
    }

    public final int LIZLLL() {
        C1579620r6D c1579620r6DLIZJ = this.a.LIZJ();
        if (c1579620r6DLIZJ != null) {
            return c1579620r6DLIZJ.LIZJ;
        }
        return -1;
    }

    public final PublishSubject LJ() {
        C1579620r6D c1579620r6DLIZJ = this.a.LIZJ();
        if (c1579620r6DLIZJ != null) {
            return c1579620r6DLIZJ.LIZLLL;
        }
        return null;
    }

    public final void LJFF(C1579670r6I c1579670r6I) {
        C1579620r6D c1579620r6DLIZJ = this.a.LIZJ();
        if (c1579620r6DLIZJ != null) {
            c1579620r6DLIZJ.onEvent(c1579670r6I);
        }
        this.d.LIZJ(c1579670r6I);
    }

    public C1579610r6C(C1579490r60 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "MessageListManager_<init>_handler");
        this.b = weakHandler;
        this.d = new PropertyOwner<>(new C1579670r6I(IMessageListManager.MessageChangeType.RELOAD_ALL, 0, 0, 0, null, 30));
        this.e = new ArrayList();
        this.f = new ArrayDeque();
        this.g = new CompositeDisposable();
        this.h = new AtomicBoolean();
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object objPollFirst;
        if (message != null && message.what == 20113) {
            this.a.LIZLLL().getClass();
            int i = C636650OrM.LJIILJJIL;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                if (!((ArrayDeque) this.f).isEmpty()) {
                    if (((ArrayList) this.e).isEmpty()) {
                        Iterator it = ((ArrayDeque) this.f).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                objPollFirst = it.next();
                                if (!((InterfaceC1579640r6F) objPollFirst).LIZLLL()) {
                                    if (objPollFirst != null) {
                                        ((ArrayDeque) this.f).remove(objPollFirst);
                                    }
                                }
                            }
                        }
                    } else {
                        objPollFirst = ((ArrayDeque) this.f).pollFirst();
                        if (objPollFirst != null) {
                            arrayList.add(objPollFirst);
                        }
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC1579640r6F interfaceC1579640r6F = (InterfaceC1579640r6F) it2.next();
                if (((ArrayList) this.e).size() > this.a.LIZ().getMaxCount()) {
                    int iLIZ = this.a.LIZ().LIZ();
                    this.a.LIZ().LIZIZ();
                    List<InterfaceC1579640r6F> list = this.e;
                    C1579660r6H c1579660r6H = C1579660r6H.a;
                    if (!((ArrayList) list).contains(c1579660r6H)) {
                        ((ArrayList) this.e).add(0, c1579660r6H);
                        LJFF(new C1579670r6I(IMessageListManager.MessageChangeType.INSERT_ITEM, 0, 0, 0, c1579660r6H, 12));
                    }
                    ((ArrayList) this.e).subList(1, iLIZ + 1).clear();
                    LJFF(new C1579670r6I(IMessageListManager.MessageChangeType.REMOVE_RANGE, 0, 1, iLIZ, null, 18));
                }
                ((ArrayList) this.e).add(interfaceC1579640r6F);
                LJFF(new C1579670r6I(IMessageListManager.MessageChangeType.INSERT_BOTTOM, ((ArrayList) this.e).size() - 1, 0, 0, interfaceC1579640r6F, 12));
            }
            this.b.sendEmptyMessageDelayed(20113, C636650OrM.LJIILIIL);
        }
    }
}
