package X;

import com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STR, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0STR extends ITextStickerNLEExtraAdapter<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0STR(String key) {
        super(key);
        Intrinsics.checkNotNullParameter(key, "key");
    }

    public final String LIZJ(Function1<? super String, String> extraGetter) {
        Intrinsics.checkNotNullParameter(extraGetter, "extraGetter");
        return extraGetter.invoke(this.LIZ);
    }
}
