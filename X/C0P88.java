package X;

import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.ieslivestreamsdk.tools.NativeObject;

/* renamed from: X.0P88, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P88 extends NativeObject implements AudioDeviceModule.AudioInfoObserver {
    public final AudioDeviceModule.AudioInfoObserver a;
    public final /* synthetic */ AudioDeviceModule b;

    public C0P88(AudioDeviceModule audioDeviceModule, AudioDeviceModule.AudioInfoObserver audioInfoObserver) {
        this.b = audioDeviceModule;
        this.a = audioInfoObserver;
    }
}
