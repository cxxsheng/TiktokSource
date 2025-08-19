package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler;
import com.ss.android.ugc.aweme.qrcode.scanner.VideoScanHandler$scanImplicitCode$1;
import com.ss.android.ugc.aweme.qrcode.scanner.VideoScanStrategy;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18JD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JD implements Function1<AbstractC20719615vj, Unit> {
    public final /* synthetic */ C21327418Rp a;
    public final /* synthetic */ VideoScanHandler b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Function1<AbstractC20719615vj, Unit> e;

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(AbstractC20719615vj abstractC20719615vj) {
        LIZ(abstractC20719615vj);
        return Unit.INSTANCE;
    }

    public final void LIZ(AbstractC20719615vj result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof C20719715vk) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video explicit scan failed,");
            sb.append(((C20719715vk) result).LIZLLL);
            CrashlyticsWrapper.log(5, "MediaQRCodeScanner", StringBuilderCache.release(sb));
            C21327418Rp c21327418Rp = this.a;
            if (c21327418Rp.LIZ.b == VideoScanStrategy.BothCodeScan) {
                VideoScanHandler videoScanHandler = this.b;
                String str = this.c;
                int i = this.d;
                Function1<AbstractC20719615vj, Unit> function1 = this.e;
                videoScanHandler.getClass();
                IExternalService.Companion.asyncSpi(null).execute(new VideoScanHandler$scanImplicitCode$1(function1, str, c21327418Rp, videoScanHandler, i));
                return;
            }
            this.e.invoke(new C20719715vk(result.LIZ, 120, result.LIZJ, ((C20719715vk) result).LIZLLL));
            return;
        }
        if (result instanceof C20719515vi) {
            this.e.invoke(new C20719515vi(result.LIZ, 120, result.LIZJ, ((C20719515vi) result).LIZLLL));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public C18JD(Function1 function1, String str, C21327418Rp c21327418Rp, VideoScanHandler videoScanHandler, int i) {
        this.a = c21327418Rp;
        this.b = videoScanHandler;
        this.c = str;
        this.d = i;
        this.e = function1;
    }
}
