package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670300QAv extends AbstractC670310QAw {
    public final /* synthetic */ RequestSongMicSeatView LIZLLL;

    @Override // X.AbstractC670310QAw
    public final void LIZ() {
        C0QB9 c0qb9 = this.LIZIZ;
        if (c0qb9 != null) {
            c0qb9.LIZ(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowNoSingTask.Start.");
        sb.append(this.LIZLLL.getMCurPositionInfo());
        sb.append(",state:");
        sb.append(this.LIZLLL.getMicState());
        C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
        this.LIZLLL.LJIILLIIL();
        C0QB9 c0qb92 = this.LIZIZ;
        if (c0qb92 != null) {
            c0qb92.LIZIZ(this);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ShowNoSingTask.End.");
        sb2.append(this.LIZLLL.getMCurPositionInfo());
        sb2.append(",state:");
        sb2.append(this.LIZLLL.getMicState());
        C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C670300QAv(RequestSongMicSeatView requestSongMicSeatView) {
        super(null);
        this.LIZLLL = requestSongMicSeatView;
    }
}
