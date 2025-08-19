package com.bytedance.android.ec.opt.asynctask;

import X.AbstractC347450Dcy;
import X.InterfaceC347460Dcz;

/* loaded from: classes53.dex */
public final class Policy implements InterfaceC347460Dcz {
    public static final Companion Companion = new Companion();
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final StartupPolicy LJ = new StartupPolicy(this);
    public final BackgroundPolicy LJFF = new BackgroundPolicy(this);
    public final TimelinessPolicy LJI = new TimelinessPolicy(this);
    public final NonTimelinessPolicy LJII = new NonTimelinessPolicy(this);

    @Override // X.InterfaceC347460Dcz
    public final String name() {
        return "Django";
    }

    @Override // X.InterfaceC347460Dcz
    public final InterfaceC347460Dcz parent() {
        return this;
    }

    public static final class Companion {
        public final Policy get() {
            return new Policy();
        }
    }

    public final BackgroundPolicy background() {
        this.LIZIZ = true;
        return this.LJFF;
    }

    public final NonTimelinessPolicy nonTimeliness() {
        this.LIZLLL = true;
        return this.LJII;
    }

    public final StartupPolicy startup() {
        this.LIZ = true;
        return this.LJ;
    }

    public final TimelinessPolicy timeliness() {
        this.LIZJ = true;
        return this.LJI;
    }

    @Override // X.InterfaceC347460Dcz
    public final AbstractC347450Dcy LIZ() {
        if (this.LIZ) {
            return this.LJ;
        }
        if (this.LIZIZ) {
            return this.LJFF;
        }
        if (this.LIZJ) {
            return this.LJI;
        }
        if (this.LIZLLL) {
            return this.LJII;
        }
        throw new IllegalArgumentException();
    }
}
