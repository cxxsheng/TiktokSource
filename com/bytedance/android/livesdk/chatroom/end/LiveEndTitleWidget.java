package com.bytedance.android.livesdk.chatroom.end;

import X.C04YF;
import X.C0B26;
import X.C0B36;
import X.C1131104Nu;
import X.C1423605ax;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1639130seC;
import X.C1807506vm;
import X.C21058117Ma;
import X.C21058217Mb;
import X.C21058317Mc;
import X.C21058417Md;
import X.C21058517Me;
import X.C21058617Mf;
import X.C274780Aj3;
import X.C919980ZwH;
import X.C925260a4n;
import X.C940780aTp;
import X.C940830aTu;
import X.C946920adj;
import X.C946930adk;
import X.C947000adr;
import X.C947320aeN;
import X.InterfaceC1162204Zt;
import X.InterfaceC1407340mcL;
import X.InterfaceC1698806eF;
import X.InterfaceC1807706vo;
import X.InterfaceC918970Zue;
import X.InterfaceC944200aZL;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.announce.SimpleAnnouncementInfo;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.api.AppointmentApi;
import com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndingReplayInfo;
import com.bytedance.android.livesdk.config.LIVE_END_DYNAMIC;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_COUNT_DOWN;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_WINDOW_CARD_NEW_TYPE;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.drawsomething.LoopCountModifyingBackend;
import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;
import com.bytedance.android.livesdk.end.EcomWindowRankItem;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.WindowCardType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveEndTitleWidget extends LiveRecyclableWidget implements InterfaceC1807706vo, InterfaceC1698806eF<KVData>, InterfaceC1407340mcL {
    public static final /* synthetic */ int p2 = 0;
    public TextView A;
    public View B;
    public ImageView C;
    public boolean C1;
    public TextView D;
    public Long E;
    public boolean F;
    public TextView G;
    public TextView H;
    public final List<SimpleDraweeView> H0;
    public Disposable H1;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f6267J;
    public View K;
    public TextView L;
    public String L0;
    public long L1;
    public TextView M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public C0B26 f6268O;
    public View P;
    public int P0;
    public Map<String, String> P1;
    public LinearLayout Q;
    public ImageView R;
    public TextView S;
    public boolean T;
    public LiveEndPageData T1;
    public boolean U;
    public LiveEndInfo V;
    public int V0;
    public long V1;
    public C1807506vm W;

    /* renamed from: X, reason: collision with root package name */
    public ConstraintLayout f6269X;

    /* renamed from: Y, reason: collision with root package name */
    public TextView f6270Y;
    public TextView Z;
    public int b1;
    public final LinkedList<C940830aTu> b2;
    public final boolean e;
    public final boolean f;
    public final long g;
    public Disposable g1;
    public C947000adr g2;
    public final long h;
    public final List<String> i;
    public int j;
    public Disposable k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f6271m;
    public View n;
    public Boolean o;
    public Map<String, View> p;
    public IMiddlewareUserCenter p1;
    public Map<String, List<View>> q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C947320aeN f6272t;
    public HSImageView u;
    public final CompositeDisposable u1;
    public TextView v;
    public long v1;
    public HSImageView w;
    public TextView x;
    public Boolean x1;
    public View y;
    public boolean y1;
    public ImageView z;
    public final float a = 26.0f;
    public final long b = 200;
    public final long c = PageSessionHandleDelay.DEFAULT;
    public long d = LIVE_END_PAGE_COUNT_DOWN.INSTANCE.getValue().longValue() + 1;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0946  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0963  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0a32  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017a  */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v103, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v105, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v114 */
    /* JADX WARN: Type inference failed for: r3v115 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v119 */
    /* JADX WARN: Type inference failed for: r3v299 */
    /* JADX WARN: Type inference failed for: r3v300 */
    /* JADX WARN: Type inference failed for: r3v301 */
    /* JADX WARN: Type inference failed for: r3v302 */
    /* JADX WARN: Type inference failed for: r3v303 */
    /* JADX WARN: Type inference failed for: r3v304 */
    /* JADX WARN: Type inference failed for: r3v305 */
    /* JADX WARN: Type inference failed for: r3v71, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v83, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v91, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v95, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v97, types: [android.view.View] */
    @Override // X.InterfaceC1698806eF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(com.bytedance.ies.sdk.widgets.KVData r25) {
        /*
            Method dump skipped, instructions count: 2782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.onChanged(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3e6a;
        }
        return R.layout.__res_0x7f0d3e69;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.unRegisterUgDialog(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.g1;
        if (disposable != null) {
            Intrinsics.checkNotNull(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.g1;
                Intrinsics.checkNotNull(disposable2);
                disposable2.dispose();
            }
        }
        Disposable disposable3 = this.k;
        if (disposable3 != null) {
            Intrinsics.checkNotNull(disposable3);
            if (!disposable3.isDisposed()) {
                Disposable disposable4 = this.k;
                Intrinsics.checkNotNull(disposable4);
                disposable4.dispose();
            }
        }
        Lh();
    }

    public final void Eh() {
        C0B26 c0b26 = this.f6268O;
        if (c0b26 != null && c0b26.getVisibility() == 0) {
            C0B26 c0b262 = this.f6268O;
            if (c0b262 != null) {
                c0b262.LJFF();
                return;
            }
            return;
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_leavescene_tablive_guide_show", MapsKt__MapsKt.mapOf(TuplesKt.to("guide_scene", "room_end"), TuplesKt.to("guide_position", String.valueOf(this.P0 + 1))), C274780Aj3.class, Room.class);
    }

    public final void Lh() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o4__res_0x7f0a64b0).getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o4__res_0x7f0a64b0).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o4__res_0x7f0a64b0).setTranslationY(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o5e).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o5e).setAlpha(1.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o5e).setTranslationY(0.0f);
        }
    }

    public final void Mh() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (C925260a4n.LIZ()) {
            View view = this.N;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
                view = null;
            }
            if (!(view instanceof FrameLayout)) {
                view = null;
            }
            if (view != null) {
                UIUtils.setViewVisibility(this.f6268O, 8);
                UIUtils.setViewVisibility(this.P, 0);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.width = -1;
                    marginLayoutParams.height = -2;
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
            View view3 = this.N;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
                view3 = null;
            }
            UIUtils.setViewVisibility(view3, 0);
            View view4 = this.N;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
            } else {
                view2 = view4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 232));
        }
    }

    public final boolean Nh() {
        EndingPageGuideCardInfo guideCardInfo;
        LiveEndInfo liveEndInfo;
        EndingPageGuideCardInfo guideCardInfo2;
        EcomWindowRankGuideCardData windowRankData;
        LiveEndInfo liveEndInfo2;
        EndingPageGuideCardInfo guideCardInfo3;
        EcomWindowRankGuideCardData windowRankData2;
        List<EcomWindowRankItem> rankItems;
        LiveEndInfo liveEndInfo3 = this.V;
        if (liveEndInfo3 != null && (guideCardInfo = liveEndInfo3.getGuideCardInfo()) != null) {
            Long cardType = guideCardInfo.getCardType();
            long type = WindowCardType.WINDOW_RANK.getType();
            if (cardType != null && cardType.longValue() == type && (liveEndInfo = this.V) != null && (guideCardInfo2 = liveEndInfo.getGuideCardInfo()) != null && (windowRankData = guideCardInfo2.getWindowRankData()) != null && windowRankData.getRankItems() != null && (liveEndInfo2 = this.V) != null && (guideCardInfo3 = liveEndInfo2.getGuideCardInfo()) != null && (windowRankData2 = guideCardInfo3.getWindowRankData()) != null && (rankItems = windowRankData2.getRankItems()) != null && rankItems.size() >= 3 && !PadConfigUtils.LIZJ() && Intrinsics.areEqual(LIVE_END_PAGE_WINDOW_CARD_NEW_TYPE.INSTANCE.getValue(), Boolean.FALSE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Function0<Unit> onUnloadCallback;
        Disposable disposable;
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0f8));
        }
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jbj)).cancelAnimation();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(new C21058617Mf(this));
        }
        Disposable disposable2 = this.g1;
        if (disposable2 != null) {
            Intrinsics.checkNotNull(disposable2);
            if (disposable2.isDisposed() && (disposable = this.g1) != null) {
                disposable.dispose();
            }
        }
        Disposable disposable3 = this.k;
        if (disposable3 != null) {
            Intrinsics.checkNotNull(disposable3);
            if (disposable3.isDisposed()) {
                Disposable disposable4 = this.k;
                Intrinsics.checkNotNull(disposable4);
                disposable4.dispose();
            }
        }
        this.u1.clear();
        LiveEndPageData liveEndPageData = this.T1;
        if (liveEndPageData != null && (onUnloadCallback = liveEndPageData.getOnUnloadCallback()) != null) {
            onUnloadCallback.invoke();
        }
        if (Intrinsics.areEqual(this.x1, Boolean.TRUE)) {
            xh();
        }
        C0B26 c0b26 = this.f6268O;
        if (c0b26 != null) {
            c0b26.LJIIL();
        }
    }

    public final void xh() {
        EndingPageAnchorInfo anchorInfo;
        String idString;
        Room room;
        String idStr;
        OfficialChannelInfo officialChannelInfo;
        HashMap map = new HashMap();
        LiveEndInfo liveEndInfo = this.V;
        if (liveEndInfo != null && (anchorInfo = liveEndInfo.getAnchorInfo()) != null) {
            User owner = null;
            if (this.y1) {
                Room room2 = anchorInfo.getRoom();
                if (room2 != null && (officialChannelInfo = room2.officialChannelInfo) != null) {
                    owner = officialChannelInfo.channelUser;
                }
            } else {
                Room room3 = anchorInfo.getRoom();
                if (room3 != null) {
                    owner = room3.getOwner();
                }
            }
            String str = "";
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            map.put("anchor_id", idString);
            if (anchorInfo.getRoom() != null && (room = anchorInfo.getRoom()) != null && (idStr = room.getIdStr()) != null) {
                str = idStr;
            }
            map.put("room_id", str);
        }
        map.put("duration", String.valueOf(System.currentTimeMillis() - this.V1));
        MiddlewareLiveLogger.inst().sendLog("livesdk_finish_page_duration", map, C274780Aj3.class, Room.class);
    }

    public LiveEndTitleWidget() {
        C1131104Nu c1131104Nu = C1131104Nu.LIZ;
        this.e = c1131104Nu.getValue().LIZLLL();
        this.f = c1131104Nu.getValue().LIZ();
        this.g = c1131104Nu.getValue().LIZJ();
        this.h = c1131104Nu.getValue().LIZIZ() * 1000;
        this.i = c1131104Nu.getValue().LJ();
        this.o = Boolean.FALSE;
        this.r = 18;
        this.H0 = new ArrayList();
        this.u1 = new CompositeDisposable();
        this.x1 = Boolean.TRUE;
        this.L1 = -1L;
        this.b2 = new LinkedList<>();
    }

    public final void Fh(boolean z) {
        DataCenter dataCenter;
        if (C940780aTp.LIZ.getValue().booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("status_end_tablive_guide_show", Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC1807706vo
    public final void a6(Throwable th) {
        if (!this.isViewValid) {
            return;
        }
        if (th instanceof ApiServerException) {
            C1478810oTc.LIZIZ(this.context, ((ApiServerException) th).getPrompt());
        } else {
            C1478810oTc.LIZ(this.context, R.string.__res_0x7f11a152);
        }
    }

    public static boolean vh(Long l) {
        if (l != null && l.longValue() != 0 && l.longValue() != 3 && l.longValue() != 2 && l.longValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1407340mcL
    public final void LE(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        if (this.b2.isEmpty()) {
            return;
        }
        while (!this.b2.isEmpty()) {
            C940830aTu c940830aTuPop = this.b2.pop();
            if (c940830aTuPop.LIZJ == 2 && zBooleanValue) {
                wh(c940830aTuPop.LIZIZ, false);
            }
        }
    }

    public final void Hh(boolean z) {
        if (z) {
            ImageView imageView = this.z;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0842df);
            }
            TextView textView = this.A;
            if (textView != null) {
                textView.setText("已预约");
            }
            TextView textView2 = this.A;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f061f03));
                return;
            }
            return;
        }
        ImageView imageView2 = this.z;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f0842e0);
        }
        TextView textView3 = this.A;
        if (textView3 != null) {
            textView3.setText("预约直播");
        }
        TextView textView4 = this.A;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.white));
    }

    public final void Lg(Boolean bool) {
        Disposable disposable;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o4__res_0x7f0a64b0).getVisibility() == 0) {
                Disposable disposable2 = this.g1;
                if (disposable2 != null) {
                    Intrinsics.checkNotNull(disposable2);
                    if (!disposable2.isDisposed() && (disposable = this.g1) != null) {
                        disposable.dispose();
                    }
                }
                Disposable disposable3 = this.k;
                if (disposable3 != null) {
                    Intrinsics.checkNotNull(disposable3);
                    if (!disposable3.isDisposed()) {
                        Disposable disposable4 = this.k;
                        Intrinsics.checkNotNull(disposable4);
                        disposable4.dispose();
                        Lh();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Disposable disposable5 = this.g1;
        if (disposable5 == null || !disposable5.isDisposed() || !Intrinsics.areEqual(this.x1, bool2)) {
            return;
        }
        this.g1 = th(this.v1, 0L, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // X.InterfaceC1807706vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Te(com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair r4) {
        /*
            r3 = this;
            java.lang.Class<com.bytedance.android.live.customize.IInternalFollowTool> r0 = com.bytedance.android.live.customize.IInternalFollowTool.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.customize.IInternalFollowTool r2 = (com.bytedance.android.live.customize.IInternalFollowTool) r2
            boolean r0 = r4 instanceof X.C1485210odw
            r1 = 0
            if (r0 == 0) goto L57
            X.0odw r4 = (X.C1485210odw) r4
        Lf:
            if (r2 == 0) goto L25
            com.bytedance.android.livesdk.chatroom.model.LiveEndInfo r0 = r3.V
            if (r0 == 0) goto L1f
            com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L1f
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r0.getRoom()
        L1f:
            boolean r0 = r2.shouldTreatAsFollowed(r1, r4)
            if (r0 == 0) goto L4f
        L25:
            android.view.View r1 = r3.contentView
            r0 = 2131378226(0x7f0a4032, float:1.8376678E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 8
            r1.setVisibility(r0)
            android.view.View r0 = r3.contentView
            r2 = 2131378187(0x7f0a400b, float:1.83766E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            com.airbnb.lottie.LottieAnimationView r1 = (com.airbnb.lottie.LottieAnimationView) r1
            r0 = 0
            r1.loop(r0)
            android.view.View r0 = r3.contentView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)
            com.airbnb.lottie.LottieAnimationView r0 = (com.airbnb.lottie.LottieAnimationView) r0
            r0.playAnimation()
        L4f:
            android.content.Context r1 = r3.context
            java.lang.String r0 = "关注成功"
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LJIILL(r1, r0)
            return
        L57:
            r4 = r1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.Te(com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Dh(java.lang.String r9) {
        /*
            r8 = this;
            com.bytedance.android.livesdk.chatroom.model.LiveEndInfo r0 = r8.V
            r7 = 0
            if (r0 == 0) goto L97
            com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L97
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r0.getRoom()
        Lf:
            java.lang.String r5 = "0"
            if (r6 == 0) goto L19
            java.lang.String r3 = r6.getOwnerUserIdString()
            if (r3 != 0) goto L1a
        L19:
            r3 = r5
        L1a:
            boolean r0 = r8.y1
            if (r0 == 0) goto L8e
            if (r6 == 0) goto L95
            com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo r0 = r6.officialChannelInfo
            if (r0 == 0) goto L95
            com.bytedance.android.live.base.model.user.User r4 = r0.channelUser
        L26:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "EVENT_ORIGIN_FEATURE"
            java.lang.String r0 = "TEMAI"
            r2.put(r1, r0)
            java.lang.String r1 = "store_type"
            java.lang.String r0 = "window"
            r2.put(r1, r0)
            java.lang.String r0 = "author_id"
            r2.put(r0, r3)
            java.lang.String r1 = "entrance_location"
            java.lang.String r0 = "live_finish_page"
            r2.put(r1, r0)
            r3 = 0
            if (r4 == 0) goto L57
            if (r6 == 0) goto L4e
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r7 = r6.getRoomAuthStatus()
        L4e:
            boolean r1 = r4.isFollowingByRoomAuth(r7)
            r0 = 1
            if (r1 != r0) goto L57
            java.lang.String r5 = "1"
        L57:
            java.lang.String r0 = "follow_status"
            r2.put(r0, r5)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r0 = r1.getFilter(r0)
            if (r0 == 0) goto L76
            java.util.Map r1 = r0.getMap()
            if (r1 == 0) goto L76
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r1 = r1.get(r0)
            if (r1 != 0) goto L78
        L76:
            java.lang.String r1 = ""
        L78:
            java.lang.String r0 = "store_source_page"
            r2.put(r0, r1)
            java.lang.String r1 = "store_group_type"
            java.lang.String r0 = "live"
            r2.put(r1, r0)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r1.sendLogNoPrefix(r9, r2, r0)
            return
        L8e:
            if (r6 == 0) goto L95
            com.bytedance.android.live.base.model.user.User r4 = r6.getOwner()
            goto L26
        L95:
            r4 = r7
            goto L26
        L97:
            r6 = r7
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.Dh(java.lang.String):void");
    }

    public final void Ih(boolean z) {
        LinearLayout linearLayout = this.Q;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeContainerLl");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 8) {
            LinearLayout linearLayout3 = this.Q;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeContainerLl");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.setVisibility(8);
        }
        if (z) {
            TextView textView = this.D;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a103));
            }
            if (C1639130seC.LIZ(C1621630sBy.LJI())) {
                TextView textView2 = this.D;
                if (textView2 != null) {
                    LayoutParamExtensionsKt.LJIILIIL(textView2, C1621630sBy.LIZJ(12.0f));
                }
            } else {
                TextView textView3 = this.D;
                if (textView3 != null) {
                    LayoutParamExtensionsKt.LJIIL(textView3, C1621630sBy.LIZJ(12.0f));
                }
            }
            ImageView imageView = this.C;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.C;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (C1639130seC.LIZ(C1621630sBy.LJI())) {
            TextView textView4 = this.D;
            if (textView4 != null) {
                LayoutParamExtensionsKt.LJIILIIL(textView4, C1621630sBy.LIZJ(5.0f));
            }
        } else {
            TextView textView5 = this.D;
            if (textView5 != null) {
                LayoutParamExtensionsKt.LJIIL(textView5, C1621630sBy.LIZJ(5.0f));
            }
        }
        TextView textView6 = this.D;
        if (textView6 == null) {
            return;
        }
        textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a101));
    }

    public final void Jg(LiveEndInfo liveEndInfo) {
        String countStr;
        Room room;
        TextView textView;
        EndingPageAnchorInfo anchorInfo = liveEndInfo.getAnchorInfo();
        if (anchorInfo != null && (room = anchorInfo.getRoom()) != null) {
            long finishTime = room.getFinishTime();
            if (finishTime != 0 && (textView = this.l) != null) {
                Object[] objArr = new Object[1];
                Calendar calendar = Calendar.getInstance();
                int i = calendar.get(6);
                Date date = new Date(finishTime * 1000);
                calendar.setTime(date);
                int i2 = i - calendar.get(6);
                String strRelease = new SimpleDateFormat("HH:mm").format(date);
                if (i2 == 0) {
                    Intrinsics.checkNotNull(strRelease);
                } else if (i2 == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("昨天 ");
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                } else if (i2 <= 7) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i2);
                    sb2.append("天前");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = new SimpleDateFormat("yyyy/MM/dd").format(date);
                    Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
                }
                objArr[0] = strRelease;
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a105, objArr));
            }
        }
        TextView textView2 = this.f6271m;
        if (textView2 != null) {
            EndingPageAnchorInfo anchorInfo2 = liveEndInfo.getAnchorInfo();
            if (anchorInfo2 == null || (countStr = anchorInfo2.getCountStr()) == null) {
                countStr = "";
            }
            textView2.setText(countStr);
        }
    }

    public final void Jh(LiveEndingReplayInfo liveEndingReplayInfo) {
        if (liveEndingReplayInfo == null) {
            return;
        }
        UIUtils.setText((TextView) findViewById(R.id.o5c), liveEndingReplayInfo.getReplayHit());
        TextView textView = (TextView) findViewById(R.id.o4__res_0x7f0a64b2);
        DraweeView draweeView = (DraweeView) findViewById(R.id.o5b);
        UIUtils.setViewVisibility(findViewById(R.id.o5d), 0);
        int replayStatus = liveEndingReplayInfo.getReplayStatus();
        if (replayStatus != 0) {
            if (replayStatus != 1) {
                if (replayStatus == 2) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_finish_replay_entrance_show", Room.class, C274780Aj3.class);
                    textView.setVisibility(0);
                    textView.setText("观看回放");
                    textView.setBackgroundResource(R.drawable.__res_0x7f0862fd);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS17S0200000_3(liveEndingReplayInfo, this, 24));
                    return;
                }
                return;
            }
            draweeView.setVisibility(0);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0z4a
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    super.onFinalImageSet(str, obj, animatable);
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        animatedDrawable2.setAnimationBackend(new LoopCountModifyingBackend(animatedDrawable2.getAnimationBackend(), UserPublishActiveness.INVALID_VALUE));
                    }
                }
            });
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZJ());
            draweeView.setController(pipelineDraweeControllerBuilder.build());
            return;
        }
        UIUtils.setViewVisibility(findViewById(R.id.o5d), 8);
    }

    public final void Kg(EcomWindowRankGuideCardData ecomWindowRankGuideCardData) {
        int i;
        List listTake;
        Object objFirstOrNull;
        Dh("show_store_entrance");
        ConstraintLayout constraintLayout = this.f6269X;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("windowRankContainer");
            constraintLayout = null;
        }
        UtilityKotlinExtentionsKt.LJIL(constraintLayout);
        String cardText = ecomWindowRankGuideCardData.getCardText();
        if (cardText != null) {
            TextView textView = this.f6270Y;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                textView = null;
            }
            textView.setText(cardText);
        }
        String jumpTipText = ecomWindowRankGuideCardData.getJumpTipText();
        if (jumpTipText != null) {
            TextView textView2 = this.Z;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jumpText");
                textView2 = null;
            }
            textView2.setText(jumpTipText);
        }
        List<EcomWindowRankItem> rankItems = ecomWindowRankGuideCardData.getRankItems();
        if (rankItems != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = rankItems.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((EcomWindowRankItem) next).getProductImgs() != null && (!r0.isEmpty())) {
                    arrayList.add(next);
                }
            }
            if (arrayList.size() >= 3 && (listTake = CollectionsKt___CollectionsKt.take(arrayList, 3)) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                Iterator it2 = listTake.iterator();
                while (it2.hasNext()) {
                    List<String> productImgs = ((EcomWindowRankItem) it2.next()).getProductImgs();
                    if (productImgs != null) {
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) productImgs);
                    } else {
                        objFirstOrNull = null;
                    }
                    arrayList2.add(objFirstOrNull);
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ImageLoader.LJIILL((SimpleDraweeView) ((ArrayList) this.H0).get(i), (String) next2);
                    i = i2;
                }
            }
        }
        ConstraintLayout constraintLayout3 = this.f6269X;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("windowRankContainer");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new ACListenerS17S0200000_3(ecomWindowRankGuideCardData, this, 23));
    }

    public final Map<String, String> uh(Room room) {
        String str;
        String str2;
        String str3;
        Long lValueOf;
        List<Integer> listLIZJ;
        String idString;
        Map<String, String> map;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str4 = "";
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("enter_from_merge")) == null) {
            str = "";
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from_merge", str);
        pairArr[1] = TuplesKt.to("enter_method", "live_end");
        IUser iUserAuthor = room.author();
        if (iUserAuthor != null && (idString = iUserAuthor.getIdString()) != null) {
            str4 = idString;
        }
        pairArr[2] = TuplesKt.to("anchor_id", str4);
        C947320aeN c947320aeN = this.f6272t;
        if (c947320aeN != null && (listLIZJ = c947320aeN.LIZJ()) != null && (!listLIZJ.isEmpty())) {
            str2 = "multiple";
        } else {
            str2 = "single";
        }
        pairArr[3] = TuplesKt.to("announce_type", str2);
        if (this.s) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_able_click", str3);
        C947320aeN c947320aeN2 = this.f6272t;
        if (c947320aeN2 != null) {
            lValueOf = Long.valueOf(c947320aeN2.LIZ());
        } else {
            lValueOf = null;
        }
        pairArr[5] = TuplesKt.to("appointment_id", String.valueOf(lValueOf));
        pairArr[6] = TuplesKt.to("is_anchor", "0");
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zh(java.lang.String r6) {
        /*
            r5 = this;
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.bytedance.android.livesdk.chatroom.model.LiveEndInfo r0 = r5.V
            if (r0 == 0) goto L47
            com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo r3 = r0.getAnchorInfo()
            if (r3 == 0) goto L47
            boolean r0 = r5.y1
            if (r0 == 0) goto L74
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.getRoom()
            if (r0 == 0) goto L7f
            com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo r0 = r0.officialChannelInfo
            if (r0 == 0) goto L7f
            com.bytedance.android.live.base.model.user.User r0 = r0.channelUser
        L1f:
            java.lang.String r2 = ""
            if (r0 == 0) goto L29
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto L2a
        L29:
            r1 = r2
        L2a:
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.getRoom()
            if (r0 == 0) goto L42
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.getRoom()
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.getIdStr()
            if (r0 == 0) goto L42
            r2 = r0
        L42:
            java.lang.String r0 = "room_id"
            r4.put(r0, r2)
        L47:
            java.lang.String r0 = "exit_type"
            r4.put(r0, r6)
            int r0 = r5.V0
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_contribution_show"
            r4.put(r0, r1)
            int r0 = r5.b1
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_ranklist_show"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_finish_exit"
            r3.sendLog(r0, r4, r2)
            return
        L74:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.getRoom()
            if (r0 == 0) goto L7f
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            goto L1f
        L7f:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.zh(java.lang.String):void");
    }

    public final void Ah(String str) {
        Room room;
        String str2;
        String string;
        Object obj;
        SimpleAnnouncementInfo simpleAnnouncementInfo;
        EndingPageAnchorInfo anchorInfo;
        Room room2;
        Pair<Integer, String> livePushOpenType;
        String second;
        EndingPageAnchorInfo anchorInfo2;
        Room room3;
        SimpleAnnouncementInfo simpleAnnouncementInfo2;
        SimpleAnnouncementInfo simpleAnnouncementInfo3;
        List<Integer> list;
        EndingPageAnchorInfo anchorInfo3;
        HashMap map = new HashMap();
        map.put("enter_method", "live_end");
        LiveEndInfo liveEndInfo = this.V;
        String ownerUserIdString = null;
        if (liveEndInfo != null && (anchorInfo3 = liveEndInfo.getAnchorInfo()) != null) {
            room = anchorInfo3.getRoom();
        } else {
            room = null;
        }
        Room room4 = (Room) ModelXCastToKt.toModel(room);
        if (room4 != null && (simpleAnnouncementInfo3 = room4.announcementInfo) != null && (list = simpleAnnouncementInfo3.scheduleWeekdays) != null && (!list.isEmpty())) {
            str2 = "multiple";
        } else {
            str2 = "single";
        }
        map.put("announce_type", str2);
        LiveEndInfo liveEndInfo2 = this.V;
        String str3 = "";
        if (liveEndInfo2 == null || (anchorInfo2 = liveEndInfo2.getAnchorInfo()) == null || (room3 = anchorInfo2.getRoom()) == null || (simpleAnnouncementInfo2 = room3.announcementInfo) == null || (string = Long.valueOf(simpleAnnouncementInfo2.appointmentId).toString()) == null) {
            string = "";
        }
        map.put("appointment_id", string);
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null && (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) != null && (second = livePushOpenType.getSecond()) != null) {
            str3 = second;
        }
        map.put("push_open_type", str3);
        String strLIZ = C1423605ax.LIZ();
        LiveEndInfo liveEndInfo3 = this.V;
        if (liveEndInfo3 != null && (anchorInfo = liveEndInfo3.getAnchorInfo()) != null && (room2 = anchorInfo.getRoom()) != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        }
        String str4 = "0";
        if (!Intrinsics.areEqual(strLIZ, ownerUserIdString)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        if (room4 != null && (simpleAnnouncementInfo = room4.announcementInfo) != null && !simpleAnnouncementInfo.subscribed) {
            str4 = ProfileManager.VERSION;
        }
        map.put("is_able_click", str4);
        try {
            map.put("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", UserIdCompat.Companion.toUserIdCompatibleType(ownerUserIdString))))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.liv134", "llivann1care", "java/lang/Exception", ProfileManager.VERSION);
        }
        MiddlewareLiveLogger.inst().sendLog(str, map, Room.class, new C274780Aj3());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(com.bytedance.android.livesdk.chatroom.model.LiveEndInfo r19) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.Ig(com.bytedance.android.livesdk.chatroom.model.LiveEndInfo):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Boolean boolValueOf;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Observable observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        C0B36 liveOntologyRecord;
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter)) != null) {
            boolValueOf = Boolean.valueOf(dataCenterCommonFieldsCommon.isAnchor());
        } else {
            boolValueOf = null;
        }
        this.o = boolValueOf;
        this.p1 = C1423605ax.LIZIZ();
        View view = this.n;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 553));
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setContentDescription(this.context.getResources().getString(R.string.__res_0x7f11959f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jci), new ACListenerS41S0100000_3(this, 106));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jci).setContentDescription(this.context.getResources().getString(R.string.__res_0x7f11a3d1));
        HSImageView hSImageView = this.u;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAvatarIv");
            hSImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS59S0100000_22(this, 15));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_live_end_fragment_visible", new C21058117Ma(this));
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_is_refresh", new C21058217Mb(this));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("data_is_scroll", new C21058317Mc(this));
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observeForever("data_live_end_info", new C21058417Md(this));
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observeForever("data_live_end_page_refresh", new C21058517Me(this));
        }
        this.W = new C1807506vm();
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jbj)).setAnimation("ttlive_live_end_follow.json");
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jbj)).addAnimatorListener(new Animator.AnimatorListener() { // from class: X.05LS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LiveEndTitleWidget liveEndTitleWidget = this.a;
                if (liveEndTitleWidget.isViewValid && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(liveEndTitleWidget.contentView, R.id.jbj).getVisibility() == 0) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id.jbj)).setVisibility(8);
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id.jci)).setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LiveEndTitleWidget liveEndTitleWidget = this.a;
                if (liveEndTitleWidget.isViewValid && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(liveEndTitleWidget.contentView, R.id.jbj).getVisibility() == 0) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id.jbj)).setVisibility(8);
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.contentView, R.id.jci)).setVisibility(8);
                }
            }
        });
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(LiveEvent.class).as(autoDispose())).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 148), 51));
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
        if (iMiddlewareRoomService != null && (liveOntologyRecord = iMiddlewareRoomService.getLiveOntologyRecord()) != null) {
            liveOntologyRecord.LIZIZ();
        }
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) middlewareRoomContextLIZ.i8.LIZ(middlewareRoomContextLIZ, MiddlewareRoomContext.z8[289])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS886S0100000_2(this, 65), 51));
        }
        this.V1 = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewGroup viewGroupLJIILLIIL;
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o5e);
        this.f6271m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o5h);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o48);
        View viewFindViewById = findViewById(R.id.user_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.u = (HSImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.user_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.v = (TextView) viewFindViewById2;
        this.w = (HSImageView) findViewById(R.id._33e_res_0x7f0ac2ff);
        View viewFindViewById3 = findViewById(R.id.am7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.x = (TextView) viewFindViewById3;
        if (!PadConfigUtils.LIZJ()) {
            this.y = findViewById(R.id.oii);
            this.z = (ImageView) findViewById(R.id.zel);
            this.A = (TextView) findViewById(R.id.zei);
            this.B = findViewById(R.id.oij);
            this.C = (ImageView) findViewById(R.id.oik);
            this.D = (TextView) findViewById(R.id.oil);
        }
        View viewFindViewById4 = findViewById(R.id.xri);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.G = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.xre);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.H = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.I = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.xrf);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.f6267J = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.jbj);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.K = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.v4y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.L = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.v4w);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.M = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.o_m_res_0x7f0a6600);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.N = viewFindViewById11;
        if (C946920adj.LIZ.getValue().booleanValue()) {
            View view = this.N;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
                view = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_l_res_0x7f0a65ff);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ImageModel imageModel = new ImageModel();
                imageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(C946930adk.LIZ.getValue()));
                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.kdz), imageModel, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        } else {
            View view2 = this.N;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
                view2 = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.o_k_res_0x7f0a65fe);
        }
        this.P = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewFindViewById12 = findViewById(R.id.alr);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.Q = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.zek);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.R = (ImageView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.zeh);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.S = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.vna);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.f6269X = (ConstraintLayout) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.vne);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.f6270Y = (TextView) viewFindViewById16;
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id.vm9), "findViewById(...)");
        View viewFindViewById17 = findViewById(R.id.vm__res_0x7f0a8de0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.Z = (TextView) viewFindViewById17;
        List<SimpleDraweeView> list = this.H0;
        View viewFindViewById18 = findViewById(R.id.vm_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        ((ArrayList) list).add(viewFindViewById18);
        List<SimpleDraweeView> list2 = this.H0;
        View viewFindViewById19 = findViewById(R.id.vm__res_0x7f0a8de2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        ((ArrayList) list2).add(viewFindViewById19);
        List<SimpleDraweeView> list3 = this.H0;
        View viewFindViewById20 = findViewById(R.id.vm__res_0x7f0a8de3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        ((ArrayList) list3).add(viewFindViewById20);
        this.C1 = false;
        if (LIVE_END_DYNAMIC.INSTANCE.getValue().booleanValue()) {
            this.p = new LinkedHashMap();
            this.q = new LinkedHashMap();
            Map<String, View> map = this.p;
            TextView textView = this.l;
            TextView textView2 = this.f6271m;
            View view3 = this.contentView;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.user_name_container);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            TextView textView3 = this.x;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorPredictionTv");
                textView3 = null;
            }
            LinearLayout linearLayout = this.Q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeContainerLl");
                linearLayout = null;
            }
            View view4 = this.f6267J;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selfRankContainer");
                view4 = null;
            }
            View view5 = this.contentView;
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.v7g);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            View view6 = this.N;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
                view6 = null;
            }
            View view7 = this.contentView;
            if (view7 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view7)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJIILLIIL, R.id.o5a);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            View view8 = this.contentView;
            if (view8 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.o5d);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            }
            ConstraintLayout constraintLayout = this.f6269X;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("windowRankContainer");
                constraintLayout = null;
            }
            View view9 = this.y;
            View view10 = this.B;
            if (map != null) {
                map.put(MiPushMessage.KEY_TITLE, textView);
                map.put("count", textView2);
                map.put("name", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                map.put("prediction", textView3);
                map.put("subscription", linearLayout);
                map.put("rank", view4);
                map.put("reservation", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                map.put("live_tab", view6);
                map.put("recommend", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                map.put("replay", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                map.put("window", constraintLayout);
                map.put("appointment_v2", view9);
                map.put("open_push", view10);
            }
            Map<String, List<View>> map2 = this.q;
            HSImageView hSImageView = this.u;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userAvatarIv");
                hSImageView = null;
            }
            View view11 = this.K;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followView");
                view11 = null;
            }
            View view12 = this.contentView;
            if (view12 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.jci);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
            }
            if (map2 != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(hSImageView);
                arrayList.add(view11);
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                map2.put("avatar", arrayList);
            }
        }
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.registerUgDialog(this);
        }
    }

    public static void Bh(String str, HashMap map) {
        MiddlewareLiveLogger.inst().sendLog(str, map, Room.class, new C274780Aj3());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ch(com.bytedance.android.livesdkapi.depend.model.live.Room r5, java.lang.String r6) {
        /*
            r4 = this;
            boolean r0 = r4.y1
            r3 = 0
            if (r0 == 0) goto L4b
            if (r5 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo r0 = r5.getOfficialChannelInfo()
            if (r0 == 0) goto L52
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getChannelUser()
        L11:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            if (r5 == 0) goto L1c
            java.lang.String r3 = r5.getIdStr()
        L1c:
            java.lang.String r0 = "room_id"
            r2.put(r0, r3)
            if (r1 == 0) goto L29
            java.lang.String r1 = r1.getIdString()
            if (r1 != 0) goto L2b
        L29:
            java.lang.String r1 = ""
        L2b:
            java.lang.String r0 = "anchor_id"
            r2.put(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "end_live"
            r2.put(r1, r0)
            java.lang.String r1 = "user_id"
            java.lang.String r0 = X.C1423605ax.LIZ()
            r2.put(r1, r0)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1.sendLog(r6, r2, r0)
            return
        L4b:
            if (r5 == 0) goto L52
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r5.getOwner()
            goto L11
        L52:
            r1 = r3
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.Ch(com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String):void");
    }

    public final void wh(Room room, boolean z) {
        Long lValueOf;
        long jLongValue;
        long jLongValue2;
        ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
        if (iLiveService != null) {
            Long l = this.E;
            if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = 0;
            }
            lValueOf = Long.valueOf(iLiveService.getNotificationOppositeValue(jLongValue2));
        } else {
            lValueOf = null;
        }
        ILiveService iLiveService2 = (ILiveService) ServiceManager.getService(ILiveService.class);
        if (iLiveService2 != null) {
            Context context = this.context;
            String anchorId = room.getAnchorId();
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 1;
            }
            iLiveService2.notificationSettingModify(context, anchorId, jLongValue, "others_homepage", new InterfaceC944200aZL() { // from class: X.0ade
                @Override // X.InterfaceC944200aZL
                public final void onFailure() {
                }

                @Override // X.InterfaceC944200aZL
                public final void onSuccess(String anchorId2, long j) {
                    Intrinsics.checkNotNullParameter(anchorId2, "anchorId");
                    this.LIZ.E = Long.valueOf(j);
                    LiveEndTitleWidget liveEndTitleWidget = this.LIZ;
                    Long lValueOf2 = Long.valueOf(j);
                    liveEndTitleWidget.getClass();
                    liveEndTitleWidget.F = LiveEndTitleWidget.vh(lValueOf2);
                    LiveEndTitleWidget liveEndTitleWidget2 = this.LIZ;
                    liveEndTitleWidget2.Ih(liveEndTitleWidget2.F);
                }
            }, z);
        }
    }

    public final void Oh(LiveEndInfo liveEndInfo, boolean z) {
        ConstraintLayout.LayoutParams layoutParams;
        LiveEndingReplayInfo endReplayInfo;
        ConstraintLayout.LayoutParams layoutParams2;
        View view = this.N;
        ConstraintLayout.LayoutParams layoutParams3 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("livetabRecomContainer");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.topToBottom = R.id.vna;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        TextView textView = this.x;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorPredictionTv");
            textView = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(textView);
        View view2 = this.y;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        View view3 = this.B;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view3);
        }
        LinearLayout linearLayout = this.Q;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("announcementSubscribeContainerLl");
            linearLayout = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        View view4 = this.f6267J;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selfRankContainer");
            view4 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(view4);
        UIUtils.setViewVisibility(findViewById(R.id.v7g), 8);
        if (liveEndInfo.getEndReplayInfo() == null || (((endReplayInfo = liveEndInfo.getEndReplayInfo()) != null && endReplayInfo.getReplayStatus() == 0) || !z)) {
            UIUtils.setViewVisibility(findViewById(R.id.o5d), 8);
            return;
        }
        ConstraintLayout constraintLayout = this.f6269X;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("windowRankContainer");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
        if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
            layoutParams2.topToBottom = R.id.o5d;
            layoutParams2.setMargins(UtilityKotlinExtentionsKt.LJIIJ(12), UtilityKotlinExtentionsKt.LJIIJ(20), UtilityKotlinExtentionsKt.LJIIJ(12), UtilityKotlinExtentionsKt.LJIIJ(8));
            layoutParams3 = layoutParams2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams3);
    }

    public final void Kh(Boolean bool, Long l) {
        if (!C1423605ax.LIZIZ().isLogin()) {
            CompositeDisposable compositeDisposable = this.u1;
            IMiddlewareUserCenter iMiddlewareUserCenterLIZIZ = C1423605ax.LIZIZ();
            Context context = getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setFromType(-1);
            builder.setEnterFrom("live_detail");
            builder.setSource("live");
            compositeDisposable.add(iMiddlewareUserCenterLIZIZ.login(context, builder.build()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS229S0300000_6(this, bool, l, 10), 51), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(74), 51)));
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            CompositeDisposable compositeDisposable2 = this.u1;
            AppointmentApi appointmentApi = (AppointmentApi) C919980ZwH.LIZ().getService(AppointmentApi.class);
            Intrinsics.checkNotNull(l);
            compositeDisposable2.add(appointmentApi.cancelAppointment(l.longValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 149), 51), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(75), 51)));
        } else {
            CompositeDisposable compositeDisposable3 = this.u1;
            AppointmentApi appointmentApi2 = (AppointmentApi) C919980ZwH.LIZ().getService(AppointmentApi.class);
            Intrinsics.checkNotNull(l);
            compositeDisposable3.add(appointmentApi2.makeAppointment(l.longValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 150), 51), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(76), 51)));
        }
        HashMap map = new HashMap();
        map.put("request_page", "live_end");
        map.put("subscription_source", "ad");
        MiddlewareLiveLogger.inst().sendLog("livesdk_subscription_click", map, Room.class, new C274780Aj3());
    }

    public final Disposable th(final long j, long j2, final boolean z, final boolean z2) {
        Disposable disposableLIZ = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(j2, 1000L, TimeUnit.MILLISECONDS).take(1 + j).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(autoDispose())).LIZ(new AConsumerS109S0100000_22((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget$createCountDownObservable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Long r10) {
                /*
                    Method dump skipped, instructions count: 261
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget$createCountDownObservable$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 51));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "subscribe(...)");
        return disposableLIZ;
    }
}
