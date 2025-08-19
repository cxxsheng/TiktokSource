package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sticker.music.MusicInteractStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347440l3j extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MusicInteractStickerView musicInteractStickerView = new MusicInteractStickerView(context);
        this.LIZJ = musicInteractStickerView;
        return musicInteractStickerView;
    }
}
