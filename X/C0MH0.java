package X;

import Y.AConsumerS46S1000000_12;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.model.STGetShareResponse;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MH0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MH0 extends AbstractC570130MHo {
    public DmtStatusViewDialog LIZIZ;
    public final C0MH1 LIZJ = new Runnable() { // from class: X.0MH1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C0MH0 c0mh0 = this.a;
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            c0mh0.LIZIZ = new DmtStatusViewDialog(validTopActivity);
            DmtStatusViewDialog dmtStatusViewDialog = this.a.LIZIZ;
            if (dmtStatusViewDialog != null) {
                dmtStatusViewDialog.setCanceledOnTouchOutside(false);
            }
            DmtStatusViewDialog dmtStatusViewDialog2 = this.a.LIZIZ;
            if (dmtStatusViewDialog2 != null) {
                dmtStatusViewDialog2.setCancelable(false);
            }
            DmtStatusViewDialog dmtStatusViewDialog3 = this.a.LIZIZ;
            if (dmtStatusViewDialog3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtStatusViewDialog3);
            }
        }
    };

    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.REFLOW_PARSE;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(C0MHC flowContext, Object obj) {
        final C569930MGu c569930MGu;
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        if ((flowContext instanceof C569930MGu) && (c569930MGu = (C569930MGu) flowContext) != null) {
            String str = c569930MGu.LJIJ;
            if (str == null) {
                InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
                if (interfaceC570160MHr != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(FlowModuleTag.REFLOW_PARSE.getValue());
                    sb.append("no reflowToken");
                    interfaceC570160MHr.LIZIZ(this, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            GoldBoosterKtxKt.getMainThreadHandler().postDelayed(this.LIZJ, 800L);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            CommonNetApiUtil.LIZ.getMixPhotoShareInfo(str).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS46S1000000_12(str, 1)).doOnError(new AConsumerS46S1000000_12(str, 2)).subscribe(new Observer<STGetShareResponse>() { // from class: X.0MGp
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Object rawResponse;
                    BaseResponse baseResponse;
                    Integer numValueOf;
                    ApiServerException apiServerException;
                    Intrinsics.checkNotNullParameter(e, "e");
                    IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb2 = StringBuilderCache.get();
                    this.a.getClass();
                    sb2.append(FlowModuleTag.REFLOW_PARSE.getValue());
                    sb2.append("getMixPhotoShareInfo e = ");
                    sb2.append(e);
                    Integer numValueOf2 = null;
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    C0MH0 c0mh0 = this.a;
                    c0mh0.getClass();
                    FamiliarFeedCommonExtensionsKt.LIZIZ(new C0MH2(c0mh0));
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if ((e instanceof ApiServerException) && (apiServerException = (ApiServerException) e) != null) {
                        rawResponse = apiServerException.getRawResponse();
                    } else {
                        rawResponse = null;
                    }
                    if (rawResponse instanceof BaseResponse) {
                        baseResponse = (BaseResponse) rawResponse;
                    } else {
                        baseResponse = null;
                    }
                    List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                    if (baseResponse != null) {
                        numValueOf = Integer.valueOf(baseResponse.error_code);
                        numValueOf2 = Integer.valueOf(baseResponse.status_code);
                    } else {
                        numValueOf = null;
                    }
                    C398700FdR.LIZ("im/mix_photo/get_share_info/", "get_share_info", false, null, numValueOf, numValueOf2, Long.valueOf(jCurrentTimeMillis2), null);
                    C0MH0 c0mh02 = this.a;
                    InterfaceC570160MHr interfaceC570160MHr2 = c0mh02.LIZ;
                    if (interfaceC570160MHr2 != null) {
                        interfaceC570160MHr2.LIZIZ(c0mh02, e);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(STGetShareResponse sTGetShareResponse) {
                    C569930MGu c569930MGu2;
                    STGetShareResponse t2 = sTGetShareResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                    StringBuilder sb2 = StringBuilderCache.get();
                    this.a.getClass();
                    sb2.append(FlowModuleTag.REFLOW_PARSE.getValue());
                    sb2.append("getMixPhotoShareInfo, shareTaskInfo = ");
                    sb2.append(t2.LJJLIIIJLJLI());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    C0MH0 c0mh0 = this.a;
                    c0mh0.getClass();
                    FamiliarFeedCommonExtensionsKt.LIZIZ(new C0MH2(c0mh0));
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    List<InterfaceC393770FPg> list = C398700FdR.LIZ;
                    C398700FdR.LIZ("im/mix_photo/get_share_info/", "get_share_info", true, null, null, null, Long.valueOf(jCurrentTimeMillis2), null);
                    C569910MGs c569910MGsLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                    if (c569910MGsLJJLIIIJLJLI != null && (c569930MGu2 = c569930MGu) != null) {
                        AIGroupItem aIGroupItem = new AIGroupItem();
                        String strLIZJ = c569910MGsLJJLIIIJLJLI.LIZJ();
                        if (strLIZJ != null) {
                            aIGroupItem.setStyleId(strLIZJ);
                        }
                        Integer numLJ = c569910MGsLJJLIIIJLJLI.LJ();
                        if (numLJ != null) {
                            aIGroupItem.setType(numLJ.intValue());
                        }
                        String strLIZLLL = c569910MGsLJJLIIIJLJLI.LIZLLL();
                        if (strLIZLLL != null) {
                            aIGroupItem.setTitle(strLIZLLL);
                        }
                        String strLJFF = c569910MGsLJJLIIIJLJLI.LJFF();
                        if (strLJFF != null) {
                            aIGroupItem.setImageUrl(strLJFF);
                        }
                        Integer numLIZIZ = c569910MGsLJJLIIIJLJLI.LIZIZ();
                        if (numLIZIZ != null) {
                            aIGroupItem.setMemberCount(numLIZIZ.intValue());
                        }
                        c569930MGu2.LJFF = aIGroupItem;
                    }
                    C569930MGu c569930MGu3 = c569930MGu;
                    if (c569930MGu3 != null) {
                        c569930MGu3.LJIJI = t2.LJJLIIIJLJLI();
                    }
                    C0MH0 c0mh02 = this.a;
                    InterfaceC570160MHr interfaceC570160MHr2 = c0mh02.LIZ;
                    if (interfaceC570160MHr2 != null) {
                        interfaceC570160MHr2.LIZ(c0mh02, null);
                    }
                }
            });
            return;
        }
        InterfaceC570160MHr interfaceC570160MHr2 = this.LIZ;
        if (interfaceC570160MHr2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(FlowModuleTag.REFLOW_PARSE.getValue());
            sb2.append("no reflowContext");
            interfaceC570160MHr2.LIZIZ(this, StringBuilderCache.release(sb2));
        }
    }
}
