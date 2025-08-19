package anet.channel;

import android.content.Intent;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes3.dex */
public class AccsSessionManager {
    public static final CopyOnWriteArraySet<ISessionListener> c = new CopyOnWriteArraySet<>();
    public final SessionCenter a;
    public Set<String> b = Collections.emptySet();

    public synchronized void checkAndStartSession() {
        Collection<SessionInfo> collectionA = this.a.d.a();
        Set<String> setEmptySet = Collections.emptySet();
        if (!collectionA.isEmpty()) {
            setEmptySet = new TreeSet<>();
        }
        for (SessionInfo sessionInfo : collectionA) {
            if (sessionInfo.isKeepAlive) {
                setEmptySet.add(StringUtils.concatString("https", "://", sessionInfo.host));
            }
        }
        for (String str : this.b) {
            if (!setEmptySet.contains(str)) {
                a(str);
            }
        }
        if (!NetworkStatusHelper.isConnected()) {
            return;
        }
        for (String str2 : setEmptySet) {
            try {
                this.a.get(str2, ConnType.TypeLevel.SPDY, 0L);
            } catch (Exception unused) {
                ALog.e("start session failed", null, "host", str2);
            }
        }
        this.b = setEmptySet;
    }

    public void registerListener(ISessionListener iSessionListener) {
        if (iSessionListener != null) {
            c.add(iSessionListener);
        }
    }

    public AccsSessionManager(SessionCenter sessionCenter) {
        this.a = sessionCenter;
    }

    public void notifyListener(Intent intent) {
        ThreadPoolExecutorFactory.submitScheduledTask(new a(this, intent));
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ALog.d("awcn.AccsSessionManager", "closeSessions", this.a.a, "host", str);
        this.a.a(str).b(false);
    }

    public synchronized void forceCloseSession(boolean z) {
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.AccsSessionManager", "forceCloseSession", this.a.a, "reCreate", Boolean.valueOf(z));
        }
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        if (z) {
            checkAndStartSession();
        }
    }
}
