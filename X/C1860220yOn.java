package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860220yOn {
    public final String LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC1862070yRm LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public C1860220yOn(String str, LifecycleOwner lifecycleOwner, int i, String messagePageFrom) {
        C1860160yOh mobApi = new InterfaceC1862070yRm() { // from class: X.0yOh
            @Override // X.InterfaceC1862070yRm
            public final void LIZIZ(C1859600yNn params) {
                Intrinsics.checkNotNullParameter(params, "params");
                SessionPageEventUtils.LJ(params);
            }

            @Override // X.InterfaceC1862070yRm
            public final boolean LIZLLL(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
                ConcurrentHashMap<String, Boolean> concurrentHashMap2 = SessionPageEventUtils.LIZ;
                if (!concurrentHashMap2.containsKey(key)) {
                    concurrentHashMap2.put(key, Boolean.TRUE);
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1862070yRm
            public final void LIZJ(String str2, Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                SessionPageEventUtils.LJFF(str2, params);
            }

            @Override // X.InterfaceC1862070yRm
            public final void LIZ(String str2, int i2, int i3, int i4, int i5, String cid, Function1<? super Map<String, String>, Unit> fillParam, Function0<String> highLightHint) {
                Intrinsics.checkNotNullParameter(cid, "cid");
                Intrinsics.checkNotNullParameter(fillParam, "fillParam");
                Intrinsics.checkNotNullParameter(highLightHint, "highLightHint");
                SessionPageEventUtils.LJII(str2, i2, i3, i4, i5, cid, fillParam, highLightHint);
            }
        };
        Intrinsics.checkNotNullParameter(mobApi, "mobApi");
        Intrinsics.checkNotNullParameter(messagePageFrom, "messagePageFrom");
        this.LIZ = str;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = mobApi;
        this.LIZLLL = i;
        this.LJ = messagePageFrom;
    }
}
