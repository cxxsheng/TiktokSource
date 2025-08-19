package X;

import com.ss.android.ugc.aweme.feed.skylight.biz.highunread.FollowSkyLightHighValueUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1412, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1412 implements C141S {
    public C202396141f LJ;
    public C141R<Object> LJII;
    public final FollowSkyLightLiveBiz LIZ = new FollowSkyLightLiveBiz();
    public final FollowSkyLightUnreadBiz LIZIZ = new FollowSkyLightUnreadBiz();
    public final FollowSkyLightHighValueUnreadBiz LIZJ = new FollowSkyLightHighValueUnreadBiz();
    public List<C141R<Object>> LIZLLL = new ArrayList();
    public final Map<Integer, C141R<Object>> LJFF = new LinkedHashMap();
    public final Map<SecType, C141R<Object>> LJI = new LinkedHashMap();

    @Override // X.C141S
    public final List<C141R<Object>> LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C141S
    public final C141R<Object> LIZLLL() {
        return this.LJII;
    }

    @Override // X.C141S
    public final C202396141f LJ() {
        C202396141f c202396141f = this.LJ;
        if (c202396141f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skyLightContext");
            return null;
        }
        return c202396141f;
    }

    @Override // X.C141S
    public final void LJFF(C141R<Object> c141r) {
        this.LJII = c141r;
    }

    @Override // X.C141S
    public final C141R<Object> LIZIZ(int i) {
        return (C141R) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
    }

    @Override // X.C141S
    public final C141R<Object> LIZJ(SecType secType) {
        Intrinsics.checkNotNullParameter(secType, "secType");
        return (C141R) ((LinkedHashMap) this.LJI).get(secType);
    }
}
