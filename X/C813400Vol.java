package X;

import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import net.bytedance.zdplib.Delta;
import net.bytedance.zdplib.DeltaSignerVerifier;

/* renamed from: X.0Vol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813400Vol extends AbstractC813540Voz {
    public final String LIZIZ;
    public final DeltaSignerVerifier LIZJ;

    @Override // X.AbstractC813540Voz
    public final boolean LIZ() {
        return true;
    }

    public C813400Vol(boolean z, String str, DeltaSignerVerifier deltaSignerVerifier) {
        super(z);
        this.LIZIZ = str;
        this.LIZJ = deltaSignerVerifier;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ree public key=");
        sb.append(str);
        C812910Vny.LIZ("ReeKeyObject", StringBuilderCache.release(sb));
        Base64.encodeToString(Delta.LJ(str), 2);
    }
}
