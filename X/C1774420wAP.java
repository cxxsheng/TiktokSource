package X;

import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774420wAP implements IAVProcessService.CompiledCallBack, InterfaceC1774430wAQ {
    public final /* synthetic */ InterfaceC1774430wAQ LIZ;
    public final /* synthetic */ InterfaceC1774430wAQ LIZIZ;

    @Override // X.InterfaceC1774430wAQ
    public final void LIZ(C1744930vOq result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZ(result);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.CompiledCallBack, X.InterfaceC1774430wAQ
    public final void onCompiledError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ.onCompiledError(throwable);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.CompiledCallBack, X.InterfaceC1774430wAQ
    public final void onCompiledProgress(float f) {
        this.LIZ.onCompiledProgress(f);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.CompiledCallBack, X.InterfaceC1774430wAQ
    public final void onCompiledVideoCover(String checkPath) {
        Intrinsics.checkNotNullParameter(checkPath, "checkPath");
        this.LIZ.onCompiledVideoCover(checkPath);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.CompiledCallBack, X.InterfaceC1774430wAQ
    public final void onCompiledVideoFailed(int i, int i2, float f, String str) {
        this.LIZ.onCompiledVideoFailed(i, i2, f, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.CompiledCallBack, X.InterfaceC1774430wAQ
    public final void onCompiledVideoSuccess(String str) {
        this.LIZ.onCompiledVideoSuccess(str);
    }

    public C1774420wAP(C21446518pg c21446518pg) {
        this.LIZIZ = c21446518pg;
        this.LIZ = c21446518pg;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.CompiledCallBack
    public final void onCompiledResult(IAVProcessService.CompileResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZIZ.LIZ(new C1744930vOq(result.getVideoPath(), result.getVideoMd5(), result.getCheckPic(), result.getThumbnailPath(), result.getVideoWidth(), result.getVideoHeight()));
    }
}
