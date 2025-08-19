package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes41.dex */
public class ca implements al {
    public y a;
    public boolean c;
    public boolean g;
    public int h;
    public int i;
    public final Handler j;
    public boolean k;
    public boolean b = true;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;

    @Override // com.amap.api.interfaces.IUiSettings
    public int getLogoPosition() {
        return this.h;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public int getZoomPosition() {
        return this.i;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isCompassEnabled() {
        return this.f;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isMyLocationButtonEnabled() {
        return this.c;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isScaleControlsEnabled() {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isScrollGesturesEnabled() {
        return this.b;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isZoomControlsEnabled() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isZoomGesturesEnabled() {
        return this.d;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public boolean isZoomInByScreenCenter() {
        return this.k;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setScrollGesturesEnabled(boolean z) {
        this.b = z;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setZoomGesturesEnabled(boolean z) {
        this.d = z;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setZoomInByScreenCenter(boolean z) {
        this.k = z;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setAllGesturesEnabled(boolean z) {
        setZoomGesturesEnabled(z);
        setScrollGesturesEnabled(z);
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setLogoPosition(int i) {
        this.h = i;
        this.a.setLogoPosition(i);
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setZoomPosition(int i) {
        this.i = i;
        this.a.setZoomPosition(i);
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setCompassEnabled(boolean z) {
        this.f = z;
        this.j.obtainMessage(2).sendToTarget();
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setMyLocationButtonEnabled(boolean z) {
        this.c = z;
        this.j.obtainMessage(3).sendToTarget();
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setScaleControlsEnabled(boolean z) {
        this.g = z;
        this.j.obtainMessage(1).sendToTarget();
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setZoomControlsEnabled(boolean z) {
        this.e = z;
        this.j.obtainMessage(0).sendToTarget();
    }

    public ca(y yVar) {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: com.amap.api.mapcore2d.ca.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_amap_api_mapcore2d_ca$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_amap_api_mapcore2d_ca$1_fork_by_async_handleMessage(Message message) {
                if (message != null && ca.this.a != null) {
                    try {
                        int i = message.what;
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        ca.this.a.showMyLocationButtonEnabled(ca.this.c);
                                        return;
                                    }
                                    return;
                                }
                                ca.this.a.showCompassEnabled(ca.this.f);
                                return;
                            }
                            ca.this.a.showScaleEnabled(ca.this.g);
                            return;
                        }
                        ca.this.a.showZoomControlsEnabled(ca.this.e);
                    } catch (Throwable th) {
                        cm.a(th, "UiSettingsDelegateImp", "handle_handleMessage");
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ca_<init>_j");
        this.j = transmitHandler;
        this.a = yVar;
    }

    @Override // com.amap.api.interfaces.IUiSettings
    public void setLogoCenter(int i, int i2) {
        y yVar = this.a;
        if (yVar != null) {
            yVar.a(i, i2);
        }
    }
}
