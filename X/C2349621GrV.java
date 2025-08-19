package X;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2349621GrV extends C2200511Axa {
    public static final C2349631GrW Companion = new Object() { // from class: X.1GrW
    };
    public final Context context;
    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    public C2349621GrV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
        this.tag = simpleName;
    }

    @Override // X.C2200511Axa, com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer
    public /* bridge */ /* synthetic */ void transformAsync(InterfaceC2200501AxZ interfaceC2200501AxZ, Function1<? super C2349611GrU, Unit> function1) {
        transformAsync(interfaceC2200501AxZ, function1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r2.equals("asset") != false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0128: INVOKE (r11v0 ?? I:X.1Axa), (r12v0 ?? I:X.1AxZ), (r1 I:kotlin.jvm.functions.Function1) SUPER call: X.1Axa.transformAsync(X.1AxZ, kotlin.jvm.functions.Function1):void A[MD:(X.1AxZ, kotlin.jvm.functions.Function1<? super X.1GrU, kotlin.Unit>):void (m)] (LINE:34013480), block:B:59:0x0102 */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3 A[Catch: all -> 0x0101, TryCatch #0 {all -> 0x0101, blocks: (B:2:0x0000, B:4:0x0005, B:7:0x000d, B:9:0x002a, B:11:0x002e, B:13:0x0038, B:14:0x003d, B:16:0x0044, B:21:0x0055, B:23:0x005d, B:25:0x0066, B:26:0x006f, B:40:0x00ac, B:42:0x00b0, B:43:0x00b4, B:45:0x00bf, B:19:0x004d, B:27:0x007f, B:29:0x0087, B:48:0x00c5, B:50:0x00c9, B:51:0x00cd, B:53:0x00d8, B:32:0x0097, B:56:0x00f3, B:35:0x00a0, B:15:0x0040), top: B:61:0x0000 }] */
    @Override // X.C2200511Axa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void transformAsync(X.InterfaceC2200501AxZ r12, kotlin.jvm.functions.Function1<? super X.C2349611GrU, kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2349621GrV.transformAsync(X.1AxZ, kotlin.jvm.functions.Function1):void");
    }
}
