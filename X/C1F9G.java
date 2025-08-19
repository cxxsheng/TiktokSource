package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.scan.base.BasePreloadAction;
import com.ss.android.ugc.aweme.shortvideo.scan.base.PreloadActionTag;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.subjects.ReplaySubject;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F9G, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F9G extends BasePreloadAction<String> {
    public final C0GDR LJFF;
    public final InterfaceC698560RLn LJI;
    public final InterfaceC698430RLa LJII;
    public final PreloadActionTag LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.shortvideo.scan.base.BasePreloadAction, X.InterfaceC698820RMn
    public final boolean LIZ() {
        Object value;
        ReplaySubject<T> replaySubject = this.LIZ;
        if (replaySubject != 0) {
            value = replaySubject.a.getValue();
        } else {
            value = null;
        }
        String str = (String) value;
        if (str != null && new File(str).exists()) {
            return true;
        }
        return false;
    }

    public final void LJ(Effect effect) {
        InterfaceC698560RLn interfaceC698560RLn = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download befview sticker success effect: ");
        sb.append(effect.getEffectId());
        sb.append(", path: ");
        sb.append(effect.getUnzipPath());
        interfaceC698560RLn.d(StringBuilderCache.release(sb));
        Function1 function1 = this.LIZJ;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onSuccess");
            function1 = null;
        }
        function1.invoke(effect.getUnzipPath());
    }

    public final void LIZLLL(ExceptionResult exceptionResult, String str) {
        int errorCode;
        String msg;
        InterfaceC698560RLn interfaceC698560RLn = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download befview sticker failed msg: ");
        sb.append(str);
        sb.append(", errCode: ");
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 90001;
        }
        sb.append(errorCode);
        sb.append(" errMsg: ");
        if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
            msg = "";
        }
        sb.append(msg);
        interfaceC698560RLn.e(StringBuilderCache.release(sb));
        Function1<? super Throwable, Unit> function1 = this.LIZLLL;
        Integer numValueOf = null;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onError");
            function1 = null;
        }
        if (exceptionResult != null) {
            numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
        }
        function1.invoke(new Throwable(String.valueOf(numValueOf)));
    }

    public C1F9G(C0GDR effectPlatform, InterfaceC698560RLn scanLog, InterfaceC698430RLa scanContext) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(scanLog, "scanLog");
        Intrinsics.checkNotNullParameter(scanContext, "scanContext");
        this.LJFF = effectPlatform;
        this.LJI = scanLog;
        this.LJII = scanContext;
        this.LJIIIIZZ = PreloadActionTag.SCAN_BEF;
    }
}
