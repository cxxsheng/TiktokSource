package com.bytedance.android.live.broadcast.widget.util;

import X.C637690Ot2;
import com.bytedance.android.live.broadcast.api.ICameraInfoService;
import kotlin.Pair;

/* loaded from: classes8.dex */
public class CameraInfoImpl implements ICameraInfoService {
    public static volatile CameraInfoImpl f;
    public boolean a;
    public boolean b;
    public float c;
    public float d;
    public C637690Ot2 e;

    public static CameraInfoImpl LIZIZ() {
        if (f == null) {
            synchronized (CameraInfoImpl.class) {
                if (f == null) {
                    f = new CameraInfoImpl();
                }
            }
        }
        return f;
    }

    @Override // com.bytedance.android.live.broadcast.api.ICameraInfoService
    public final boolean LJJJLL() {
        return this.b;
    }

    @Override // com.bytedance.android.live.broadcast.api.ICameraInfoService
    public final boolean w0() {
        return this.a;
    }

    @Override // com.bytedance.android.live.broadcast.api.ICameraInfoService
    public final C637690Ot2 t() {
        this.b = false;
        return this.e;
    }

    @Override // com.bytedance.android.live.broadcast.api.ICameraInfoService
    public final void clear() {
        this.a = false;
        this.b = false;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = null;
    }

    @Override // com.bytedance.android.live.broadcast.api.ICameraInfoService
    public final Pair<Float, Float> LLIIL() {
        this.a = false;
        return new Pair<>(Float.valueOf(this.c), Float.valueOf(this.d));
    }
}
