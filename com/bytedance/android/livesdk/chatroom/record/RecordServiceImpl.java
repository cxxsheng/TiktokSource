package com.bytedance.android.livesdk.chatroom.record;

import X.AbstractBinderC454560HlL;
import android.app.Service;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class RecordServiceImpl extends AbstractBinderC454560HlL {
    public Function0<Unit> record;
    public Service stub;

    @Override // X.AbstractBinderC454560HlL
    public void onDestroy() {
        this.record = null;
    }

    @Override // X.AbstractBinderC454560HlL
    public void onCreate() {
        Function0<Unit> function0 = this.record;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.AbstractBinderC454560HlL
    public void stopRecord() {
        Service service = this.stub;
        if (service != null) {
            service.stopSelf();
        }
    }

    @Override // X.AbstractBinderC454560HlL
    public void bindService(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.stub = service;
    }

    @Override // X.AbstractBinderC454560HlL
    public void startRecord(Function0<Unit> record) {
        Intrinsics.checkNotNullParameter(record, "record");
        record.invoke();
    }

    @Override // X.AbstractBinderC454560HlL
    public void unBindService(Service service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.stub = null;
    }
}
