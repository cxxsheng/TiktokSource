package com.bytedance.android.livesdk.interactivity.publicscreen.repository;

import X.C1589590rMI;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class BaseMessageRepoManager extends ViewModel implements IPSMessageRepoManager, OnFirstRequestMessageListener {
    public boolean a;
    public final Set<IPSMessageRepoManager.Listener> b = new LinkedHashSet();
    public final List<String> c = new ArrayList();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(51));

    public boolean Yk1(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return true;
    }

    public boolean Zk1(IMessage messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public void bb1(List<? extends IMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
    }

    public void dl1(String msgMethod) {
        Intrinsics.checkNotNullParameter(msgMethod, "msgMethod");
    }

    public void el1(IBaseLiveMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.b.clear();
        ((ArrayList) this.c).clear();
        this.a = true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public void fk(C1589590rMI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a) {
            return;
        }
        this.b.add(listener);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public final void xh0(C1589590rMI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a) {
            return;
        }
        this.b.remove(listener);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public final void yn0(IBaseLiveMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.a) {
            return;
        }
        el1(msg);
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager
    public final void i61(String msgMethod) {
        Intrinsics.checkNotNullParameter(msgMethod, "msgMethod");
        if (!this.a && !((ArrayList) this.c).contains(msgMethod)) {
            ((ArrayList) this.c).add(msgMethod);
            dl1(msgMethod);
        }
    }

    public final boolean al1(IMessage iMessage) {
        Intrinsics.checkNotNullParameter(iMessage, "iMessage");
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            return Zk1(iMessage);
        }
        return Yk1(iMessage);
    }

    public final void bl1(IPSMessageRepoManager.Listener.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a) {
            return;
        }
        Iterator<IPSMessageRepoManager.Listener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onRepoEvent(event);
        }
    }

    public final void cl1(IMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.a) {
            return;
        }
        Iterator<IPSMessageRepoManager.Listener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onMessage(msg);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener
    public void onFirstMessage(List<IMessage> list, boolean z) {
        if (this.a || list == null) {
            return;
        }
        Iterator<IMessage> it = list.iterator();
        while (it.hasNext()) {
            IMessage next = it.next();
            if (!al1(next)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove message: ");
                sb.append(next.getMessageMethod());
                ALogger.i("BaseMessageRepoManager", StringBuilderCache.release(sb));
                it.remove();
            }
        }
        Iterator<IPSMessageRepoManager.Listener> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().onFirstMessage(list, z);
        }
    }
}
