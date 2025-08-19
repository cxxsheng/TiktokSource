package X;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.ss.android.ttve.model.VEAudioDeviceType;
import com.ss.android.vesdk.runtime.VERuntime;

/* renamed from: X.0vty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764230vty {
    public static VEAudioDeviceType LIZ() {
        boolean[] zArr = new boolean[VEAudioDeviceType.values().length];
        int iOrdinal = VEAudioDeviceType.BLUETOOTH.ordinal();
        int iOrdinal2 = VEAudioDeviceType.WIRED.ordinal();
        for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) VERuntime.getInstance().getContext().getSystemService("audio")).getDevices(2)) {
            if (audioDeviceInfo.getType() != 7 && audioDeviceInfo.getType() != 8) {
                if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    zArr[iOrdinal2] = true;
                }
            } else {
                zArr[iOrdinal] = true;
            }
        }
        if (zArr[iOrdinal2]) {
            return VEAudioDeviceType.WIRED;
        }
        if (zArr[iOrdinal]) {
            return VEAudioDeviceType.BLUETOOTH;
        }
        return VEAudioDeviceType.DEFAULT;
    }
}
