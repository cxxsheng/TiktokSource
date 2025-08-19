package com.amap.api.mapcore2d;

import com.amap.api.maps2d.AMapException;
import com.amap.api.maps2d.MapsInitializer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/* loaded from: classes41.dex */
public abstract class f<T, V> extends aw {
    public bo<T> a;
    public volatile boolean c;
    public Vector<Thread> d;
    public Runnable e;
    public Runnable f;
    public bq g;

    public abstract ArrayList<T> a(ArrayList<T> arrayList);

    public abstract ArrayList<T> b(ArrayList<T> arrayList);

    public abstract int f();

    public abstract int g();

    @Override // com.amap.api.mapcore2d.aw
    public void c() {
        super.c();
        e();
    }

    public void a() {
        if (this.d == null) {
            this.d = new Vector<>();
        }
        bq bqVar = new bq(f(), this.f, this.e);
        this.g = bqVar;
        bqVar.a();
    }

    @Override // com.amap.api.mapcore2d.aw
    public void b() {
        bo<T> boVar = this.a;
        if (boVar != null) {
            boVar.a();
        }
        e();
        bo<T> boVar2 = this.a;
        if (boVar2 != null) {
            boVar2.b();
        }
        this.a = null;
        this.f = null;
        this.e = null;
        this.b = null;
    }

    @Override // com.amap.api.mapcore2d.aw
    public void d() {
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.d == null) {
                this.d = new Vector<>();
            }
            if (this.g == null) {
                bq bqVar = new bq(f(), this.f, this.e);
                this.g = bqVar;
                bqVar.a();
            }
        } catch (Throwable th) {
            cm.a(th, "AsyncServer", "onResume");
        }
    }

    public void e() {
        try {
            this.c = false;
            Vector<Thread> vector = this.d;
            if (vector != null) {
                int size = vector.size();
                for (int i = 0; i < size; i++) {
                    Thread thread = this.d.get(0);
                    if (thread != null) {
                        thread.interrupt();
                        this.d.remove(0);
                    }
                }
                this.d = null;
            }
            bq bqVar = this.g;
            if (bqVar != null) {
                bqVar.b();
                this.g = null;
            }
        } catch (Throwable th) {
            cm.a(th, "AsyncServer", "stopThreads");
        }
    }

    public f(az azVar) {
        super(azVar);
        this.c = true;
        this.e = new Runnable() { // from class: com.amap.api.mapcore2d.f.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                bo<T> boVar;
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                if (threadCurrentThread != null) {
                    ThreadMethodProxy.setName(threadCurrentThread, "TaskRunDownLoad");
                }
                try {
                    if (f.this.d != null) {
                        f.this.d.add(threadCurrentThread);
                    }
                    ArrayList<T> arrayListA = null;
                    ArrayList<T> arrayListA2 = null;
                    while (f.this.c && !Thread.interrupted()) {
                        f fVar = f.this;
                        if (fVar.b != null) {
                            if (!MapsInitializer.getNetworkEnable()) {
                                try {
                                    if (!Thread.interrupted()) {
                                        Thread.sleep(200L);
                                    }
                                } catch (InterruptedException unused) {
                                    ThreadMethodProxy.currentThread().interrupt();
                                } catch (Exception e) {
                                    cm.a(e, "AsyncServer", "run");
                                    ThreadMethodProxy.currentThread().interrupt();
                                }
                            } else {
                                f fVar2 = f.this;
                                bo<T> boVar2 = fVar2.a;
                                if (boVar2 != null) {
                                    arrayListA = boVar2.a(fVar2.g(), false);
                                }
                                if (arrayListA == null || arrayListA.size() != 0) {
                                    if (f.this.c) {
                                        if (arrayListA != null) {
                                            if (f.this.c) {
                                                f fVar3 = f.this;
                                                if (fVar3.b != null) {
                                                    try {
                                                        arrayListA2 = fVar3.a(arrayListA);
                                                    } catch (AMapException e2) {
                                                        cm.a(e2, "AsyncServer", "run");
                                                    }
                                                    if (arrayListA2 != null && (boVar = f.this.a) != null) {
                                                        boVar.a((List) arrayListA2, false);
                                                    }
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                        if (f.this.c && !Thread.interrupted()) {
                                            try {
                                                Thread.sleep(50L);
                                            } catch (InterruptedException unused2) {
                                                ThreadMethodProxy.currentThread().interrupt();
                                            } catch (Exception e3) {
                                                cm.a(e3, "AsyncServer", "run");
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            }
                        } else {
                            fVar.c = false;
                        }
                    }
                } catch (Throwable th) {
                    cm.a(th, "AsyncServer", "run");
                }
            }
        };
        this.f = new Runnable() { // from class: com.amap.api.mapcore2d.f.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                if (threadCurrentThread != null) {
                    ThreadMethodProxy.setName(threadCurrentThread, "TaskRunCach");
                }
                try {
                    if (f.this.d != null && threadCurrentThread != null) {
                        f.this.d.add(threadCurrentThread);
                    }
                    ArrayList<T> arrayListA = null;
                    ArrayList<T> arrayListB = null;
                    while (f.this.c && !Thread.interrupted()) {
                        f fVar = f.this;
                        if (fVar.b != null) {
                            bo<T> boVar = fVar.a;
                            if (boVar != null) {
                                arrayListA = boVar.a(fVar.g(), true);
                            }
                            if (arrayListA == null || arrayListA.size() != 0) {
                                if (f.this.c) {
                                    try {
                                        arrayListB = f.this.b(arrayListA);
                                    } catch (Throwable th) {
                                        cm.a(th, "AsyncServer", "run");
                                    }
                                    if (arrayListB != null && f.this.a != null && cm.a(ar.a)) {
                                        f.this.a.a((List) arrayListB, false);
                                    }
                                    if (f.this.c && !Thread.interrupted()) {
                                        try {
                                            try {
                                                Thread.sleep(50L);
                                            } catch (Throwable th2) {
                                                cm.a(th2, "AsyncServer", "run");
                                            }
                                        } catch (InterruptedException unused) {
                                            ThreadMethodProxy.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            fVar.c = false;
                        }
                    }
                } catch (Throwable th3) {
                    cm.a(th3, "AsyncServer", "run");
                }
            }
        };
    }
}
