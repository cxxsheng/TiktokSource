package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722050unw extends AbstractC1718440ui7 {
    public final int LJIIJ;

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_ic_location_entry;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f1143fa;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_ic_location_entry;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722050unw(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 19;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (X.C568800MCl.LJI(r2) != false) goto L26;
     */
    @Override // X.AbstractC1722200uoB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(final android.content.Context r9, androidx.fragment.app.Fragment r10) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r9 instanceof android.app.Activity
            r5 = 0
            if (r0 == 0) goto L11
            r4 = r9
            android.app.Activity r4 = (android.app.Activity) r4
        Ld:
            r3 = 0
            if (r4 != 0) goto L13
            return r3
        L11:
            r4 = r5
            goto Ld
        L13:
            java.util.Set<java.lang.String> r0 = X.C1706630uP4.LIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r0 = r0.getConversationId()
            boolean r0 = X.C1706630uP4.LIZJ(r9, r0)
            if (r0 == 0) goto L24
            return r3
        L24:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r6 = r8.LIZ
            r7 = 1
            if (r6 == 0) goto L7a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.LIZ
            boolean r0 = r0.isGroupChat()
            if (r0 != 0) goto L99
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.LIZ
            boolean r0 = r0.isThreadChat()
            if (r0 != 0) goto L99
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.LIZ
            java.lang.String r0 = r0.getConversationId()
            long r0 = X.C1754620veT.LJ(r0)
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r6.LIZ
            java.lang.String r1 = r0.getConversationId()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            java.lang.String r1 = "isDisableSendLocation"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE_DB
            r2.LIZIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            com.ss.android.ugc.aweme.im.service.model.IMUser r2 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJIFFI(r0)
            if (r2 == 0) goto L7a
            int r1 = r2.getFollowStatus()
            r0 = 2
            if (r1 == r0) goto L99
            boolean r0 = X.C568800MCl.LJI(r2)
            if (r0 != 0) goto L99
        L7a:
            java.lang.String r0 = X.C1848800y6N.LIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r1 = r0.getConversationId()
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            boolean r0 = r0.isGroupChat()
            X.C1848800y6N.LJIILLIIL(r1, r0, r3)
            java.lang.String r1 = com.ss.android.ugc.aweme.im.service.experiment.ImStrangerDetailOptSetting.LIZ()
            r0 = 12
            X.C1745020vOz.LJIIIIZZ(r9, r1, r3, r0)
            return r3
        L99:
            int r1 = r8.LJIIJ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r8.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r0 = r0.getConversationId()
            X.C1719980ukb.LIZIZ(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationPermissionUtil r0 = com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationPermissionUtil.LIZ
            X.0MiY r1 = new X.0MiY
            r1.<init>()
            r0.getClass()
            java.lang.String r0 = "bpea-im_input_location_channel"
            com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationPermissionUtil.LIZ(r4, r0, r1, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722050unw.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
    }
}
