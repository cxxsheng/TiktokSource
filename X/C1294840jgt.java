package X;

import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294840jgt {
    public final String LIZ;
    public final AbstractC1294860jgv LIZIZ;
    public final AtomicReference<ColdLaunchRequestCombiner.HandleState> LIZJ;

    public C1294840jgt() {
        throw null;
    }

    public final void LIZ(SettingCombineModel settingCombineModel) {
        BaseCombineMode baseCombineModeLIZLLL;
        if (this.LIZJ.get() == ColdLaunchRequestCombiner.HandleState.START) {
            if (this.LIZIZ.LJFF(settingCombineModel) || ((baseCombineModeLIZLLL = this.LIZIZ.LIZLLL()) != null && baseCombineModeLIZLLL.getHttpCode() == 509)) {
                this.LIZJ.set(ColdLaunchRequestCombiner.HandleState.END);
            } else {
                this.LIZJ.set(ColdLaunchRequestCombiner.HandleState.ERROR);
            }
        }
    }

    public C1294840jgt(String key, AbstractC1294860jgv request) {
        AtomicReference<ColdLaunchRequestCombiner.HandleState> atomicReference = new AtomicReference<>(ColdLaunchRequestCombiner.HandleState.START);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = key;
        this.LIZIZ = request;
        this.LIZJ = atomicReference;
    }
}
