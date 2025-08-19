package X;

import android.text.NoCopySpan;
import com.larus.business.markdown.api.FullScreenDetailType;
import com.larus.business.markdown.api.IFullScreenDetailSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298311Eqw implements NoCopySpan, IFullScreenDetailSpan {
    public final String a;
    public final String b;
    public final FullScreenDetailType c;

    @Override // com.larus.business.markdown.api.IFullScreenDetailSpan
    public final String getContent() {
        return this.b;
    }

    @Override // com.larus.business.markdown.api.IFullScreenDetailSpan
    public final String getInfo() {
        return this.a;
    }

    @Override // com.larus.business.markdown.api.IFullScreenDetailSpan
    public final FullScreenDetailType getType() {
        return this.c;
    }

    public C2298311Eqw(String info, String content, FullScreenDetailType type) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = info;
        this.b = content;
        this.c = type;
    }
}
