package X;

import Y.ACListenerS554S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.sessionlist.IFlowSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.IIMBusinessSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.impl.im.FlowLocalSession;
import com.ss.android.ugc.flow.impl.view.FlowBottomSheetDeleteDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867390yaM extends BaseCellModel.ABSItemObserver {
    public final BaseCellModel LIZJ;
    public final /* synthetic */ FlowLocalSession LIZLLL;

    @Override // com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel.ABSItemObserver
    public final BaseCellModel.IClickAction createClickAction() {
        final FlowLocalSession flowLocalSession = this.LIZLLL;
        return new BaseCellModel.IClickAction() { // from class: X.0yaL
            @Override // com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel.IClickAction
            public final void onClickAction(final BaseCellModel.ClickActionModel actionModel, final int i) {
                String str;
                boolean zLIZJ;
                String str2;
                Context context;
                Intrinsics.checkNotNullParameter(actionModel, "actionModel");
                FlowLocalSession flowLocalSession2 = flowLocalSession;
                final BaseCellModel baseCellModel = this.LIZJ;
                flowLocalSession2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClickAction: ");
                sb.append(i);
                ALog.i("FlowLocalSession", StringBuilderCache.release(sb));
                final String str3 = "default";
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 19 && (context = actionModel.getContext()) != null) {
                                ACListenerS554S0100000_30 aCListenerS554S0100000_30 = new ACListenerS554S0100000_30(new ALambdaS163S1200000_36(flowLocalSession2, "default", baseCellModel, 18), 87);
                                FlowBottomSheetDeleteDialog flowBottomSheetDeleteDialog = new FlowBottomSheetDeleteDialog(context);
                                String string = context.getString(R.string.__res_0x7f1130d1);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                flowBottomSheetDeleteDialog.setTitleText(string);
                                String string2 = context.getString(R.string.__res_0x7f1130d0);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                flowBottomSheetDeleteDialog.setConfirmText(string2);
                                flowBottomSheetDeleteDialog.setClickListener(aCListenerS554S0100000_30);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(flowBottomSheetDeleteDialog);
                                return;
                            }
                            return;
                        }
                        Boolean stickTop = actionModel.getStickTop();
                        if (stickTop != null) {
                            if (!stickTop.booleanValue()) {
                                zLIZJ = true;
                                str2 = "unpin_chat";
                            } else {
                                zLIZJ = false;
                                str2 = "pin_chat";
                            }
                        } else {
                            zLIZJ = flowLocalSession2.LIZJ();
                            if (zLIZJ) {
                                str2 = "unpin_chat";
                            } else {
                                str2 = "pin_chat";
                            }
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("click_from", "chat_list");
                        bundle.putString("enter_method", "long_press");
                        bundle.putString("chat_type", "ai");
                        FlowLocalSession.LJI(str2, bundle);
                        boolean z = !zLIZJ;
                        flowLocalSession2.LJII(z);
                        baseCellModel.setTop(Boolean.valueOf(z));
                        ((IIMBusinessSessionService) flowLocalSession2.LIZJ.getValue()).updateConversation(baseCellModel, IIMBusinessSessionService.Source.FLOW);
                        return;
                    }
                    if (baseCellModel == null) {
                        return;
                    }
                    boolean z2 = !flowLocalSession2.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("flow_session_service_is_mute");
                    sb2.append(flowLocalSession2.LIZLLL());
                    sb2.append("default");
                    flowLocalSession2.LJ().storeBoolean(StringBuilderCache.release(sb2), z2);
                    baseCellModel.setMute(Boolean.valueOf(z2));
                    ((IIMBusinessSessionService) flowLocalSession2.LIZJ.getValue()).updateConversation(baseCellModel, IIMBusinessSessionService.Source.FLOW);
                    if (z2) {
                        str = "mute_chat";
                    } else {
                        str = "unmute_chat";
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("enter_method", "long_press");
                    bundle2.putString("chat_type", "ai");
                    FlowLocalSession.LJI(str, bundle2);
                    return;
                }
                Function2<? super BaseCellModel.ClickActionModel, ? super Integer, Unit> function2 = flowLocalSession2.LIZ;
                if (function2 != null) {
                    Intrinsics.checkNotNull(function2);
                    function2.invoke(actionModel, Integer.valueOf(i));
                    return;
                }
                IFlowBizService.Companion companion = IFlowBizService.Companion;
                final boolean zIsFlowPluginReady = companion.get().isFlowPluginReady();
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                companion.get().recordClickEntranceFlagIfNeed();
                IFlowBizService.DefaultImpls.doFlowInit$default(companion.get(), "FlowLocalSession#click", false, false, new Function2<IFlowPluginService, Bundle, Unit>() { // from class: com.ss.android.ugc.flow.impl.im.FlowLocalSession$onItemClick$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(IFlowPluginService iFlowPluginService, Bundle bundle3) {
                        final Bundle bundle4 = bundle3;
                        Intrinsics.checkNotNullParameter(iFlowPluginService, "<unused var>");
                        IFlowSessionService iFlowSessionService = (IFlowSessionService) ServiceManagerExt.getOrNull(IFlowSessionService.class);
                        if (iFlowSessionService != null) {
                            String str4 = str3;
                            BaseCellModel baseCellModel2 = baseCellModel;
                            BaseCellModel.ClickActionModel clickActionModel = actionModel;
                            int i2 = i;
                            final boolean z3 = zIsFlowPluginReady;
                            final long j = jElapsedRealtime;
                            iFlowSessionService.setBottomSheetDialogTheme(R.style.__res_0x7f1207b2);
                            IFlowSessionService iFlowSessionService2 = (IFlowSessionService) ServiceManagerExt.getOrNull(IFlowSessionService.class);
                            if (iFlowSessionService2 != null) {
                                iFlowSessionService2.handleClick(str4, baseCellModel2, clickActionModel, i2, true, new Function1<Bundle, Unit>() { // from class: com.ss.android.ugc.flow.impl.im.FlowLocalSession$onItemClick$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle5) {
                                        Bundle handleClick = bundle5;
                                        Intrinsics.checkNotNullParameter(handleClick, "$this$handleClick");
                                        handleClick.putBoolean("is_plugin_ready_when_click", z3);
                                        handleClick.putLong("click_douyin_entrance_timestamp", j);
                                        Bundle bundle6 = bundle4;
                                        if (bundle6 != null) {
                                            handleClick.putAll(bundle6);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 6, null);
            }
        };
    }

    public C1867390yaM(FlowLocalSession flowLocalSession, BaseCellModel cellModel) {
        Intrinsics.checkNotNullParameter(cellModel, "cellModel");
        this.LIZLLL = flowLocalSession;
        this.LIZJ = cellModel;
    }
}
