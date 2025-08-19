package com.bytedance.android.livesdk.interactivity.im;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C1621630sBy;
import X.C1621730sC8;
import X.C1621750sCA;
import X.C1621790sCE;
import X.C1673506aA;
import X.C1888507Lc;
import X.InterfaceC1579120r5P;
import X.InterfaceC1621740sC9;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.im.ConsultInfo;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IMToolbarMoreBehavior implements C078W, InterfaceC1621740sC9, Observer<KVData> {
    public DataCenter a;
    public View b;
    public Context c;
    public View d;
    public HSImageView e;
    public TextView f;
    public RelativeLayout g;
    public Room h;
    public IMIndustryServiceInfo i;
    public boolean j;
    public String k;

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

    public IMToolbarMoreBehavior(BitmapDrawable iconDrawable) {
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
    }

    public final void LIZJ(String str) {
        ToastUtil.centerToast(R.string.__res_0x7f11aea8);
        C1621790sCE.LIZ(str, null);
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", Boolean.TRUE);
        }
    }

    public final void LIZLLL(int i) {
        int i2;
        if (!this.j) {
            return;
        }
        View view = this.d;
        if (view != null) {
            if (i > 0) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view.setVisibility(i2);
        }
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_im_entrance_folded_unread", Integer.valueOf(i));
        }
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
            OperateMonitor.onClick(view, IMToolbarMoreBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.InterfaceC1621740sC9
    public final void LIZ(int i, long j) {
        LIZLLL(i);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        InterfaceC1579120r5P hostIMService;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.j = false;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
            ((IMServiceWrapper) hostIMService).LIZ.getClass();
            EventBusWrapper.post(new IMLiveRoomCloseEvent());
        }
        String str = this.k;
        if (str != null) {
            ((HashMap) C1621730sC8.LIZIZ).remove(str);
        }
        dataCenter.lambda$put$1("data_live_im_entrance_folded_unread", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.android.livesdk.interactivity.im.IMToolbarMoreBehavior r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.im.IMToolbarMoreBehavior.LIZIZ(com.bytedance.android.livesdk.interactivity.im.IMToolbarMoreBehavior, android.view.View):void");
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        ConsultInfo consultInfo;
        int i;
        HSImageView hSImageView;
        Drawable background;
        Drawable drawableMutate;
        int i2;
        InterfaceC1579120r5P hostIMService;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.j = true;
        this.a = dataCenter;
        this.c = view.getContext();
        this.b = view;
        IMIndustryServiceInfo iMIndustryServiceInfo = null;
        Object obj = dataCenter.get("data_room", (String) null);
        if (!(obj instanceof Room)) {
            obj = null;
        }
        this.h = (Room) obj;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lel);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        this.g = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0t4_res_0x7f0aae9f);
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        Room room = this.h;
        if (room != null) {
            iMIndustryServiceInfo = room.imIndustryServiceInfo;
        }
        this.i = iMIndustryServiceInfo;
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a5d));
        }
        this.k = C1621730sC8.LIZJ(this);
        IMIndustryServiceInfo iMIndustryServiceInfo2 = this.i;
        if (iMIndustryServiceInfo2 != null && (consultInfo = iMIndustryServiceInfo2.consultInfo) != null) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
                Room room2 = this.h;
                if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "0";
                }
                ((IMServiceWrapper) hostIMService).LIZIZ(consultInfo.roles, ownerUserIdString, new ALambdaS916S0100000_32(this, 731));
            }
            if (consultInfo.roles == 2) {
                i = R.drawable.__res_0x7f086d23;
            } else {
                i = R.drawable.__res_0x7f086d24;
            }
            HSImageView hSImageView2 = this.e;
            if (hSImageView2 != null) {
                hSImageView2.setBackgroundResource(i);
            }
            IService iServiceLJIIJ = ServiceManager.LJIIJ(IRoomService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            IRoomService iRoomService = (IRoomService) iServiceLJIIJ;
            if (iRoomService.isAudienceNewMorePanel(this.a) && (hSImageView = this.e) != null && (background = hSImageView.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
                if (iRoomService.isAudienceNewMorePanelLightTheme(this.a)) {
                    i2 = -15329245;
                } else {
                    i2 = -1;
                }
                drawableMutate.setColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
            }
            DataCenter dataCenter2 = this.a;
            if (dataCenter2 != null) {
                DialogUIHelper.INSTANCE.updateUI(DataCenterExtensionsKt.isAnchor(dataCenter2, false), new ALambdaS863S0100000_32(this, 266));
            }
        }
        DataCenter dataCenter3 = this.a;
        if (dataCenter3 != null) {
            dataCenter3.observe("cmd_end_live", this);
        }
        if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.LIVE_IM_ENTRANCE_MORE)) {
            C1621750sCA.LIZIZ(this.a);
        } else {
            ALogger.d("TTLIVE_IM_INDUSTRY", "im entrance folded more showing failed");
        }
    }
}
