package X;

import android.text.NoCopySpan;
import com.larus.business.markdown.api.model.ICodeCopyInfoSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298301Eqv implements NoCopySpan, ICodeCopyInfoSpan {
    public final String a;
    public final String b;

    @Override // com.larus.business.markdown.api.model.ICodeCopyInfoSpan
    public final String getCode() {
        return this.b;
    }

    @Override // com.larus.business.markdown.api.model.ICodeCopyInfoSpan
    public final String getCodeInfo() {
        return this.a;
    }

    public C2298301Eqv(String codeInfo, String code) {
        Intrinsics.checkNotNullParameter(codeInfo, "codeInfo");
        Intrinsics.checkNotNullParameter(code, "code");
        this.a = codeInfo;
        this.b = code;
    }
}
