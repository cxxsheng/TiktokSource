package X;

import com.bytedance.android.livelinksdk.Client;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNN, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNN {
    public static final C0CLP LIZ(C316830CNi c316830CNi) {
        Object obj;
        Client client;
        Object obj2;
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(c316830CNi, "<this>");
        C20993716yq c20993716yq = c316830CNi.LIZ;
        if (c20993716yq != null) {
            obj = c20993716yq.LIZIZ;
        } else {
            obj = null;
        }
        if (obj instanceof Client) {
            client = (Client) obj;
        } else {
            client = null;
        }
        boolean z = c316830CNi.LIZIZ;
        Map<String, Object> map = c316830CNi.LIZJ.LIZ;
        C20993716yq c20993716yq2 = c316830CNi.LIZLLL;
        if (c20993716yq2 != null) {
            obj2 = c20993716yq2.LIZIZ;
        } else {
            obj2 = null;
        }
        if (obj2 instanceof LiveCore) {
            liveCore = (LiveCore) obj2;
        } else {
            liveCore = null;
        }
        return new C0CLP(client, z, map, liveCore, c316830CNi.LJ, null, 32);
    }
}
