package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.big_red_packet.BigRedPacketStatusCache;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.pendant.PendantTipsType;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132520fT5 extends AbstractC1133610fUq implements InterfaceC1132510fT4 {
    public final Lazy c;
    public String d;
    public boolean e;

    @Override // X.InterfaceC1132510fT4
    public final void LLJIJIL() {
        String str = this.d;
        if (!TextUtils.isEmpty(str)) {
            LLLIZZ(str, -1L, PendantTipsType.PERMANENT, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132520fT5(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(612));
        this.d = "";
    }

    public final int LJJLJ(boolean z) {
        InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) this.a.LJJ(InterfaceC1132550fT8.class);
        boolean z2 = false;
        if (interfaceC1132550fT8 != null && interfaceC1132550fT8.getRealStayOnRight()) {
            z2 = true;
        }
        if (z) {
            if (z2) {
                return R.drawable.__res_0x7f084e33;
            }
            return R.drawable.__res_0x7f084e32;
        }
        if (z2) {
            return R.drawable.__res_0x7f084e35;
        }
        return R.drawable.__res_0x7f084e34;
    }

    @Override // X.InterfaceC1132510fT4
    public final void LLJLILLLLZIIL(final C1132340fSn c1132340fSn) {
        InterfaceC1132540fT7 interfaceC1132540fT7;
        if (c1132340fSn == null) {
            this.d = "";
            return;
        }
        String strLJI = c1132340fSn.LJI();
        String text = c1132340fSn.LJIILL();
        if (TextUtils.isEmpty(text)) {
            this.d = "";
        }
        int millis = (int) TimeUnit.SECONDS.toMillis(c1132340fSn.LIZJ());
        boolean z = true;
        if (c1132340fSn.LJII() <= 1) {
            z = false;
        }
        int iLJJLJ = LJJLJ(z);
        if (TextUtils.isEmpty(strLJI)) {
            boolean zIsEmpty = TextUtils.isEmpty(this.d);
            boolean zIsEmpty2 = TextUtils.isEmpty(text);
            if (zIsEmpty) {
                if (!zIsEmpty2) {
                    LLIILII(text, -1L, PendantTipsType.PERMANENT, iLJJLJ, true, null);
                }
            } else if (zIsEmpty2 && (interfaceC1132540fT7 = (InterfaceC1132540fT7) this.a.LJJ(InterfaceC1132540fT7.class)) != null) {
                interfaceC1132540fT7.LLLII();
            }
        }
        Intrinsics.checkNotNullParameter(text, "text");
        this.d = text;
        if (!TextUtils.isEmpty(strLJI)) {
            LLIILII(strLJI, millis, PendantTipsType.DEFAULT, iLJJLJ, true, new InterfaceC1134090fVc() { // from class: X.0fSm
                @Override // X.InterfaceC1134090fVc
                public final void LJIILL() {
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZIZ() {
                    InterfaceC1132140fST pendantBubbleTipsManager;
                    IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.LIZ.c.getValue();
                    if (iGoldBoosterService != null && (pendantBubbleTipsManager = iGoldBoosterService.getPendantBubbleTipsManager()) != null) {
                        pendantBubbleTipsManager.LIZIZ();
                    }
                }

                @Override // X.InterfaceC1134090fVc
                public final void LIZJ() {
                    InterfaceC1132140fST pendantBubbleTipsManager;
                    IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.LIZ.c.getValue();
                    if (iGoldBoosterService != null && (pendantBubbleTipsManager = iGoldBoosterService.getPendantBubbleTipsManager()) != null) {
                        pendantBubbleTipsManager.LIZJ();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
                @Override // X.InterfaceC1134090fVc
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ() {
                    /*
                        r14 = this;
                        X.0fT5 r0 = r14.LIZ
                        kotlin.Lazy r0 = r0.c
                        java.lang.Object r0 = r0.getValue()
                        com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService r0 = (com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService) r0
                        if (r0 == 0) goto L15
                        X.0fST r0 = r0.getPendantBubbleTipsManager()
                        if (r0 == 0) goto L15
                        r0.LIZ()
                    L15:
                        X.0fSn r5 = r2
                        r4 = 0
                        if (r5 == 0) goto La5
                        java.lang.String r0 = r5.LJIILJJIL()
                    L1e:
                        r6 = 0
                        if (r0 == 0) goto L9c
                        int r0 = r0.length()
                        if (r0 == 0) goto L9c
                        if (r5 == 0) goto La3
                        java.lang.String r3 = r5.LJIILJJIL()
                    L2d:
                        java.lang.String r7 = "read_progress_bubble_show"
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        if (r5 == 0) goto L9a
                        int r1 = r5.LJIILIIL()
                    L39:
                        java.lang.String r0 = "task_id"
                        r2.appendParam(r0, r1)
                        java.lang.String r0 = "activity_name"
                        r2.appendParam(r0, r3)
                        if (r5 == 0) goto L49
                        int r6 = r5.LJIILLIIL()
                    L49:
                        java.lang.String r0 = "bubble_content_time"
                        r2.appendParam(r0, r6)
                        if (r5 == 0) goto L98
                        int r0 = r5.LIZIZ()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    L58:
                        java.lang.String r0 = "bubble_content_coin"
                        r2.appendParam(r0, r1)
                        if (r5 == 0) goto L96
                        int r0 = r5.LJFF()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    L67:
                        java.lang.String r0 = "bubble_kind"
                        r2.appendParam(r0, r1)
                        if (r5 == 0) goto L72
                        java.lang.String r4 = r5.LJI()
                    L72:
                        java.lang.String r0 = "bubble_content"
                        r2.appendParam(r0, r4)
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                        boolean r1 = r0.isLogin()
                        java.lang.String r0 = "is_login"
                        r2.appendParam(r0, r1)
                        java.util.Map r13 = r2.builder()
                        java.lang.String r8 = "com.ss.android.ugc.pendant_base.util.VideoEventUtils"
                        java.lang.String r9 = "com.ss.android.ugc.pendant_base.util.VideoEventUtils"
                        java.lang.String r10 = "mobPendantBubbleShow"
                        java.lang.String r11 = "(Lcom/ss/android/ugc/aweme/ug/polaris/model/PendantBubbleInfo;)V"
                        java.lang.String r12 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.LIZJ(r7, r8, r9, r10, r11, r12, r13)
                        return
                    L96:
                        r1 = r4
                        goto L67
                    L98:
                        r1 = r4
                        goto L58
                    L9a:
                        r1 = 0
                        goto L39
                    L9c:
                        if (r5 == 0) goto La3
                        java.lang.String r3 = r5.LIZ()
                        goto L2d
                    La3:
                        r3 = r4
                        goto L2d
                    La5:
                        r0 = r4
                        goto L1e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1132330fSm.LIZ():void");
                }
            });
        }
    }

    @Override // X.InterfaceC1132510fT4
    public final void LLJLLL(boolean z) {
        C1132340fSn c1132340fSnLIZIZ;
        C1133630fUs c1133630fUsLJIIL;
        C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
        if (barResponse != null && (c1133630fUsLJIIL = barResponse.LJIIL()) != null) {
            c1132340fSnLIZIZ = c1133630fUsLJIIL.LIZIZ();
        } else {
            c1132340fSnLIZIZ = null;
        }
        InterfaceC1133400fUV interfaceC1133400fUVLJJ = this.a.LJJ(InterfaceC1132540fT7.class);
        if (c1132340fSnLIZIZ != null) {
            if (z) {
                if (this.e) {
                    if (AccountProxyService.userService().isLogin() || BigRedPacketStatusCache.LIZ()) {
                        this.e = false;
                        LLJLILLLLZIIL(c1132340fSnLIZIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showTipsByProcessBar, isRetry=");
                        sb.append(z);
                        ALog.i("BubbleTipsComponent", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                return;
            }
            if (interfaceC1133400fUVLJJ == null || (!AccountProxyService.userService().isLogin() && !BigRedPacketStatusCache.LIZ())) {
                ALog.i("BubbleTipsComponent", "showTipsByProcessBar, shouldRetry");
                this.e = true;
                return;
            }
            this.e = false;
            LLJLILLLLZIIL(c1132340fSnLIZIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showTipsByProcessBar, isRetry=");
            sb2.append(z);
            ALog.i("BubbleTipsComponent", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1132510fT4
    public final void LLLIZZ(String str, long j, PendantTipsType pendantTipsType, boolean z) {
        LLIILII(str, j, pendantTipsType, LJJLJ(false), z, null);
    }

    public final void LLIILII(String str, long j, PendantTipsType pendantTipsType, int i, boolean z, InterfaceC1134090fVc interfaceC1134090fVc) {
        InterfaceC1132540fT7 interfaceC1132540fT7 = (InterfaceC1132540fT7) this.a.LJJ(InterfaceC1132540fT7.class);
        if (interfaceC1132540fT7 != null) {
            interfaceC1132540fT7.LLIILII(str, j, pendantTipsType, LJJLJ(false), z, new C1132530fT6(interfaceC1134090fVc, this));
        }
    }
}
