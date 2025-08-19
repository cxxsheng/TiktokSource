package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.AbstractC19783912Ly;
import X.C0BZ3;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C309430Bxq;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InputPositionNameDialog extends CommonBottomDialog {
    public static final C0BZ3 Companion = new Object() { // from class: X.0BZ3
    };
    public boolean audioMode;
    public CompositeDisposable compositeDisposable;
    public boolean isAdmin;
    public final boolean isFirstEdit;
    public final boolean isGuest;
    public final String mName;
    public final IRoom mRoom;
    public int position;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3997;
    }

    public final int getPosition() {
        return this.position;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean disableUpdateActionNameAsVerify() {
        /*
            r7 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r2 = r0.getLinkUserInfoCenter()
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r2 = (com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2) r2
            X.0Bu7 r0 = X.C307130Bu8.e
            r0.getClass()
            boolean r0 = X.C307120Bu7.LJII()
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L26
            if (r2 == 0) goto L26
            int r1 = r7.position
            int r0 = r2.LJIIIZ()
            if (r1 != r0) goto L26
            return r6
        L26:
            r4 = 0
            if (r2 == 0) goto L72
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r0 = r2.e
            if (r0 == 0) goto L72
            java.util.Iterator r3 = r0.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            int r1 = r0.getUserPosition()
            int r0 = r7.position
            if (r1 != r0) goto L31
        L46:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r2 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r2
            if (r2 == 0) goto L73
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r2.getUser()
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.getIdString()
        L54:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r7.mRoom
            if (r0 == 0) goto L5c
            java.lang.String r4 = r0.getOwnerUserIdString()
        L5c:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            X.0Bu7 r0 = X.C307130Bu8.e
            r0.getClass()
            boolean r0 = X.C307120Bu7.LJII()
            if (r0 == 0) goto L75
            if (r2 == 0) goto L75
            if (r1 != 0) goto L75
            return r6
        L70:
            r2 = r4
            goto L46
        L72:
            r2 = r4
        L73:
            r1 = r4
            goto L54
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InputPositionNameDialog.disableUpdateActionNameAsVerify():boolean");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onAttachedToWindow();
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -1);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setGravity(80);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setBackgroundDrawable(new ColorDrawable(0));
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setSoftInputMode(16);
            }
            Window window6 = getWindow();
            if (window6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window6, 1024);
            }
            Window window7 = getWindow();
            if (window7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window7, 262144);
            }
            Window window8 = getWindow();
            if (window8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window8, 32);
            }
        }
    }

    public final void submit() {
        Editable text;
        String string;
        Object obj;
        String str;
        if (this.mRoom != null && (text = ((EditText) findViewById(R.id.hjc)).getText()) != null && (string = text.toString()) != null && string.length() > 0) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (!disableUpdateActionNameAsVerify() && linkUserInfoCenterV2 != null) {
                linkUserInfoCenterV2.LJJIIZI(this.position);
            }
            int i = this.position;
            boolean z = this.isGuest;
            boolean z2 = this.isFirstEdit;
            boolean z3 = this.isAdmin;
            HashMap map = new HashMap();
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, map);
            map.put("seat_name", string);
            map.put("seat_num", String.valueOf(i));
            String str2 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_guest", obj);
            if (!z2) {
                str2 = "0";
            }
            map.put("is_first_edit", str2);
            if (z3) {
                str = "administrator";
            } else {
                str = "anchor";
            }
            map.put("user_type", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_name_submit", map, IRoom.class, C274780Aj3.class);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Single<AbstractC19783912Ly> positionAttribute = ((LinkApi) LiveClient.get().getService(LinkApi.class)).setPositionAttribute(this.mRoom.getId(), this.position, string);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(positionAttribute.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, string, jCurrentTimeMillis, 0), 36), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, string, jCurrentTimeMillis, 1), 36)));
        }
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final boolean onEnter(int i) {
        if (i == 66) {
            submit();
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x019d  */
    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InputPositionNameDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPositionNameDialog(Context context, int i, IRoom iRoom, String str, boolean z, boolean z2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.position = i;
        this.mRoom = iRoom;
        this.mName = str;
        this.isGuest = z;
        this.isFirstEdit = z2;
        this.compositeDisposable = new CompositeDisposable();
        this.audioMode = C309430Bxq.LJIILL();
    }
}
