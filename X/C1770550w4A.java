package X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.runtime.VERuntime;
import java.util.StringTokenizer;

/* renamed from: X.0w4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770550w4A implements InterfaceC1770560w4B {
    public final C1770570w4C LIZ;
    public int LIZIZ;

    @Override // X.InterfaceC1770560w4B
    public final int init() {
        int iInit;
        C1770570w4C c1770570w4C = this.LIZ;
        if (c1770570w4C == null) {
            iInit = -1;
        } else {
            iInit = c1770570w4C.init();
        }
        this.LIZIZ = 1;
        return iInit;
    }

    @Override // X.InterfaceC1770560w4B
    public final int destroy() {
        if (this.LIZIZ != 1) {
            return -105;
        }
        C1770570w4C c1770570w4C = this.LIZ;
        if (c1770570w4C != null) {
            c1770570w4C.destroy();
        }
        this.LIZIZ = 0;
        return 0;
    }

    @Override // X.InterfaceC1770560w4B
    public final int stop() {
        if (this.LIZIZ != 2) {
            return -105;
        }
        C1770570w4C c1770570w4C = this.LIZ;
        if (c1770570w4C != null) {
            c1770570w4C.stop();
        }
        this.LIZIZ = 1;
        return 0;
    }

    public C1770550w4A() {
        C1770570w4C c1770600w4F;
        String lowerCase = Build.MANUFACTURER.trim().toLowerCase();
        if (lowerCase.contains("huawei")) {
            c1770600w4F = new C1ITW();
        } else if (lowerCase.contains("vivo")) {
            c1770600w4F = new C1770570w4C() { // from class: X.0w4G
                public final AudioManager LIZLLL;

                @Override // X.InterfaceC1770560w4B
                public final int destroy() {
                    LIZIZ(false);
                    return 0;
                }

                @Override // X.InterfaceC1770560w4B
                public final int init() {
                    if (!this.LIZJ) {
                        return -1;
                    }
                    LIZIZ(true);
                    return 0;
                }

                {
                    int i;
                    Context context = VERuntime.getInstance().getContext();
                    this.LIZ = context;
                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                    this.LIZLLL = audioManager;
                    boolean z = false;
                    if (Build.MANUFACTURER.trim().contains("vivo")) {
                        StringTokenizer stringTokenizer = new StringTokenizer(audioManager.getParameters("vivo_ktv_mic_type"), "=");
                        if (stringTokenizer.countTokens() == 2 && stringTokenizer.nextToken().equals("vivo_ktv_mic_type") && ((i = Integer.parseInt(stringTokenizer.nextToken())) == 1 || i == 0)) {
                            z = true;
                        }
                    }
                    this.LIZJ = z;
                }

                @Override // X.C1770570w4C, X.InterfaceC1770560w4B
                public final boolean isFeatureSupported(int i) {
                    if (i == 0) {
                        return this.LIZJ;
                    }
                    return false;
                }

                public final void LIZIZ(boolean z) {
                    AudioManager audioManager = this.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("vivo_ktv_play_source=");
                    sb.append(z ? 1 : 0);
                    audioManager.setParameters(StringBuilderCache.release(sb));
                    AudioManager audioManager2 = this.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("vivo_ktv_mode=");
                    sb2.append(z ? 1 : 0);
                    audioManager2.setParameters(StringBuilderCache.release(sb2));
                }
            };
        } else if (lowerCase.contains("xiaomi")) {
            c1770600w4F = new C1770600w4F();
        } else {
            c1770600w4F = null;
        }
        this.LIZ = c1770600w4F;
    }

    @Override // X.InterfaceC1770560w4B
    public final boolean isFeatureSupported(int i) {
        C1770570w4C c1770570w4C = this.LIZ;
        if (c1770570w4C != null && c1770570w4C.isFeatureSupported(i)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1770560w4B
    public final int LIZ(TransmitHandler transmitHandler) {
        if (this.LIZIZ != 1) {
            return -105;
        }
        C1770570w4C c1770570w4C = this.LIZ;
        if (c1770570w4C != null) {
            c1770570w4C.LIZ(transmitHandler);
        }
        this.LIZIZ = 2;
        return 0;
    }
}
