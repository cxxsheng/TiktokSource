package com.amap.api.mapcore2d;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public abstract class fu {
    public fu a;

    public abstract boolean a();

    public fu() {
    }

    private boolean d() {
        fu fuVar = this.a;
        if (fuVar != null) {
            return fuVar.c();
        }
        return true;
    }

    public boolean c() {
        if (!d()) {
            return false;
        }
        return a();
    }

    public int b() {
        int iB;
        fu fuVar = this.a;
        if (fuVar != null) {
            iB = fuVar.b();
        } else {
            iB = UserPublishActiveness.INVALID_VALUE;
        }
        return Math.min(UserPublishActiveness.INVALID_VALUE, iB);
    }

    public fu(fu fuVar) {
        this.a = fuVar;
    }

    public void a(boolean z) {
        fu fuVar = this.a;
        if (fuVar != null) {
            fuVar.a(z);
        }
    }

    public void a(int i) {
        fu fuVar = this.a;
        if (fuVar != null) {
            fuVar.a(i);
        }
    }
}
