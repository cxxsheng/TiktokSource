package X;

import com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene;

/* renamed from: X.0UgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782660UgH implements ITimerScene, InterfaceC779920Ubr {
    public long a;
    public boolean b;

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene
    public final void pause() {
        this.b = false;
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene
    public final Long getCountTime() {
        return Long.valueOf(this.a);
    }

    @Override // X.InterfaceC779920Ubr
    public final void LIZLLL() {
        if (this.b) {
            this.a += 1000;
        }
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene
    public final void reset() {
        this.b = false;
        this.a = 0L;
        C782650UgG.LIZ.LIZIZ(this);
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene
    public final void start() {
        this.b = true;
        C782650UgG.LIZ.LIZ(this);
    }

    @Override // com.bytedance.ug.sdk.lucky.service.timertask.ITimerScene
    public final void stop() {
        this.b = false;
        C782650UgG.LIZ.LIZIZ(this);
    }
}
