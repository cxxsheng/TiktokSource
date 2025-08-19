package X;

import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;

/* renamed from: X.0jXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288860jXF extends SmartService {
    public static final /* synthetic */ int g = 0;
    public boolean e;
    public SmartService f;

    public C1288860jXF() {
        super("smart_jemalloc_optimizer");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.f;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.f;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.f;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        SmartService smartService;
        if (smartInputData == null || (smartService = this.f) == null) {
            return null;
        }
        return smartService.runSync(smartInputData);
    }
}
