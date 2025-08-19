package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.slardar.IMCrashReporter;

/* renamed from: X.0jIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279760jIZ extends AbstractC1279750jIY {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1279760jIZ(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        super("convtype", str, IMCrashReporter.Type.CustomTag);
    }
}
