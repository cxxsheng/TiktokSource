package X;

import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732650Sho {
    public String LIZ;
    public C732670Shq LIZIZ;
    public Function1<? super String, ? extends StickerContainer> LIZJ;

    public C732650Sho() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZ = string;
    }
}
