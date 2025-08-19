package com.bytedance.android.livesdk.interactivity.im;

import X.AbstractC1128204Mr;
import X.C06RT;
import X.C078W;
import X.C07B7;
import X.C07BH;
import X.C07NY;
import X.C1621730sC8;
import X.C1621750sCA;
import X.C1621790sCE;
import X.C1673506aA;
import X.C1808706vy;
import X.C1815506x4;
import X.C1888507Lc;
import X.C1888807Lf;
import X.InterfaceC1579120r5P;
import X.InterfaceC1621740sC9;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IMToolbarBehavior implements C078W, InterfaceC1621740sC9, Observer<KVData> {
    public final BitmapDrawable a;
    public DataCenter b;
    public View c;
    public Context d;
    public TextView e;
    public View f;
    public HSImageView g;
    public RelativeLayout h;
    public Room i;
    public IMIndustryServiceInfo j;
    public final Lazy k;
    public boolean l;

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
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZJ(String str) {
        ToastUtil.centerToast(R.string.__res_0x7f11aea8);
        C1621790sCE.LIZ(str, null);
    }

    public IMToolbarBehavior(BitmapDrawable iconDrawable) {
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
        this.a = iconDrawable;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 265));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_end_live")) {
            ToastUtil.centerToast(R.string.__res_0x7f11aea7);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, IMToolbarBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        HSImageView hSImageView;
        IMIndustryServiceInfo imIndustryServiceInfo;
        ResKeyEnum resKeyEnum;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        if (C1888807Lf.LIZIZ() && (hSImageView = this.g) != null) {
            Room room = this.i;
            if (room != null && (imIndustryServiceInfo = room.getImIndustryServiceInfo()) != null) {
                ConsultInfo consultInfo = imIndustryServiceInfo.consultInfo;
                if (consultInfo != null && consultInfo.roles == 2) {
                    resKeyEnum = ResKeyEnum.IM_MANAGER;
                } else {
                    resKeyEnum = ResKeyEnum.IM_AUDIENCE;
                }
                C1888807Lf.LIZLLL(c1888507Lc).LIZJ(C07B7.LIZ(resKeyEnum, this.a), hSImageView, new C07BH() { // from class: X.07a8
                    @Override // X.C07BH
                    public final void LIZ(Disposable disposable) {
                    }

                    @Override // X.C07BH
                    public final void LIZIZ(SkinLoadResultType result, String str) {
                        HSImageView hSImageView2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (result == SkinLoadResultType.SUCCESS && (hSImageView2 = this.LIZ.g) != null) {
                            hSImageView2.setBackgroundResource(0);
                        }
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateUnread failed null data ");
            sb.append(this.i);
            LIZJ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof C1815506x4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try fold toolbar behavior : ");
            C1815506x4 c1815506x4 = (C1815506x4) command;
            sb.append(c1815506x4.LIZ);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (c1815506x4.LIZ) {
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.LIVE_IM_ENTRANCE_MORE.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, (IMToolbarMoreBehavior) this.k.getValue());
                return;
            }
            C1673506aA.LIZJ().LJJIIJZLJL(ToolbarButton.LIVE_IM_ENTRANCE_MORE.extended(), (IMToolbarMoreBehavior) this.k.getValue());
        }
    }

    public final void LIZLLL(int i) {
        String strValueOf;
        IMIndustryServiceInfo imIndustryServiceInfo;
        int i2;
        if (!this.l) {
            return;
        }
        if (i > 99) {
            strValueOf = "99+";
        } else {
            strValueOf = String.valueOf(i);
        }
        Room room = this.i;
        if (room != null && (imIndustryServiceInfo = room.getImIndustryServiceInfo()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try update unread , count : ");
            sb.append(i);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALogger.d("TTLIVE_IM_INDUSTRY", msg);
            ConsultInfo consultInfo = imIndustryServiceInfo.consultInfo;
            int i3 = 0;
            if (consultInfo != null) {
                i2 = consultInfo.roles;
            } else {
                i2 = 0;
            }
            if (i2 != 2) {
                TextView textView = this.e;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                TextView textView2 = this.e;
                if (textView2 != null) {
                    textView2.setText("");
                }
                View view = this.f;
                if (view != null) {
                    if (i <= 0) {
                        i3 = 4;
                    }
                    view.setVisibility(i3);
                    return;
                }
                return;
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            TextView textView3 = this.e;
            if (textView3 != null) {
                textView3.setText(strValueOf);
            }
            TextView textView4 = this.e;
            if (textView4 == null) {
                return;
            }
            if (i <= 0) {
                i3 = 4;
            }
            textView4.setVisibility(i3);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateUnread failed null data ");
        sb2.append(this.i);
        LIZJ(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1621740sC9
    public final void LIZ(final int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on Count Update :spUid ");
        sb.append(j);
        sb.append(",  count ");
        sb.append(i);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (MainThreadPostUtils.LIZ()) {
            LIZLLL(i);
        } else {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0sCF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(i);
                }
            });
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        InterfaceC1579120r5P hostIMService;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.l = false;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
            ((IMServiceWrapper) hostIMService).LIZ.getClass();
            EventBusWrapper.post(new IMLiveRoomCloseEvent());
        }
        ((HashMap) C1621730sC8.LIZIZ).clear();
        C1621730sC8.LIZJ = 0L;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        ConsultInfo consultInfo;
        IHostBusiness iHostBusiness;
        InterfaceC1579120r5P hostIMService;
        String ownerUserIdString;
        RelativeLayout relativeLayout;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.l = true;
        this.b = dataCenter;
        this.d = view.getContext();
        this.c = view;
        IMIndustryServiceInfo iMIndustryServiceInfo = null;
        Object obj = dataCenter.get("data_room", (String) null);
        if (!(obj instanceof Room)) {
            obj = null;
        }
        this.i = (Room) obj;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2gk_res_0x7f0ab911);
        if (LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT.INSTANCE.getValue().booleanValue() && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0t3_res_0x7f0aae9e)) != null) {
            viewGroup.setClipChildren(false);
        }
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lel);
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            hSImageView.setBackgroundDrawable(this.a);
        }
        this.h = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0t4_res_0x7f0aae9f);
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(4);
        }
        Room room = this.i;
        if (room != null) {
            iMIndustryServiceInfo = room.imIndustryServiceInfo;
        }
        this.j = iMIndustryServiceInfo;
        if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(dataCenter, false)))) {
            C1808706vy.LIZ(this.h);
        }
        if (C07NY.LIZ.getValue().booleanValue() && (relativeLayout = this.h) != null) {
            relativeLayout.setBackgroundResource(R.drawable.__res_0x7f086566);
        }
        C1621730sC8.LIZJ(this);
        IMIndustryServiceInfo iMIndustryServiceInfo2 = this.j;
        if (iMIndustryServiceInfo2 != null && (consultInfo = iMIndustryServiceInfo2.consultInfo) != null && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
            Room room2 = this.i;
            if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                ownerUserIdString = "0";
            }
            ((IMServiceWrapper) hostIMService).LIZIZ(consultInfo.roles, ownerUserIdString, new ALambdaS505S0200000_32(consultInfo, this, 207));
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_end_live", this);
        }
        C1621750sCA.LIZIZ(this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.android.livesdk.interactivity.im.IMToolbarBehavior r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.im.IMToolbarBehavior.LIZIZ(com.bytedance.android.livesdk.interactivity.im.IMToolbarBehavior, android.view.View):void");
    }
}
