package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.model.ReplayRoomState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071R, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C071R extends C071P {
    public final C071I LIZIZ;
    public final C071S LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C071P
    public final void LIZIZ(Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZIZ.LJIIIZ.LJIIL.setValue(Boolean.FALSE);
        if (this.LIZIZ.LJII == ReplayRoomState.VIDEO_STARTED) {
            C18419073e c18419073eLIZ = C1706706fW.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterroom error, room started ");
            sb.append(this.LIZIZ.LIZIZ);
            c18419073eLIZ.e("ttlive_room", StringBuilderCache.release(sb));
            return;
        }
        C18419073e c18419073eLIZ2 = C1706706fW.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enterroom task id ");
        sb2.append(this.LIZIZ.LIZIZ);
        c18419073eLIZ2.d("ttlive_room", StringBuilderCache.release(sb2));
        C071U c071u = this.LIZIZ.LJJI;
        if (c071u != null) {
            c071u.stop();
        }
        C071I c071i = this.LIZIZ;
        C072F c072fLJFF = null;
        c071i.LJJI = null;
        C18363071a c18363071a = new C18363071a(this);
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) this.LIZLLL.getValue();
        if (anonymousClass0710 != null) {
            C071I c071i2 = this.LIZIZ;
            c072fLJFF = anonymousClass0710.LJFF(c18363071a, c071i2.LIZIZ, c071i2.LJIJJLI, c071i2.LJIIIIZZ, c071i2.LIZLLL);
        }
        c071i.LJJI = c072fLJFF;
        C071U c071u2 = this.LIZIZ.LJJI;
        if (c071u2 != null) {
            c071u2.start();
        }
        this.LIZIZ.LJIIIZ.LJJI.postValue(Boolean.TRUE);
    }

    public C071R(C071I session, C071O observer) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZIZ = session;
        this.LIZJ = observer;
        this.LIZLLL = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(145));
    }
}
