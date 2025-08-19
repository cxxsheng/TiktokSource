package anet.channel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public class e {
    public final Map<SessionRequest, List<Session>> a = new HashMap();
    public final ReentrantReadWriteLock b;
    public final ReentrantReadWriteLock.ReadLock c;
    public final ReentrantReadWriteLock.WriteLock d;

    public e() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.b = reentrantReadWriteLock;
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
    }

    public List<SessionRequest> a() {
        List<SessionRequest> listEmptyList = Collections.emptyList();
        this.c.lock();
        try {
            if (this.a.isEmpty()) {
                return listEmptyList;
            }
            return new ArrayList(this.a.keySet());
        } finally {
            this.c.unlock();
        }
    }

    public List<Session> a(SessionRequest sessionRequest) {
        this.c.lock();
        try {
            List<Session> list = this.a.get(sessionRequest);
            if (list != null) {
                return new ArrayList(list);
            }
            return Collections.emptyList();
        } finally {
            this.c.unlock();
        }
    }

    public void b(SessionRequest sessionRequest, Session session) {
        this.d.lock();
        try {
            List<Session> list = this.a.get(sessionRequest);
            if (list == null) {
                return;
            }
            list.remove(session);
            if (list.size() == 0) {
                this.a.remove(sessionRequest);
            }
        } finally {
            this.d.unlock();
        }
    }

    public boolean c(SessionRequest sessionRequest, Session session) {
        this.c.lock();
        try {
            List<Session> list = this.a.get(sessionRequest);
            if (list == null) {
                this.c.unlock();
                return false;
            }
            return list.contains(session);
        } finally {
            this.c.unlock();
        }
    }

    public Session a(SessionRequest sessionRequest, int i) {
        this.c.lock();
        try {
            List<Session> list = this.a.get(sessionRequest);
            Session session = null;
            if (list == null || list.isEmpty()) {
                return null;
            }
            for (Session session2 : list) {
                if (session2 != null && session2.isAvailable() && (i == anet.channel.entity.c.c || session2.j.getType() == i)) {
                    session = session2;
                    break;
                }
            }
            return session;
        } finally {
            this.c.unlock();
        }
    }

    public void a(SessionRequest sessionRequest, Session session) {
        if (sessionRequest != null && sessionRequest.a() != null && session != null) {
            this.d.lock();
            try {
                List<Session> arrayList = this.a.get(sessionRequest);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.a.put(sessionRequest, arrayList);
                }
                if (arrayList.contains(session)) {
                    return;
                }
                arrayList.add(session);
                Collections.sort(arrayList);
            } finally {
                this.d.unlock();
            }
        }
    }
}
