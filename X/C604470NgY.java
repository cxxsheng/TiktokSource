package X;

import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;
import com.bytedance.android.shopping.store.tabkit.ssr.interfaces.SSRFetchCallbackDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604470NgY {
    public static final /* synthetic */ int LIZLLL = 0;
    public SSRModel LIZ = new SSRModel(null, null, null, null, null, new LinkedHashMap(), null, null, null);
    public SSRFetchCallbackDelegate LIZIZ;
    public byte[] LIZJ;

    public final void LIZLLL(C603480Nex cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        ThreadUtilKt.LIZIZ(new ALambdaS539S0200000_14(this, cb, 119));
    }

    public final void LIZIZ(byte[] bArr) {
        SSRFetchCallbackDelegate sSRFetchCallbackDelegate;
        this.LIZ.setHydrateBytes(bArr);
        if (C603570Nf6.LIZJ(this.LIZ, false) && (sSRFetchCallbackDelegate = this.LIZIZ) != null) {
            sSRFetchCallbackDelegate.onSSRHydrate(this.LIZ);
        }
    }

    public final synchronized void LJFF(TypedInput typedInput) {
        if (typedInput != null) {
            C615470NyI c615470NyILIZ = C615500NyL.LIZ(typedInput);
            if (c615470NyILIZ != null) {
                c615470NyILIZ.LIZ(new C604490Nga(this));
                return;
            }
        }
        LIZ(CameraPositionSearchWaitTime.DEFAULT, null, "invalid body");
    }

    public final void LIZJ(Long l, String str) {
        long jCurrentTimeMillis;
        Map<String, Long> timingData = this.LIZ.getTimingData();
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        timingData.put(str, Long.valueOf(jCurrentTimeMillis));
    }

    public final synchronized void LJ(boolean z, byte[] bArr) {
        if (z) {
            if (bArr != null) {
                String hydrateHash = this.LIZ.getHydrateHash();
                if (hydrateHash != null && !StringsKt__StringsKt.isBlank(hydrateHash)) {
                    String strLIZ = C431830Gpm.LIZ(bArr);
                    if (Intrinsics.areEqual(strLIZ, hydrateHash)) {
                        LIZIZ(bArr);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invalid hydrate hash, by-header: ");
                        sb.append(hydrateHash);
                        sb.append(", by-local: ");
                        sb.append(strLIZ);
                        LIZ(305, null, StringBuilderCache.release(sb));
                    }
                } else {
                    LIZ(301, null, "invalid hydrate hash");
                }
            } else {
                LIZ(304, null, "empty template byte data");
            }
        } else if (bArr != null) {
            String hydrateHash2 = this.LIZ.getHydrateHash();
            if (hydrateHash2 != null && !StringsKt__StringsKt.isBlank(hydrateHash2)) {
                if (Intrinsics.areEqual(C431830Gpm.LIZ(bArr), hydrateHash2)) {
                    LIZIZ(bArr);
                }
            } else {
                this.LIZJ = bArr;
            }
        }
    }

    public final void LIZ(int i, Integer num, String str) {
        if (str == null) {
            str = "unknown error";
        }
        Throwable th = new Throwable(str);
        SSRModel sSRModel = new SSRModel(null, null, null, null, null, new LinkedHashMap(), null, null, null);
        sSRModel.setErrorCode(Integer.valueOf(i));
        sSRModel.setErrorMsg(th.getMessage());
        sSRModel.setErrorNetCode(num);
        this.LIZ = sSRModel;
        SSRFetchCallbackDelegate sSRFetchCallbackDelegate = this.LIZIZ;
        if (sSRFetchCallbackDelegate != null) {
            sSRFetchCallbackDelegate.onFailed(sSRModel);
        }
    }
}
