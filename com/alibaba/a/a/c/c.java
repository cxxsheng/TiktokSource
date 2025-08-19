package com.alibaba.a.a.c;

import com.alibaba.a.a.c.b;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes30.dex */
public class c<T extends b> {
    public static AtomicLong c = new AtomicLong(0);
    public static AtomicLong d = new AtomicLong(0);
    public Integer e;
    public final int f = 20;
    public AtomicLong a = new AtomicLong(0);
    public AtomicLong b = new AtomicLong(0);
    public ConcurrentLinkedQueue<T> g = new ConcurrentLinkedQueue<>();
    public Set<Integer> h = new HashSet();

    public T a() {
        c.getAndIncrement();
        this.a.getAndIncrement();
        T tPoll = this.g.poll();
        if (tPoll != null) {
            this.h.remove(Integer.valueOf(System.identityHashCode(tPoll)));
            this.b.getAndIncrement();
            d.getAndIncrement();
        }
        return tPoll;
    }

    public void a(T t2) {
        t2.d();
        if (this.g.size() < 20) {
            synchronized (this.h) {
                int iIdentityHashCode = System.identityHashCode(t2);
                if (!this.h.contains(Integer.valueOf(iIdentityHashCode))) {
                    this.h.add(Integer.valueOf(iIdentityHashCode));
                    this.g.offer(t2);
                }
            }
        }
    }
}
