package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IPinService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rGR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585960rGR extends AbstractC1409460mfl<C1585970rGS, Object> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable;
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
        long j;
        C1585970rGS params = (C1585970rGS) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive params: uid=");
        sb.append(params.LJFF());
        sb.append(", nickName=");
        sb.append(params.LIZLLL());
        sb.append(", msgId=");
        sb.append(params.LIZJ());
        sb.append(", content=");
        sb.append(params.LIZ());
        sb.append(", scene=");
        sb.append(params.LJ());
        sb.append(", contentType=");
        sb.append(params.LIZIZ());
        ALogger.d("CommentPinMethod", StringBuilderCache.release(sb));
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = RxBus.LIZJ().LIZIZ(C1585980rGT.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS916S0100000_32(this, 939), 522));
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null) {
            Long.parseLong(strLIZJ);
        }
        String str = "gift_msg_board";
        String str2 = "";
        if (!Intrinsics.areEqual(params.LJ(), "gift_msg_board")) {
            str = "";
        }
        if (Intrinsics.areEqual(params.LIZIZ(), "gift_word")) {
            str2 = "gift_word";
        }
        IPinService iPinService = (IPinService) ServiceManager.LJIIJ(IPinService.class);
        C0AOS c0aos = new C0AOS();
        c0aos.LIZ = params.LIZ();
        String strLIZJ2 = params.LIZJ();
        if (strLIZJ2 != null) {
            j = Long.parseLong(strLIZJ2);
        } else {
            j = 0;
        }
        c0aos.LIZJ = j;
        c0aos.LIZLLL = params.LIZLLL();
        String strLJFF = params.LJFF();
        if (strLJFF == null) {
            strLJFF = "0";
        }
        c0aos.LIZIZ(strLJFF);
        c0aos.LJIIIIZZ = str;
        c0aos.LJIIIZ = str2;
        iPinService.pinComment(c0aos);
    }
}
