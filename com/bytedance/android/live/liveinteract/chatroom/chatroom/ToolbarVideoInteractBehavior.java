package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import X.AbstractC1128204Mr;
import X.C04T6;
import X.C078W;
import X.C078Z;
import X.C07ED;
import X.C0C07;
import X.C0C3E;
import X.C0C58;
import X.C0C6C;
import X.C0C7H;
import X.C0Q6W;
import X.C0Q6X;
import X.C0XNL;
import X.C12M5;
import X.C1430690nE0;
import X.C1438100nPx;
import X.C1485170ods;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1646706Qc;
import X.C1673506aA;
import X.C1802606uz;
import X.C1803806vB;
import X.C1803906vC;
import X.C1815506x4;
import X.C183P;
import X.C1878407Hf;
import X.C1888507Lc;
import X.C286760B5r;
import X.C289910BHu;
import X.C292570BSa;
import X.C293050BTw;
import X.C295010Baa;
import X.C309360Bxj;
import X.C310300BzF;
import X.C312300C5x;
import X.C945080aal;
import X.InterfaceC1419010mvA;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.FirstDiscountAnim;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.VideoRoomAudiencePreApplyDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.model.interact.IShowGuidelineResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class ToolbarVideoInteractBehavior implements C078W, Observer<KVData> {
    public static final /* synthetic */ int F = 0;
    public boolean A;
    public TextView a;
    public View b;
    public boolean c;
    public DataCenter d;
    public boolean f;
    public Context g;
    public C1438100nPx h;
    public LottieAnimationView k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f5836m;
    public HSImageView n;
    public View o;
    public C1646706Qc q;
    public boolean r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5837t;
    public String v;
    public VideoRoomAudiencePreApplyDialog w;
    public LinkFollowGuideDialog x;
    public IRoom y;
    public long z;
    public boolean e = true;
    public C1878407Hf i = new C1878407Hf();
    public final CompositeDisposable j = new CompositeDisposable();
    public String p = "";
    public boolean s = true;
    public FirstDiscountAnim u = new FirstDiscountAnim();
    public final C312300C5x B = new InterfaceC1698806eF() { // from class: X.0C5x
        /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
        @Override // X.InterfaceC1698806eF
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onChanged(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Integer r6 = (java.lang.Integer) r6
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r0 = r5.a
                boolean r0 = r0.c
                r4 = 1065353216(0x3f800000, float:1.0)
                if (r0 == 0) goto L26
                if (r6 == 0) goto L1a
                int r0 = r6.intValue()
                if (r0 != 0) goto L1a
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r1 = r5.a
                r0 = 2131257529(0x7f0868b9, float:1.8131876E38)
                r1.LJI(r4, r0, r0)
            L1a:
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r0 = r5.a
                com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = r0.y
                com.airbnb.lottie.LottieAnimationView r1 = r0.k
                r0 = 12
                com.bytedance.android.livesdk.skin.SkinHelper.renderView(r0, r2, r1)
                return
            L26:
                r3 = 1
                if (r6 == 0) goto L63
                int r0 = r6.intValue()
                if (r0 != r3) goto L53
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r0 = r5.a
                r0.LJIIJJI()
                r4 = 2131860399(0x7f119baf, float:1.9354641E38)
            L37:
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r0 = r5.a
                com.bytedance.android.live.core.widget.HSImageView r0 = r0.l
                r2 = 0
                if (r0 == 0) goto L51
                android.view.ViewParent r1 = r0.getParent()
            L42:
                boolean r0 = r1 instanceof android.view.View
                if (r0 == 0) goto L49
                r2 = r1
                android.view.View r2 = (android.view.View) r2
            L49:
                java.lang.String r0 = X.C1621630sBy.LJJIII(r4)
                com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZIZ(r2, r0, r3)
                goto L1a
            L51:
                r1 = r2
                goto L42
            L53:
                int r1 = r6.intValue()
                r0 = 2
                if (r1 != r0) goto L63
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r0 = r5.a
                r0.LJIIJ()
                r4 = 2131860358(0x7f119b86, float:1.9354558E38)
                goto L37
            L63:
                X.0C3E r0 = X.C292570BSa.LIZ()
                if (r0 == 0) goto L77
                com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior r2 = r5.a
                boolean r0 = r0.Rg()
                if (r0 == 0) goto L7b
                r0 = 2131257822(0x7f0869de, float:1.813247E38)
                r2.LJI(r4, r0, r0)
            L77:
                r4 = 2131860350(0x7f119b7e, float:1.9354542E38)
                goto L37
            L7b:
                int r1 = X.C0C6C.LIZ()
                int r0 = X.C0C6C.LIZ()
                r2.LJI(r4, r1, r0)
                goto L77
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C312300C5x.onChanged(java.lang.Object):void");
        }
    };
    public final int C = 1;
    public final int D = -4;
    public int E = -1;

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
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final boolean LIZLLL() {
        C286760B5r multiLinkPerfAbilityManager;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) == null) {
            return true;
        }
        return multiLinkPerfAbilityManager.LIZ("multilink_toolbar_degrade");
    }

    public final void LJIIJ() {
        if (C0Q6W.LJLL().LIZ()) {
            LottieAnimationView lottieAnimationView = this.k;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.l;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C0Q6W.LJLL().LIZJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(LIZLLL());
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView2 = this.l;
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
            ImageView imageView = this.f5836m;
            if (imageView != null) {
                imageView.setBackgroundResource(0);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.l;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.k;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        C1485170ods.LIZ(C0Q6W.LIZIZ().interactIcCallingId, this.k, null);
        LottieAnimationView lottieAnimationView3 = this.k;
        if (lottieAnimationView3 == null) {
            return;
        }
        lottieAnimationView3.setBackgroundResource(R.drawable.__res_0x7f086565);
    }

    public final void LJIIJJI() {
        if (C0Q6W.LJLL().LIZ()) {
            LottieAnimationView lottieAnimationView = this.k;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            HSImageView hSImageView = this.l;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C0Q6W.LJLL().LIZLLL);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(LIZLLL());
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView2 = this.l;
            if (hSImageView2 != null) {
                hSImageView2.setController(abstractDraweeControllerBuild);
            }
            ImageView imageView = this.f5836m;
            if (imageView != null) {
                imageView.setBackgroundResource(0);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = this.l;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.k;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        C1485170ods.LIZ(C0Q6W.LIZIZ().interactIcWaitingId, this.k, null);
        LottieAnimationView lottieAnimationView3 = this.k;
        if (lottieAnimationView3 == null) {
            return;
        }
        lottieAnimationView3.setBackgroundResource(R.drawable.__res_0x7f086565);
    }

    @Override // X.C078W
    public final void setAlpha(float f) {
        View view = this.b;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void LJ(boolean z) {
        if (z) {
            if (C0C7H.LJIIJ().LJIIL()) {
                LJIIJ();
                return;
            }
            return;
        }
        LJI(1.0f, R.drawable.__res_0x7f0868bb, R.drawable.__res_0x7f0868bb);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarVideoInteractBehavior.class.getName());
            LIZJ(this, view);
        }
    }

    public final void LIZIZ(String str) {
        ViewGroup.LayoutParams layoutParams;
        if (TextUtils.isEmpty(str)) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setVisibility(8);
            }
            this.p = str;
        } else {
            this.p = str;
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setText(str);
            }
            TextView textView3 = this.a;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (this.c && C0Q6W.LJIJI()) {
                TextView textView4 = this.a;
                if (textView4 != null) {
                    textView4.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                }
                TextView textView5 = this.a;
                Integer numValueOf = null;
                if (textView5 != null) {
                    layoutParams = textView5.getLayoutParams();
                    if (layoutParams != null) {
                        TextView textView6 = this.a;
                        if (textView6 != null) {
                            numValueOf = Integer.valueOf(textView6.getMeasuredWidth());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        layoutParams.width = numValueOf.intValue();
                    }
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 48;
                }
                TextView textView7 = this.a;
                if (textView7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView7, layoutParams);
                }
            }
        }
        LIZ(str);
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        boolean z;
        Intrinsics.checkNotNullParameter(command, "command");
        boolean z2 = this.f5837t;
        if (command instanceof C078Z) {
            LJII(((C078Z) command).LIZ, command);
            return;
        }
        int i = 8;
        if (command instanceof C1815506x4) {
            this.r = ((C1815506x4) command).LIZ;
            if (z2) {
                i = 0;
            }
            LJII(i, command);
            if (this.r && z2) {
                DataCenter dataCenter = this.d;
                if (dataCenter == null) {
                    return;
                }
                dataCenter.lambda$put$1("data_more_dialog_is_show_interact_more", Boolean.TRUE);
                return;
            }
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 == null) {
                return;
            }
            dataCenter2.lambda$put$1("data_more_dialog_is_show_interact_more", Boolean.FALSE);
            return;
        }
        if (command instanceof C04T6) {
            if (((C04T6) command).LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            this.s = z;
            if (z2) {
                i = 0;
            }
            LJII(i, command);
            return;
        }
        if (!(command instanceof IconBubbleCommand)) {
            return;
        }
        if (z2) {
            String str = ((IconBubbleCommand) command).LIZ;
            if (str == null) {
                str = "";
            }
            LJIIIZ(str);
            i = 0;
        }
        LJII(i, command);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.c
            if (r0 == 0) goto L52
            r0 = 2131860635(0x7f119c9b, float:1.935512E38)
            java.lang.String r4 = X.C1621630sBy.LJJIII(r0)
            int r0 = r9.length()
            r7 = 0
            r3 = 1
            if (r0 != 0) goto L9a
            r0 = 1
        L14:
            r2 = 1065353216(0x3f800000, float:1.0)
            r5 = 2131257822(0x7f0869de, float:1.813247E38)
            if (r0 == 0) goto L9d
            X.0C3E r0 = X.C292570BSa.LIZ()
            if (r0 == 0) goto L98
            int r1 = r0.LIZJ()
        L25:
            r0 = 2
            boolean r0 = X.C270180Abd.LIZ(r1, r0)
            r1 = 0
            if (r0 == 0) goto L55
            boolean r0 = r8.c
            java.util.List r0 = X.C307070Bu2.LJJIJIL(r0)
            if (r0 == 0) goto L55
            int r0 = r0.size()
            if (r0 > r3) goto L53
            r0 = 1
        L3c:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            if (r6 == 0) goto L55
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L55
            r8.LJI(r2, r5, r5)
        L4d:
            android.view.View r0 = r8.b
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZIZ(r0, r4, r3)
        L52:
            return
        L53:
            r0 = 0
            goto L3c
        L55:
            java.lang.Class<com.bytedance.android.live.link.IMultiLinkServiceExternal> r0 = com.bytedance.android.live.link.IMultiLinkServiceExternal.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.link.IMultiLinkServiceExternal r0 = (com.bytedance.android.live.link.IMultiLinkServiceExternal) r0
            X.0C5U r0 = r0.getPkServiceExternal()
            int r0 = r0.LJFF()
            if (r0 != r3) goto L68
            r7 = 1
        L68:
            com.bytedance.ies.sdk.widgets.DataCenter r6 = r8.d
            if (r6 == 0) goto L74
            java.lang.String r1 = "cmd_what_audience_join_self_link"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r6.get(r1, r0)
        L74:
            if (r7 == 0) goto L91
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L85
            r0 = 2131257526(0x7f0868b6, float:1.813187E38)
            r8.LJI(r2, r0, r0)
            goto L4d
        L85:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L91
            r8.LJI(r2, r5, r5)
            goto L4d
        L91:
            r0 = 2131257529(0x7f0868b9, float:1.8131876E38)
            r8.LJI(r2, r0, r0)
            goto L4d
        L98:
            r1 = 0
            goto L25
        L9a:
            r0 = 0
            goto L14
        L9d:
            X.0C3E r0 = X.C292570BSa.LIZ()
            if (r0 == 0) goto La7
            int r7 = r0.LIZJ()
        La7:
            r0 = 32
            boolean r0 = X.C270180Abd.LIZ(r7, r0)
            if (r0 != 0) goto Lb2
            r8.LJI(r2, r5, r5)
        Lb2:
            android.view.View r2 = r8.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.livesdk.LiveAccessibilityHelper.LIZIZ(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior.LIZ(java.lang.String):void");
    }

    public final void LJIIIZ(String str) {
        if (!this.A) {
            ALogger.e("dzy-toolbar", "VideoBehavior#showPopup, but is unload");
            return;
        }
        C1438100nPx c1438100nPx = this.h;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            c1438100nPx.LIZLLL();
        }
        Context context = this.g;
        if (context == null) {
            ALogger.e("dzy-toolbar", "VideoBehavior#showPopup, return for no context");
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c7b, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hz_res_0x7f0ab94a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m7h);
        textView.setText(str);
        C1438100nPx c1438100nPx2 = new C1438100nPx(context);
        c1438100nPx2.d = viewInflate;
        c1438100nPx2.e = 0;
        c1438100nPx2.f6901m = 5L;
        c1438100nPx2.n = true;
        c1438100nPx2.l = true;
        c1438100nPx2.LIZ();
        this.h = c1438100nPx2;
        View view = this.b;
        if (view != null) {
            c1438100nPx2.LJIIIIZZ(view, 1, 0, C1621630sBy.LIZJ(this.C), C1621630sBy.LIZJ(this.D));
            if (this.c) {
                UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (int) (view.getX() + (view.getWidth() / 2)), -3, -3, -3);
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams == null || !(layoutParams instanceof LinearLayout.LayoutParams)) {
                return;
            }
            ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String key2;
        String key3;
        String key4;
        String key5;
        String key6;
        String key7;
        KVData kVData = (KVData) obj;
        String key8 = null;
        Integer numValueOf = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_video_talk_dot_with_number_show")) {
            String str = (String) kVData.getData();
            if (str != null) {
                LIZIZ(str);
                return;
            }
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        } else {
            key2 = null;
        }
        if (Intrinsics.areEqual(key2, "data_interact_number_dot_show")) {
            String str2 = (String) kVData.getData();
            if (str2 == null) {
                return;
            }
            LIZIZ(str2);
            return;
        }
        if (kVData != null) {
            key3 = kVData.getKey();
        } else {
            key3 = null;
        }
        if (Intrinsics.areEqual(key3, "cmd_send_show_apply_popup_success")) {
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom == null) {
                return;
            }
            Single<C12M5<IShowGuidelineResponse>> singleShowApplyPopupSuccess = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).showApplyPopupSuccess(currentRoom.getId(), 1L);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC1419010mvA) singleShowApplyPopupSuccess.compose(new C945080aal()).as(C1634230sWI.LJFF(null))).LIZJ(new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(12), 33), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(22), 33));
            return;
        }
        if (kVData != null) {
            key4 = kVData.getKey();
        } else {
            key4 = null;
        }
        if (Intrinsics.areEqual(key4, "data_audience_interact_game")) {
            if (kVData.getData() != null) {
                return;
            }
            C1673506aA.LJFF().LJ(ToolbarButton.GAME_GUESS.extended());
            if (this.E != 0) {
                return;
            }
            this.E = -1;
            C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACTION, new C1815506x4(false));
            return;
        }
        if (kVData != null) {
            key5 = kVData.getKey();
        } else {
            key5 = null;
        }
        if (Intrinsics.areEqual(key5, "DATA_LINK_DISMISS_WHEN_FLOATBALL_SHOW")) {
            if (!Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                return;
            }
            View view = this.b;
            if (view != null) {
                numValueOf = Integer.valueOf(view.getVisibility());
            }
            Intrinsics.checkNotNull(numValueOf);
            this.E = numValueOf.intValue();
            C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACTION, new C1815506x4(true));
            return;
        }
        if (kVData != null) {
            key6 = kVData.getKey();
        } else {
            key6 = null;
        }
        if (Intrinsics.areEqual(key6, "data_online_changed_list")) {
            LIZ(this.p);
            return;
        }
        if (kVData != null) {
            key7 = kVData.getKey();
        } else {
            key7 = null;
        }
        if (Intrinsics.areEqual(key7, "data_link_pk_interact_show_red_dot")) {
            if (Intrinsics.areEqual(kVData.getData(), Boolean.FALSE)) {
                View view2 = this.o;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(0);
                return;
            }
            View view3 = this.o;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(8);
            return;
        }
        if (kVData != null) {
            key8 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key8, "cmd_what_audience_join_self_link")) {
            return;
        }
        LIZ(this.p);
    }

    public final void LJFF(Context context, String str) {
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog = this.w;
        if (videoRoomAudiencePreApplyDialog != null && videoRoomAudiencePreApplyDialog.isShowing()) {
            return;
        }
        if (this.w == null) {
            C295010Baa c295010Baa = VideoRoomAudiencePreApplyDialog.Companion;
            IRoom iRoom = this.y;
            DataCenter dataCenter = this.d;
            c295010Baa.getClass();
            VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog2 = new VideoRoomAudiencePreApplyDialog();
            videoRoomAudiencePreApplyDialog2.setRoom(iRoom);
            videoRoomAudiencePreApplyDialog2.setDataCenter(dataCenter);
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC1591810rPs.class);
            if (!(c1627510sLSLJFF instanceof C1627510sLS)) {
                c1627510sLSLJFF = null;
            }
            videoRoomAudiencePreApplyDialog2.setRoomContext(c1627510sLSLJFF);
            this.w = videoRoomAudiencePreApplyDialog2;
        }
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog3 = this.w;
        if (videoRoomAudiencePreApplyDialog3 != null) {
            videoRoomAudiencePreApplyDialog3.setRequestPage(str);
        }
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog4 = this.w;
        if (videoRoomAudiencePreApplyDialog4 != null) {
            videoRoomAudiencePreApplyDialog4.show(context);
        }
    }

    public final void LJIIIIZZ(C1627510sLS c1627510sLS, String requestPage) {
        IRoom iRoom;
        IBaseUser baseOwner;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (this.c) {
            return;
        }
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog = this.w;
        if (videoRoomAudiencePreApplyDialog != null && videoRoomAudiencePreApplyDialog.isShowing()) {
            return;
        }
        if (C0C07.LLJJ.LIZ().booleanValue() && (iRoom = this.y) != null && (baseOwner = iRoom.getBaseOwner()) != null && !baseOwner.isFollowing()) {
            if (C309360Bxj.LJIILIIL(c1627510sLS) != null) {
                LinkFollowGuideDialog linkFollowGuideDialog = this.x;
                if (linkFollowGuideDialog != null && linkFollowGuideDialog.isShowing()) {
                    return;
                }
                LinkFollowGuideDialog linkFollowGuideDialog2 = new LinkFollowGuideDialog(this.g, C309360Bxj.LJIIJ(), null, false, new C07ED() { // from class: X.0C6D
                    @Override // X.C07ED
                    public final void onFollowFail() {
                    }

                    @Override // X.C07ED
                    public final void LIZ() {
                        ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = this.LIZ;
                        Context context = toolbarVideoInteractBehavior.g;
                        if (context != null) {
                            toolbarVideoInteractBehavior.LJFF(context, "");
                        }
                    }
                });
                this.x = linkFollowGuideDialog2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkFollowGuideDialog2);
                return;
            }
            return;
        }
        Context context = this.g;
        if (context == null) {
            return;
        }
        LJFF(context, requestPage);
    }

    public final void LJII(int i, AbstractC1128204Mr invokeCommand) {
        boolean z;
        View view;
        Intrinsics.checkNotNullParameter(invokeCommand, "invokeCommand");
        if (ToolbarDynamicConfig.INSTANCE.isLinkmicOpenV2()) {
            ALogger.i("NewToolbarLog", "link mic stop view change by self.");
            return;
        }
        boolean z2 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.f5837t = z;
        if (!this.e) {
            View view2 = this.b;
            if (view2 != null) {
                if (!z || !this.s) {
                    z2 = false;
                }
                UtilityKotlinExtentionsKt.LJJIFFI(view2, z2);
                return;
            }
            return;
        }
        if (!this.r) {
            if (this.q != null) {
                C1673506aA.LIZJ().LJFF(this.q, ToolbarButton.INTERACTION_MORE);
                this.q = null;
            }
            View view3 = this.b;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(view3, this.f5837t);
            }
            if ((invokeCommand instanceof C1815506x4) && this.f5837t && (((view = this.b) == null || view.getVisibility() != 0) && !this.c)) {
                C0C58.LJIIL().LJJIFFI = "live_room_show";
                C310300BzF.LJIIIIZZ();
            }
        } else {
            View view4 = this.b;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            if (this.f5837t) {
                if (this.q == null) {
                    this.q = new C1646706Qc(this);
                    C1673506aA.LIZJ().LIZJ(this.q, ToolbarButton.INTERACTION_MORE);
                }
            } else if (this.q != null) {
                C1673506aA.LIZJ().LJFF(this.q, ToolbarButton.INTERACTION_MORE);
                this.q = null;
            }
        }
        DataCenter dataCenter = this.d;
        if (dataCenter != null) {
            if (!this.f5837t || !this.r) {
                z2 = false;
            }
            dataCenter.lambda$put$1("data_has_interact_more", Boolean.valueOf(z2));
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Long lValueOf;
        LinkFollowGuideDialog linkFollowGuideDialog;
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog;
        C1438100nPx c1438100nPx;
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.A = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoBehavior#onUnload, roomId = ");
        IRoom iRoom = this.y;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.e("dzy-toolbar", StringBuilderCache.release(sb));
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        C0C7H.LJIIJ().LJIIIZ(this.B);
        String str = this.v;
        if (str != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LIZLLL("multilink_toolbar_degrade", str);
        }
        this.v = null;
        this.c = false;
        this.e = true;
        this.f = false;
        this.p = "";
        this.r = false;
        this.s = true;
        this.f5837t = false;
        this.a = null;
        this.b = null;
        this.k = null;
        this.l = null;
        this.f5836m = null;
        this.n = null;
        this.o = null;
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        this.d = null;
        this.g = null;
        this.q = null;
        this.y = null;
        C1438100nPx c1438100nPx2 = this.h;
        if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = this.h) != null) {
            c1438100nPx.LIZLLL();
        }
        this.h = null;
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog2 = this.w;
        if (videoRoomAudiencePreApplyDialog2 != null && videoRoomAudiencePreApplyDialog2.isShowing() && (videoRoomAudiencePreApplyDialog = this.w) != null) {
            videoRoomAudiencePreApplyDialog.dismiss();
        }
        this.w = null;
        LinkFollowGuideDialog linkFollowGuideDialog2 = this.x;
        if (linkFollowGuideDialog2 != null && linkFollowGuideDialog2.isShowing() && (linkFollowGuideDialog = this.x) != null) {
            linkFollowGuideDialog.dismiss();
        }
        this.x = null;
        this.i.dispose();
        this.i = new C1878407Hf();
        this.j.clear();
        this.u.LIZ();
        this.u = new FirstDiscountAnim();
    }

    public static void LIZJ(ToolbarVideoInteractBehavior toolbarVideoInteractBehavior, View v) {
        boolean z;
        Object obj;
        LiveMode liveMode;
        String str;
        boolean z2;
        String strValueOf;
        String str2;
        toolbarVideoInteractBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        ILoginGuideService.Companion.getClass();
        ILoginGuideService iLoginGuideServiceLIZ = C1802606uz.LIZ();
        if (iLoginGuideServiceLIZ != null && iLoginGuideServiceLIZ.intercept(new C1803806vB(new C1803906vC(new LoginGuideScene() { // from class: X.07Ap
        })))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - toolbarVideoInteractBehavior.z < ((Number) C0Q6W.q1.getValue(null, C0Q6W.LIZ[352])).intValue()) {
                ALogger.i("ToolbarVideoInteractBehavior", "interact behavior repeat click");
            } else {
                toolbarVideoInteractBehavior.z = jCurrentTimeMillis;
                DataCenter dataCenter = toolbarVideoInteractBehavior.d;
                if (dataCenter != null) {
                    obj = dataCenter.get("data_live_mode");
                } else {
                    obj = null;
                }
                if (toolbarVideoInteractBehavior.c && (obj == (liveMode = LiveMode.VIDEO) || obj == LiveMode.AUDIO)) {
                    HashMap map = new HashMap();
                    map.put("action_type", "click");
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
                    if (obj == liveMode) {
                        str = "video_live";
                    } else {
                        str = "voice_live";
                    }
                    map.put("live_type", str);
                    if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
                        z2 = true;
                        strValueOf = String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL());
                    } else {
                        z2 = false;
                        strValueOf = "";
                    }
                    map.put("pk_id", strValueOf);
                    if (z2) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    map.put("is_in_pk", str2);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor", map, IRoom.class);
                }
                if (toolbarVideoInteractBehavior.r) {
                    C0C58.LJIIL().LJJIFFI = "more_panel_show";
                } else {
                    C0C58.LJIIL().LJJIFFI = "live_room_show";
                }
                RxBus.LIZJ().LIZ(new C293050BTw());
                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                if (c0c3eLIZ != null) {
                    c0c3eLIZ.Xg(false);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarVideoInteractBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.ToolbarVideoInteractBehavior", "com_bytedance_android_live_liveinteract_chatroom_chatroom_ToolbarVideoInteractBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        HSImageView hSImageView;
        String anchorId;
        String string;
        C286760B5r multiLinkPerfAbilityManager;
        String str;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.A = true;
        this.b = view;
        this.g = view.getContext();
        this.c = DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isAnchor();
        this.d = dataCenter;
        this.e = DataCenterMiddlewareExKt.middlewareCommon(dataCenter).isPortrait();
        this.k = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_3);
        this.l = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_m_res_0x7f0aca73);
        this.f5836m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_j_res_0x7f0aca70);
        View view2 = this.b;
        Long lValueOf = null;
        if (view2 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4_k_res_0x7f0aca71);
        } else {
            hSImageView = null;
        }
        this.n = hSImageView;
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgb);
        if (this.c && C0Q6W.LJIJI()) {
            View view3 = this.b;
            if (view3 instanceof ViewGroup) {
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view3).setClipChildren(false);
                View view4 = this.b;
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view4).setClipToPadding(false);
            }
        }
        IRoom iRoom = (IRoom) dataCenter.get("data_enter_room", (String) null);
        this.y = iRoom;
        if (iRoom == null) {
            this.y = (IRoom) dataCenter.get("data_room", (String) null);
        }
        if (this.c) {
            LJI(1.0f, R.drawable.__res_0x7f0868b9, R.drawable.__res_0x7f0868b9);
            LiveAccessibilityHelper.LIZIZ(this.b, C1621630sBy.LJJIII(R.string.__res_0x7f119c9b), true);
        } else {
            LJI(1.0f, C0C6C.LIZ(), C0C6C.LIZ());
        }
        dataCenter.observe("data_interact_tips_show", this);
        dataCenter.observe("cmd_send_show_apply_popup_success", this);
        dataCenter.observe("data_video_talk_dot_with_number_show", this);
        dataCenter.observe("data_interact_number_dot_show", this);
        dataCenter.observe("data_online_changed_list", this);
        dataCenter.observe("cmd_what_audience_join_self_link", this);
        dataCenter.observe("data_link_pk_interact_show_red_dot", this);
        LiveMode middlewareLiveMode = DataCenterMiddlewareExKt.getMiddlewareLiveMode(dataCenter);
        LiveMode liveMode = LiveMode.VIDEO;
        if (middlewareLiveMode == liveMode && (disposableSubscribe = RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 70), 33))) != null) {
            this.j.add(disposableSubscribe);
        }
        IRoom iRoom2 = this.y;
        if (iRoom2 != null && !iRoom2.isLiveTypeAudio()) {
            PluginProperty<String> pluginProperty = LiveInfraPluginProperties.LIVE_START_SOURCE;
            if (TextUtils.equals(pluginProperty.LIZ(), ProfileManager.VERSION)) {
                C289910BHu.LJ(pluginProperty, "");
                this.f = true;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0C68
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = this.a;
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119361);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        toolbarVideoInteractBehavior.LJIIIZ(strLJJIII);
                    }
                });
            }
            if (!this.f && C0Q6X.LJ() && this.c) {
                PluginProperty<Boolean> pluginProperty2 = LiveInfraPluginProperties.INTERACT_AUDIENCE_TIPS_SHOW;
                if (!pluginProperty2.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty2, Boolean.TRUE);
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0C69
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = this.a;
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ac9);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            toolbarVideoInteractBehavior.LJIIIZ(strLJJIII);
                        }
                    });
                }
            }
        }
        C0C7H.LJIIJ().LJI(this.B);
        Object obj = dataCenter.get("data_live_mode");
        if (this.c && (obj == liveMode || obj == LiveMode.AUDIO)) {
            HashMap map = new HashMap();
            map.put("action_type", "show");
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
            if (obj == liveMode) {
                str = "video_live";
            } else {
                str = "voice_live";
            }
            map.put("live_type", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor", map, IRoom.class);
        }
        if (!this.c) {
            dataCenter.observe("data_audience_interact_game", this);
            dataCenter.observe("DATA_LINK_DISMISS_WHEN_FLOATBALL_SHOW", this);
        }
        FirstDiscountAnim firstDiscountAnim = this.u;
        HSImageView hSImageView2 = this.n;
        boolean z = this.c;
        IRoom iRoom3 = this.y;
        if (iRoom3 != null) {
            anchorId = iRoom3.getAnchorId();
        } else {
            anchorId = null;
        }
        IRoom iRoom4 = this.y;
        if (iRoom4 != null) {
            string = Long.valueOf(iRoom4.getRoomId()).toString();
        } else {
            string = null;
        }
        firstDiscountAnim.LIZIZ(hSImageView2, z, anchorId, string);
        String strLIZJ = this.v;
        if (strLIZJ == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) != null) {
                strLIZJ = multiLinkPerfAbilityManager.LIZJ("multilink_toolbar_degrade", new ALambdaS890S0100000_6(this, 71));
            } else {
                strLIZJ = null;
            }
        }
        this.v = strLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoBehavior#onLoad, roomId = ");
        IRoom iRoom5 = this.y;
        if (iRoom5 != null) {
            lValueOf = Long.valueOf(iRoom5.getId());
        }
        sb.append(lValueOf);
        ALogger.e("dzy-toolbar", StringBuilderCache.release(sb));
    }

    public final void LJI(float f, int i, int i2) {
        if (C0Q6W.LJLL().LIZ()) {
            ImageView imageView = this.f5836m;
            if (imageView != null) {
                imageView.setBackgroundResource(0);
            }
            if (!DataCenterMiddlewareExKt.isMiddlewareBroadcastVideo(this.d) && !DataCenterMiddlewareExKt.isMiddlewareBroadcastAudio(this.d)) {
                HSImageView hSImageView = this.l;
                if (hSImageView != null) {
                    hSImageView.setActualImageResource(i);
                }
            } else {
                HSImageView hSImageView2 = this.l;
                if (hSImageView2 != null) {
                    hSImageView2.setActualImageResource(i2);
                }
                HSImageView hSImageView3 = this.l;
                if (hSImageView3 != null) {
                    hSImageView3.setAlpha(f);
                }
            }
        } else {
            LottieAnimationView lottieAnimationView = this.k;
            if (lottieAnimationView != null) {
                lottieAnimationView.clearAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.k;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setBackgroundResource(0);
            }
            if (!DataCenterMiddlewareExKt.isMiddlewareBroadcastVideo(this.d) && !DataCenterMiddlewareExKt.isMiddlewareBroadcastAudio(this.d)) {
                LottieAnimationView lottieAnimationView3 = this.k;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setImageResource(i);
                }
            } else {
                LottieAnimationView lottieAnimationView4 = this.k;
                if (lottieAnimationView4 != null) {
                    lottieAnimationView4.setImageResource(i2);
                }
                LottieAnimationView lottieAnimationView5 = this.k;
                if (lottieAnimationView5 != null) {
                    lottieAnimationView5.setAlpha(f);
                }
            }
        }
        if (SkinHelper.shouldChangeSkin(this.y, 12)) {
            SkinHelper.renderView(12, this.y, this.k);
        }
    }
}
