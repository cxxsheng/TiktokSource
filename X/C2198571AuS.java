package X;

import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricTextView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.viewholder.LyricView;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198571AuS extends AbstractC2198851Auu {
    public final LyricView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198571AuS(LyricView mLyricView) {
        super(mLyricView);
        Intrinsics.checkNotNullParameter(mLyricView, "mLyricView");
        this.a = mLyricView;
    }

    @Override // X.AbstractC2198811Auq
    public final void h2(AbstractC2198871Auw holderData) {
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        if (!(holderData instanceof C2198641AuZ)) {
            return;
        }
        this.a.LIZ((C2198641AuZ) holderData);
    }

    @Override // X.AbstractC2198811Auq
    public final void i2(AbstractC2198871Auw holderData, List payloads) {
        LyricTextView lyricTextView;
        LyricTextView lyricTextView2;
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        for (C2198821Aur payload : CollectionsKt___CollectionsJvmKt.filterIsInstance(payloads, C2198821Aur.class)) {
            LyricView lyricView = this.a;
            lyricView.getClass();
            Intrinsics.checkNotNullParameter(payload, "payload");
            Boolean bool = payload.LIZ;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                C2198641AuZ c2198641AuZ = lyricView.g;
                if (c2198641AuZ != null) {
                    c2198641AuZ.LJIIIIZZ = zBooleanValue;
                }
            }
            Boolean bool2 = payload.LIZIZ;
            if (bool2 != null) {
                boolean zBooleanValue2 = bool2.booleanValue();
                C2198641AuZ c2198641AuZ2 = lyricView.g;
                if (c2198641AuZ2 != null) {
                    c2198641AuZ2.LJIIJ = Boolean.valueOf(zBooleanValue2);
                }
            }
            Long l = payload.LIZJ;
            if (l != null) {
                long jLongValue = l.longValue();
                C2198641AuZ c2198641AuZ3 = lyricView.g;
                if (c2198641AuZ3 != null) {
                    c2198641AuZ3.LJIIJJI = jLongValue;
                }
            }
            C2198641AuZ c2198641AuZ4 = lyricView.g;
            if (c2198641AuZ4 != null) {
                C2198981Av7 c2198981Av7LIZLLL = lyricView.LIZLLL(c2198641AuZ4, false);
                if (c2198981Av7LIZLLL != null && (lyricTextView2 = lyricView.c) != null) {
                    lyricTextView2.LJIJJ(c2198981Av7LIZLLL);
                }
                C2198981Av7 c2198981Av7LIZLLL2 = lyricView.LIZLLL(c2198641AuZ4, true);
                if (c2198981Av7LIZLLL2 != null && (lyricTextView = lyricView.d) != null) {
                    lyricTextView.LJIJJ(c2198981Av7LIZLLL2);
                }
                lyricView.LJ(c2198641AuZ4);
            }
        }
    }
}
