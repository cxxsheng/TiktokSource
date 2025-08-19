package X;

import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsOperateVideoContextApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793900wfp extends AbsOperateVideoContextApiHandler {
    public final String LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1793900wfp(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "OperateVideoContextApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsOperateVideoContextApiHandler
    public final void handleApi(final AbsOperateVideoContextApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        NativeComponentService nativeComponentService = (NativeComponentService) getContext().getService(NativeComponentService.class);
        Integer num = paramParser.videoPlayerId;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.videoPlayerId");
        View componentView = nativeComponentService.getComponentView(num.intValue());
        if (componentView instanceof C2230331CAy) {
            final C2230331CAy c2230331CAy = (C2230331CAy) componentView;
            BdpPool.runOnMain(new Runnable() { // from class: X.1CAi
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // java.lang.Runnable
                public final void run() {
                    int iLongValue;
                    try {
                        String str = paramParser.type;
                        switch (str.hashCode()) {
                            case -802181223:
                                if (str.equals("exitFullScreen")) {
                                    C2230331CAy c2230331CAy2 = c2230331CAy;
                                    Events$OnVideoLogicEvent.Action action = Events$OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_OPERATE_CONTEXT;
                                    C1CBH c1cbh = c2230331CAy2.a;
                                    if (c1cbh != null && c1cbh.i.e) {
                                        c1cbh.LJI(action);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                C1793900wfp c1793900wfp = this;
                                String strLIZ = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ, "generateIllegalParamExtr…                        )");
                                c1793900wfp.callbackInternalError(strLIZ);
                                break;
                            case 3443508:
                                if (str.equals("play")) {
                                    c2230331CAy.getVideoController().getClass();
                                    C2230331CAy c2230331CAy3 = c2230331CAy;
                                    Events$OnVideoLogicEvent.Action action2 = Events$OnVideoLogicEvent.Action.START_BY_OPERATE_CONTEXT;
                                    C1CBH c1cbh2 = c2230331CAy3.a;
                                    if (c1cbh2 != null) {
                                        c1cbh2.LJIJI(action2);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                C1793900wfp c1793900wfp2 = this;
                                String strLIZ2 = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ2, "generateIllegalParamExtr…                        )");
                                c1793900wfp2.callbackInternalError(strLIZ2);
                                break;
                            case 3526264:
                                if (str.equals("seek")) {
                                    Object obj = paramParser.data;
                                    if (obj instanceof Double) {
                                        iLongValue = (int) ((Number) obj).doubleValue();
                                    } else if (obj instanceof Integer) {
                                        Intrinsics.checkNotNullExpressionValue(obj, "{\n                      …                        }");
                                        iLongValue = ((Number) obj).intValue();
                                    } else {
                                        if (obj instanceof Long) {
                                            iLongValue = (int) ((Number) obj).longValue();
                                        }
                                        C1793900wfp c1793900wfp3 = this;
                                        String strLIZ3 = C0JON.LIZ("data");
                                        Intrinsics.checkNotNullExpressionValue(strLIZ3, "generateIllegalParamExtr…                        )");
                                        c1793900wfp3.callbackInternalError(strLIZ3);
                                        break;
                                    }
                                    if (iLongValue > -999) {
                                        c2230331CAy.getVideoController().getClass();
                                        C2230331CAy c2230331CAy4 = c2230331CAy;
                                        int i = iLongValue * 1000;
                                        Events$OnVideoLogicEvent.Action action3 = Events$OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT;
                                        C1CBH c1cbh3 = c2230331CAy4.a;
                                        if (c1cbh3 != null) {
                                            c1cbh3.LJIILLIIL(i, null, action3);
                                        }
                                        this.callbackOk();
                                        break;
                                    }
                                    C1793900wfp c1793900wfp32 = this;
                                    String strLIZ32 = C0JON.LIZ("data");
                                    Intrinsics.checkNotNullExpressionValue(strLIZ32, "generateIllegalParamExtr…                        )");
                                    c1793900wfp32.callbackInternalError(strLIZ32);
                                }
                                C1793900wfp c1793900wfp22 = this;
                                String strLIZ22 = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ22, "generateIllegalParamExtr…                        )");
                                c1793900wfp22.callbackInternalError(strLIZ22);
                                break;
                            case 3540994:
                                if (str.equals("stop")) {
                                    c2230331CAy.getVideoController().getClass();
                                    c2230331CAy.LIZ(Events$OnVideoLogicEvent.Action.STOP_BY_OPERATE_CONTEXT);
                                    this.callbackOk();
                                    break;
                                }
                                C1793900wfp c1793900wfp222 = this;
                                String strLIZ222 = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ222, "generateIllegalParamExtr…                        )");
                                c1793900wfp222.callbackInternalError(strLIZ222);
                                break;
                            case 106440182:
                                if (str.equals("pause")) {
                                    c2230331CAy.getVideoController().getClass();
                                    C2230331CAy c2230331CAy5 = c2230331CAy;
                                    Events$OnVideoLogicEvent.Action action4 = Events$OnVideoLogicEvent.Action.PAUSE_BY_OPERATE_CONTEXT;
                                    C1CBH c1cbh4 = c2230331CAy5.a;
                                    if (c1cbh4 != null) {
                                        c1cbh4.LJIILIIL(action4);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                C1793900wfp c1793900wfp2222 = this;
                                String strLIZ2222 = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ2222, "generateIllegalParamExtr…                        )");
                                c1793900wfp2222.callbackInternalError(strLIZ2222);
                                break;
                            case 458133450:
                                if (str.equals("requestFullScreen")) {
                                    Object obj2 = paramParser.data;
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                                    int iOptInt = ((JSONObject) obj2).optInt("zIndex", -1);
                                    Integer numValueOf = paramParser.direction;
                                    if (numValueOf == null) {
                                        numValueOf = Integer.valueOf(c2230331CAy.getVideoModel().direction);
                                    }
                                    int iIntValue = numValueOf.intValue();
                                    C2230331CAy c2230331CAy6 = c2230331CAy;
                                    Events$OnVideoLogicEvent.Action action5 = Events$OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_OPERATE_CONTEXT;
                                    C1CBH c1cbh5 = c2230331CAy6.a;
                                    if (c1cbh5 != null && !c1cbh5.i.e) {
                                        if (iOptInt > 0 && (c1cbh5 instanceof C1CBF)) {
                                            ((C1CBF) c1cbh5).getClass();
                                        }
                                        c1cbh5.LJFF(iIntValue, action5);
                                    }
                                    this.callbackOk();
                                    break;
                                }
                                C1793900wfp c1793900wfp22222 = this;
                                String strLIZ22222 = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ22222, "generateIllegalParamExtr…                        )");
                                c1793900wfp22222.callbackInternalError(strLIZ22222);
                                break;
                            default:
                                C1793900wfp c1793900wfp222222 = this;
                                String strLIZ222222 = C0JON.LIZ("type");
                                Intrinsics.checkNotNullExpressionValue(strLIZ222222, "generateIllegalParamExtr…                        )");
                                c1793900wfp222222.callbackInternalError(strLIZ222222);
                                break;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.OperateVideoContextApiHandler$handleApi$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        String str2 = this.LIZ;
                        Object[] objArr = new Object[1];
                        String message = e.getMessage();
                        String str3 = "";
                        if (message == null) {
                            message = "";
                        }
                        objArr[0] = message;
                        C0JTV.LIZJ(str2, objArr);
                        C1793900wfp c1793900wfp4 = this;
                        String message2 = e.getMessage();
                        if (message2 != null) {
                            str3 = message2;
                        }
                        c1793900wfp4.callbackUnknownError(str3);
                    }
                }
            });
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoView not found: ");
            sb.append(paramParser.videoPlayerId.intValue());
            callbackInternalError(StringBuilderCache.release(sb));
        }
    }
}
