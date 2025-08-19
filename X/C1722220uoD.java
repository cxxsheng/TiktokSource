package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1722220uoD extends StateableShareChannel {
    @Override // X.AbstractC1722200uoB
    public int LIZLLL() {
        return 21;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_commodity_share;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f113d4e;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_commodity_share;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    public final int LJIILL() {
        return 1;
    }

    @Override // X.AbstractC1718440ui7
    public final boolean isEnable() {
        return true;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final void LIZIZ() {
        if (!this.LJIIJJI) {
            SessionInfo sessionInfo = this.LIZ.LIZ;
            if (sessionInfo instanceof GroupSessionInfo) {
                if (((GroupSessionInfo) sessionInfo).getReachCommodityShareFreq()) {
                    RemoteImageView remoteImageView = this.LJIIL;
                    if (remoteImageView != null) {
                        remoteImageView.setAlpha(0.5f);
                    }
                    DmtTextView dmtTextView = this.LJIILIIL;
                    if (dmtTextView != null) {
                        dmtTextView.setAlpha(0.5f);
                        return;
                    }
                    return;
                }
                RemoteImageView remoteImageView2 = this.LJIIL;
                if (remoteImageView2 != null) {
                    remoteImageView2.setAlpha(1.0f);
                }
                DmtTextView dmtTextView2 = this.LJIILIIL;
                if (dmtTextView2 == null) {
                    return;
                }
                dmtTextView2.setAlpha(1.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722220uoD(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel, X.AbstractC1722200uoB
    public boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1719980ukb.LIZIZ(LIZLLL(), this.LIZ.LIZ.getConversationId());
        return super.LJII(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIILLIIL(android.content.Context r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "groupId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "groupType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = X.C1848800y6N.LIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r6.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r0.LIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r1
            if (r1 == 0) goto L80
            boolean r1 = r1.isGroupOwnerAndCreator()
            r0 = 1
            if (r1 != r0) goto L80
        L24:
            java.lang.String r1 = "1"
            if (r0 == 0) goto L7d
            r0 = r1
        L29:
            X.C1848800y6N.LJJIIZI(r8, r9, r1, r0)
            java.lang.String r5 = X.C0FQE.LIZ()
            java.lang.String r4 = X.C568800MCl.LIZJ()
            X.0ATE r0 = com.ss.android.ugc.aweme.im.abtest.OpenCommodityShareUrlSettings.LIZ()
            java.lang.String r3 = r0.LIZIZ()
            X.0ATE r0 = com.ss.android.ugc.aweme.im.abtest.OpenCommodityShareUrlSettings.LIZ()
            java.lang.String r2 = r0.LIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme://webview/?url="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "should_full_screen%3D1%26uid%3D"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "%26sec_uid%3D"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "%26group_id%3D"
            r1.append(r0)
            r1.append(r8)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            if (r0 == 0) goto L7c
            r0.jumpToDeepLink(r7, r1)
        L7c:
            return
        L7d:
            java.lang.String r0 = "0"
            goto L29
        L80:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722220uoD.LJIILLIIL(android.content.Context, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIZILJ(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "groupId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "groupType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = X.C1848800y6N.LIZ
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r2.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r0.LIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r1
            if (r1 == 0) goto L33
            boolean r1 = r1.isGroupOwnerAndCreator()
            r0 = 1
            if (r1 != r0) goto L33
        L24:
            java.lang.String r1 = "0"
            if (r0 == 0) goto L31
            java.lang.String r0 = "1"
        L2a:
            X.C1848800y6N.LJJIIZI(r5, r6, r1, r0)
            super.LJIIZILJ(r3, r4, r5, r6)
            return
        L31:
            r0 = r1
            goto L2a
        L33:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722220uoD.LJIIZILJ(android.content.Context, int, java.lang.String, java.lang.String):void");
    }
}
