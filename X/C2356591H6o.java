package X;

/* renamed from: X.1H6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356591H6o implements InterfaceC2355971H4e {
    public static final C1H85 g = new InterfaceC2355971H4e() { // from class: X.1H85
        @Override // X.InterfaceC2355971H4e
        public final void request(long j) {
        }
    };
    public long a;
    public InterfaceC2355971H4e b;
    public boolean c;
    public long d;
    public long e;
    public InterfaceC2355971H4e f;

    public final void LIZ() {
        while (true) {
            synchronized (this) {
                long j = this.d;
                long j2 = this.e;
                InterfaceC2355971H4e interfaceC2355971H4e = this.f;
                if (j != 0 || j2 != 0 || interfaceC2355971H4e != null) {
                    this.d = 0L;
                    this.e = 0L;
                    this.f = null;
                    long j3 = this.a;
                    if (j3 != Long.MAX_VALUE) {
                        long j4 = j3 + j;
                        if (j4 >= 0 && j4 != Long.MAX_VALUE) {
                            j3 = j4 - j2;
                            if (j3 >= 0) {
                                this.a = j3;
                            } else {
                                throw new IllegalStateException("more produced than requested");
                            }
                        } else {
                            this.a = Long.MAX_VALUE;
                            j3 = Long.MAX_VALUE;
                        }
                    }
                    if (interfaceC2355971H4e != null) {
                        if (interfaceC2355971H4e == g) {
                            this.b = null;
                        } else {
                            this.b = interfaceC2355971H4e;
                            interfaceC2355971H4e.request(j3);
                        }
                    } else {
                        InterfaceC2355971H4e interfaceC2355971H4e2 = this.b;
                        if (interfaceC2355971H4e2 != null && j != 0) {
                            interfaceC2355971H4e2.request(j);
                        }
                    }
                } else {
                    this.c = false;
                    return;
                }
            }
        }
    }

    public final void LIZJ(InterfaceC2355971H4e interfaceC2355971H4e) {
        synchronized (this) {
            if (this.c) {
                if (interfaceC2355971H4e == null) {
                    interfaceC2355971H4e = g;
                }
                this.f = interfaceC2355971H4e;
                return;
            }
            this.c = true;
            try {
                this.b = interfaceC2355971H4e;
                if (interfaceC2355971H4e != null) {
                    interfaceC2355971H4e.request(this.a);
                }
                LIZ();
            } catch (Throwable th) {
                synchronized (this) {
                    this.c = false;
                    throw th;
                }
            }
        }
    }

    public final void LIZIZ(long j) {
        if (j > 0) {
            synchronized (this) {
                if (this.c) {
                    this.e += j;
                    return;
                }
                this.c = true;
                try {
                    long j2 = this.a;
                    if (j2 != Long.MAX_VALUE) {
                        long j3 = j2 - j;
                        if (j3 < 0) {
                            throw new IllegalStateException("more items arrived than were requested");
                        }
                        this.a = j3;
                    }
                    LIZ();
                    return;
                } catch (Throwable th) {
                    synchronized (this) {
                        this.c = false;
                        throw th;
                    }
                }
            }
        }
        throw new IllegalArgumentException("n > 0 required");
    }

    @Override // X.InterfaceC2355971H4e
    public final void request(long j) {
        if (j >= 0) {
            if (j == 0) {
                return;
            }
            synchronized (this) {
                if (this.c) {
                    this.d += j;
                    return;
                }
                this.c = true;
                try {
                    long j2 = this.a + j;
                    if (j2 < 0) {
                        j2 = Long.MAX_VALUE;
                    }
                    this.a = j2;
                    InterfaceC2355971H4e interfaceC2355971H4e = this.b;
                    if (interfaceC2355971H4e != null) {
                        interfaceC2355971H4e.request(j);
                    }
                    LIZ();
                    return;
                } catch (Throwable th) {
                    synchronized (this) {
                        this.c = false;
                        throw th;
                    }
                }
            }
        }
        throw new IllegalArgumentException("n >= 0 required");
    }
}
