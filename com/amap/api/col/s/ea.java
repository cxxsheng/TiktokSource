package com.amap.api.col.s;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public abstract class ea {
    public ea c;

    public abstract boolean a();

    public ea() {
    }

    public int b() {
        int iB;
        ea eaVar = this.c;
        if (eaVar != null) {
            iB = eaVar.b();
        } else {
            iB = UserPublishActiveness.INVALID_VALUE;
        }
        return Math.min(UserPublishActiveness.INVALID_VALUE, iB);
    }

    public final boolean c() {
        ea eaVar = this.c;
        if (eaVar != null && !eaVar.c()) {
            return false;
        }
        return a();
    }

    public ea(ea eaVar) {
        this.c = eaVar;
    }

    public void a(boolean z) {
        ea eaVar = this.c;
        if (eaVar != null) {
            eaVar.a(z);
        }
    }

    public void a(int i) {
        ea eaVar = this.c;
        if (eaVar != null) {
            eaVar.a(i);
        }
    }
}
