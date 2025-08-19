package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS189S0000000_32;
import Y.AConsumerS48S0400000_32;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.profit.privilege.model.danmu.PrivilegeBarrageResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.SendPrivilegeBarrageException;
import com.bytedance.android.live.profit.vip.IEmoji;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.ImageRelatedInfo;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.event.SendAudioEvent;
import com.bytedance.android.livesdk.event.SendBarrageEvent;
import com.bytedance.android.livesdk.event.SendOGCFixedEmojiEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.comment.data.InputDraftType;
import com.bytedance.android.livesdk.interactivity.api.comment.data.InputPanelComponentSyncData;
import com.bytedance.android.livesdk.interactivity.api.comment.data.PanelComponentItem;
import com.bytedance.android.livesdk.interactivity.api.comment.event.DefaultLandingPanel;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.comment.event.QuickCommentTypeEnum;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentEntry;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentScene;
import com.bytedance.android.livesdk.interactivity.api.expression.MentionSpan;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.comment.audio.LiveAudioResendDialog;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.LiveInputDialogV3;
import com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator;
import com.bytedance.android.livesdk.interactivity.model.INPUT_PARAM_KEY;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoomAuthStatus;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.performance.HwLayerOptHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeDanmakuSend, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* renamed from: X.0qzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class ViewOnClickListenerC1575330qzI extends MiddlewareRoomRecyclableWidget implements InterfaceC1576300r0r, View.OnClickListener, Observer<KVData>, InterfaceC1526405rX, InterfaceC1668106Yi, InterfaceC1576000r0N, InterfaceC1576200r0h {
    public static final int T1 = C1621630sBy.LIZJ(200.0f);
    public static final int V1 = C1621630sBy.LIZJ(128.0f);
    public static final int b2 = C1621630sBy.LIZJ(100.0f);
    public LiveInputDialogV3 A;
    public final C1575460qzV B;
    public String C;
    public final C1575600qzj C1;
    public String D;
    public String E;
    public String F;
    public Boolean G;
    public C1575430qzS H;
    public final boolean H0;
    public final C1575630qzm H1;
    public final CompositeDisposable I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3442J;
    public CommentWidgetAnimator K;
    public ViewTreeObserverOnGlobalLayoutListenerC1575540qzd L;
    public final boolean L0;
    public final C1575590qzi L1;
    public ViewOnLayoutChangeListenerC1575720qzv M;
    public final HashMap<Integer, PanelComponentItem> N;

    /* renamed from: O, reason: collision with root package name */
    public String f3443O;
    public String P;
    public final Set<InterfaceC1575470qzW> P0;
    public C1575390qzO P1;
    public boolean Q;
    public Long R;
    public InterfaceC1575560qzf S;
    public ViewTreeObserverOnGlobalLayoutListenerC1575550qze T;
    public boolean U;
    public C1763106oc V;
    public final Set<InterfaceC1575940r0H> V0;
    public WeakReference<ViewTreeObserver> W;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f3444X;

    /* renamed from: Y, reason: collision with root package name */
    public C1577650r32 f3445Y;
    public final boolean Z;
    public TextView a;
    public View b;
    public final C1576070r0U b1;
    public View c;
    public View d;
    public RedDotView e;
    public View f;
    public HSImageView g;
    public boolean g1;
    public HSImageView h;
    public FrameLayout i;
    public ViewGroup j;
    public Boolean k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f3446m;
    public LottieAnimationView n;
    public View o;
    public boolean p;
    public boolean p1;
    public IRoom q;
    public Activity r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f3447t;
    public boolean u;
    public final C1575350qzK u1;
    public boolean v;
    public final RunnableC1575400qzP v1;
    public boolean w;
    public C1576430r14 x;
    public final RunnableC1763006ob x1;
    public int y;
    public C1575610qzk y1;
    public int z;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return "a100.a100.a166";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 54;
    }

    public final void Yh() {
        this.C = null;
        this.H = null;
        this.D = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final boolean isRecyclableOnRotation() {
        return !LandscapeNewStyleUtils.LIZIZ();
    }

    public static boolean Ih() {
        return C07NY.LIZ.getValue().booleanValue();
    }

    @Override // X.InterfaceC1576200r0h
    public final int z1() {
        View view = this.f;
        if (view == null) {
            return 0;
        }
        return view.getWidth() - b2;
    }

    public boolean Hh() {
        LIVE_LANDSCAPE_OPT_CONFIG live_landscape_opt_config = LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE;
        if (!live_landscape_opt_config.getValue().LIZJ() && !live_landscape_opt_config.getValue().LIZLLL()) {
            return false;
        }
        return true;
    }

    public final void Uh() {
        Iterator it = ((HashSet) this.P0).iterator();
        while (it.hasNext()) {
            ((InterfaceC1575470qzW) it.next()).destroy();
        }
        ((HashSet) this.P0).clear();
    }

    @Override // X.InterfaceC1526405rX
    public final void dismissInputDialog() {
        if (this.A != null && isViewValid()) {
            this.A.dismissInputDialog();
            this.dataCenter.lambda$put$1("data_pre_show_keyboard", Boolean.FALSE);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        if (!LandscapeNewStyleUtils.LIZIZ()) {
            return R.layout.__res_0x7f0d421b;
        }
        boolean zIsPortrait = isPortrait();
        this.w = zIsPortrait;
        if (zIsPortrait) {
            return R.layout.__res_0x7f0d421b;
        }
        return R.layout.__res_0x7f0d421c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_comment", "CommentWidget onPause");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_comment", "CommentWidget onResume");
    }

    public final void Ah() {
        TextView textView;
        if (TextUtils.isEmpty(this.f3443O) && (textView = this.a) != null) {
            this.f3443O = wh(textView.getMeasuredWidth(), this.a.getPaint(), true);
        }
        LiveAccessibilityHelper.LIZLLL(this.a, new AccessibilityDelegateCompat() { // from class: X.0r9Z
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                DataCenter dataCenter = this.a.dataCenter;
                if (dataCenter != null && ((Boolean) dataCenter.get("data_is_scroll", (String) Boolean.FALSE)).booleanValue()) {
                    accessibilityNodeInfoCompat.setContentDescription(null);
                } else {
                    accessibilityNodeInfoCompat.setContentDescription(this.a.f3443O);
                    accessibilityNodeInfoCompat.setClassName(EditText.class.getName());
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                DataCenter dataCenter;
                if (i == 64 && (dataCenter = this.a.dataCenter) != null && ((Boolean) dataCenter.get("data_is_scroll", (String) Boolean.FALSE)).booleanValue()) {
                    return true;
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
    }

    public final boolean Fh() {
        IRoom iRoom;
        if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LIZIZ() && (iRoom = this.q) != null && !iRoom.isMergeVSRoom() && !this.q.isMediaRoom()) {
            return true;
        }
        return false;
    }

    public Boolean Kg() {
        PluginProperty<C1675306aS> pluginProperty = InterfaceC1584170rDY.LJIILLIIL;
        C1675306aS c1675306aSLIZ = pluginProperty.LIZ();
        if (c1675306aSLIZ == null) {
            return Boolean.FALSE;
        }
        if (c1675306aSLIZ.LIZ) {
            return Boolean.FALSE;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = c1675306aSLIZ.LIZIZ;
        if (j > 0 && jCurrentTimeMillis - j < 2592000000L) {
            c1675306aSLIZ.LIZIZ = jCurrentTimeMillis;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, c1675306aSLIZ);
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public void Th() {
        final ViewGroup.LayoutParams layoutParams = this.contentView.getLayoutParams();
        if (!this.w) {
            layoutParams.width = xh();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentView, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.contentView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0qzQ
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewGroup viewGroup;
                    int width = this.b.contentView.getWidth();
                    ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = this.b;
                    if (viewOnClickListenerC1575330qzI.w) {
                        int i = ViewOnClickListenerC1575330qzI.V1;
                        if (width > i) {
                            layoutParams.width = i;
                        }
                    } else {
                        if (viewOnClickListenerC1575330qzI.z > 0 && (viewGroup = viewOnClickListenerC1575330qzI.containerView) != null && viewGroup.getVisibility() != 0) {
                            layoutParams.width = this.b.z;
                        } else if (width > this.b.xh()) {
                            layoutParams.width = this.b.xh();
                        }
                        ViewGroup.LayoutParams layoutParams2 = layoutParams;
                        if (layoutParams2.width <= 0) {
                            layoutParams2.width = this.b.xh();
                        }
                        this.b.z = layoutParams.width;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b.contentView, layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.contentView.getViewTreeObserver(), this);
                }
            });
        } else {
            layoutParams.width = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentView, layoutParams);
        }
    }

    public final void ci() {
        this.contentView.setAlpha(0.34f);
        li();
        String string = this.r.getString(R.string.__res_0x7f119233);
        IRoom iRoom = this.q;
        if (iRoom != null && !C1575510qza.LIZ(iRoom)) {
            string = C1575510qza.LIZJ(this.q);
        }
        C1673506aA.LIZJ().LJIIJ(ToolbarButton.COMMENT, string);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_comment_disable", new C1575820r05());
        }
    }

    public final void ei() {
        this.contentView.setAlpha(1.0f);
        li();
        C1673506aA.LIZJ().LJII(ToolbarButton.COMMENT);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_comment_disable", new C1575820r05(0));
        }
    }

    public final boolean isPortrait() {
        if (new SettingKey<Boolean>() { // from class: X.082R
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return C079C.LIZJ(this.dataCenter, true);
        }
        return ((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
    }

    public final void li() {
        if (this.a != null && this.B != null) {
            String strWh = wh(r1.getMeasuredWidth(), this.a.getPaint(), true);
            this.f3443O = strWh;
            this.a.setText(strWh);
            qi();
            this.B.LJ = wh(this.a.getMeasuredWidth(), this.a.getPaint(), false);
            Ah();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C442650HHg.LIZ()).getAbsolutePath());
        sb.append("/audio/");
        FileUtils.removeDir(new File(StringBuilderCache.release(sb)));
    }

    public final void qi() {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C1621630sBy.LJ(R.color.__res_0x7f061da5);
        if (this.w) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = C1621630sBy.LJ(R.color.__res_0x7f061da5);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF");
            CommentWidgetAnimator commentWidgetAnimator = this.K;
            if (commentWidgetAnimator != null && commentWidgetAnimator.LJIIIZ && Fh()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = C1621630sBy.LJ(R.color.__res_0x7f061da2);
            }
        }
        this.a.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final void si() {
        CommentWidgetAnimator commentWidgetAnimator = this.K;
        if (commentWidgetAnimator != null && commentWidgetAnimator.LJIIIZ) {
            if (Fh()) {
                LJ(C1575880r0B.LIZIZ, false);
                this.g.setImageResource(R.drawable.__res_0x7f086687);
                return;
            } else {
                LJ(C1575880r0B.LIZIZ, true);
                return;
            }
        }
        this.g.setImageResource(R.drawable.__res_0x7f086686);
        LJ(C1575880r0B.LIZIZ, false);
    }

    public CommentWidgetAnimator vh() {
        if (Hh() && this.d != null) {
            CommentWidgetAnimator commentWidgetAnimator = new CommentWidgetAnimator(this.b, this.d, this.a, this.n, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), Fh());
            commentWidgetAnimator.LJIIJ = "vs_danmaku/vs_danmaku_close.json";
            commentWidgetAnimator.LJIIJJI = "vs_danmaku/vs_danmaku_open.json";
            return commentWidgetAnimator;
        }
        return new CommentWidgetAnimator(this.b, this.o, this.a, this.n, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"), false);
    }

    public int xh() {
        int i = T1;
        View view = this.d;
        if (view != null && view.getVisibility() == 0) {
            int iLIZJ = C1621630sBy.LIZJ(250.0f);
            if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LIZLLL()) {
                return C1621630sBy.LIZJ(268.0f);
            }
            return iLIZJ;
        }
        return i;
    }

    public final InterfaceC1575530qzc zh() {
        if (C1674706aM.LIZ(this.dataCenter, this.dataContext) == null) {
            return null;
        }
        if (C1674706aM.LIZ(this.dataCenter, this.dataContext).Dr() == null) {
            return null;
        }
        return C1674706aM.LIZ(this.dataCenter, this.dataContext).Dr().getValue();
    }

    public final void Dh() {
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        ALogger.i("CommentWidget", "start initCommentEditView");
        IRoom iRoom = this.q;
        if (iRoom != null && !iRoom.isMergeVSRoom()) {
            Lg(Boolean.FALSE);
            return;
        }
        if (!C1575510qza.LIZIZ(this.q, true)) {
            Lg(Boolean.FALSE);
            ALogger.i("CommentWidget", "skip handle onOGCFixedChatSyncDataChange cuz Chat disable");
            return;
        }
        IRoom iRoom2 = this.q;
        if (iRoom2 != null && (roomAuthStatus2 = iRoom2.getRoomAuthStatus()) != null && !C1575520qzb.LIZIZ(roomAuthStatus2)) {
            Lg(Boolean.FALSE);
            ALogger.i("CommentWidget", "skip handle onOGCFixedChatSyncDataChange cuz FixedChat disable");
            return;
        }
        IRoom iRoom3 = this.q;
        if (iRoom3 != null && (roomAuthStatus = iRoom3.getRoomAuthStatus()) != null && C1575520qzb.LIZIZ(roomAuthStatus)) {
            Lg(Boolean.TRUE);
            TextView textView = this.f3446m;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119712));
            }
            Nh();
        }
    }

    public final boolean hi() {
        boolean z;
        IRoomAuthStatus roomAuthStatus;
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus;
        IRoom iRoom;
        if (!isScreenPortrait() && (iRoom = this.q) != null && iRoom.isMergeVSRoom()) {
            return false;
        }
        if (!this.p && C07NY.LIZ.getValue().booleanValue()) {
            return false;
        }
        boolean z2 = C1575420qzR.LIZ;
        if (C1575420qzR.LIZ(this.q, this.w) && C1575420qzR.LIZJ.LIZJ() && C1575420qzR.LJ <= C1575420qzR.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        IRoom iRoom2 = this.q;
        if (iRoom2 == null || (roomAuthStatus = iRoom2.getRoomAuthStatus()) == null || (iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) roomAuthStatus.castToOrNull(ICommunityRoomAuthStatus.class)) == null || iCommunityRoomAuthStatus.getEnableEmojiExpose() == 2 || !new SettingKey<Boolean>() { // from class: X.0qzz
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || this.p || z) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0qzP] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0qzj] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0qzm] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0qzi] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0qzg] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0qzl] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0qzh] */
    public ViewOnClickListenerC1575330qzI() {
        Boolean bool = Boolean.FALSE;
        this.k = bool;
        this.l = bool;
        this.v = true;
        this.y = 0;
        this.z = 0;
        this.A = null;
        this.B = new C1575460qzV();
        this.F = null;
        this.G = bool;
        this.I = new CompositeDisposable();
        this.f3442J = false;
        this.L = null;
        this.M = null;
        this.N = new HashMap<>();
        this.f3443O = "";
        this.P = null;
        this.Q = false;
        this.R = 0L;
        this.f3444X = C1578250r40.LIZ.LJI;
        this.Z = new SettingKey<Boolean>() { // from class: X.080V
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue();
        this.H0 = new SettingKey<Boolean>() { // from class: X.0805
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue();
        this.L0 = C1414470mnq.LIZ.getValue().booleanValue();
        this.P0 = new HashSet();
        this.V0 = new HashSet();
        this.b1 = new C1576070r0U();
        this.g1 = false;
        this.p1 = false;
        this.u1 = new C1575350qzK(this);
        this.v1 = new Runnable() { // from class: X.0qzP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView;
                boolean z;
                if (this.a.isViewValid() && (textView = this.a.a) != null) {
                    float measuredWidth = textView.getMeasuredWidth();
                    TextPaint paint = this.a.a.getPaint();
                    if (measuredWidth > 0.0f && paint != null && paint.measureText(this.a.f3443O) > measuredWidth) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LJ(C1575900r0D.LIZIZ, z);
                }
            }
        };
        this.x1 = new RunnableC1763006ob(this);
        final ?? r1 = new InterfaceC1579420r5t<AbstractC1575640qzn>() { // from class: X.0qzg
            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool2, Object obj) {
                UIUtils.setViewVisibility(this.LIZ.g, 8);
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool2, Object obj) {
                if (this.LIZ.hi()) {
                    UIUtils.setViewVisibility(this.LIZ.g, 0);
                }
            }
        };
        this.C1 = new AbstractC1579410r5s<AbstractC1575640qzn>(r1) { // from class: X.0qzj
            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1575640qzn> LIZJ() {
                return new HashSet();
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1575640qzn> LIZIZ() {
                HashSet hashSet = new HashSet();
                hashSet.add(C1575860r09.LIZIZ);
                hashSet.add(C1575900r0D.LIZIZ);
                hashSet.add(C1575800r03.LIZIZ);
                hashSet.add(C1575890r0C.LIZIZ);
                hashSet.add(C1575880r0B.LIZIZ);
                return hashSet;
            }
        };
        final ?? r12 = new InterfaceC1579420r5t<AbstractC1575670qzq>() { // from class: X.0qzl
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool2, Object obj) {
                UIUtils.setViewVisibility(this.LIZ.h, 0);
                LJ(C1575800r03.LIZIZ, true);
                C1577650r32 c1577650r32 = this.LIZ.f3445Y;
                if (c1577650r32 != null) {
                    c1577650r32.d = true;
                }
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool2, Object obj) {
                UIUtils.setViewVisibility(this.LIZ.h, 8);
                LJ(C1575800r03.LIZIZ, false);
                C1577650r32 c1577650r32 = this.LIZ.f3445Y;
                if (c1577650r32 != null) {
                    c1577650r32.d = false;
                    C1438100nPx c1438100nPx = c1577650r32.f;
                    if (c1438100nPx != null) {
                        c1438100nPx.LIZLLL();
                    }
                }
            }
        };
        this.H1 = new AbstractC1579410r5s<AbstractC1575670qzq>(r12) { // from class: X.0qzm
            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1575670qzq> LIZIZ() {
                HashSet hashSet = new HashSet();
                hashSet.add(C1575790r02.LIZIZ);
                hashSet.add(C1575850r08.LIZIZ);
                return hashSet;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1575670qzq> LIZJ() {
                HashSet hashSet = new HashSet();
                hashSet.add(C1575870r0A.LIZIZ);
                return hashSet;
            }
        };
        final ?? r13 = new InterfaceC1579420r5t<AbstractC1575920r0F>() { // from class: X.0qzh
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool2, Object obj) {
                UIUtils.setViewVisibility(this.LIZ.j, 0);
                LJ(C1575860r09.LIZIZ, true);
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool2, Object obj) {
                UIUtils.setViewVisibility(this.LIZ.j, 8);
                LJ(C1575860r09.LIZIZ, false);
            }
        };
        this.L1 = new AbstractC1579410r5s<AbstractC1575920r0F>(r13) { // from class: X.0qzi
            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1575920r0F> LIZIZ() {
                HashSet hashSet = new HashSet();
                hashSet.add(new AbstractC1575920r0F() { // from class: X.0r0E
                    public static final String LIZJ = "ChatChannelEvent";

                    @Override // X.AbstractC1579430r5u
                    public final String LIZIZ() {
                        return LIZJ;
                    }
                });
                return hashSet;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1575920r0F> LIZJ() {
                HashSet hashSet = new HashSet();
                hashSet.add(C1575930r0G.LIZIZ);
                return hashSet;
            }
        };
        this.P1 = null;
    }

    @Override // X.InterfaceC1576300r0r
    public final void Lc() {
        IRoom iRoom = this.q;
        if (iRoom != null && iRoom.getRoomAuthStatus() != null) {
            if (isScreenPortrait()) {
                if (this.q.getRoomAuthStatus().isEnableChat()) {
                    ei();
                } else {
                    ci();
                }
            } else {
                C1576370r0y.LIZ("comment can not show due to room auth");
                int i = 0;
                if (!isScreenPortrait()) {
                    this.contentView.setAlpha(1.0f);
                    li();
                    View view = this.contentView;
                    if (!this.q.getRoomAuthStatus().isEnableChat() || !this.q.getRoomAuthStatus().isEnableLandscapeChat()) {
                        i = 8;
                    }
                    UIUtils.setViewVisibility(view, i);
                } else {
                    View view2 = this.contentView;
                    if (!this.q.getRoomAuthStatus().isEnableChat()) {
                        i = 8;
                    }
                    UIUtils.setViewVisibility(view2, i);
                }
            }
            this.dataCenter.lambda$put$1("data_room_comment_status", Boolean.valueOf(this.q.getRoomAuthStatus().isEnableChat()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Nh() {
        /*
            r6 = this;
            X.0qzc r5 = r6.zh()
            X.0sLS r1 = r6.getRoomContext()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.dataCenter
            X.0rCJ r1 = X.C1674706aM.LIZ(r0, r1)
            r0 = 0
            if (r1 == 0) goto Lf0
            X.06ep r1 = r1.QF0()
            if (r1 == 0) goto Lf0
            java.lang.Object r1 = r1.getValue()
            X.0r5n r1 = (X.InterfaceC1579360r5n) r1
            if (r1 == 0) goto Lf0
            X.04Zt r1 = r1.getState()
            if (r1 == 0) goto Lf0
            java.lang.Object r1 = r1.getValue()
        L29:
            r3 = 1
            if (r1 == 0) goto Lee
            X.0sLS r2 = r6.getRoomContext()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r6.dataCenter
            X.0rCJ r1 = X.C1674706aM.LIZ(r1, r2)
            if (r1 == 0) goto Leb
            X.06ep r1 = r1.QF0()
            if (r1 == 0) goto Leb
            java.lang.Object r1 = r1.getValue()
            X.0r5n r1 = (X.InterfaceC1579360r5n) r1
            if (r1 == 0) goto Leb
            X.04Zt r1 = r1.getState()
            if (r1 == 0) goto Leb
            java.lang.Object r1 = r1.getValue()
            X.0r55 r1 = (X.C1578920r55) r1
        L52:
            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r2 = r1.LIZ
            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType.PublicScreen
            if (r2 == r1) goto Lee
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "onOGCFixedChatSyncDataChange, current pageType = "
            r4.append(r1)
            X.0sLS r2 = r6.getRoomContext()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r6.dataCenter
            X.0rCJ r1 = X.C1674706aM.LIZ(r1, r2)
            if (r1 == 0) goto L87
            X.06ep r1 = r1.QF0()
            if (r1 == 0) goto L87
            java.lang.Object r1 = r1.getValue()
            X.0r5n r1 = (X.InterfaceC1579360r5n) r1
            if (r1 == 0) goto L87
            X.04Zt r1 = r1.getState()
            if (r1 == 0) goto L87
            java.lang.Object r0 = r1.getValue()
            X.0r55 r0 = (X.C1578920r55) r0
        L87:
            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType r0 = r0.LIZ
            r4.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r0 = "CommentWidget"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.Lg(r0)
            r2 = 0
        L9b:
            if (r5 == 0) goto Lea
            boolean r0 = r5.kx0()
            if (r0 == 0) goto Lea
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r0 = r5.jX()
            T r0 = r0.c
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            X.0r0b r0 = X.InterfaceC1576150r0c.LIZ
            r0.getClass()
            r0 = 3
            if (r1 != r0) goto Lea
            if (r2 == 0) goto Lea
            android.widget.TextView r0 = r6.f3446m
            if (r0 == 0) goto Lea
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1 = 22
        Lc4:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.q
            com.bytedance.android.live.api.IImageModel r0 = com.bytedance.android.livesdk.skin.SkinHelper.getChangeSkinImageModel(r0, r1, r3)
            if (r0 == 0) goto Lcf
            r2.add(r0)
        Lcf:
            int r1 = r1 + 1
            r0 = 25
            if (r1 <= r0) goto Lc4
            com.bytedance.android.livesdk.skin.SkinPreloader.loadImg(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.Lg(r0)
            android.widget.TextView r1 = r6.f3446m
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r0 = r5.ma1()
            T r0 = r0.c
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
        Lea:
            return
        Leb:
            r1 = r0
            goto L52
        Lee:
            r2 = 1
            goto L9b
        Lf0:
            r1 = r0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.Nh():void");
    }

    public final void Sh() {
        ManyAnimator.Controller controller;
        int i;
        CommentWidgetAnimator commentWidgetAnimator = this.K;
        ManyAnimator.Controller controller2 = commentWidgetAnimator.LJFF;
        boolean z = true;
        boolean z2 = false;
        if ((controller2 == null || !controller2.LIZIZ()) && ((controller = commentWidgetAnimator.LJI) == null || !controller.LIZIZ())) {
            boolean z3 = !commentWidgetAnimator.LJIIIZ;
            commentWidgetAnimator.LJIIIZ = z3;
            commentWidgetAnimator.LIZJ(z3, true);
            RxBus.LIZJ().LIZ(new C1722006hz(commentWidgetAnimator.LJIIIZ, 0, "comment_animator"));
            PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJI;
            Boolean boolValueOf = Boolean.valueOf(commentWidgetAnimator.LJIIIZ);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            commentWidgetAnimator.LIZIZ(commentWidgetAnimator.LJIIIZ);
        }
        if (hi()) {
            si();
        }
        if (!Hh() || (this.K.LJIIIZ && !Fh())) {
            z = false;
        }
        View view = this.d;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        CommentWidgetAnimator commentWidgetAnimator2 = this.K;
        if (commentWidgetAnimator2 != null) {
            z2 = commentWidgetAnimator2.LJIIIZ;
        }
        oi(z2);
        if (Fh()) {
            li();
        }
    }

    public final void Wh() {
        String str;
        HashMap map = new HashMap();
        map.put("request_page", this.C);
        C1575430qzS c1575430qzS = this.H;
        if (c1575430qzS != null) {
            if (c1575430qzS.LIZJ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_anchor", str);
            map.put("to_user_id", String.valueOf(this.H.LIZLLL));
            long j = this.H.LJFF;
            if (j > 0) {
                map.put("from_comment_id", String.valueOf(j));
            }
            if (!((HashMap) this.H.LJI).isEmpty()) {
                map.putAll(this.H.LJI);
            }
        }
        String str2 = this.D;
        if (str2 != null && str2.equals("barrage")) {
            map.put("comment_carnival_trigger_type", this.C);
        }
        if (ServiceManager.getService(IInteractivityInjectService.class) != null) {
            ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).appendCastSDKLogCommonParams(map);
        }
        if (this.p) {
            map.put("user_type", "anchor");
        } else if (ServiceManager.getService(IMiddlewareUserService.class) != null && ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getUserUserAttr() != null && ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getUserUserAttr().isAdmin()) {
            map.put("user_type", "admin");
        }
        IRoom iRoom = this.q;
        if (iRoom != null) {
            map.put("audience_type", iRoom.getAudienceType());
        }
        String str3 = this.B.LJ;
        if (str3 != null) {
            map.put("default_text", str3);
        }
        MiddlewareLiveLogger.inst().sendLog("comment_pannel_show", map, new C274780Aj3(), IRoom.class);
    }

    public void gi() {
        boolean z;
        CommentWidgetAnimator commentWidgetAnimator;
        CommentWidgetAnimator commentWidgetAnimator2;
        boolean z2 = this.w;
        int i = R.drawable.__res_0x7f0861a3;
        if (z2) {
            View view = this.b;
            if (view != null) {
                if (!Ih()) {
                    i = R.drawable.__res_0x7f0861a8;
                }
                view.setBackground(C1621630sBy.LJIIJJI(i));
            }
            qi();
        } else {
            View view2 = this.b;
            if (view2 != null) {
                if (!Ih()) {
                    i = R.drawable.__res_0x7f0861a4;
                }
                view2.setBackground(C1621630sBy.LJIIJJI(i));
            }
            this.a.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
            qi();
        }
        if (!this.w) {
            IRoom iRoom = this.q;
            if (iRoom != null && iRoom.isMergeVSRoom()) {
                z = true;
            } else {
                z = false;
            }
            View view3 = this.b;
            if (view3 != null) {
                if (this.q != null) {
                    view3.setBackground(new C04DL());
                } else {
                    view3.setBackgroundResource(R.drawable.__res_0x7f0861a6);
                }
            }
            if (LandscapeNewStyleUtils.LIZIZ() && (commentWidgetAnimator2 = this.K) != null) {
                oi(commentWidgetAnimator2.LJIIIZ);
            }
            if (z && (commentWidgetAnimator = this.K) != null) {
                commentWidgetAnimator.LIZ();
                if (!this.K.LJIIIZ) {
                    this.b.setBackgroundResource(R.drawable.__res_0x7f0861a5);
                }
                if (SkinHelper.shouldChangeLandscapeSkin(this.q, 10)) {
                    ALogger.d("CommentWidget", "room start set landNinePatch bg");
                    if (!this.K.LJIIIZ) {
                        SkinHelper.renderNinePatch2View(10, this.q, this.b, false);
                    }
                    LiveImageUtils.LJIJJ(SkinHelper.getChangeSkinImageModel(this.q, 10, false), new InterfaceC1606790ro2() { // from class: X.0rD9
                        @Override // X.InterfaceC1606790ro2
                        public final void onFail(Exception exc) {
                            ALogger.e("CommentWidget", "room set CommentWidgetAnimator ninePatch drawable failed", exc);
                        }

                        @Override // X.InterfaceC1606790ro2
                        public final void LIZ(Bitmap bitmap) {
                            float f;
                            Matrix matrix = new Matrix();
                            if (C1621630sBy.LJIJI() != null) {
                                f = C1621630sBy.LJIJI().getDisplayMetrics().density / 3.0f;
                            } else {
                                f = 1.0f;
                            }
                            matrix.postScale(f, f);
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            if (bitmap.getNinePatchChunk() != null && this.LIZ.K != null) {
                                byte[] bArrLJFF = LiveImageUtils.LJFF(bitmap.getNinePatchChunk(), f, false, false);
                                Rect rectLJIIIIZZ = LiveImageUtils.LJIIIIZZ(bArrLJFF);
                                CommentWidgetAnimator commentWidgetAnimator3 = this.LIZ.K;
                                commentWidgetAnimator3.LJIIIIZZ = 1;
                                C1602900rhl c1602900rhl = new C1602900rhl(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bArrLJFF, rectLJIIIIZZ);
                                commentWidgetAnimator3.getClass();
                                commentWidgetAnimator3.LJII = c1602900rhl;
                                ALogger.d("CommentWidget", "room set CommentWidgetAnimator ninePatch drawable Success");
                            }
                        }
                    });
                }
            }
            if (this.a instanceof LiveTextView) {
                qi();
            }
        }
        if (SkinHelper.shouldChangeSkin(this.q, 10)) {
            if (this.q.isMergeVSRoom()) {
                if (new SettingKey<Boolean>() { // from class: X.0r00
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && this.w) {
                    SkinHelper.renderNinePatch2View(10, this.q, this.b, true);
                    return;
                }
                return;
            }
            SkinHelper.renderView(10, this.q, this.b);
        }
    }

    public final void pi() {
        boolean z;
        IRoom iRoom;
        IRoom iRoom2 = this.q;
        if ((iRoom2 != null && iRoom2.getRoomAuthStatus() != null && !this.q.getRoomAuthStatus().isEnableChat()) || (!isScreenPortrait() && (iRoom = this.q) != null && iRoom.getRoomAuthStatus() != null && !this.q.getRoomAuthStatus().isEnableLandscapeChat())) {
            z = true;
            C1576370r0y.LIZ("comment can not show due to room auth");
            IRoom iRoom3 = this.q;
            InteractivityMonitor.Event event = C1578240r3z.LIZ;
            InteractivityMonitor.LIZIZ(InteractivityMonitor.Event.CommentDisable, iRoom3, 0, "room auth disable", 16);
        } else {
            z = false;
        }
        if (isScreenPortrait()) {
            if (C1576390r10.LIZ(this.q, isScreenPortrait()) && !this.p1) {
                UIUtils.setViewVisibility(this.contentView, 4);
                ALogger.i("CommentWidget", "ToolbarAndCommentShowCtrlSetting set contentView INVISIBLE");
                return;
            } else {
                UIUtils.setViewVisibility(this.contentView, 0);
                return;
            }
        }
        if (z) {
            UIUtils.setViewVisibility(this.contentView, 8);
        } else {
            UIUtils.setViewVisibility(this.contentView, 0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        C1633706Lc.LIZLLL(this);
        Uh();
        Iterator it = ((HashSet) this.V0).iterator();
        while (it.hasNext()) {
            ((InterfaceC1575940r0H) it.next()).onUnload();
        }
        ((HashSet) this.V0).clear();
        this.contentView.setAlpha(1.0f);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.L);
        this.a.removeOnLayoutChangeListener(this.M);
        this.x.detachView();
        this.I.clear();
        this.u = false;
        this.f3442J = false;
        this.v = true;
        LiveInputDialogV3 liveInputDialogV3 = this.A;
        if (liveInputDialogV3 != null) {
            liveInputDialogV3.dismissAllowingStateLoss();
            this.A = null;
        }
        C1575460qzV c1575460qzV = this.B;
        if (c1575460qzV != null) {
            c1575460qzV.LJIIIZ.clear();
        }
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_comment", "CommentWidget onUnload");
        ki("");
        InterfaceC1575560qzf interfaceC1575560qzf = this.S;
        if (interfaceC1575560qzf != null) {
            interfaceC1575560qzf.LIZ(ContainerType.PublicScreen);
            this.S = null;
            if (this.T != null) {
                if (this.W != null && C1414550mny.LIZ.getValue().booleanValue()) {
                    ViewTreeObserver viewTreeObserver = this.W.get();
                    if (viewTreeObserver != null) {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.T);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.contentView.getViewTreeObserver(), this.T);
                        }
                    }
                    this.W.clear();
                    this.W = null;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.contentView.getViewTreeObserver(), this.T);
                }
                this.T = null;
            }
        }
        LIZLLL();
        LIZLLL();
        LIZLLL();
        this.p1 = false;
        C1763106oc c1763106oc = this.V;
        if (c1763106oc != null) {
            CompositeDisposable compositeDisposable = c1763106oc.h;
            if (compositeDisposable != null) {
                compositeDisposable.clear();
            }
            c1763106oc.h = null;
            DataCenter dataCenter2 = c1763106oc.e;
            if (dataCenter2 != null) {
                dataCenter2.removeObserver(c1763106oc);
            }
            this.V = null;
            MainThreadPostUtils.LIZLLL(this.v1);
        }
        C1577650r32 c1577650r32 = this.f3445Y;
        if (c1577650r32 != null) {
            c1577650r32.LIZIZ();
            this.f3445Y = null;
        }
        MainThreadPostUtils.LIZLLL(this.x1);
    }

    public void Eh() {
        String str;
        C06YA c06ya;
        LottieAnimationView lottieAnimationView;
        int i;
        String str2;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hfd);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hfe);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hff);
        this.f3446m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.sh7);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.d_w_res_0x7f0a2062);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.rxb);
        findViewById(R.id.mum);
        this.d = findViewById(R.id.xwu);
        this.e = (RedDotView) findViewById(R.id.vrk);
        if (C1808706vy.LIZIZ(Boolean.valueOf(this.p))) {
            View view = this.b;
            if (view != null) {
                UIUtils.setLayoutParams(view, Integer.MIN_VALUE, C1621630sBy.LIZJ(38.0f));
            }
            if (this.a != null && isScreenPortrait()) {
                UIUtils.setLayoutParams(this.a, Integer.MIN_VALUE, C1621630sBy.LIZJ(38.0f));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4z6_res_0x7f0ac8c5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && isScreenPortrait()) {
                LayoutParamExtensionsKt.LJIILJJIL(C1621630sBy.LIZJ(2.0f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                LayoutParamExtensionsKt.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1621630sBy.LIZJ(36.0f));
            }
        }
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hlu);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._x);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.lix);
        if (!this.w && LandscapeNewStyleUtils.LIZIZ()) {
            this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.divider);
            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.j9a);
            this.n = lottieAnimationView2;
            if (lottieAnimationView2 != null) {
                if (Hh()) {
                    str2 = "vs_danmaku/images_landscape_opt";
                } else {
                    str2 = "comment/images";
                }
                lottieAnimationView2.setImageAssetsFolder(str2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
            } else {
                SafetyGuard.ensureNotReachHere("mIvDanmakuSwitch error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mIvDanmakuSwitch is null, mOrientationPortrait is ");
                sb.append(this.w);
                sb.append(", room is ");
                sb.append(this.q.getId());
                sb.append(" newLandscape is ");
                sb.append(LandscapeNewStyleUtils.LIZIZ());
                ALogger.e("CommentWidget", StringBuilderCache.release(sb));
            }
            this.K = vh();
            if (((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).canShowCastDanmakuBtn(this.dataCenter) && (lottieAnimationView = this.n) != null) {
                if (((Boolean) this.dataCenter.get("byte_cast_danmaku_mode", (String) Boolean.FALSE)).booleanValue()) {
                    i = 8;
                } else {
                    i = 0;
                }
                lottieAnimationView.setVisibility(i);
            }
            if (ServiceManager.getService(IRoomContextService.class) != null && ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(this.dataContext) != null && ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(this.dataContext).jb()) {
                DataCenter dataCenter = this.dataCenter;
                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                C1627510sLS liveVisibilityControlContext = null;
                if (iInteractivityInjectService != null) {
                    liveVisibilityControlContext = iInteractivityInjectService.getLiveVisibilityControlContext(dataCenter);
                }
                if ((liveVisibilityControlContext instanceof C06YA) && (c06ya = (C06YA) liveVisibilityControlContext) != null) {
                    if (!c06ya.al1()) {
                        UIUtils.updateLayoutMargin(this.contentView, C1621630sBy.LIZJ(0.0f), -3, -3, -3);
                    }
                    ((InterfaceC918970Zue) c06ya.cl1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
                }
            }
        }
        LottieAnimationView lottieAnimationView3 = this.n;
        if (lottieAnimationView3 != null && lottieAnimationView3.getVisibility() == 0 && this.d != null && Hh()) {
            this.d.setVisibility(0);
        }
        TextView textView = this.a;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        TextView textView2 = this.f3446m;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        this.B.LIZIZ = this.p;
        if (KevaSpAopHook.getSharedPreferences(this.r, "feed_live_span", 0).getInt("span_count", 0) > 1) {
            str = "live_small_picture";
        } else {
            str = "live_big_picture";
        }
        this.s = str;
        Th();
        if (PadConfigUtils.LIZJ()) {
            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc2);
            UIUtils.updateLayoutMargin(this.contentView, iLJIIIIZZ, -3, -3, iLJIIIIZZ);
        }
    }

    public void onEvent(C1575390qzO c1575390qzO) {
        ti(c1575390qzO);
    }

    @Override // X.InterfaceC1576300r0r
    public final void Bc1(IAudioChatMessage iAudioChatMessage) {
        C1576750r1a.LIZIZ(iAudioChatMessage, this.dataCenter);
    }

    @Override // X.InterfaceC1576300r0r
    public final void EJ(boolean z) {
        this.B.LIZLLL = z;
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && !((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1576200r0h
    public final void d8(boolean z) {
        if (z) {
            LJ(C1575930r0G.LIZIZ, true);
        } else {
            LJ(C1575930r0G.LIZIZ, false);
        }
        li();
    }

    public final void ki(String str) {
        if (!TextUtils.isEmpty(str)) {
            ToastUtil.centerToast(str);
        }
        Boolean bool = Boolean.FALSE;
        this.k = bool;
        this.l = bool;
        C1575460qzV c1575460qzV = this.B;
        if (c1575460qzV != null) {
            c1575460qzV.getClass();
        }
    }

    public void onEvent(C1722006hz c1722006hz) {
        CommentWidgetAnimator commentWidgetAnimator = this.K;
        if (commentWidgetAnimator == null || c1722006hz.LIZIZ == 2 || commentWidgetAnimator.LJIIIZ == InterfaceC1584170rDY.LJI.LIZ().booleanValue()) {
            return;
        }
        Sh();
    }

    public final void Ch(ApiServerException apiServerException) {
        if (ExceptionUtils.shouldShowBindPhone(apiServerException) && C940880aTz.LIZ.getValue().booleanValue() && ServiceManager.getService(IMiddlewareHostApp.class) != null) {
            ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).startBindPhoneDialogFragment(this.r, "live_detail", "live_detail", new InterfaceC1034210cuW() { // from class: X.0qzZ
                @Override // X.InterfaceC1034210cuW
                public final void LIZ(boolean z) {
                    ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = this.LIZ;
                    if (viewOnClickListenerC1575330qzI.isViewValid() && z) {
                        viewOnClickListenerC1575330qzI.Yh();
                        viewOnClickListenerC1575330qzI.Rh(CommentEntry.SendException, new C1575380qzN(OpenInputSource.BindMobilePhone, System.currentTimeMillis(), null, null));
                    }
                }
            });
        }
    }

    public final void Jg(HashMap<String, String> map) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter.get("data_click_preview_comment_enter_room", (String) bool)).booleanValue()) {
                map.put("click_method", "interact_area");
                this.dataCenter.lambda$put$1("data_click_preview_comment_enter_room", bool);
            }
        }
    }

    @Override // X.InterfaceC1576300r0r
    public final void gU0(Exception exc) {
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            int errorCode = apiServerException.getErrorCode();
            if (50001 == errorCode) {
                zg(true);
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            } else if (50005 == errorCode) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            } else {
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            }
            Ch(apiServerException);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a07a);
    }

    public final void ji(C1575380qzN c1575380qzN) {
        IMiddlewareLiveService iMiddlewareLiveService;
        ICurrentInteractionUiAction currentInteractionUiAction;
        IRoom iRoom;
        if (c1575380qzN.LIZ == OpenInputSource.Preview && (iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class)) != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null && (iRoom = this.q) != null) {
            currentInteractionUiAction.showInteractionAndEnterRoom(iRoom.getIdStr());
        }
    }

    @Override // X.InterfaceC1576300r0r
    public final void lo0(final IEmojiChatMessage iEmojiChatMessage) throws JSONException {
        iEmojiChatMessage.setLocalInsertMsg(true);
        if (C1576400r11.LIZIZ(this.dataCenter) != null) {
            C1576400r11.LIZIZ(this.dataCenter).insertMessage(iEmojiChatMessage);
        }
        HashMap map = new HashMap();
        map.put("is_settled", ProfileManager.VERSION);
        map.put("quickCommentType", QuickCommentTypeEnum.QUICK_COMMENT_OGC_FIXED);
        Xh(new SendTextEvent("", ISendCommentEvent.Sender.CommentWidget, map, null, null, false), new InterfaceC1575660qzp(iEmojiChatMessage) { // from class: X.0r0R
            public final IEmojiChatMessage LIZ;

            @Override // X.InterfaceC1575660qzp
            public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                return null;
            }

            @Override // X.InterfaceC1575660qzp
            public final Boolean LIZ() {
                return Boolean.FALSE;
            }

            @Override // X.InterfaceC1575660qzp
            public final String getContent() {
                IEmojiChatMessage iEmojiChatMessage2 = this.LIZ;
                if (iEmojiChatMessage2 != null) {
                    return iEmojiChatMessage2.getChatContent();
                }
                return null;
            }

            @Override // X.InterfaceC1575660qzp
            public final long getChatId() {
                Long lValueOf;
                IEmojiChatMessage iEmojiChatMessage2 = this.LIZ;
                if (iEmojiChatMessage2 != null) {
                    lValueOf = Long.valueOf(iEmojiChatMessage2.getPinBaseMessageId());
                } else {
                    lValueOf = null;
                }
                return lValueOf.longValue();
            }

            {
                this.LIZ = iEmojiChatMessage;
            }
        });
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view;
        View view2;
        if ((i == 4 || i == 16 || i == 32) && (view = this.contentView) != null) {
            view.setVisibility(8);
        }
        if (HwLayerOptHelper.commentWidgetEnable() && i == 2 && (view2 = this.contentView) != null && 2 != view2.getLayerType()) {
            this.contentView.setLayerType(2, null);
            ALogger.i("ttlive_widget", "CommentWidget Set LAYER_TYPE_HARDWARE");
        }
    }

    public void onEvent(C300170Biu c300170Biu) {
        if (this.x != null && isScreenPortrait()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAudioResendDialog(this.context, c300170Biu, this.x));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view;
        View view2;
        if ((i == 4 || i == 16 || i == 32) && (view = this.contentView) != null) {
            view.setVisibility(0);
        }
        if (HwLayerOptHelper.commentWidgetEnable() && i == 2 && (view2 = this.contentView) != null && 2 == view2.getLayerType()) {
            this.contentView.setLayerType(0, null);
            ALogger.i("ttlive_widget", "CommentWidget Set LAYER_TYPE_NONE");
        }
    }

    public static void uh(Map map) throws NumberFormatException {
        if (!map.isEmpty()) {
            int i = Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    C1576050r0S c1576050r0S = (C1576050r0S) JsonUtil.parse((String) ((Map.Entry) it.next()).getValue(), C1576050r0S.class);
                    if (c1576050r0S != null && i >= Integer.parseInt(c1576050r0S.LIZJ) + 3) {
                        it.remove();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.com19", "clelocpro10", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("CommentWidget", e);
                }
            }
        }
    }

    public void Bh(KVData kVData) {
        if (((Boolean) kVData.getData(Boolean.FALSE)).booleanValue()) {
            LottieAnimationView lottieAnimationView = this.n;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            RxBus.LIZJ().LIZ(new C1722006hz(true, 2, "cast"));
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.n;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        RxBus.LIZJ().LIZ(new C1722006hz(InterfaceC1584170rDY.LJI.LIZ().booleanValue(), 2, "cast"));
    }

    public final void Ig(HashMap<String, String> map) {
        if (new SSettingKey<Boolean>() { // from class: X.0OrG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            String strRelease = "";
            if (ServiceManager.getService(IInteractService.class) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentUiLayout());
                sb.append("");
                map.put("ui_layout", StringBuilderCache.release(sb));
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                if (dataCenter.get("data_online_changed_list", (String) new ArrayList()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(((ArrayList) this.dataCenter.get("data_online_changed_list", (String) new ArrayList())).size());
                    sb2.append("");
                    strRelease = StringBuilderCache.release(sb2);
                }
                map.put("online_size", strRelease);
            }
        }
    }

    public final void Jh(int i) {
        String str;
        HashMap map = new HashMap();
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser();
        map.put("user_id", currentUser.getIdString());
        IBaseUseHonor userHonor = currentUser.getUserHonor();
        if (userHonor != null) {
            map.put("privilege_level", String.valueOf(userHonor.getLevel()));
        }
        map.put("danmu_level", String.valueOf(i));
        if (((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        map.put("screen_layout", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_send_barrage_fail", map, C274780Aj3.class, IRoom.class);
    }

    public final void Lg(Boolean bool) {
        if (bool.booleanValue()) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView = this.f3446m;
            if (textView != null && (textView.getVisibility() == 8 || this.f3446m.getVisibility() == 4)) {
                this.f3446m.setVisibility(0);
                HashMap map = new HashMap();
                map.put("operate_type", "show");
                MiddlewareLiveLogger.inst().sendLog("livesdk_shortcut_message_icon", map, new C274780Aj3(), IRoom.class);
            }
            ALogger.i("CommentWidget", "changeOGCFixedUIStyle to true");
            return;
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        TextView textView2 = this.f3446m;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        ALogger.i("CommentWidget", "changeOGCFixedUIStyle to false");
    }

    public final void Mh(OpenCommentPanelEvent openCommentPanelEvent) {
        ALogger.i("CommentWidget", "receive an OpenCommentPanelEvent");
        if (openCommentPanelEvent.getContent() != null) {
            this.b1.LIZ(0L).LIZ = openCommentPanelEvent.getContent();
            this.F = openCommentPanelEvent.getContent();
        }
        this.C = openCommentPanelEvent.getRequestPage();
        this.D = openCommentPanelEvent.getMessageSource();
        String requestSource = openCommentPanelEvent.getRequestSource();
        this.E = requestSource;
        if ("lottery".equals(requestSource)) {
            this.B.LJIIJ = 9;
        }
        OpenInputSource openInputSource = OpenInputSource.OpenPanelEvent;
        if (openCommentPanelEvent.isFromPreview()) {
            openInputSource = OpenInputSource.Preview;
        }
        C1575380qzN c1575380qzN = new C1575380qzN(openInputSource, openCommentPanelEvent.getCreateTime(), openCommentPanelEvent.LJIIIZ, null);
        c1575380qzN.LJ = openCommentPanelEvent.LJIIL;
        Rh(CommentEntry.OpenPanelEvent, c1575380qzN);
        openCommentPanelEvent.getCommentCallback().onCommentSuccess("", null, null);
        this.B.LJII = null;
    }

    public final void Qh(String str) {
        if (!this.p && isScreenPortrait() && !this.q.isMediaRoom() && !this.q.isScreenshot()) {
            if (C270180Abd.LIZ(((Integer) this.dataCenter.get("data_link_state", (String) 0)).intValue(), 8)) {
                ALogger.i("AudioCommentTag", "audio_v3_invisiable_reason_2");
                return;
            }
            if (!C1575510qza.LIZIZ(this.q, true)) {
                ALogger.i("AudioCommentTag", "audio_v3_invisiable_reason_3");
                return;
            }
            IRoom iRoom = this.q;
            if (iRoom != null && C1575520qzb.LIZ(iRoom.getRoomAuthStatus())) {
                ALogger.i("AudioCommentTag", "audio_v3_invisiable_reason_4");
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.centerToast(str);
            }
            this.l = Boolean.TRUE;
            return;
        }
        ALogger.i("AudioCommentTag", "audio_v3_invisiable_reason_1");
    }

    @Override // X.InterfaceC1526405rX
    public final void zg(boolean z) {
        if (isViewValid() && !this.p) {
            LiveInputDialogV3 liveInputDialogV3 = this.A;
            if (liveInputDialogV3 != null) {
                liveInputDialogV3.updateBanned(z);
            } else {
                this.B.LIZJ = z;
                if (C1674706aM.LIZ(this.dataCenter, this.dataContext) != null) {
                    C1674706aM.LIZ(this.dataCenter, this.dataContext).Gw().setValue(Boolean.valueOf(z));
                }
            }
            if (new SettingKey<Boolean>() { // from class: X.081S
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                this.B.LIZJ = z;
                if (C1674706aM.LIZ(this.dataCenter, this.dataContext) != null) {
                    C1674706aM.LIZ(this.dataCenter, this.dataContext).Gw().setValue(Boolean.valueOf(z));
                }
            }
        }
    }

    public final void Vh(C1575430qzS c1575430qzS) {
        String ownerUserIdString;
        String str;
        Object obj;
        if (c1575430qzS == null) {
            return;
        }
        int i = c1575430qzS.LIZIZ;
        String str2 = ProfileManager.VERSION;
        if (i == 2) {
            HashMap map = new HashMap(1);
            map.put("user_id", ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
            map.put("to_user_id", String.valueOf(c1575430qzS.LIZLLL));
            if (!c1575430qzS.LIZJ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_anchor", obj);
            if (!c1575430qzS.LJIIJJI) {
                str2 = "0";
            }
            map.put("vs_is_official_comment", str2);
            map.putAll(c1575430qzS.LJII);
            MiddlewareLiveLogger.inst().sendLog("livesdk_long_press_message", map, IRoom.class, C274780Aj3.class);
            map.put("trigger_type", "long_press");
            MiddlewareLiveLogger.inst().sendLog("livesdk_at_reply", map, IRoom.class, C274780Aj3.class);
            return;
        }
        if (i != 3) {
            return;
        }
        if ("0".equals(DataCenterMiddlewareExKt.middlewareRoom(this.dataCenter).getOwnerUserIdString())) {
            ownerUserIdString = "";
        } else {
            ownerUserIdString = DataCenterMiddlewareExKt.middlewareRoom(this.dataCenter).getOwnerUserIdString();
        }
        boolean zEquals = TextUtils.equals(ownerUserIdString, c1575430qzS.LIZLLL);
        HashMap map2 = new HashMap(1);
        map2.put("user_id", ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        map2.put("to_user_id", String.valueOf(c1575430qzS.LIZLLL));
        if (zEquals) {
            str = "anchor";
        } else {
            str = "audience";
        }
        map2.put("user_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_card_click_at", map2, IRoom.class, C274780Aj3.class);
        map2.put("trigger_type", "profile_at");
        if (!zEquals) {
            str2 = "0";
        }
        map2.put("is_anchor", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_at_reply", map2, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1576300r0r
    public final void e8(Exception exc) {
        int errorCode;
        int i;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            errorCode = apiServerException.getErrorCode();
            if (50001 == errorCode) {
                zg(true);
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            } else if (50004 == errorCode) {
                LiveInputDialogV3 liveInputDialogV3 = this.A;
                if (liveInputDialogV3 != null) {
                    liveInputDialogV3.updateInput("");
                } else {
                    this.b1.LIZ(0L).LIZ = "";
                }
                dismissInputDialog();
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            } else if (errorCode == 50019) {
                dismissInputDialog();
                C1449740nij.LIZ(this.r, "send_message", new InterfaceC1034210cuW() { // from class: X.0qzY
                    @Override // X.InterfaceC1034210cuW
                    public final void LIZ(boolean z) {
                        ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = this.LIZ;
                        if (viewOnClickListenerC1575330qzI.isViewValid() && z) {
                            viewOnClickListenerC1575330qzI.Yh();
                            viewOnClickListenerC1575330qzI.Rh(CommentEntry.SendFailed, new C1575380qzN(OpenInputSource.BindMobilePhone, System.currentTimeMillis(), null, null));
                        }
                    }
                }, new ACListenerS41S0100000_3(this, 187));
            } else {
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            }
            Ch(apiServerException);
            i = errorCode;
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a07a);
            errorCode = 12345;
            i = -1;
        }
        HashMap map = new HashMap();
        map.put("error_code", String.valueOf(errorCode));
        C1591820rPt.LIZLLL(EventName.ChatApiTrigger, map);
        try {
            C1578240r3z.LIZIZ(i, exc);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.com19", "omesenfai", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void oi(boolean z) {
        Drawable drawableLJIIJJI;
        RelativeLayout.LayoutParams layoutParams;
        Drawable drawableLJIIJJI2;
        if (this.b != null) {
            boolean zFh = Fh();
            LIVE_LANDSCAPE_OPT_CONFIG live_landscape_opt_config = LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE;
            boolean zLIZJ = live_landscape_opt_config.getValue().LIZJ();
            int i = 0;
            int i2 = R.drawable.__res_0x7f0861a3;
            Drawable drawableLJIIJJI3 = null;
            if (zLIZJ && !this.w) {
                View view = this.b;
                if (z && !zFh) {
                    drawableLJIIJJI2 = null;
                } else {
                    if (!Ih()) {
                        i2 = R.drawable.__res_0x7f0861a6;
                    }
                    drawableLJIIJJI2 = C1621630sBy.LJIIJJI(i2);
                }
                view.setBackground(drawableLJIIJJI2);
                View view2 = this.o;
                if (view2 != null) {
                    if (z && !zFh) {
                        i = 8;
                    }
                    view2.setVisibility(i);
                }
                View view3 = this.c;
                if (view3 != null) {
                    view3.setBackground(null);
                    return;
                }
                return;
            }
            if (live_landscape_opt_config.getValue().LIZLLL() && !this.w) {
                this.b.setBackground(null);
                View view4 = this.d;
                if (view4 != null && (view4.getLayoutParams() instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) this.d.getLayoutParams()) != null) {
                    layoutParams.leftMargin = C1621630sBy.LIZJ(10.0f);
                }
                View view5 = this.c;
                if (view5 != null) {
                    if (!z || zFh) {
                        if (!Ih()) {
                            i2 = R.drawable.__res_0x7f0861a6;
                        }
                        drawableLJIIJJI3 = C1621630sBy.LJIIJJI(i2);
                    }
                    view5.setBackground(drawableLJIIJJI3);
                }
                View view6 = this.o;
                if (view6 == null) {
                    return;
                }
                view6.setVisibility(8);
                return;
            }
            View view7 = this.d;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            View view8 = this.b;
            if (z) {
                drawableLJIIJJI = null;
            } else {
                if (!Ih()) {
                    i2 = R.drawable.__res_0x7f0861a6;
                }
                drawableLJIIJJI = C1621630sBy.LJIIJJI(i2);
            }
            view8.setBackground(drawableLJIIJJI);
            View view9 = this.o;
            if (view9 != null) {
                if (z) {
                    i = 8;
                }
                view9.setVisibility(i);
            }
            View view10 = this.c;
            if (view10 == null) {
                return;
            }
            view10.setBackground(null);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        IRoom iRoom;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle chatStyle;
        String content;
        ViewEventTracker.onViewClick(view);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C1575510qza.LIZIZ(this.q, true) && (iRoom = this.q) != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) != null && (chatStyle = roomAuthSpecialStyle.getChatStyle()) != null && chatStyle.getUnableStyle() == 1 && (content = chatStyle.getContent()) != null && content.length() > 0) {
            ToastUtil.centerToast(C1575510qza.LIZJ(this.q));
            return;
        }
        int id = view.getId();
        if (id != R.id.hfd && id != R.id.sh7) {
            if (id == R.id.j9a) {
                Sh();
                return;
            } else {
                if (id != R.id.hlu) {
                    return;
                }
                this.R = Long.valueOf(System.currentTimeMillis());
                Yh();
                Rh(CommentEntry.Click, new C1575380qzN(OpenInputSource.EmojiExpose, jCurrentTimeMillis, DefaultLandingPanel.Emoji.getPanel(), null));
                return;
            }
        }
        this.R = Long.valueOf(System.currentTimeMillis());
        Yh();
        this.C = "live";
        Rh(CommentEntry.Click, new C1575380qzN(OpenInputSource.ClickCommentBox, jCurrentTimeMillis, null, null));
        if (id != R.id.sh7) {
            return;
        }
        HashMap map = new HashMap();
        map.put("operate_type", "click");
        MiddlewareLiveLogger.inst().sendLog("livesdk_shortcut_message_icon", map, new C274780Aj3(), IRoom.class);
    }

    public void onEvent(C1575650qzo c1575650qzo) {
        long id;
        List<ITextPiece> pieces;
        Object next;
        ITextPieceUser userValue;
        IBaseUser user;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (c1575650qzo.LIZ == 0) {
            IBaseUser iBaseUserCopyCurrentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().copyCurrentUser();
            IRoom iRoom = this.q;
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            ICommonChatMessage iCommonChatMessage = (ICommonChatMessage) ((FlexModel) C21248617yr.LIZLLL(ICommonChatMessage.class));
            long jNextInt = new Random().nextInt(10000000);
            ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
            iCommonMessageData.setRoomId(id);
            iCommonMessageData.setShowMsg(true);
            iCommonMessageData.setMessageId(jNextInt);
            iCommonMessageData.setMethod("WebcastChatMessage");
            iCommonChatMessage.setBaseMessage(iCommonMessageData);
            iCommonChatMessage.setGiftImage(c1575650qzo.LIZLLL);
            IText iText = c1575650qzo.LIZJ;
            IBaseUser user2 = null;
            if (iText != null && (pieces = iText.getPieces()) != null && (!pieces.isEmpty())) {
                Iterator<T> it = pieces.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        ITextPieceUser userValue2 = ((ITextPiece) next).getUserValue();
                        if (userValue2 != null) {
                            user = userValue2.getUser();
                        } else {
                            user = null;
                        }
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                        } else {
                            currentUserIdStr = null;
                        }
                        if (user != null && currentUserIdStr != null && !Intrinsics.areEqual(currentUserIdStr, "0") && TextUtils.equals(user.getIdString(), currentUserIdStr)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ITextPiece iTextPiece = (ITextPiece) next;
                if (iTextPiece != null && (userValue = iTextPiece.getUserValue()) != null) {
                    user2 = userValue.getUser();
                }
            }
            iCommonChatMessage.setContent(c1575650qzo.LIZIZ);
            if (user2 != null) {
                iBaseUserCopyCurrentUser = user2;
            }
            iCommonChatMessage.setUserInfo(iBaseUserCopyCurrentUser);
            iCommonChatMessage.setMessageMethod("WebcastChatMessage");
            iCommonChatMessage.setChatId(jNextInt);
            HashMap map = new HashMap();
            map.put("live.intent.extra.ENTER_LIVE_SOURCE", this.f3447t);
            String str = c1575650qzo.LIZIZ;
            if (str == null) {
                str = "";
            }
            Ed0(new SendTextEvent(str, ISendCommentEvent.Sender.CommentWidget, map, null, null, false), iCommonChatMessage);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object... objArr) {
        ALogger.i("initDataCenter", "onInit");
        this.p = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        this.q = (IRoom) this.dataCenter.get("data_room", (String) null);
        this.w = isPortrait();
        this.f3447t = (String) this.dataCenter.get("log_enter_live_source");
        this.r = (Activity) this.context;
        this.x = new C1576430r14();
        PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIIZILJ;
        Integer numValueOf = Integer.valueOf(this.y);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        Eh();
        Dh();
        if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
            try {
                JatoOptDrawableCache.preloadDrawableCache(this.context.getResources(), new int[]{R.drawable.__res_0x7f086686});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.com19", "chandpredra1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LIZ("ttlive_comment", "CommentWidget onInit");
    }

    public final void ti(final C1575390qzO c1575390qzO) {
        final boolean z;
        String panel;
        long currentChatChannelId;
        if (Lh(c1575390qzO, Boolean.FALSE).booleanValue() || this.P1 == c1575390qzO) {
            return;
        }
        this.P1 = c1575390qzO;
        final CommentEntry commentEntry = CommentEntry.WannaSendEvent;
        if (c1575390qzO.LJIIL == 1) {
            commentEntry = CommentEntry.ChatChannelWannaEvent;
            if (c1575390qzO.LJIILIIL <= 0) {
                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService != null) {
                    currentChatChannelId = iInteractivityInjectService.getCurrentChatChannelId();
                } else {
                    currentChatChannelId = -1;
                }
                c1575390qzO.LJIILIIL = currentChatChannelId;
            }
            z = true;
        } else {
            z = false;
            if (c1575390qzO.LIZ == 1) {
                commentEntry = CommentEntry.WannaSendAtEvent;
            } else {
                OpenInputSource openInputSource = c1575390qzO.LJIIJJI;
                if (openInputSource == OpenInputSource.SecretChat || openInputSource == OpenInputSource.ReplySecretChat) {
                    commentEntry = CommentEntry.SecretChat;
                }
            }
        }
        Yh();
        int i = c1575390qzO.LIZ;
        if (i == 1) {
            this.B.LJIIJJI = c1575390qzO.LJI;
        } else {
            this.B.LJIIJJI = -1L;
        }
        this.D = c1575390qzO.LJFF;
        if (i == 1) {
            new Runnable() { // from class: X.0qzJ
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:48:0x00ea  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 303
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1575340qzJ.run():void");
                }
            }.run();
            return;
        }
        if (i == 2) {
            TimonTransmit.android_view_View_postDelayed(this.contentView, new Runnable() { // from class: X.0qzM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String panel2;
                    if (!this.c.isViewValid()) {
                        return;
                    }
                    ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = this.c;
                    LiveInputDialogV3 liveInputDialogV3 = viewOnClickListenerC1575330qzI.A;
                    if (liveInputDialogV3 != null) {
                        liveInputDialogV3.updateDanmu(c1575390qzO.LIZJ);
                        return;
                    }
                    C1575460qzV c1575460qzV = viewOnClickListenerC1575330qzI.B;
                    C1575390qzO c1575390qzO2 = c1575390qzO;
                    c1575460qzV.LIZ = c1575390qzO2.LIZJ;
                    if (c1575390qzO2.LIZLLL) {
                        panel2 = DefaultLandingPanel.Emoji.getPanel();
                    } else {
                        panel2 = null;
                    }
                    HashMap map = new HashMap();
                    map.put(INPUT_PARAM_KEY.TargetUser, c1575390qzO.LJIIIZ);
                    C1575390qzO c1575390qzO3 = c1575390qzO;
                    this.c.Rh(commentEntry, new C1575380qzN(c1575390qzO3.LJIIJJI, c1575390qzO3.LJIIIIZZ, panel2, map));
                }
            }, 500L);
            return;
        }
        if (c1575390qzO.LIZLLL) {
            panel = DefaultLandingPanel.Emoji.getPanel();
        } else {
            panel = null;
        }
        HashMap map = new HashMap();
        map.put(INPUT_PARAM_KEY.TargetUser, c1575390qzO.LJIIIZ);
        map.put(INPUT_PARAM_KEY.ReplyMsgId, Long.valueOf(c1575390qzO.LJIIJ));
        map.put(INPUT_PARAM_KEY.SecretClickFrom, Integer.valueOf(c1575390qzO.LJII));
        Rh(commentEntry, new C1575380qzN(c1575390qzO.LJIIJJI, c1575390qzO.LJIIIIZZ, panel, map));
    }

    public final void Zh(Long l) {
        CommentInputConfig commentInputConfig;
        if (!C1575510qza.LIZIZ(this.q, false)) {
            String strLJ = C1575740qzx.LIZ.getValue().LJ();
            if (strLJ == null || strLJ.isEmpty()) {
                strLJ = C1621630sBy.LJJIII(R.string.__res_0x7f119233);
            }
            ToastUtil.centerToast(strLJ);
            this.dataCenter.lambda$put$1("pre_entry_fast_emoji_id", -1L);
            return;
        }
        if (C1674706aM.LIZ(this.dataCenter, this.dataContext) != null) {
            if (C1674706aM.LIZ(this.dataCenter, this.dataContext).Dr() != null) {
                if (C1674706aM.LIZ(this.dataCenter, this.dataContext).Dr().getValue() != null) {
                    FixedChatInfo fixedChatInfoBZ = C1674706aM.LIZ(this.dataCenter, this.dataContext).Dr().getValue().BZ();
                    if (fixedChatInfoBZ != null && !CollectionUtils.isEmpty(fixedChatInfoBZ.b)) {
                        Iterator<EmojiDetail> it = fixedChatInfoBZ.b.iterator();
                        while (it.hasNext()) {
                            if (it.next().a == l.longValue()) {
                                this.dataCenter.lambda$put$1("pre_entry_fast_emoji_id", -1L);
                                Iterator it2 = ((HashSet) this.P0).iterator();
                                CommentFlowContext commentFlowContextLJ = null;
                                while (it2.hasNext() && (commentFlowContextLJ = ((InterfaceC1575470qzW) it2.next()).LJ(CommentEntry.GuideEvent, null, null)) == null) {
                                }
                                if (this.B.LIZJ && (commentFlowContextLJ == null || (commentInputConfig = commentFlowContextLJ.LJFF) == null || !commentInputConfig.LJIIL)) {
                                    return;
                                }
                                long jLongValue = l.longValue();
                                ISendCommentEvent.Sender sender = ISendCommentEvent.Sender.CommentWidget;
                                if (C1576120r0Z.LIZIZ(new SendSubscribeEmojiEvent(jLongValue, 3, 0, false, sender, new HashMap(), commentFlowContextLJ, null))) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("sendEmojiMessage true by flowContext:");
                                    sb.append(commentFlowContextLJ.toString());
                                    ALogger.i("CommentWidget", StringBuilderCache.release(sb));
                                    return;
                                }
                                C1576430r14 c1576430r14 = this.x;
                                if (c1576430r14 != null) {
                                    c1576430r14.LJJJZ(new SendOGCFixedEmojiEvent(l.longValue(), 3, sender, new HashMap(), commentFlowContextLJ));
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.onChanged(java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0562  */
    /* JADX WARN: Type inference failed for: r0v103, types: [X.0qzd] */
    /* JADX WARN: Type inference failed for: r0v105, types: [X.0qzv, android.view.View$OnLayoutChangeListener] */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.0qzk] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoad(java.lang.Object... r25) {
        /*
            Method dump skipped, instructions count: 1466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.onLoad(java.lang.Object[]):void");
    }

    public static void Kh(C1575380qzN c1575380qzN, String str) {
        C1578250r40.LIZJ(c1575380qzN.LIZ.getSource(), str, null, null, null, false);
    }

    @Override // X.InterfaceC1576300r0r
    public final void OI(int i, String str) {
        if (i == 1) {
            this.P = str;
            this.Q = true;
        } else if (i == 2) {
            this.Q = false;
        }
        li();
    }

    public final Boolean Lh(C1575390qzO c1575390qzO, Boolean bool) {
        if (!isScreenPortrait() && InterfaceC1584170rDY.LJI.LIZ().booleanValue() && c1575390qzO.LJIIL == 0) {
            if (bool.booleanValue()) {
                ToastUtil.centerToast(R.string.__res_0x7f119021);
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC1576300r0r
    public final void Ed0(SendTextEvent sendTextEvent, final ICommonChatMessage iCommonChatMessage) throws JSONException {
        if (!isViewValid()) {
            return;
        }
        if (this.Q) {
            this.Q = false;
            li();
        }
        LiveInputDialogV3 liveInputDialogV3 = this.A;
        if (liveInputDialogV3 != null) {
            liveInputDialogV3.updateInput("");
        } else {
            this.b1.LIZ(0L).LIZ = "";
        }
        if ((this.r instanceof FragmentActivity) && ServiceManager.getService(IMiddlewareHostApp.class) != null) {
            ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).checkBindHelpShow((FragmentActivity) this.r, "live_comment");
        }
        C1576750r1a.LIZIZ(iCommonChatMessage, this.dataCenter);
        RxBus.LIZJ().LIZ(new Object(iCommonChatMessage) { // from class: X.0r0I
            public final ICommonChatMessage LIZ;

            {
                this.LIZ = iCommonChatMessage;
            }
        });
        Xh(sendTextEvent, new InterfaceC1575660qzp(iCommonChatMessage) { // from class: X.0r0W
            public final ICommonChatMessage LIZ;

            @Override // X.InterfaceC1575660qzp
            public final Boolean LIZ() {
                return Boolean.FALSE;
            }

            @Override // X.InterfaceC1575660qzp
            public final String getContent() {
                ICommonChatMessage iCommonChatMessage2 = this.LIZ;
                if (iCommonChatMessage2 != null) {
                    return iCommonChatMessage2.getContent();
                }
                return null;
            }

            @Override // X.InterfaceC1575660qzp
            public final ILandscapeAreaCommon getLandscapeAreaCommon() {
                ICommonChatMessage iCommonChatMessage2 = this.LIZ;
                if (iCommonChatMessage2 != null) {
                    return iCommonChatMessage2.getLandscapeAreaCommon();
                }
                return null;
            }

            @Override // X.InterfaceC1575660qzp
            public final long getChatId() {
                Long lValueOf;
                ICommonChatMessage iCommonChatMessage2 = this.LIZ;
                if (iCommonChatMessage2 != null) {
                    lValueOf = Long.valueOf(iCommonChatMessage2.getChatId());
                } else {
                    lValueOf = null;
                }
                return lValueOf.longValue();
            }

            {
                this.LIZ = iCommonChatMessage;
            }
        });
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.onMessageSendSuccess((Room) this.dataCenter.get("data_room", (String) null));
        }
    }

    @Override // X.InterfaceC1576300r0r
    public final void OT0(CommentFlowContext commentFlowContext, Exception exc) {
        String strLJJIII;
        int errorCode;
        if (!isViewValid()) {
            return;
        }
        commentFlowContext.getClass();
        commentFlowContext.LIZJ = CommentFlowContext.State.Failed;
        commentFlowContext.LJIIJJI = exc;
        InterfaceC1575470qzW interfaceC1575470qzW = commentFlowContext.LIZLLL;
        if (interfaceC1575470qzW != null) {
            interfaceC1575470qzW.LIZLLL(commentFlowContext);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(commentFlowContext.hashCode());
        sb.append("] failed ");
        ALogger.i("CommentFlowContext", StringBuilderCache.release(sb));
        if (!(exc instanceof ApiServerException) || (strLJJIII = ((ApiServerException) exc).getPrompt()) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a07a);
        }
        ToastUtil.centerToast(strLJJIII);
        try {
            if (exc instanceof ApiServerException) {
                errorCode = ((ApiServerException) exc).getErrorCode();
            } else {
                errorCode = -1;
            }
            C1578240r3z.LIZIZ(errorCode, exc);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.com19", "orocha2senfai", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1576300r0r
    public final void Z51(CommentFlowContext commentFlowContext, IMessage result) {
        String messageMethod;
        if (!isViewValid()) {
            return;
        }
        long j = commentFlowContext.LIZ;
        LiveInputDialogV3 liveInputDialogV3 = this.A;
        if (liveInputDialogV3 != null) {
            liveInputDialogV3.updateInput("");
        } else {
            this.b1.LIZ(j).LIZ = "";
        }
        Intrinsics.checkNotNullParameter(result, "result");
        commentFlowContext.LIZJ = CommentFlowContext.State.Success;
        commentFlowContext.LJIIJ = result;
        InterfaceC1575470qzW interfaceC1575470qzW = commentFlowContext.LIZLLL;
        if (interfaceC1575470qzW != null) {
            interfaceC1575470qzW.LIZJ(commentFlowContext);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(commentFlowContext.hashCode());
        sb.append("] success, type is ");
        IMessage iMessage = commentFlowContext.LJIIJ;
        Long lValueOf = null;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        sb.append(messageMethod);
        sb.append(", id is ");
        IMessage iMessage2 = commentFlowContext.LJIIJ;
        if (iMessage2 != null) {
            lValueOf = Long.valueOf(iMessage2.getMessageId());
        }
        sb.append(lValueOf);
        ALogger.i("CommentFlowContext", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1576300r0r
    public final void Tr0(Exception exc, SendBarrageEvent sendBarrageEvent) {
        long jLongValue;
        int style = sendBarrageEvent.getStyle();
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            int errorCode = apiServerException.getErrorCode();
            if (50001 == errorCode) {
                zg(true);
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            } else if (50004 != errorCode && 50014 != errorCode && 80074 != errorCode) {
                if (40001 == errorCode) {
                    String prompt = apiServerException.getPrompt();
                    try {
                        Object obj = sendBarrageEvent.getArgs().get("money");
                        Objects.requireNonNull(obj);
                        jLongValue = ((Long) obj).longValue() - ((InterfaceC21151417jB) C1486650ogG.LIZJ(InterfaceC21151417jB.class)).rechargeCenter().getAvailableDiamonds();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.int.com4.com19", "hmon4not1eno", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("CommentWidget", "failed to calculate lackDiamond in handleMoneyNotEnough", th);
                    }
                    if (jLongValue <= 0) {
                        jLongValue = 1;
                    }
                    ToastUtil.centerToast(prompt);
                    C1645220so1 c1645220so1 = new C1645220so1();
                    c1645220so1.LIZ = 1;
                    c1645220so1.LIZIZ = "live_detail";
                    c1645220so1.LJ = jLongValue;
                    c1645220so1.LIZJ = "danmu";
                    RxBus.LIZJ().LIZ(c1645220so1.LIZ());
                } else if (errorCode == 50019) {
                    dismissInputDialog();
                    C1449740nij.LIZ(this.r, "send_barrage", new InterfaceC1034210cuW() { // from class: X.0qzX
                        @Override // X.InterfaceC1034210cuW
                        public final void LIZ(boolean z) {
                            ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = this.LIZ;
                            if (viewOnClickListenerC1575330qzI.isViewValid() && z) {
                                viewOnClickListenerC1575330qzI.Yh();
                                viewOnClickListenerC1575330qzI.Rh(CommentEntry.SendFailed, new C1575380qzN(OpenInputSource.BindMobilePhone, System.currentTimeMillis(), null, null));
                            }
                        }
                    }, new ACListenerS41S0100000_3(this, 186));
                } else {
                    ExceptionUtils.handleException(getContext(), apiServerException);
                }
            } else {
                LiveInputDialogV3 liveInputDialogV3 = this.A;
                if (liveInputDialogV3 != null) {
                    liveInputDialogV3.updateInput("");
                } else {
                    this.b1.LIZ(0L).LIZ = "";
                }
                dismissInputDialog();
                C1478810oTc.LIZIZ(this.r, apiServerException.getPrompt());
            }
            Ch(apiServerException);
        } else if (exc instanceof SendPrivilegeBarrageException) {
            if (((SendPrivilegeBarrageException) exc).getReason() == 1) {
                RxBus.LIZJ().LIZ(new C1575390qzO());
            }
        } else {
            ToastUtil.systemToast(this.context, R.string.__res_0x7f11a0ae, 0);
        }
        Jh(style);
    }

    @Override // X.InterfaceC1576300r0r
    public final void ad0(SendSubscribeEmojiEvent sendSubscribeEmojiEvent, IEmojiChatMessage iEmojiChatMessage) {
        String str;
        String str2;
        String str3;
        String str4;
        iEmojiChatMessage.setLocalInsertMsg(true);
        if (this.Q) {
            this.Q = false;
            li();
        }
        if (C1576400r11.LIZIZ(this.dataCenter) != null) {
            C1576400r11.LIZIZ(this.dataCenter).insertMessage(iEmojiChatMessage);
        }
        HashMap<String, String> map = new HashMap<>();
        if (iEmojiChatMessage.getEmojiId() != null) {
            map.put("emoji_id", iEmojiChatMessage.getEmojiId().toString());
            if (sendSubscribeEmojiEvent.getRatioType() == 0) {
                str3 = "4:3";
            } else {
                str3 = "3:1";
            }
            map.put("emoji_scale", str3);
            boolean zIsNew = sendSubscribeEmojiEvent.isNew();
            String str5 = ProfileManager.VERSION;
            if (!zIsNew) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            map.put("is_new", str4);
            if (!this.p) {
                str5 = "0";
            }
            map.put("is_anchor", str5);
        }
        if (((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            str = "horizontal";
        } else {
            str = "vertical";
        }
        map.put("room_orientation", str);
        if (InterfaceC1584170rDY.LJIJI.LIZ().booleanValue()) {
            str2 = "vip_page";
        } else {
            str2 = UGCMonitor.EVENT_COMMENT;
        }
        map.put("request_page", str2);
        if (sendSubscribeEmojiEvent.getExtraLogMap() != null) {
            map.putAll(sendSubscribeEmojiEvent.getExtraLogMap());
        }
        map.put("livevip_status", C1576560r1H.LIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_livevip_emoji_send", map, IRoom.class, C274780Aj3.class);
        HashMap<String, String> map2 = new HashMap<>();
        if (sendSubscribeEmojiEvent.getExtraLogMap() != null) {
            map2.putAll(sendSubscribeEmojiEvent.getExtraLogMap());
        }
        if (this.q != null) {
            ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).buildVsRoomLog(this.dataCenter, map);
        }
        String str6 = this.B.LJ;
        if (str6 != null) {
            map2.put("default_text", str6);
        }
        Ig(map2);
        map2.put("content_type", "member_emoji");
        Jg(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_live_message", map2, IRoom.class, C274780Aj3.class);
    }

    public final void ai(Long l, List list) {
        CommentInputConfig commentInputConfig;
        if (!C1575510qza.LIZIZ(this.q, false)) {
            String strLJ = C1575740qzx.LIZ.getValue().LJ();
            if (strLJ == null || strLJ.isEmpty()) {
                strLJ = C1621630sBy.LJJIII(R.string.__res_0x7f119233);
            }
            ToastUtil.centerToast(strLJ);
            this.dataCenter.lambda$put$1("pre_entry_fast_emoji_id", -1L);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IEmoji iEmoji = (IEmoji) it.next();
            if (iEmoji.getId() == l.longValue()) {
                this.dataCenter.lambda$put$1("pre_entry_fast_emoji_id", -1L);
                Iterator it2 = ((HashSet) this.P0).iterator();
                CommentFlowContext commentFlowContextLJ = null;
                while (it2.hasNext() && (commentFlowContextLJ = ((InterfaceC1575470qzW) it2.next()).LJ(CommentEntry.GuideEvent, null, null)) == null) {
                }
                if (this.B.LIZJ && (commentFlowContextLJ == null || (commentInputConfig = commentFlowContextLJ.LJFF) == null || !commentInputConfig.LJIIL)) {
                    return;
                }
                if (C1674706aM.LIZ(this.dataCenter, null) != null) {
                    if (C1674706aM.LIZ(this.dataCenter, null).AO().getValue().booleanValue()) {
                        bi(l.longValue(), (int) iEmoji.getEmojiScaleType(), iEmoji.isNew(), ISendCommentEvent.Sender.CommentWidget, new HashMap(), commentFlowContextLJ, new HashMap());
                        return;
                    } else {
                        C1674706aM.LIZ(this.dataCenter, null).AO().onValueChanged().subscribe(new AConsumerS48S0400000_32(this, l, iEmoji, commentFlowContextLJ, 1), new AConsumerS189S0000000_32(4));
                        return;
                    }
                }
                bi(l.longValue(), (int) iEmoji.getEmojiScaleType(), iEmoji.isNew(), ISendCommentEvent.Sender.CommentWidget, new HashMap(), commentFlowContextLJ, new HashMap());
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x013f  */
    @Override // X.InterfaceC1576300r0r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dC0(java.lang.Exception r7, com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage r8) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.dC0(java.lang.Exception, com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage):void");
    }

    @Override // X.InterfaceC1576300r0r
    public final void sa1(SendAudioEvent sendAudioEvent, AudioChatUpdateMessage audioChatUpdateMessage) {
        String str;
        String str2;
        String str3;
        String str4;
        C1576750r1a.LIZIZ(audioChatUpdateMessage, this.dataCenter);
        if (this.Q) {
            this.Q = false;
            li();
        }
        HashMap<String, String> map = new HashMap<>();
        boolean z = this.p;
        String str5 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_anchor", str);
        map.put("is_voice", String.valueOf(1));
        if (audioChatUpdateMessage.isResend) {
            str2 = "resend";
        } else {
            str2 = "success";
        }
        map.put("send_type", str2);
        map.put("duration", String.valueOf(audioChatUpdateMessage.audioDuration));
        map.put("prompt", audioChatUpdateMessage.content);
        map.put("comment_id", audioChatUpdateMessage.msgId);
        if (!LiveInfraPluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        map.put("is_screen_clear", str3);
        map.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
        map.put("anchor_cnt", ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getLinkAnchorCount());
        if (LandscapePublicScreenUtils.isSpiltMode(this.p, this.q)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        map.put("if_danmu", str4);
        if (!C1576480r19.LIZ()) {
            str5 = "0";
        }
        map.put("is_comment_inter_flow", str5);
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            map.put("is_vr_machine", iInteractivityInjectService.getVrMachineLogStr(this.dataCenter));
            iInteractivityInjectService.appendCastSDKLogCommonParams(map);
        }
        LiveAccessibilityHelper.LJIIJ(this.context, map);
        map.put("content_length", "0");
        map.put("at_user_id", "null");
        if (this.q != null && iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(this.dataCenter, map);
        }
        Ig(map);
        Jg(map);
        String str6 = this.B.LJ;
        if (str6 != null) {
            map.put("default_text", str6);
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_interact";
        middlewareLiveLoggerInst.sendLog("audience_live_message", map, LiveShareLog.class, c274780Aj3, IRoom.class, new RemoveStagingFlagLog(), RecommendSourceLog.class, LiveAdLog.inst());
        if (((Boolean) sendAudioEvent.getNonNullArg("is_from_click_event", Boolean.FALSE)).booleanValue()) {
            C1591070rOg.LIZIZ(InputValueNode.SendAudioSuccess);
        }
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.onMessageSendSuccess((Room) this.dataCenter.get("data_room", (String) null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean Rh(com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentEntry r16, X.C1575380qzN r17) {
        /*
            Method dump skipped, instructions count: 1637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.Rh(com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentEntry, X.0qzN):java.lang.Boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(88:0|2|(1:4)(1:23)|5|(1:11)|12|(1:16)|17|(1:19)|20|(1:22)|294|24|(1:26)|29|(1:31)(1:48)|32|(2:34|(1:36)(1:47))|37|(1:39)(1:46)|40|(4:43|(3:303|45|306)(1:305)|304|41)|302|49|(1:51)|52|(6:56|(1:58)|59|(1:88)(1:65)|66|(1:68))|69|(1:71)(1:87)|72|(1:74)(1:86)|75|(1:89)(59:79|(4:82|(1:312)(3:309|85|313)|310|80)|307|91|(1:93)|94|(2:116|(2:117|(1:314)(2:119|(2:315|121)(1:316))))(0)|(1:105)|106|(6:110|(4:113|(3:318|115|321)(1:320)|319|111)|317|122|(4:125|(1:330)(5:325|131|(1:133)|134|(3:326|136|332)(1:331))|327|123)|322)|137|(1:139)|140|(3:142|(1:144)(1:164)|145)|146|(1:150)|151|(1:(1:154)(1:162))(1:163)|155|(1:157)(1:161)|158|(3:296|165|(5:167|(4:170|(2:172|340)(2:173|339)|174|168)|338|175|(2:177|181)(1:180))(0))(0)|182|(2:225|(1:229))(1:186)|187|(1:189)|190|(6:192|(1:194)|195|(1:197)|198|(1:200))|201|(1:203)(1:224)|204|(1:206)(1:223)|207|(1:209)(1:222)|210|(1:212)|213|(1:215)|216|(1:220)|221|300|230|233|(1:235)|236|(1:238)|239|(1:241)|242|(1:244)(1:258)|245|(1:259)(4:249|(4:252|(1:336)(5:334|254|(1:256)|257|337)|335|250)|333|260)|261|(1:263)|264|(1:266)|267|(4:269|(4:275|292|276|279)|280|(1:344)(5:286|298|287|290|291))(1:341))|90|94|(4:96|98|116|(3:117|(0)(0)|316))(0)|(2:103|105)|106|(7:108|110|(1:111)|317|122|(1:123)|322)|137|(0)|140|(0)|146|(2:148|150)(0)|151|(0)(0)|155|(0)(0)|158|(0)(0)|182|(3:184|225|(2:227|229))(0)|187|(0)|190|(0)|201|(0)(0)|204|(0)(0)|207|(0)(0)|210|(0)|213|(0)|216|(2:218|220)|221|300|230|233|(0)|236|(0)|239|(0)|242|(0)(0)|245|(2:247|259)(0)|261|(0)|264|(0)|267|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x051c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x051d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.li.int.com4.com19", "rmesensu", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.e("CommentWidget", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x021a A[EDGE_INSN: B:314:0x021a->B:102:0x021a BREAK  A[LOOP:2: B:117:0x0274->B:316:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Xh(com.bytedance.android.livesdk.event.SendTextEvent r25, X.InterfaceC1575660qzp r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.Xh(com.bytedance.android.livesdk.event.SendTextEvent, X.0qzp):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String wh(float f, TextPaint textPaint, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String str;
        String strLJJIII;
        C2534109pg c2534109pg;
        CommentWidgetAnimator commentWidgetAnimator;
        DataCenter dataCenter;
        IRoom iRoom = this.q;
        if (iRoom != null && !iRoom.isEnableChat(false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        InterfaceC1575530qzc interfaceC1575530qzcZh = zh();
        if (interfaceC1575530qzcZh != null && interfaceC1575530qzcZh.mW0()) {
            z3 = true;
        } else {
            z3 = false;
        }
        IRoom iRoom2 = this.q;
        if (iRoom2 != null && iRoom2.isMergeVSRoom() && (dataCenter = this.dataCenter) != null && !DataCenterMiddlewareExKt.isMiddlewarePortrait(dataCenter, true)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!this.w && LandscapeNewStyleUtils.LIZIZ()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!this.w && (commentWidgetAnimator = this.K) != null && commentWidgetAnimator.LJIIIZ) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z2) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f11a4b6);
        }
        if (z6 && Fh()) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f11a51f);
        }
        if (this.U) {
            InterfaceC1575560qzf interfaceC1575560qzf = this.S;
            if (interfaceC1575560qzf != null && interfaceC1575560qzf.isShowing()) {
                return C1621630sBy.LJJIII(R.string.__res_0x7f11998d);
            }
            return C1621630sBy.LJJIII(R.string.__res_0x7f11ae83);
        }
        if (z3) {
            boolean z7 = C1575420qzR.LIZ;
            if (C1575420qzR.LIZ(this.q, this.w) && hi()) {
                MainThreadPostUtils.LIZLLL(this.v1);
                MainThreadPostUtils.LIZIZ(this.v1);
            }
            return (String) interfaceC1575530qzcZh.ma1().c;
        }
        if (z4) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f1193c5);
        }
        if (z5) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f1193c5);
        }
        if (C1484940odV.a == null) {
            C1484940odV c1484940odV = (C1484940odV) ServiceManager.getService(C1484940odV.class);
            if (c1484940odV == null) {
                c1484940odV = new C1484940odV();
            }
            C1484940odV.a = c1484940odV;
        }
        if (!this.q.isMergeVSRoom() && !this.q.isMediaRoom() && this.Q) {
            return this.P;
        }
        IRoom iRoom3 = this.q;
        if (iRoom3 != null && iRoom3.getRoomInteractData() != null && this.q.getRoomInteractData().LJ != null && (c2534109pg = this.q.getRoomInteractData().LJ) != null) {
            if (z) {
                str = c2534109pg.b;
            } else {
                str = c2534109pg.c;
            }
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ae81);
        } else {
            strLJJIII = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str);
        sb.append(str);
        StringBuilderCache.release(sb);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ae82);
        if (f > 0.0f && textPaint != null && textPaint.measureText(strLJJIII) > f && z) {
            return strLJJIII2;
        }
        return strLJJIII;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b  */
    @Override // X.InterfaceC1576300r0r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Vk0(long r11, com.bytedance.android.livesdk.event.SendBarrageEvent r13, X.C1575700qzt r14) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1575330qzI.Vk0(long, com.bytedance.android.livesdk.event.SendBarrageEvent, X.0qzt):void");
    }

    public final C1575450qzU th(C1575460qzV c1575460qzV, CommentFlowContext commentFlowContext, C1575380qzN c1575380qzN) {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        IRoomAuthStatus roomAuthStatus;
        InterfaceC1583400rCJ interfaceC1583400rCJLJ;
        InterfaceC1702406ep<C1580620r7p> interfaceC1702406epPk;
        C1580620r7p value;
        List<PanelComponentItem> list;
        PluginProperty<Map<String, String>> pluginProperty;
        Map<String, String> mapLIZ;
        ITabItem iTabItem;
        Object[] spans;
        InterfaceC1702406ep<InterfaceC1576970r1w> interfaceC1702406epQl;
        InterfaceC1576970r1w value2;
        IBaseUser iBaseUser;
        IRoomAuthStatus roomAuthStatus2;
        ICommunityRoomAuthStatus iCommunityRoomAuthStatus;
        C1575780r01 value3 = C1575750qzy.LIZ.getValue();
        C1575450qzU c1575450qzU = new C1575450qzU();
        C1575360qzL c1575360qzL = new C1575360qzL();
        boolean z5 = c1575460qzV.LIZLLL;
        IRoom iRoom = this.q;
        if (iRoom != null && iRoom.getRoomAuthStatus() != null) {
            z5 = z5 && this.q.getRoomAuthStatus().isEnableLandscapeChat();
        }
        c1575450qzU.LIZJ = z5;
        if (this.l.booleanValue() && value3.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        c1575450qzU.LIZ = z;
        IRoom iRoom2 = this.q;
        if (iRoom2 != null && (roomAuthStatus2 = iRoom2.getRoomAuthStatus()) != null && (iCommunityRoomAuthStatus = (ICommunityRoomAuthStatus) roomAuthStatus2.castToOrNull(ICommunityRoomAuthStatus.class)) != null && iCommunityRoomAuthStatus.getAudioChatToText() != 2 && value3.LIZIZ()) {
            c1575450qzU.LIZIZ = true;
        }
        c1575450qzU.LJ = c1575460qzV.LJIIIIZZ;
        C1577650r32 c1577650r32 = this.f3445Y;
        if (c1577650r32 != null) {
            c1575450qzU.LJFF = c1577650r32.LIZLLL();
        }
        c1575360qzL.LIZLLL = c1575460qzV.LJ;
        c1575360qzL.LJ = c1575460qzV.LJFF;
        c1575360qzL.LJII = this.B.LJIIJ;
        c1575360qzL.LJIIL = Long.valueOf(c1575460qzV.LJIIJJI);
        OpenInputSource openInputSource = c1575380qzN.LIZ;
        Intrinsics.checkNotNullParameter(openInputSource, "<set-?>");
        c1575360qzL.LJIJ = openInputSource;
        c1575360qzL.LJIJI = c1575380qzN.LIZIZ;
        if (c1575380qzN.LIZ == OpenInputSource.Preview) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1575360qzL.LJIJJLI = z2;
        c1575360qzL.LJIL = c1575380qzN.LJ;
        c1575460qzV.LJIIJJI = -1L;
        C1576070r0U c1576070r0U = this.b1;
        if (commentFlowContext != null) {
            c1576070r0U.getClass();
            j = commentFlowContext.LIZ;
        } else {
            j = 0;
        }
        C1575430qzS c1575430qzS = c1576070r0U.LIZ(j).LIZIZ;
        if (c1575430qzS != null && (iBaseUser = c1575430qzS.LJIIIZ) != null && iBaseUser.isMysteryMan()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c1575360qzL.LJIJJ = z3;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epQl = interfaceC1583400rCJLIZ.ql()) != null && (value2 = interfaceC1702406epQl.getValue()) != null) {
            c1575360qzL.LJIIIZ = value2.LIZIZ();
        }
        InterfaceC1576960r1v interfaceC1576960r1vLIZLLL = C1578090r3k.LIZLLL();
        if (interfaceC1576960r1vLIZLLL != null) {
            c1575360qzL.LJIIJ = interfaceC1576960r1vLIZLLL.LIZJ();
        }
        c1575360qzL.LJIILLIIL = this.D;
        long sceneId = InputDraftType.getSceneId(commentFlowContext);
        if (commentFlowContext != null && commentFlowContext.LJ == CommentScene.ChatChannel) {
            z4 = true;
        } else {
            z4 = false;
        }
        CharSequence charSequence = this.b1.LIZ(sceneId).LIZ;
        if (commentFlowContext != null && !z4) {
            if ((charSequence instanceof Editable) && (spans = ((Editable) charSequence).getSpans(0, charSequence.length(), MentionSpan.class)) != null) {
                for (Object obj : spans) {
                    ((Editable) charSequence).removeSpan(obj);
                }
            }
        } else {
            c1575360qzL.LJIIIIZZ = this.b1.LIZ(sceneId).LIZIZ;
        }
        c1575360qzL.LJFF = charSequence;
        c1575360qzL.LJI = false;
        c1575360qzL.LJIILIIL = c1575460qzV.LJI;
        c1575360qzL.LJIILJJIL = c1575460qzV.LJII;
        if (this.p) {
            c1575450qzU.LIZIZ = false;
            c1575450qzU.LIZ = false;
        }
        String str = "" + ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser().getIdString() + this.q.getId();
        if (c1575460qzV.LIZLLL && !TextUtils.isEmpty(str) && (mapLIZ = (pluginProperty = InterfaceC1584170rDY.LJII).LIZ()) != null && mapLIZ.get(str) != null) {
            try {
                C1576050r0S c1576050r0S = (C1576050r0S) JsonUtil.parse(mapLIZ.get(str), C1576050r0S.class);
                if (c1576050r0S != null && (iTabItem = c1576050r0S.LIZ) != null && iTabItem.getStyle() != 21) {
                    boolean zIsAdmin = this.p;
                    IRoom iRoom3 = this.q;
                    if (iRoom3 != null && iRoom3.getOwner() != null) {
                        zIsAdmin = Objects.equals(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), this.q.getOwner().getIdString());
                    }
                    IUserAttr userUserAttr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getUserUserAttr();
                    if (!zIsAdmin && userUserAttr != null) {
                        zIsAdmin = userUserAttr.isAdmin();
                    }
                    if ((c1576050r0S.LIZ.getStyle() != 0 || !zIsAdmin) && c1576050r0S.LIZ.getStyle() <= 0) {
                        C289910BHu.LJ(pluginProperty, null);
                    } else {
                        c1575360qzL.LIZJ = c1576050r0S.LIZ;
                        if (TextUtils.isEmpty(c1575460qzV.LJFF) || (this.b1.LIZ(sceneId).LIZIZ != null && !this.b1.LIZ(sceneId).LIZIZ.LJIIJ)) {
                            c1575360qzL.LIZLLL = c1576050r0S.LIZ.getCommentToast();
                        }
                    }
                    uh(mapLIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.com19", "chav2att3tv3att3", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("CommentWidget", e);
            }
        }
        c1575360qzL.LIZ = !isScreenPortrait();
        c1575450qzU.LJI = c1575360qzL;
        IRoom iRoom4 = this.q;
        Lazy lazy = PublicScreenABHelper.LIZ;
        if (iRoom4 != null && (roomAuthStatus = iRoom4.getRoomAuthStatus()) != null && roomAuthStatus.isPanelECServiceEnable() && isScreenPortrait() && (interfaceC1583400rCJLJ = C1578090r3k.LJ()) != null && (interfaceC1702406epPk = interfaceC1583400rCJLJ.Pk()) != null && (value = interfaceC1702406epPk.getValue()) != null) {
            C1597380rYr c1597380rYr = value.c;
            KProperty<?>[] kPropertyArr = C1580620r7p.d;
            if (((WRDSSettingItem) c1597380rYr.LIZ(value, kPropertyArr[0])).LIZJ() != null && (list = ((InputPanelComponentSyncData) ((WRDSSettingItem) value.c.LIZ(value, kPropertyArr[0])).LIZJ()).data) != null) {
                for (PanelComponentItem panelComponentItem : list) {
                    if (panelComponentItem != null) {
                        this.N.put(Integer.valueOf(panelComponentItem.a), panelComponentItem);
                    }
                }
                HashMap<Integer, PanelComponentItem> map = this.N;
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                c1575450qzU.LIZLLL = map;
            }
        }
        return c1575450qzU;
    }

    @Override // X.InterfaceC1576300r0r
    public final void vZ0(long j, SendBarrageEvent ev, PrivilegeBarrageResponse privilegeBarrageResponse) {
        boolean zNotEmpty;
        String str;
        String str2;
        String str3;
        String str4;
        if (!isViewValid()) {
            return;
        }
        LiveInputDialogV3 liveInputDialogV3 = this.A;
        long id = 0;
        if (liveInputDialogV3 != null) {
            liveInputDialogV3.updateInput("");
        } else {
            this.b1.LIZ(0L).LIZ = "";
        }
        if (TextUtils.isEmpty(privilegeBarrageResponse.getOrderId())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a0ae);
            Jh(ev.getStyle());
            return;
        }
        ((InterfaceC21151417jB) C1486650ogG.LIZJ(InterfaceC21151417jB.class)).rechargeCenter().setAvailableDiamonds(privilegeBarrageResponse.getLeftDiamond());
        if (C1576400r11.LIZIZ(this.dataCenter) != null && isViewValid()) {
            IBaseUser currentUser = (IBaseUser) this.dataCenter.get("data_user_in_room", (String) null);
            if (currentUser == null) {
                currentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser();
            }
            IRoom iRoom = this.q;
            Intrinsics.checkNotNullParameter(ev, "ev");
            IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = (IPrivilegeScreenChatMessage) ((FlexModel) C21248617yr.LIZLLL(IPrivilegeScreenChatMessage.class));
            iPrivilegeScreenChatMessage.setMessageMethod("WebcastPrivilegeScreenChatMessage");
            IBaseUser user = privilegeBarrageResponse.getUser();
            if (user != null) {
                currentUser = user;
            }
            iPrivilegeScreenChatMessage.setUser(currentUser);
            iPrivilegeScreenChatMessage.setContent(ev.getContent());
            iPrivilegeScreenChatMessage.setStyle(ev.getStyle());
            iPrivilegeScreenChatMessage.setSkin(privilegeBarrageResponse.getSkin());
            iPrivilegeScreenChatMessage.setLocalInsertMsg(true);
            iPrivilegeScreenChatMessage.setStartSendTime(((Number) ev.getNonNullArg("start_send_time", 0L)).longValue());
            iPrivilegeScreenChatMessage.setApiSuccessTime(((Number) ev.getNonNullArg("api_success_time", 0L)).longValue());
            iPrivilegeScreenChatMessage.setHttpSendTime(j);
            iPrivilegeScreenChatMessage.setSelfAndMock(true);
            ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
            if (iRoom != null) {
                id = iRoom.getId();
            }
            iCommonMessageData.setRoomId(id);
            iCommonMessageData.setMessageId(privilegeBarrageResponse.getMsgId());
            iCommonMessageData.setMethod("WebcastPrivilegeScreenChatMessage");
            iCommonMessageData.setShowMsg(true);
            iPrivilegeScreenChatMessage.setBaseMessage(iCommonMessageData);
            MessageIdentity messageIdentity = new MessageIdentity();
            messageIdentity.setShowIdentity(privilegeBarrageResponse.getShowIdentity());
            messageIdentity.setIdentityLabel(privilegeBarrageResponse.getIdentityLabel());
            iPrivilegeScreenChatMessage.setMessageIdentity(messageIdentity);
            if (ev.getImageRelatedInfo() != null || ev.getMentionInfo() != null) {
                C1576250r0m.LIZ(ev, iPrivilegeScreenChatMessage, ev.getContent());
            }
            C1576400r11.LIZIZ(this.dataCenter).insertMessage(iPrivilegeScreenChatMessage, true);
            zNotEmpty = Lists.notEmpty(C1585130rF6.LJ(iPrivilegeScreenChatMessage.getContent()));
        } else {
            zNotEmpty = false;
        }
        ToastUtil.systemToast(this.context, privilegeBarrageResponse.getToast());
        HashMap map = new HashMap();
        if (zNotEmpty) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("with_emoji", str);
        try {
            map.put("live_source", this.s);
            if (!TextUtils.isEmpty(this.q.getSourceType())) {
                map.put("moment_room_source", this.q.getSourceType());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.com19", "opri10bar2sensu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("CommentWidget", e);
        }
        if (ev.getSender().equals(ISendCommentEvent.Sender.Lottery)) {
            str2 = "lottery";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("request_page", str2);
        for (Map.Entry<String, Object> entry : ev.getArgs().entrySet()) {
            if (entry.getValue() instanceof String) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        map.put("danmu_level", String.valueOf(ev.getStyle()));
        if (((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            str3 = "portrait";
        } else {
            str3 = "landscape";
        }
        map.put("screen_layout", str3);
        if (this.p) {
            str4 = "anchor";
        } else {
            str4 = "user";
        }
        map.put("user_type", str4);
        if (this.q != null) {
            ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).buildVsRoomLog(this.dataCenter, map);
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_interact";
        middlewareLiveLoggerInst.sendLog("send_barrage", map, c274780Aj3, LiveShareLog.class, IRoom.class, LiveAdLog.inst());
        if (((Boolean) ev.getNonNullArg("is_from_click_event", Boolean.FALSE)).booleanValue()) {
            C1591070rOg.LIZIZ(InputValueNode.SendPrivilegeDanmakuSuccess);
        }
    }

    public final void bi(long j, int i, boolean z, ISendCommentEvent.Sender sender, HashMap map, CommentFlowContext commentFlowContext, Map map2) {
        C1576430r14 c1576430r14 = this.x;
        if (c1576430r14 != null) {
            c1576430r14.LJJL(new SendSubscribeEmojiEvent(j, 3, i, z, sender, map, commentFlowContext, map2));
        }
    }

    public final void Oh(String str, boolean z, int i, boolean z2, QuickCommentTypeEnum quickCommentTypeEnum, long j, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo, boolean z3, C1575680qzr c1575680qzr, Map<String, Object> map) {
        String intentRecognition;
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser == null) {
            return;
        }
        if (!iMiddlewareUserCenterUser.isLogin()) {
            Context context = this.context;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setSource("comment_live");
            builder.setFromType(-1);
            iMiddlewareUserCenterUser.login(context, builder.build()).compose(getAutoUnbindTransformer()).subscribe(new LiveEmptyObserver());
            C1578250r40.LJ(UGCMonitor.EVENT_COMMENT, "not login", null);
            return;
        }
        if (iMiddlewareUserCenterUser.interceptOperation(LiveInteractFunction.COMMENT)) {
            C1578250r40.LJ(UGCMonitor.EVENT_COMMENT, "UserCenter intercept", null);
            return;
        }
        if (this.v) {
            RxBus.LIZJ().LIZ(new C1525705rQ(true, 0));
            this.v = false;
        }
        C1576430r14 c1576430r14 = this.x;
        if (c1576430r14 == null) {
            C1578250r40.LJ(UGCMonitor.EVENT_COMMENT, "comment presenter is null", null);
            return;
        }
        if (z) {
            ISendCommentEvent.Sender sender = ISendCommentEvent.Sender.CommentWidget;
            String str2 = this.f3447t;
            HashMap map2 = new HashMap();
            map2.put("live.intent.extra.ENTER_LIVE_SOURCE", str2);
            map2.put("money", Long.valueOf(j));
            map2.put("is_from_click_event", Boolean.valueOf(c1575680qzr.LIZLLL));
            map2.put("start_send_time", Long.valueOf(c1575680qzr.LJ));
            c1576430r14.LJJJJZI(new SendBarrageEvent(str, i, sender, map2, imageRelatedInfo, mentionInfo));
            return;
        }
        ISendCommentEvent.Sender sender2 = ISendCommentEvent.Sender.CommentWidget;
        String str3 = this.f3447t;
        HashMap map3 = new HashMap();
        map3.put("live.intent.extra.ENTER_LIVE_SOURCE", str3);
        map3.put("from_voice_panel", Boolean.valueOf(z2));
        map3.put("quickCommentType", quickCommentTypeEnum);
        map3.put("is_from_comment_operate_copy", Boolean.valueOf(z3));
        map3.put("comment_send_params", c1575680qzr);
        map3.put("request_source", c1575680qzr.LIZIZ);
        map3.put("start_send_time", Long.valueOf(c1575680qzr.LJ));
        if (map != null) {
            if (map.containsKey("at_user_id")) {
                map3.put("at_user_id", map.get("at_user_id"));
            }
            if (map.containsKey(PushMessageHelper.MESSAGE_TYPE)) {
                map3.put(PushMessageHelper.MESSAGE_TYPE, map.get(PushMessageHelper.MESSAGE_TYPE));
            }
            if (map.containsKey("is_settled")) {
                map3.put("is_settled", map.get("is_settled"));
            }
            if (map.containsKey("is_shortcut_message")) {
                map3.put("is_shortcut_message", map.get("is_shortcut_message"));
            }
            if (map.containsKey("input_comment_type")) {
                map3.put("input_comment_type", map.get("input_comment_type"));
            }
            if (map.containsKey("is_from_click_event")) {
                map3.put("is_from_click_event", map.get("is_from_click_event"));
            }
            if (map.containsKey("is_self_click_send")) {
                map3.put("is_self_click_send", map.get("is_self_click_send"));
            }
            if (map.containsKey("jsb_track_params")) {
                Object obj = map.get("jsb_track_params");
                if (obj instanceof JsonObject) {
                    JsonObject jsonObject = (JsonObject) obj;
                    for (String str4 : jsonObject.keySet()) {
                        JsonElement jsonElement = jsonObject.get(str4);
                        if (jsonElement != null) {
                            try {
                                map3.put(str4, jsonElement.getAsString());
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.CommentPresenter", "sendComment", "java/lang/Exception", ProfileManager.VERSION);
                                SafetyGuard.ensureNotReachHere("CommentPresenter", "parse jsb track params failed", e);
                            }
                        }
                    }
                }
            }
        }
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
        if (iMiddlewareRoomService != null && (intentRecognition = iMiddlewareRoomService.getIntentRecognition()) != null) {
            map3.put("intent_recognition", intentRecognition);
        }
        c1576430r14.LJJJLIIL(new SendTextEvent(str, sender2, map3, imageRelatedInfo, mentionInfo, false));
    }
}
