package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688140tvF implements InterfaceC1688340tvZ {
    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        return C1688210tvM.LIZ();
    }

    @Override // X.InterfaceC1688340tvZ
    public final String LIZ(Aweme aweme) {
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.title != null) {
            if (lVideoBriefStruct == null || (albumInfoStruct2 = lVideoBriefStruct.albumInfo) == null) {
                return null;
            }
            return albumInfoStruct2.title;
        }
        return aweme.getDesc();
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }
}
