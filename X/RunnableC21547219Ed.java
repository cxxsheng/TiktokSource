package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21547219Ed implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC21547119Ec a;
    public final /* synthetic */ String b;

    public RunnableC21547219Ed(AbstractC21547119Ec abstractC21547119Ec, String str) {
        this.a = abstractC21547119Ec;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        C21547619Eh c21547619Eh = this.a.a;
        if (c21547619Eh == null || (qLiveData2 = c21547619Eh.d) == null || !Intrinsics.areEqual(qLiveData2.getValue(), Boolean.TRUE)) {
            C21547619Eh c21547619Eh2 = this.a.a;
            if (c21547619Eh2 != null && (qLiveData = c21547619Eh2.d) != null) {
                qLiveData.setValue(Boolean.TRUE);
            }
            C1570610qrg c1570610qrg = this.a.c;
            if (c1570610qrg != null) {
                String str = this.b;
                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("result_ad", "load_failed", c1570610qrg.LIZ(), c1570610qrg.f, "", null);
                c19818112ZcLIZ.LIZJ(str, "fail_reason");
                c19818112ZcLIZ.LJIIIZ();
            }
        }
    }
}
