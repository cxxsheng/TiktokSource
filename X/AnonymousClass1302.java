package X;

import com.ss.android.ugc.aweme.ml.impl.model_selection.SmartModelPlaySelectionConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;

/* renamed from: X.1302, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1302 extends SmartService {
    public static final /* synthetic */ int j = 0;
    public boolean e;
    public SmartModelPlaySelectionConfig f;
    public SmartService g;
    public int h;
    public boolean i;

    public AnonymousClass1302() {
        super("smart_model_play_selection");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0252  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r24) {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1302.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j2, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (!enable()) {
            return;
        }
        C20010613Bd.LIZJ(j2, new Runnable() { // from class: X.1303
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartOutputData smartOutputDataRunSync = this.a.runSync(smartInputData);
                SmartService.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onSmartResult(smartOutputDataRunSync);
                }
            }
        });
    }
}
