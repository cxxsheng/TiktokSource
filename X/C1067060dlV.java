package X;

import Y.AObjectS334S0200000_24;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.MusicCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1067060dlV extends AbstractC1054570dRM {
    public final String a;
    public final String b;
    public final String c;

    public C1067060dlV(ViewOnClickListenerC1072750dug viewOnClickListenerC1072750dug) {
        String strValueOf;
        MusicCardInfo musicCardInfo;
        String str;
        Aweme aweme = viewOnClickListenerC1072750dug.a.h;
        this.a = (aweme == null || (musicCardInfo = aweme.musicCardInfo) == null || (str = musicCardInfo.songId) == null) ? "" : str;
        if (aweme == null || aweme.getMusic() == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(viewOnClickListenerC1072750dug.a.h.getMusic().getId());
        }
        this.b = strValueOf;
        Aweme aweme2 = viewOnClickListenerC1072750dug.a.h;
        this.c = aweme2 != null ? String.valueOf(aweme2.getAwemeType()) : "";
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 c03b7, String eventName) {
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new AObjectS334S0200000_24(this, c03b7, 5));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.DISLIKE_COMMENT, SupportedCmtTrackChainEvents.UNLOGIN_LIKE_COMMENT, SupportedCmtTrackChainEvents.UNLOGIN_DISLIKE_COMMENT, SupportedCmtTrackChainEvents.COPY_COMMENT, SupportedCmtTrackChainEvents.REPORT_COMMENT, SupportedCmtTrackChainEvents.SEARCH_COMMENT);
    }
}
