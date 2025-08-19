package X;

import com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance;

/* renamed from: X.04MZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04MZ implements IRotateEntrance {
    public static final C04MZ LIZ = new C04MZ();
    public static final IRotateEntrance.Type LIZIZ = IRotateEntrance.Type.Sensor;

    public final String toString() {
        return "SensorEntrance";
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.IRotateEntrance
    public final IRotateEntrance.Type getType() {
        return LIZIZ;
    }
}
