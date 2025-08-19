package X;

import Y.ACListenerS31S0300000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611930rwK extends AbstractC1612000rwR {
    public final View f;
    public final CompositeDisposable g;
    public C1438100nPx h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    @Override // X.AbstractC1612000rwR
    public final void LJ() {
        super.LJ();
        CompositeDisposable compositeDisposable = this.g;
        if (!compositeDisposable.isDisposed()) {
            compositeDisposable.dispose();
        }
        C1438100nPx c1438100nPx = this.h;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            C1438100nPx c1438100nPx2 = this.h;
            if (c1438100nPx2 != null) {
                c1438100nPx2.LIZLLL();
            }
            this.h = null;
        }
    }

    public final void LJIIIIZZ(final C262260A9l c262260A9l) {
        if (this.a.isViewValid() && this.a.getContext() != null && c262260A9l != null) {
            final View viewInflate = LayoutInflater.from(this.a.getContext()).inflate(R.layout.__res_0x7f0d41d7, (ViewGroup) null);
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub__res_0x7f0a85b8);
            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubu);
            ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
            IImageModel iImageModelLIZ = c262260A9l.LIZ();
            InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0rwJ
                @Override // X.InterfaceC1606730rnw
                public final void onFail() {
                }

                @Override // X.InterfaceC1606730rnw
                public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                    float fDip2Px;
                    float fDip2Px2;
                    Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                    textView.setText(C1596160rWt.LJFF(c262260A9l.LIZIZ, null).LIZ);
                    ImageUtil.LJ(imageView, c262260A9l.LJFF, 0);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    int i = c262260A9l.LJII;
                    Context context = this.a.getContext();
                    if (i != 1) {
                        if (i != 2) {
                            fDip2Px = UIUtils.dip2Px(context, 50.0f);
                        } else {
                            fDip2Px = UIUtils.dip2Px(context, 50.0f);
                        }
                    } else {
                        fDip2Px = UIUtils.dip2Px(context, 17.0f);
                    }
                    layoutParams2.leftMargin = (int) fDip2Px;
                    int i2 = c262260A9l.LJII;
                    Context context2 = this.a.getContext();
                    if (i2 != 1) {
                        if (i2 != 2) {
                            fDip2Px2 = UIUtils.dip2Px(context2, 50.0f);
                        } else {
                            fDip2Px2 = UIUtils.dip2Px(context2, 50.0f);
                        }
                    } else {
                        fDip2Px2 = UIUtils.dip2Px(context2, 17.0f);
                    }
                    layoutParams2.setMarginStart((int) fDip2Px2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
                    C1611930rwK c1611930rwK = this;
                    C1438100nPx c1438100nPx = new C1438100nPx(c1611930rwK.a.getContext());
                    c1438100nPx.d = viewInflate;
                    c1438100nPx.e = 0;
                    final C262260A9l c262260A9l2 = c262260A9l;
                    c1438100nPx.f6901m = c262260A9l2.LIZLLL;
                    final C1611930rwK c1611930rwK2 = this;
                    c1438100nPx.x = new InterfaceC1438110nPy() { // from class: X.0rwH
                        @Override // X.InterfaceC1438110nPy
                        public final void LIZ(C1438100nPx popup, View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(popup, "popup");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS31S0300000_32(c262260A9l2, c1611930rwK2, popup, 0));
                        }
                    };
                    c1438100nPx.l = true;
                    c1438100nPx.LIZ();
                    c1611930rwK.h = c1438100nPx;
                    C1611930rwK c1611930rwK3 = this;
                    C1438100nPx c1438100nPx2 = c1611930rwK3.h;
                    if (c1438100nPx2 != null) {
                        c1438100nPx2.LJIIIIZZ(c1611930rwK3.f, 2, 0, 0, 0);
                    }
                    C1611930rwK c1611930rwK4 = this;
                    Map<String, String> map = c262260A9l.LJIIIZ;
                    c1611930rwK4.getClass();
                    C1611930rwK.LJII("livesdk_top_bubble_guide_show", map);
                }
            };
            companion.getClass();
            ResizableImageLoader.Companion.LIZ(textView, iImageModelLIZ, interfaceC1606730rnw, 0.0f);
        }
    }

    @Override // X.AbstractC1612000rwR, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        BaseLiveMessage baseLiveMessage;
        boolean z;
        DataCenter dataCenterLIZ;
        ElementMiddleVM elementMiddleVMNg0;
        InterfaceC1616790s4A<C1611980rwP> interfaceC1616790s4AZk1;
        long jLongValue;
        IImageModel iImageModel;
        C1438100nPx c1438100nPx;
        C1438100nPx c1438100nPx2;
        String strRelease;
        ElementMiddleVM elementMiddleVMNg02;
        InterfaceC1616790s4A<C1611980rwP> interfaceC1616790s4AZk12;
        C1438100nPx c1438100nPx3;
        IText iText = null;
        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null) {
            IMessageType messageType = baseLiveMessage.getMessageType();
            if (messageType == MessageType.GRADE_BUFF_ANCHOR_SHARE_MESSAGE) {
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.GradeBuffAnchorShareMessage");
                C2485609hr c2485609hr = (C2485609hr) iMessage;
                if (c2485609hr != null && c2485609hr.b != null && this.a.isViewValid() && this.d) {
                    CompositeDisposable compositeDisposable = this.g;
                    if (!compositeDisposable.isDisposed()) {
                        compositeDisposable.dispose();
                    }
                    C1438100nPx c1438100nPx4 = this.h;
                    if (c1438100nPx4 != null && c1438100nPx4.LJII() && (c1438100nPx3 = this.h) != null) {
                        c1438100nPx3.LIZLLL();
                    }
                    IText iText2 = c2485609hr.b;
                    if (iText2 == null) {
                        iText2 = (IText) C21248617yr.LIZLLL(IText.class);
                    }
                    LJIIIZ(R.layout.__res_0x7f0d4029, new C262260A9l(iText2, c2485609hr.a, this.i, "livesdk_privilege_buff_moneysplit_click"));
                    int i = c2485609hr.c;
                    if (i > 0) {
                        if (i >= 10000) {
                            BigDecimal scale = new BigDecimal((i * 1.0d) / this.j).setScale(2, RoundingMode.DOWN);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('+');
                            sb.append(scale);
                            sb.append((char) 19975);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("+ ");
                            sb2.append(i);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        IText iText3 = (IText) C21248617yr.LIZLLL(IText.class);
                        iText3.setDefaultPattern(strRelease);
                        InterfaceC1612480rxD interfaceC1612480rxDLIZ = C1612450rxA.LIZ();
                        if (interfaceC1612480rxDLIZ != null && (elementMiddleVMNg02 = interfaceC1612480rxDLIZ.ng0()) != null && (interfaceC1616790s4AZk12 = elementMiddleVMNg02.Zk1()) != null) {
                            interfaceC1616790s4AZk12.LIZ(new C1611980rwP(this.k, this.l, iText3, null));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (messageType == MessageType.TOP_LEFT_BUBBLE_MESSAGE) {
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.TopLeftBubbleMessage");
                C2488209iH c2488209iH = (C2488209iH) iMessage;
                if (c2488209iH == null || c2488209iH.a == null || !this.a.isViewValid()) {
                    return;
                }
                C262260A9l c262260A9l = c2488209iH.a;
                if (c262260A9l != null && c262260A9l.LJI == 1 && (c1438100nPx2 = this.h) != null && c1438100nPx2.LJII()) {
                    return;
                }
                if (!this.g.isDisposed()) {
                    this.g.dispose();
                }
                C1438100nPx c1438100nPx5 = this.h;
                if (c1438100nPx5 != null && c1438100nPx5.LJII() && (c1438100nPx = this.h) != null) {
                    c1438100nPx.LIZLLL();
                }
                C262260A9l c262260A9l2 = c2488209iH.a;
                if (c262260A9l2 != null) {
                    c262260A9l2.LJIIIZ = c2488209iH.b;
                    if (c262260A9l2.LIZ() != null && !C311760C3v.LIZ(c2488209iH.a.LIZ().getUrls()) && (iImageModel = c2488209iH.a.LJFF) != null && !C311760C3v.LIZ(iImageModel.getUrls())) {
                        C262260A9l c262260A9l3 = c2488209iH.a;
                        if (c262260A9l3 != null) {
                            iText = c262260A9l3.LIZIZ;
                        }
                        if (!C311760C3v.LIZ(C1596160rWt.LIZLLL(iText))) {
                            final C262260A9l c262260A9l4 = c2488209iH.a;
                            if (c262260A9l4 == null) {
                                return;
                            }
                            new C1604760rkl().LIZ(C1596160rWt.LIZLLL(c262260A9l4.LIZIZ), new InterfaceC1604780rkn() { // from class: X.0rwL
                                @Override // X.InterfaceC1604780rkn
                                public final void LIZ() {
                                    this.LIZ.LJIIIIZZ(c262260A9l4);
                                }

                                @Override // X.InterfaceC1604780rkn
                                public final void LIZIZ() {
                                    this.LIZ.LJIIIIZZ(c262260A9l4);
                                }

                                @Override // X.InterfaceC1604780rkn
                                public final void LIZJ() {
                                    this.LIZ.LJIIIIZZ(c262260A9l4);
                                }
                            });
                            return;
                        }
                        LJIIIIZZ(c2488209iH.a);
                        return;
                    }
                }
                LJIIIZ(R.layout.__res_0x7f0d41d7, c2488209iH.a);
                return;
            }
            if (messageType == MessageType.PROFILE_VIEW_MESSAGE) {
                Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.ProfileViewMessage");
                C2572509vs c2572509vs = (C2572509vs) iMessage;
                if (this.a.isViewValid()) {
                    if (c2572509vs == null) {
                        return;
                    }
                    if (c2572509vs.d == 2) {
                        ElementMiddleVM elementMiddleVMNg03 = this.a.LIZ().ng0();
                        ((InterfaceC1162304Zu) elementMiddleVMNg03.j.LIZ(elementMiddleVMNg03, ElementMiddleVM.n[8])).setValue(c2572509vs);
                        return;
                    }
                } else if (c2572509vs == null) {
                    return;
                }
                if (c2572509vs.a == null || !this.a.isViewValid()) {
                    return;
                }
                InterfaceC1612480rxD interfaceC1612480rxDLIZ2 = C1612450rxA.LIZ();
                if (interfaceC1612480rxDLIZ2 != null && (elementMiddleVMNg0 = interfaceC1612480rxDLIZ2.ng0()) != null && (interfaceC1616790s4AZk1 = elementMiddleVMNg0.Zk1()) != null) {
                    long j = this.k;
                    Long l = c2572509vs.c;
                    if (l == null) {
                        jLongValue = 0;
                    } else {
                        jLongValue = l.longValue() * 1000;
                    }
                    Text title = c2572509vs.a;
                    Intrinsics.checkNotNullExpressionValue(title, "title");
                    interfaceC1616790s4AZk1.LIZ(new C1611980rwP(j, jLongValue, title, c2572509vs.b));
                }
                DataCenter dataCenterLIZ2 = LIZ();
                if (dataCenterLIZ2 != null) {
                    dataCenterLIZ2.lambda$put$1("fans_rank_list_lottie", Boolean.TRUE);
                }
                Long duration = c2572509vs.c;
                Intrinsics.checkNotNullExpressionValue(duration, "duration");
                Disposable disposableSubscribe = Observable.timer(duration.longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 110), 90));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.b.add(disposableSubscribe);
                return;
            }
            if (messageType != MessageType.DAILY_RANK_AWARD) {
                return;
            }
            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.RankListAwardMessage");
            RankListAwardMessage rankListAwardMessage = (RankListAwardMessage) iMessage;
            if (rankListAwardMessage.getRankType() == 100) {
                z = true;
            } else {
                z = false;
            }
            if ((!z && rankListAwardMessage.getRankType() != 101) || !this.a.isViewValid() || !this.e) {
                return;
            }
            if (rankListAwardMessage.getRankType() == 100) {
                DataCenter dataCenterLIZ3 = LIZ();
                if (dataCenterLIZ3 == null) {
                    return;
                }
                dataCenterLIZ3.lambda$put$1("fans_rank_list_award_anim", rankListAwardMessage);
                return;
            }
            if (rankListAwardMessage.getRankType() != 101 || (dataCenterLIZ = LIZ()) == null) {
                return;
            }
            dataCenterLIZ.lambda$put$1("pk_activity_award_anim", rankListAwardMessage);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1611930rwK(InterfaceC1612240rwp userInfoAbility, View mUserHead) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(mUserHead, "mUserHead");
        this.f = mUserHead;
        this.g = new CompositeDisposable();
        this.i = 5;
        this.j = 10000;
        this.k = 700;
        this.l = 3100;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(String str, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        map.put("user_id", currentUserIdStr);
        MiddlewareLiveLogger.inst().sendLog(str, map, IRoom.class);
    }

    public final void LJIIIZ(int i, final C262260A9l c262260A9l) {
        if (this.a.isViewValid() && this.a.getContext() != null && c262260A9l != null) {
            View viewInflate = LayoutInflater.from(this.a.getContext()).inflate(i, (ViewGroup) null);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub__res_0x7f0a85b8)).setText(C1596160rWt.LJFF(c262260A9l.LIZIZ, null).LIZ);
            C1438100nPx c1438100nPx = new C1438100nPx(this.a.getContext());
            c1438100nPx.d = viewInflate;
            c1438100nPx.e = 0;
            c1438100nPx.f6901m = c262260A9l.LIZLLL;
            c1438100nPx.x = new InterfaceC1438110nPy(this) { // from class: X.0rwI
                public final /* synthetic */ C1611930rwK LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // X.InterfaceC1438110nPy
                public final void LIZ(C1438100nPx popup, View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(popup, "popup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS31S0300000_32(c262260A9l, this.LIZIZ, popup, 1));
                }
            };
            c1438100nPx.l = true;
            c1438100nPx.LIZ();
            this.h = c1438100nPx;
            c1438100nPx.LJIIIIZZ(this.f, 2, 0, 0, 0);
            LJII("livesdk_top_bubble_guide_show", c262260A9l.LJIIIZ);
        }
    }
}
