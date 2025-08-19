package X;

import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744160T0x implements C0T1E {
    public final /* synthetic */ C0T0S LIZ;
    public final /* synthetic */ TextStickerData LIZIZ;

    public C744160T0x(C0T0S c0t0s, TextStickerData textStickerData) {
        this.LIZ = c0t0s;
        this.LIZIZ = textStickerData;
    }

    @Override // X.C0T1E
    public final C0RNW LIZ(C744010T0i contentView, C0T10 c0t10) {
        boolean z;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        C744170T0y c744170T0y = this.LIZ.f;
        boolean z2 = c744170T0y.LJI;
        if (c744170T0y.LJII && !this.LIZIZ.isDisallowEdit()) {
            z = true;
        } else {
            z = false;
        }
        return new C0RNW(contentView, c0t10, z2, z);
    }
}
