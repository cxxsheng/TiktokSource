package X;

import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.0CiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnTouchListenerC325380CiT implements View.OnTouchListener {
    public boolean a;
    public int b;
    public String c;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zIsVirtual;
        String name;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            InputDevice device = InputDevice.getDevice(motionEvent.getDeviceId());
            if (device != null) {
                zIsVirtual = device.isVirtual();
            } else {
                zIsVirtual = false;
            }
            this.a = zIsVirtual;
            this.b = motionEvent.getDeviceId();
            if (device != null) {
                name = device.getName();
            } else {
                name = null;
            }
            this.c = name;
        }
        return false;
    }
}
