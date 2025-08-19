package X;

import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.08oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2272108oW {
    public static final float LIZ(InterfaceC1308480k2t interfaceC1308480k2t) {
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        if (interfaceC1308480k2t != null && (iSimPlayerLLIIJLIL = interfaceC1308480k2t.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getSpeed();
        }
        return 1.0f;
    }
}
