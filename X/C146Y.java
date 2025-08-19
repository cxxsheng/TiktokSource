package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.146Y, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C146Y<T> implements Observer {
    public static final C146Y<T> a = new C146Y<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        float speed;
        BizMsgSynchronizer bizMsgSynchronizer;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        AnonymousClass1478 anonymousClass1478;
        Long l = (Long) obj;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        if (l != null && l.longValue() == 0 && (anonymousClass1478 = AnonymousClass1477.f4144t) != null && anonymousClass1478.LJIL()) {
            z = true;
        } else {
            z = false;
        }
        AnonymousClass1477.x = z;
        if (!z) {
            IPlayerManager iPlayerManager = C1681600tkh.LIZ;
            if (iPlayerManager != null && (iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            } else {
                speed = 1.0f;
            }
            Float fValueOf = Float.valueOf(speed);
            if (fValueOf != null) {
                fValueOf.floatValue();
                if (Math.abs(fValueOf.floatValue() - 1.0f) < 0.01f) {
                    return;
                }
            }
            IPlayerManager iPlayerManager2 = C1681600tkh.LIZ;
            if (iPlayerManager2 != null) {
                iPlayerManager2.setSpeed(1.0f);
            }
            if (!anonymousClass1477.LJIIIIZZ() || (bizMsgSynchronizer = AnonymousClass1477.f4143m) == null) {
                return;
            }
            bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
        }
    }
}
