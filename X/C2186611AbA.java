package X;

import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186611AbA implements InterfaceC1763240vsN {
    public final /* synthetic */ ProfileNaviPublishFragment LIZ;

    public C2186611AbA(ProfileNaviPublishFragment profileNaviPublishFragment) {
        this.LIZ = profileNaviPublishFragment;
    }

    @Override // X.InterfaceC1763240vsN
    public final void LIZ(int i, String mediaPath) {
        Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
        if (i < 0) {
            this.LIZ.dismissDialog();
            C2186601Ab9 c2186601Ab9 = this.LIZ.p;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop record failed: ");
            sb.append(i);
            String errorMsg = StringBuilderCache.release(sb);
            c2186601Ab9.getClass();
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            C2186681AbH c2186681AbH = c2186601Ab9.LIZJ;
            c2186681AbH.getClass();
            EventHelper.LJIIIIZZ(c2186681AbH.LIZ, null, errorMsg, 2);
            return;
        }
        C2186281Aad.LIZ("录制完成");
        C2186681AbH c2186681AbH2 = this.LIZ.p.LIZJ;
        c2186681AbH2.getClass();
        EventHelper.LJIIIIZZ(c2186681AbH2.LIZ, Long.valueOf(System.currentTimeMillis() - c2186681AbH2.LIZIZ), null, 4);
        this.LIZ.uV().ml1(mediaPath);
    }
}
