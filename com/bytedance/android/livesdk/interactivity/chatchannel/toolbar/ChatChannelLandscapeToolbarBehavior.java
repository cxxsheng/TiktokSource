package com.bytedance.android.livesdk.interactivity.chatchannel.toolbar;

import X.AbstractC1128204Mr;
import X.AbstractC1443570nYm;
import X.AbstractC1578660r4f;
import X.C078W;
import X.C0XNL;
import X.C1139804Rd;
import X.C1578720r4l;
import X.C1578730r4m;
import X.C1579790r6U;
import X.C1585570rFo;
import X.C1673506aA;
import X.C1888507Lc;
import X.InterfaceC1485280oe3;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.chatchannel.toolbar.ChatChannelLandscapeToolbarBehavior;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelLandscapeDialog;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.TransparentCircleIconView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS481S0000000_20;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelLandscapeToolbarBehavior implements C078W {
    public final RoomContext a;
    public final DataCenter b;
    public final InterfaceC1579000r5D c;
    public int d;
    public long e;
    public CompositeDisposable f;
    public CompositeDisposable g;
    public View h;
    public View i;
    public View j;
    public TransparentCircleIconView k;
    public TransparentCircleIconView l;

    /* renamed from: m, reason: collision with root package name */
    public TransparentCircleIconView f6601m;
    public ImageView n;
    public ImageView o;
    public TextView p;
    public final String q;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) C1579790r6U.LIZIZ((AbstractC1443570nYm) this.c.x3().c);
        boolean z = this.c.getConfig().LIZJ;
        boolean z2 = this.c.getConfig().LIZIZ;
        if (interfaceC1579180r5V != null && z) {
            this.d = 2;
            this.e = interfaceC1579180r5V.getChannelId();
            this.f = new CompositeDisposable();
            RxUtilKt.LIZIZ(MiddlewareChatChannelUtilsKt.LIZ(interfaceC1579180r5V.LJ(), new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 159)), this.f);
            PublishSubject publishSubjectLIZ = interfaceC1579180r5V.LJIL().LIZ();
            if (publishSubjectLIZ != null && (disposableSubscribe2 = publishSubjectLIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, BalanceExecutionNormalLow.ID), 282))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.f);
            }
            PublishSubject publishSubjectLJ = interfaceC1579180r5V.LJIL().LJ();
            if (publishSubjectLJ != null && (disposableSubscribe = publishSubjectLJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 161), 282))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
            MiddlewareChatChannelUtilsKt.LIZ(interfaceC1579180r5V.LJIILL(), new ALambdaS505S0200000_32(this, interfaceC1579180r5V, 162));
            LIZLLL(interfaceC1579180r5V);
            View view = this.h;
            if (view != null) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        if (interfaceC1579180r5V == null && z2) {
            this.d = 1;
            this.e = 0L;
            View view2 = this.i;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.j;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            C1673506aA.LIZLLL().LIZ(ToolbarButton.ROOM_CHANNEL_LANDSCAPE.extended());
            C1578730r4m.LIZIZ("landscape", ChatChannelUtils.LJIIJ(this.a));
            View view4 = this.h;
            if (view4 == null) {
                return;
            }
            view4.setImportantForAccessibility(1);
            return;
        }
        this.d = 0;
        this.e = 0L;
        View view5 = this.i;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.j;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        C1673506aA.LIZLLL().LJ(ToolbarButton.ROOM_CHANNEL_LANDSCAPE.extended());
        View view7 = this.h;
        if (view7 == null) {
            return;
        }
        view7.setImportantForAccessibility(2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ChatChannelLandscapeToolbarBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZJ(InterfaceC1579180r5V interfaceC1579180r5V) {
        ImageModel avatarThumb;
        User user = (User) CollectionsKt___CollectionsKt.getOrNull((List) interfaceC1579180r5V.LJ().c, 0);
        ImageModel avatarThumb2 = null;
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        User user2 = (User) CollectionsKt___CollectionsKt.getOrNull((List) interfaceC1579180r5V.LJ().c, 1);
        if (user2 != null) {
            avatarThumb2 = user2.getAvatarThumb();
        }
        if (avatarThumb != null) {
            if (avatarThumb2 != null) {
                ImageLoader.LJFF(this.l, avatarThumb);
                ImageLoader.LJFF(this.f6601m, avatarThumb2);
                TransparentCircleIconView transparentCircleIconView = this.k;
                if (transparentCircleIconView != null) {
                    transparentCircleIconView.setVisibility(8);
                }
                TransparentCircleIconView transparentCircleIconView2 = this.l;
                if (transparentCircleIconView2 != null) {
                    transparentCircleIconView2.setVisibility(0);
                }
                TransparentCircleIconView transparentCircleIconView3 = this.f6601m;
                if (transparentCircleIconView3 != null) {
                    transparentCircleIconView3.setVisibility(0);
                    return;
                }
                return;
            }
            ImageLoader.LJFF(this.k, avatarThumb);
        } else if (avatarThumb2 != null) {
            ImageLoader.LJFF(this.k, avatarThumb2);
        }
        TransparentCircleIconView transparentCircleIconView4 = this.k;
        if (transparentCircleIconView4 != null) {
            transparentCircleIconView4.setVisibility(0);
        }
        TransparentCircleIconView transparentCircleIconView5 = this.l;
        if (transparentCircleIconView5 != null) {
            transparentCircleIconView5.setVisibility(8);
        }
        TransparentCircleIconView transparentCircleIconView6 = this.f6601m;
        if (transparentCircleIconView6 == null) {
            return;
        }
        transparentCircleIconView6.setVisibility(8);
    }

    public final void LIZLLL(InterfaceC1579180r5V interfaceC1579180r5V) {
        if (interfaceC1579180r5V.LJIL().LIZLLL() >= 0) {
            ImageView imageView = this.o;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView);
            }
            ImageView imageView2 = this.n;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView2);
            }
            TextView textView = this.p;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView);
            }
            LJ(-1);
            return;
        }
        ImageView imageView3 = this.o;
        if (imageView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView3);
        }
        int iLIZJ = interfaceC1579180r5V.LJIL().LIZJ();
        if (iLIZJ > 0) {
            TextView textView2 = this.p;
            if (textView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView2);
            }
            ImageView imageView4 = this.n;
            if (imageView4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView4);
            }
            LJ(iLIZJ);
            return;
        }
        ImageView imageView5 = this.n;
        if (imageView5 != null) {
            UtilityKotlinExtentionsKt.LJIL(imageView5);
        }
        TextView textView3 = this.p;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView3);
        }
        LJ(-1);
    }

    public final void LJ(int i) {
        TextView textView;
        if (i < 10) {
            if (i > 0 && (textView = this.p) != null) {
                textView.setWidth(UtilityKotlinExtentionsKt.LJIIJ(12));
                textView.setText(String.valueOf(i));
                LayoutParamExtensionsKt.LJIILIIL(textView, UtilityKotlinExtentionsKt.LJIIJ(4));
            }
            TransparentCircleIconView transparentCircleIconView = this.k;
            if (transparentCircleIconView != null && transparentCircleIconView.getVisibility() == 0) {
                TransparentCircleIconView transparentCircleIconView2 = this.k;
                if (transparentCircleIconView2 != null) {
                    transparentCircleIconView2.setDrawAction(AFLambdaS481S0000000_20.get$arr$(3));
                    return;
                }
                return;
            }
            TransparentCircleIconView transparentCircleIconView3 = this.l;
            if (transparentCircleIconView3 != null) {
                transparentCircleIconView3.setDrawAction(AFLambdaS481S0000000_20.get$arr$(4));
            }
            TransparentCircleIconView transparentCircleIconView4 = this.f6601m;
            if (transparentCircleIconView4 == null) {
                return;
            }
            transparentCircleIconView4.setDrawAction(AFLambdaS481S0000000_20.get$arr$(5));
            return;
        }
        if (i <= 99) {
            TextView textView2 = this.p;
            if (textView2 != null) {
                textView2.setWidth(UtilityKotlinExtentionsKt.LJIIJ(18));
                textView2.setText(String.valueOf(i));
                LayoutParamExtensionsKt.LJIILIIL(textView2, 0);
            }
            TransparentCircleIconView transparentCircleIconView5 = this.k;
            if (transparentCircleIconView5 != null && transparentCircleIconView5.getVisibility() == 0) {
                TransparentCircleIconView transparentCircleIconView6 = this.k;
                if (transparentCircleIconView6 == null) {
                    return;
                }
                transparentCircleIconView6.setDrawAction(AFLambdaS481S0000000_20.get$arr$(6));
                return;
            }
            TransparentCircleIconView transparentCircleIconView7 = this.l;
            if (transparentCircleIconView7 != null) {
                transparentCircleIconView7.setDrawAction(AFLambdaS481S0000000_20.get$arr$(7));
            }
            TransparentCircleIconView transparentCircleIconView8 = this.f6601m;
            if (transparentCircleIconView8 == null) {
                return;
            }
            transparentCircleIconView8.setDrawAction(AFLambdaS481S0000000_20.get$arr$(8));
            return;
        }
        TextView textView3 = this.p;
        if (textView3 != null) {
            textView3.setWidth(UtilityKotlinExtentionsKt.LJIIJ(24));
            textView3.setText("99+");
            LayoutParamExtensionsKt.LJIILIIL(textView3, 0);
        }
        TransparentCircleIconView transparentCircleIconView9 = this.k;
        if (transparentCircleIconView9 != null && transparentCircleIconView9.getVisibility() == 0) {
            TransparentCircleIconView transparentCircleIconView10 = this.k;
            if (transparentCircleIconView10 == null) {
                return;
            }
            transparentCircleIconView10.setDrawAction(AFLambdaS481S0000000_20.get$arr$(0));
            return;
        }
        TransparentCircleIconView transparentCircleIconView11 = this.l;
        if (transparentCircleIconView11 != null) {
            transparentCircleIconView11.setDrawAction(AFLambdaS481S0000000_20.get$arr$(1));
        }
        TransparentCircleIconView transparentCircleIconView12 = this.f6601m;
        if (transparentCircleIconView12 == null) {
            return;
        }
        transparentCircleIconView12.setDrawAction(AFLambdaS481S0000000_20.get$arr$(2));
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = this.g;
        if (compositeDisposable2 != null) {
            compositeDisposable2.dispose();
        }
    }

    public static void LIZIZ(ChatChannelLandscapeToolbarBehavior chatChannelLandscapeToolbarBehavior, View view) {
        String simpleName;
        Context context;
        int i = chatChannelLandscapeToolbarBehavior.d;
        if (i == 2) {
            if (view != null && (context = view.getContext()) != null) {
                C1585570rFo c1585570rFo = ChatChannelLandscapeDialog.Companion;
                RoomContext roomContext = chatChannelLandscapeToolbarBehavior.a;
                DataCenter dataCenter = chatChannelLandscapeToolbarBehavior.b;
                long j = chatChannelLandscapeToolbarBehavior.e;
                c1585570rFo.getClass();
                C1585570rFo.LIZ(context, roomContext, dataCenter, j);
            }
        } else if (i == 1) {
            C1578730r4m.LIZ(new C1578720r4l("landscape"));
            C1139804Rd c1139804Rd = new C1139804Rd(1, "source_for_chat_channel_create_request_landscape");
            c1139804Rd.LJ = 1;
            RxBus.LIZJ().LIZ(c1139804Rd);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(chatChannelLandscapeToolbarBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.to.ChatChannelLandscapeToolbarBehavior", "com_bytedance_android_livesdk_interactivity_chatchannel_toolbar_ChatChannelLandscapeToolbarBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.h = view;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fd1);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dfa);
        this.k = (TransparentCircleIconView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpz);
        this.l = (TransparentCircleIconView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mp0);
        this.f6601m = (TransparentCircleIconView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mp3);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mp2);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mp1);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1wm_res_0x7f0ab551);
        this.g = new CompositeDisposable();
        this.c.ic0(new AbstractC1578660r4f() { // from class: X.0r87
            @Override // X.AbstractC1578660r4f
            public final void LIZIZ(long j) {
                this.a.LIZ();
            }

            @Override // X.AbstractC1578660r4f
            public final void LIZ(InterfaceC1579180r5V chatChannel, boolean z) {
                Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
                this.a.LIZ();
            }
        });
        this.c.x3().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 581), 282));
        LIZ();
        View view2 = this.h;
        if (view2 != null) {
            view2.setFocusable(true);
        }
        LiveAccessibilityHelper.LIZLLL(this.h, new AccessibilityDelegateCompat() { // from class: X.0r9Y
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                CharSequence text;
                String strRelease;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClickable(true);
                info.setClassName(Button.class.getName());
                ChatChannelLandscapeToolbarBehavior chatChannelLandscapeToolbarBehavior = this.a;
                int i = chatChannelLandscapeToolbarBehavior.d;
                if (i != 1) {
                    if (i == 2) {
                        ImageView imageView = chatChannelLandscapeToolbarBehavior.o;
                        if (imageView != null && imageView.getVisibility() == 0) {
                            strRelease = "聊天室，有@你的消息";
                        } else {
                            ImageView imageView2 = this.a.n;
                            if (imageView2 != null && imageView2.getVisibility() == 0) {
                                strRelease = "聊天室";
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("聊天室，");
                                TextView textView = this.a.p;
                                if (textView != null) {
                                    text = textView.getText();
                                } else {
                                    text = null;
                                }
                                sb.append((Object) text);
                                sb.append("条未读消息");
                                strRelease = StringBuilderCache.release(sb);
                            }
                        }
                        info.setContentDescription(strRelease);
                        return;
                    }
                    return;
                }
                info.setContentDescription("邀请");
            }
        });
    }

    public ChatChannelLandscapeToolbarBehavior(RoomContext roomContext, DataCenter dataCenter, InterfaceC1579000r5D channelManager) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(channelManager, "channelManager");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = channelManager;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        this.q = currentUserIdStr;
    }
}
