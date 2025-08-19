package Y;

import X.C066Z;
import X.C07HW;
import X.C07IZ;
import X.C1430760nE7;
import X.C1566205xx;
import X.C1637570sbg;
import X.C1646530sq8;
import X.C1790106sy;
import X.C1790306t0;
import X.C1819606xj;
import X.C1873007Fd;
import X.C1881607Il;
import X.C1957407er;
import X.C20675715oe;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C304780BqL;
import X.C312290C5w;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1409230mfO;
import X.InterfaceC1673906aE;
import X.InterfaceC18593079w;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.broadcast.toolbar.ToolbarBroadcastEffectBehavior;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.profile.monitor.DataType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.PrompterDialog;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.CommentServiceWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarOpenPlatformMiniGameBehavior;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.widget.VSShareReverseView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AConsumerS269S0200000_3 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void accept$2(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        AudienceLandscapeInteractionFragment.lambda$onActivityCreated$1(aConsumerS269S0200000_3.l0, (InterfaceC1673906aE) aConsumerS269S0200000_3.l1, (C1873007Fd) obj);
    }

    public static final void accept$6(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        ((AbsInteractionFragment) aConsumerS269S0200000_3.l0).lambda$tapHandleWithTimer$85((MotionEvent) aConsumerS269S0200000_3.l1, (Long) obj);
    }

    public static final void accept$7(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        ((AbsInteractionFragment) aConsumerS269S0200000_3.l0).lambda$interactionWidgetLoad$19((View) aConsumerS269S0200000_3.l1, (C312290C5w) obj);
    }

    public static final void accept$8(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        ((LiveToolbarMoreDialog) aConsumerS269S0200000_3.l0).lambda$renderNetworkIconWithSwitch$10((View) aConsumerS269S0200000_3.l1, (Bitmap) obj);
    }

    public static final void accept$9(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        ((LiveToolbarMoreDialog) aConsumerS269S0200000_3.l0).lambda$renderNetworkIcon$8((View) aConsumerS269S0200000_3.l1, (Bitmap) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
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
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
        }
    }

    public static final void accept$5(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        SendCommentResult sendCommentResult = (SendCommentResult) obj;
        if (sendCommentResult != null) {
            ((CommentServiceWidget) aConsumerS269S0200000_3.l0).onEvent(sendCommentResult, (IHostCommerceServiceLive) aConsumerS269S0200000_3.l1);
        }
    }

    public static final void accept$0(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS269S0200000_3.l0;
        HashMap map = (HashMap) aConsumerS269S0200000_3.l1;
        c304780BqL.getClass();
        ToastUtil.systemToast("服务异常，请手动重新开始直播", 17);
        c304780BqL.Lg(111, map);
    }

    public static final void accept$13(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        Throwable th = (Throwable) obj;
        if (((ProgressDialog) aConsumerS269S0200000_3.l0).isShowing()) {
            ((ProgressDialog) aConsumerS269S0200000_3.l0).dismiss();
        }
        ExceptionUtils.handleException((Activity) aConsumerS269S0200000_3.l1, th);
    }

    public static final void accept$1(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        InterfaceC18593079w broadcastBubbleManager;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) != null) {
            Context context = ((View) aConsumerS269S0200000_3.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CompositeDisposable compositeDisposableLIZIZ = broadcastBubbleManager.LIZIZ(context, "40", (View) aConsumerS269S0200000_3.l0);
            if (compositeDisposableLIZIZ != null) {
                ((ToolbarBroadcastEffectBehavior) aConsumerS269S0200000_3.l1).i.addAll(compositeDisposableLIZIZ);
            }
        }
    }

    public static final void accept$10(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        View view;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled() && (view = ((C1819606xj) aConsumerS269S0200000_3.l1).h) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
            View view2 = (View) aConsumerS269S0200000_3.l0;
            if (view2 != null && (view2 instanceof VSShareReverseView)) {
                ((DraweeView) view2).setImageDrawable(new BitmapDrawable(bitmap));
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new BitmapDrawable(bitmap));
            }
        }
    }

    public static final void accept$14(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        C1957407er c1957407er = (C1957407er) aConsumerS269S0200000_3.l0;
        ProfileMonitor profileMonitor = (ProfileMonitor) aConsumerS269S0200000_3.l1;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (profileMonitor != null) {
            c1957407er.getClass();
            profileMonitor.LJIIIIZZ(TimeType.RequestEnd);
            profileMonitor.LIZLLL(DataType.RequestLogId, c1430760nE7.logId);
            profileMonitor.LIZLLL(DataType.RequestSuccess, Boolean.TRUE);
        }
        if (c1957407er.getViewInterface() != null) {
            c1957407er.getViewInterface().onUserQuerySuccess((IBaseUser) c1430760nE7.data, ((UserExtra) c1430760nE7.extra).isAnonymousIsSilence());
        }
    }

    public static final void accept$11(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        InterfaceC18593079w broadcastBubbleManager;
        InterfaceC18593079w broadcastBubbleManager2;
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            InterfaceC1409230mfO interfaceC1409230mfO = (InterfaceC1409230mfO) ScopeManager.LJFF(companion, InterfaceC1409230mfO.class);
            if (interfaceC1409230mfO != null && (broadcastBubbleManager2 = interfaceC1409230mfO.getBroadcastBubbleManager()) != null) {
                broadcastBubbleManager2.LIZIZ(((ToolbarOpenPlatformMiniGameBehavior) aConsumerS269S0200000_3.l0).a, GeckoXAdapter.DEFAULT_BUCKET_ID, (View) aConsumerS269S0200000_3.l1);
                return;
            }
            return;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService == null || (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) == null) {
            return;
        }
        broadcastBubbleManager.LIZIZ(((ToolbarOpenPlatformMiniGameBehavior) aConsumerS269S0200000_3.l0).a, GeckoXAdapter.DEFAULT_BUCKET_ID, (View) aConsumerS269S0200000_3.l1);
    }

    public static final void accept$15(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        C1957407er c1957407er = (C1957407er) aConsumerS269S0200000_3.l0;
        ProfileMonitor profileMonitor = (ProfileMonitor) aConsumerS269S0200000_3.l1;
        Throwable th = (Throwable) obj;
        if (profileMonitor != null) {
            c1957407er.getClass();
            profileMonitor.LJIIIIZZ(TimeType.RequestEnd);
            profileMonitor.LIZLLL(DataType.RequestSuccess, Boolean.FALSE);
            if (th instanceof CustomApiServerException) {
                CustomApiServerException customApiServerException = (CustomApiServerException) th;
                profileMonitor.LIZLLL(DataType.RequestLogId, customApiServerException.getXTtLogId());
                profileMonitor.LIZLLL(DataType.ErrorCode, Integer.valueOf(customApiServerException.getErrorCode()));
            }
        }
        if (c1957407er.getViewInterface() != null) {
            c1957407er.getViewInterface().onUserQueryFailed(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$12(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7 == null) {
            ALogger.e("MoreMixSharePanel", "response is null");
            return;
        }
        if (c1430760nE7.statusCode == 0) {
            T t2 = c1430760nE7.data;
            if (t2 == 0) {
                ALogger.e("MoreMixSharePanel", "ShopGuideID Error: response.data == null，获取导购信息失败! ");
                return;
            }
            if (((C1790106sy) t2).LIZIZ() != null && C1790306t0.LIZ.getValue().booleanValue()) {
                ((HashMap) aConsumerS269S0200000_3.l0).putAll(((C1790106sy) c1430760nE7.data).LIZIZ());
            }
            if (((C1790106sy) c1430760nE7.data).LIZ() != null && ((C1790106sy) c1430760nE7.data).LIZ().booleanValue() && !StringUtils.isEmpty(((C1790106sy) c1430760nE7.data).LIZJ()) && !StringUtils.isEmpty(((C1790106sy) c1430760nE7.data).LIZLLL())) {
                ((C20675715oe) aConsumerS269S0200000_3.l1).LJIILJJIL = ((C1790106sy) c1430760nE7.data).LIZJ();
                ((C20675715oe) aConsumerS269S0200000_3.l1).LIZIZ().putString("shop_guide_id", ((C1790106sy) c1430760nE7.data).LIZLLL());
            } else {
                ALogger.e("MoreMixSharePanel", "ShopGuideID Error: 导购信息 == null! ");
            }
            C1646530sq8 c1646530sq8 = C1646530sq8.LIZ;
            if (!c1646530sq8.getValue().LJIILL() && !c1646530sq8.getValue().LJIILJJIL()) {
                return;
            }
            ((C20675715oe) aConsumerS269S0200000_3.l1).LJLILLLLZI = true;
            return;
        }
        ALogger.e("MoreMixSharePanel", "ShopGuideID Error: response.statusCode != 0! ");
    }

    public static final void accept$3(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        IBaseUser iBaseUser;
        boolean z;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7 != null && (iBaseUser = (IBaseUser) c1430760nE7.data) != null) {
            boolean zAreEqual = Intrinsics.areEqual(((C07HW) aConsumerS269S0200000_3.l0).al1().getValue(), (C1881607Il) aConsumerS269S0200000_3.l1);
            if (iBaseUser.getUserAttr() != null) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attr resp, ");
            sb.append(zAreEqual);
            sb.append(", cleared: ");
            sb.append(((C07HW) aConsumerS269S0200000_3.l0).isCleared());
            sb.append(", att: ");
            sb.append(z);
            ALogger.d("LiveRoomPermission", StringBuilderCache.release(sb));
            if (z && !((C07HW) aConsumerS269S0200000_3.l0).isCleared() && zAreEqual) {
                InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtBl1 = ((C07HW) aConsumerS269S0200000_3.l0).bl1();
                LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                interfaceC1162204ZtBl1.setValue(LiveRoomPermission.Companion.LIZIZ(-1, iBaseUser.getUserAttr().getAdminPrivileges()));
                ((C1881607Il) aConsumerS269S0200000_3.l1).LJI = iBaseUser.getUserAttr().getAdminPrivileges();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$4(AConsumerS269S0200000_3 aConsumerS269S0200000_3, Object obj) {
        C07IZ c07iz;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7 != null && (c07iz = (C07IZ) c1430760nE7.data) != null) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C066Z c066z = PrompterDataContext.f;
            User user = (User) aConsumerS269S0200000_3.l0;
            c066z.getClass();
            Map<String, String> mapLIZIZ = C066Z.LIZIZ(user);
            mapLIZIZ.put("prompt", c07iz.LIZ());
            iLiveLoggerLIZLLL.sendLogAsync("livesdk_prompter_send_message_success", mapLIZIZ, Room.class, C274780Aj3.class);
            ((PrompterDialog) aConsumerS269S0200000_3.l1).prompts.add(c07iz);
            PrompterDialog prompterDialog = (PrompterDialog) aConsumerS269S0200000_3.l1;
            prompterDialog.updateList(prompterDialog.prompts, c1430760nE7.extra.now);
            PrompterDialog prompterDialog2 = (PrompterDialog) aConsumerS269S0200000_3.l1;
            Disposable disposable = prompterDialog2.delayFetchDisposable;
            if (disposable != null) {
                prompterDialog2.disposables.remove(disposable);
                disposable.dispose();
            }
            PrompterDialog prompterDialog3 = (PrompterDialog) aConsumerS269S0200000_3.l1;
            Observable<Long> observableTimer = Observable.timer(c07iz.LIZJ(), TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3((PrompterDialog) aConsumerS269S0200000_3.l1, 414), 213));
            if (disposableSubscribe != null) {
                ((PrompterDialog) aConsumerS269S0200000_3.l1).disposables.add(disposableSubscribe);
            } else {
                disposableSubscribe = null;
            }
            prompterDialog3.delayFetchDisposable = disposableSubscribe;
            return;
        }
        ALogger.e("PromptDialog", "post prompt resp get null");
    }

    public AConsumerS269S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
