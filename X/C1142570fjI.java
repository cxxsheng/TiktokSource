package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142570fjI implements InterfaceC462700HyT {
    public final /* synthetic */ C1142540fjF LIZ;
    public final /* synthetic */ InterfaceC1142660fjR LIZIZ;
    public final /* synthetic */ CompletionBlock<InterfaceC1142620fjN> LIZJ;
    public final /* synthetic */ IGoldBoosterService LIZLLL;
    public final /* synthetic */ Activity LJ;

    public C1142570fjI(C1142540fjF c1142540fjF, InterfaceC1142660fjR interfaceC1142660fjR, CompletionBlock<InterfaceC1142620fjN> completionBlock, IGoldBoosterService iGoldBoosterService, Activity activity) {
        this.LIZ = c1142540fjF;
        this.LIZIZ = interfaceC1142660fjR;
        this.LIZJ = completionBlock;
        this.LIZLLL = iGoldBoosterService;
        this.LJ = activity;
    }

    @Override // X.InterfaceC462700HyT
    public final void LIZ(int i, String str) {
        if (i == 100) {
            final C1142540fjF c1142540fjF = this.LIZ;
            TransmitHandler transmitHandler = c1142540fjF.d;
            if (transmitHandler != null) {
                final Activity activity = this.LJ;
                final InterfaceC1142660fjR interfaceC1142660fjR = this.LIZIZ;
                transmitHandler.post(new Runnable() { // from class: X.0Hy9
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Hj6] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        final String str2;
                        C462490Hy8 c462490Hy8LIZLLL = C462490Hy8.LIZLLL();
                        Activity activity2 = activity;
                        C1142540fjF c1142540fjF2 = c1142540fjF;
                        int iIntValue = interfaceC1142660fjR.getType().intValue();
                        c1142540fjF2.getClass();
                        if (iIntValue != 3) {
                            if (iIntValue != 4) {
                                if (iIntValue != 15) {
                                    str2 = "withDraw";
                                } else {
                                    str2 = "withDraw_bank";
                                }
                            } else {
                                str2 = "withDraw_phone";
                            }
                        } else {
                            str2 = "withDraw_alipay";
                        }
                        c462490Hy8LIZLLL.LIZJ = "";
                        String str3 = C462600HyJ.LIZ.LIZIZ;
                        c462490Hy8LIZLLL.LIZIZ = str3;
                        if (!TextUtils.isEmpty(str3)) {
                            String[] strArrSplit = c462490Hy8LIZLLL.LIZIZ.split("\\|");
                            int length = strArrSplit.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                String str4 = strArrSplit[i2];
                                if (C0H7D.LIZ(activity2, str4)) {
                                    c462490Hy8LIZLLL.LIZJ = str4;
                                    break;
                                }
                                i2++;
                            }
                            c462490Hy8LIZLLL.LIZLLL = 0;
                            C462510HyA c462510HyA = C462600HyJ.LIZ;
                            if (c462510HyA.LIZIZ() != null && c462510HyA.LIZIZ().contains(c462490Hy8LIZLLL.LIZJ)) {
                                c462490Hy8LIZLLL.LIZLLL = 2;
                            } else if (c462510HyA.LIZ() != null && c462510HyA.LIZ().contains(c462490Hy8LIZLLL.LIZJ)) {
                                c462490Hy8LIZLLL.LIZLLL = 1;
                                if (c462490Hy8LIZLLL.LJFF.contains(c462490Hy8LIZLLL.LIZJ)) {
                                    c462490Hy8LIZLLL.LJ = "点击进入「评论」页后发表好评";
                                } else if (c462490Hy8LIZLLL.LJI.contains(c462490Hy8LIZLLL.LIZJ)) {
                                    c462490Hy8LIZLLL.LJ = "点击页面右下角按钮发表好评";
                                } else if (c462490Hy8LIZLLL.LJII.contains(c462490Hy8LIZLLL.LIZJ)) {
                                    c462490Hy8LIZLLL.LJ = "点击进入「评价」页后发表好评";
                                }
                            }
                        }
                        C462510HyA c462510HyA2 = C462600HyJ.LIZ;
                        InterfaceC462550HyE interfaceC462550HyE = c462510HyA2.LIZ;
                        if (interfaceC462550HyE != null) {
                            interfaceC462550HyE.LIZJ();
                        }
                        if (activity2 instanceof InterfaceC462640HyN) {
                            ((InterfaceC462640HyN) activity2).LIZ();
                            return;
                        }
                        InterfaceC462620HyL interfaceC462620HyL = c462510HyA2.LJFF;
                        if (interfaceC462620HyL == 0) {
                            return;
                        }
                        interfaceC462620HyL.LIZ(new InterfaceC1146880fqF() { // from class: X.0Hj6
                            @Override // X.InterfaceC1146880fqF
                            public final void onDialogDismiss() {
                                C462540HyD.onEvent("evaluate_pop_close", str2);
                            }

                            @Override // X.InterfaceC1146880fqF
                            public final void onDialogShow() {
                                C462540HyD.onEvent("evaluate_pop_show", str2);
                            }

                            @Override // X.InterfaceC1146880fqF
                            public final void LIZ() {
                                C462540HyD.onEvent("evaluate_pop_good", str2);
                                C462490Hy8.LIZLLL().LJI(false);
                            }

                            @Override // X.InterfaceC1146880fqF
                            public final void LIZIZ() {
                                C462540HyD.onEvent("evaluate_pop_bad", str2);
                                C462490Hy8.LIZLLL().getClass();
                                C462490Hy8.LJFF();
                            }
                        });
                    }
                });
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowPraiseDialog success, type = ");
            sb.append(this.LIZIZ.getType());
            ALog.i("WithDrawSuccessMethod", StringBuilderCache.release(sb));
            CompletionBlock<InterfaceC1142620fjN> completionBlock = this.LIZJ;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1142620fjN.class);
            InterfaceC1142660fjR interfaceC1142660fjR2 = this.LIZIZ;
            InterfaceC1142620fjN interfaceC1142620fjN = (InterfaceC1142620fjN) xBaseModelCreateXModel;
            interfaceC1142620fjN.setCode(0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryShowPraiseDialog success, type = ");
            sb2.append(interfaceC1142660fjR2.getType());
            interfaceC1142620fjN.setMsg(StringBuilderCache.release(sb2));
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tryShowPraiseDialog fail, resCode=");
        sb3.append(i);
        sb3.append(" errorMsg=");
        sb3.append(str);
        ALog.e("WithDrawSuccessMethod", StringBuilderCache.release(sb3));
        CompletionBlock<InterfaceC1142620fjN> completionBlock2 = this.LIZJ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("tryShowPraiseDialog fail errorMsg=");
        sb4.append(str);
        String strRelease = StringBuilderCache.release(sb4);
        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1142620fjN.class);
        InterfaceC1142620fjN interfaceC1142620fjN2 = (InterfaceC1142620fjN) xBaseModelCreateXModel2;
        interfaceC1142620fjN2.setCode(Integer.valueOf(i));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("tryShowPraiseDialog fail, resCode=");
        sb5.append(i);
        sb5.append(" errorMsg=");
        sb5.append(str);
        interfaceC1142620fjN2.setMsg(StringBuilderCache.release(sb5));
        completionBlock2.onFailure(i, strRelease, (XBaseResultModel) xBaseModelCreateXModel2);
        IGoldBoosterService iGoldBoosterService = this.LIZLLL;
        if (iGoldBoosterService == null) {
            return;
        }
        iGoldBoosterService.sendPraiseDialogCallbackEvent(0, str);
    }
}
