package X;

import android.app.Activity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kJY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318810kJY implements IElderModeService {
    public static final C1318810kJY LIZIZ = new C1318810kJY();
    public final /* synthetic */ IElderModeService LIZ = ElderModeServiceImpl.LJFF();

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final void LIZ(C1318870kJe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(listener);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final boolean LIZIZ(boolean z) {
        return this.LIZ.LIZIZ(z);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final void LIZJ(boolean z, String enterFrom, Activity activity, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LIZJ(z, enterFrom, activity, function1);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final int LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final void LJ(C1318870kJe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJ(listener);
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final boolean isElderModeEnable() {
        return this.LIZ.isElderModeEnable();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IElderModeService
    public final List<Class<? extends XBridgeMethod>> registerXBridge() {
        return this.LIZ.registerXBridge();
    }
}
