package X;

import com.ss.android.ugc.aweme.apibean.SongListInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ah1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190241Ah1 extends AbstractC2190231Ah0 {
    public final SongListInfo LIZIZ;
    public final C0US4 LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190241Ah1(SongListInfo songListInfo, C0US4 uiConfig) {
        super(2);
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZIZ = songListInfo;
        this.LIZJ = uiConfig;
    }
}
