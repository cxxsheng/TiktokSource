package X;

import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;
import com.bytedance.android.shopping.store.tabkit.ssr.interfaces.SSRFetchCallbackDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0Nga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604490Nga {
    public final /* synthetic */ C604470NgY LIZ;

    public final void LIZ() {
        boolean z;
        C604470NgY c604470NgY = this.LIZ;
        SSRModel sSRModel = c604470NgY.LIZ;
        Intrinsics.checkNotNullParameter(sSRModel, "<this>");
        if (sSRModel.getSsrData() != null) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZJ = C603570Nf6.LIZJ(c604470NgY.LIZ, true);
        if (z && zLIZJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid response data, render:");
        sb.append(z);
        sb.append(", hydrate:");
        sb.append(zLIZJ);
        c604470NgY.LIZ(307, null, StringBuilderCache.release(sb));
    }

    public C604490Nga(C604470NgY c604470NgY) {
        this.LIZ = c604470NgY;
    }

    public final void LIZIZ(Throwable th) {
        this.LIZ.LIZ(302, null, th.getMessage());
    }

    public final void LIZJ(C615480NyJ chunkData) {
        Character chValueOf;
        Character chValueOf2;
        Object objCreateFailure;
        SSRFetchCallbackDelegate sSRFetchCallbackDelegate;
        SSRFetchCallbackDelegate sSRFetchCallbackDelegate2;
        Intrinsics.checkNotNullParameter(chunkData, "chunkData");
        C604470NgY c604470NgY = this.LIZ;
        c604470NgY.getClass();
        byte[] bArr = chunkData.LIZJ;
        if (bArr != null && bArr.length != 0) {
            Byte b = chunkData.LIZ;
            if (b != null && (chValueOf2 = Character.valueOf((char) b.byteValue())) != null) {
                if (chValueOf2.charValue() == 1) {
                    c604470NgY.LIZJ(Long.valueOf(chunkData.LIZLLL), "t_tab_ssr_rcv_ssr_render_data_start");
                    c604470NgY.LIZJ(Long.valueOf(chunkData.LJ), "t_tab_ssr_rcv_ssr_render_data_end");
                    c604470NgY.LIZ.setSsrData(bArr);
                    SSRModel sSRModel = c604470NgY.LIZ;
                    Intrinsics.checkNotNullParameter(sSRModel, "<this>");
                    if (sSRModel.getSsrData() != null && (sSRFetchCallbackDelegate2 = c604470NgY.LIZIZ) != null) {
                        sSRFetchCallbackDelegate2.onSSRRender(c604470NgY.LIZ);
                        return;
                    }
                    return;
                }
                if (chValueOf2.charValue() != 2) {
                    return;
                }
                c604470NgY.LIZJ(Long.valueOf(chunkData.LIZLLL), "t_tab_ssr_rcv_ssr_biz_data_start");
                c604470NgY.LIZJ(Long.valueOf(chunkData.LJ), "t_tab_ssr_rcv_ssr_biz_data_end");
                try {
                    c604470NgY.LIZ.setHydrateData(new String(bArr, Charsets.UTF_8));
                    if (C603570Nf6.LIZJ(c604470NgY.LIZ, false) && (sSRFetchCallbackDelegate = c604470NgY.LIZIZ) != null) {
                        sSRFetchCallbackDelegate.onSSRHydrate(c604470NgY.LIZ);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ssr1.ssr6", "ossrhyddrea2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null) {
                    return;
                }
                c604470NgY.LIZ(306, null, thM1869exceptionOrNullimpl.getMessage());
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch chunk failed, type:");
        Byte b2 = chunkData.LIZ;
        if (b2 != null) {
            chValueOf = Character.valueOf((char) b2.byteValue());
        } else {
            chValueOf = null;
        }
        sb.append(chValueOf);
        c604470NgY.LIZ(303, null, StringBuilderCache.release(sb));
    }
}
