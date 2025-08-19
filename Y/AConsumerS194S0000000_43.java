package Y;

import X.C1148780ftJ;
import X.C21176217nB;
import X.C21191717pg;
import X.C21223317um;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import io.reactivex.functions.Consumer;

/* loaded from: classes39.dex */
public class AConsumerS194S0000000_43 implements Consumer {
    public final int $t;

    public static final void accept$1(AConsumerS194S0000000_43 aConsumerS194S0000000_43, Object obj) {
        MultiAnchorLinkUserInviteDialog.loadBackground$lambda$35((Throwable) obj);
    }

    public static final void accept$2(AConsumerS194S0000000_43 aConsumerS194S0000000_43, Object obj) {
        MultiAnchorTeamPkUserInviteDialog.loadBackground$lambda$30((Throwable) obj);
    }

    public static final void accept$3(AConsumerS194S0000000_43 aConsumerS194S0000000_43, Object obj) {
        C1148780ftJ.LIZIZ("livesdk_wallet_info_enter_room_fail");
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws ApiServerException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                C21223317um.LIZIZ("Alpha-TTEngine", "setGiftPlayVolumeBaseOnStreamDB , error", null);
                break;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AConsumerS194S0000000_43(int r2) {
        /*
            r1 = this;
            r1.$t = r2
            switch(r2) {
                case 0: goto La;
                case 1: goto La;
                case 2: goto La;
                case 3: goto La;
                case 4: goto L5;
                case 5: goto L5;
                case 6: goto La;
                default: goto L5;
            }
        L5:
            r0 = r1
        L6:
            r0.<init>()
            return
        La:
            r0 = r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS194S0000000_43.<init>(int):void");
    }

    public static final void accept$0(AConsumerS194S0000000_43 aConsumerS194S0000000_43, Object obj) {
        new LiveEmptyObserver();
    }

    public static final void accept$4(AConsumerS194S0000000_43 aConsumerS194S0000000_43, Object obj) {
        C21191717pg.a.invoke(obj);
    }

    public static final void accept$5(AConsumerS194S0000000_43 aConsumerS194S0000000_43, Object obj) throws ApiServerException {
        C21176217nB.a.invoke(obj);
    }
}
