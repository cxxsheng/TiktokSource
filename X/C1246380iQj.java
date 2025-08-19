package X;

import android.hardware.Camera;
import android.hardware.camera2.CameraDevice;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.BuildConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0iQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246380iQj implements InterfaceC1246330iQe {
    public static final C1246380iQj LJ = new C1246380iQj();
    public static final ConcurrentHashMap<Integer, C1246390iQk> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, C1246390iQk> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, C1246390iQk> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, C1246390iQk> LIZLLL = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1246330iQe
    public final synchronized void LIZ(long j, String str) {
        for (Map.Entry<Integer, C1246390iQk> entry : LIZLLL.entrySet()) {
            C1243710iMQ.LIZ(null, null, 4, entry.getValue().LIZJ, entry.getValue().LIZIZ, str, entry.getValue().LIZLLL, j, 3);
        }
        for (Map.Entry<Integer, C1246390iQk> entry2 : LIZ.entrySet()) {
            C1243710iMQ.LIZ(null, null, 3, entry2.getValue().LIZJ, entry2.getValue().LIZIZ, str, entry2.getValue().LIZLLL, j, 3);
        }
        for (Map.Entry<Integer, C1246390iQk> entry3 : LIZIZ.entrySet()) {
            C1243710iMQ.LIZ(null, null, 2, entry3.getValue().LIZJ, entry3.getValue().LIZIZ, str, entry3.getValue().LIZLLL, j, 3);
        }
        for (Map.Entry<Integer, C1246390iQk> entry4 : LIZJ.entrySet()) {
            C1243710iMQ.LIZ(null, null, 1, entry4.getValue().LIZJ, entry4.getValue().LIZIZ, str, entry4.getValue().LIZLLL, j, 3);
        }
    }

    public final synchronized void LIZIZ(CameraDevice cameraDevice, String str, String str2) {
        int iIdentityHashCode = System.identityHashCode(cameraDevice);
        ConcurrentHashMap<Integer, C1246390iQk> concurrentHashMap = LIZJ;
        C1246390iQk c1246390iQk = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c1246390iQk != null) {
            concurrentHashMap.remove(Integer.valueOf(iIdentityHashCode));
            C1243710iMQ.LIZ("CameraDevice", "close", 100201, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
        }
    }

    public final synchronized void LJ(AudioRecord audioRecord, String str, String str2) {
        int iIdentityHashCode = System.identityHashCode(audioRecord);
        ConcurrentHashMap<Integer, C1246390iQk> concurrentHashMap = LIZ;
        C1246390iQk c1246390iQk = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c1246390iQk != null) {
            concurrentHashMap.remove(Integer.valueOf(iIdentityHashCode));
            C1243710iMQ.LIZ("AudioRecord", BuildConfig.BUILD_TYPE, 100403, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
        }
    }

    public final synchronized void LJFF(Camera camera, String str, String str2) {
        int iIdentityHashCode = System.identityHashCode(camera);
        ConcurrentHashMap<Integer, C1246390iQk> concurrentHashMap = LIZIZ;
        C1246390iQk c1246390iQk = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c1246390iQk != null) {
            concurrentHashMap.remove(Integer.valueOf(iIdentityHashCode));
            C1243710iMQ.LIZ("Camera", BuildConfig.BUILD_TYPE, 100101, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
        }
    }

    public final synchronized void LJI(MediaRecorder mediaRecorder, String str, String str2) {
        int iIdentityHashCode = System.identityHashCode(mediaRecorder);
        ConcurrentHashMap<Integer, C1246390iQk> concurrentHashMap = LIZLLL;
        C1246390iQk c1246390iQk = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c1246390iQk != null) {
            concurrentHashMap.remove(Integer.valueOf(iIdentityHashCode));
            C1243710iMQ.LIZ("MediaRecorder", BuildConfig.BUILD_TYPE, 100501, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
        }
    }

    public final synchronized void LJIIIZ(AudioRecord audioRecord, String str, String str2) {
        int iIdentityHashCode = System.identityHashCode(audioRecord);
        ConcurrentHashMap<Integer, C1246390iQk> concurrentHashMap = LIZ;
        C1246390iQk c1246390iQk = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c1246390iQk != null) {
            concurrentHashMap.remove(Integer.valueOf(iIdentityHashCode));
            C1243710iMQ.LIZ("AudioRecord", "stop", 100401, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
        }
    }

    public final synchronized void LJIIJ(MediaRecorder mediaRecorder, String str, String str2) {
        int iIdentityHashCode = System.identityHashCode(mediaRecorder);
        ConcurrentHashMap<Integer, C1246390iQk> concurrentHashMap = LIZLLL;
        C1246390iQk c1246390iQk = concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
        if (c1246390iQk != null) {
            concurrentHashMap.remove(Integer.valueOf(iIdentityHashCode));
            C1243710iMQ.LIZ("MediaRecorder", "stop", 100503, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
        }
    }

    public final synchronized void LIZJ(Camera camera, String str, String str2) {
        C1246390iQk c1246390iQk = new C1246390iQk();
        c1246390iQk.LIZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(System.identityHashCode(camera)));
        sb.append(c1246390iQk.LIZ);
        c1246390iQk.LIZIZ = StringBuilderCache.release(sb);
        c1246390iQk.LIZLLL = str2;
        if (str != null) {
            c1246390iQk.LIZJ = str;
        }
        LIZIZ.put(Integer.valueOf(System.identityHashCode(camera)), c1246390iQk);
        C1243710iMQ.LIZ("Camera", "open", 100100, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
    }

    public final synchronized void LIZLLL(CameraDevice cameraDevice, String str, String str2) {
        C1246390iQk c1246390iQk = new C1246390iQk();
        c1246390iQk.LIZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(System.identityHashCode(cameraDevice)));
        sb.append(c1246390iQk.LIZ);
        c1246390iQk.LIZIZ = StringBuilderCache.release(sb);
        c1246390iQk.LIZLLL = str2;
        if (str != null) {
            c1246390iQk.LIZJ = str;
        }
        LIZJ.put(Integer.valueOf(System.identityHashCode(cameraDevice)), c1246390iQk);
        C1243710iMQ.LIZ("CameraDevice$StateCallback", "open", 100200, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
    }

    public final synchronized void LJII(AudioRecord audioRecord, String str, String str2) {
        C1246390iQk c1246390iQk = new C1246390iQk();
        c1246390iQk.LIZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(System.identityHashCode(audioRecord)));
        sb.append(c1246390iQk.LIZ);
        c1246390iQk.LIZIZ = StringBuilderCache.release(sb);
        c1246390iQk.LIZLLL = str2;
        if (str != null) {
            c1246390iQk.LIZJ = str;
        }
        LIZ.put(Integer.valueOf(System.identityHashCode(audioRecord)), c1246390iQk);
        C1243710iMQ.LIZ("AudioRecord", "startRecording", 100400, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
    }

    public final synchronized void LJIIIIZZ(MediaRecorder mediaRecorder, String str, String str2) {
        C1246390iQk c1246390iQk = new C1246390iQk();
        c1246390iQk.LIZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(System.identityHashCode(mediaRecorder)));
        sb.append(c1246390iQk.LIZ);
        c1246390iQk.LIZIZ = StringBuilderCache.release(sb);
        c1246390iQk.LIZLLL = str2;
        if (str != null) {
            c1246390iQk.LIZJ = str;
        }
        LIZLLL.put(Integer.valueOf(System.identityHashCode(mediaRecorder)), c1246390iQk);
        C1243710iMQ.LIZ("MediaRecorder", "start", 100502, str, c1246390iQk.LIZIZ, C1246310iQc.LIZIZ, str2, 0L, 128);
    }
}
