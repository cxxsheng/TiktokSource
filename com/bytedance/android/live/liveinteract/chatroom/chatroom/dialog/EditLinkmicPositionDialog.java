package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.AbstractC19783912Ly;
import X.C0C5M;
import X.C0CCE;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C294320BYt;
import X.C306630BtK;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313420CAf;
import X.C945080aal;
import X.InterfaceC1702406ep;
import X.InterfaceC306620BtJ;
import X.InterfaceC309910Byc;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILockPositionData;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S0102100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EditLinkmicPositionDialog extends BaseLiveDialog implements View.OnClickListener {
    public CompositeDisposable compositeDisposable;
    public final LinkUserInfoCenterV2 infoCenter;
    public final Boolean isEnlarged;
    public boolean isPositionUpdating;
    public String mActiveName;
    public TextView mAdjustGuestPosition;
    public TextView mAdjustTeamFightCamp;
    public TextView mCancel;
    public TextView mChangePosition;
    public TextView mDeletePositionName;
    public TextView mEditPositionName;
    public TextView mHint;
    public final boolean mIsAnchor;
    public int mLockStatus;
    public final boolean mOnlyShowName;
    public final IRoom mRoom;
    public TextView mSetPositionName;
    public int mTargetPosition;
    public TextView mUpdatePosition;
    public String requestPage;
    public int targetCamp;
    public final Boolean targetPositionIsAnchor;
    public int updateType;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final LinkUserInfoCenterV2 getInfoCenter() {
        return this.infoCenter;
    }

    public final int getMLockStatus() {
        return this.mLockStatus;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    private final void initTeamFightData() {
        int i;
        String strLJJIII;
        int iLIZIZ = C308510BwM.LIZIZ(this.mTargetPosition);
        if (iLIZIZ == 1) {
            i = 2;
        } else {
            i = 1;
        }
        this.targetCamp = i;
        this.updateType = 2;
        TextView textView = (TextView) findViewById(R.id._7j_res_0x7f0a0592);
        if (iLIZIZ == 1) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119362);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119363);
        }
        textView.setText(strLJJIII);
    }

    private final void showAdjustGuestPositionPanel() {
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            int iIntValue = numLJI.intValue();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionDialog(context, C309430Bxq.LJ(), iIntValue, this.mRoom, this.mTargetPosition));
            dismiss();
        }
    }

    private final void deletePositionName() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        if (this.mRoom == null) {
            return;
        }
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        if (!disableUpdateActionNameAsVerify() && (linkUserInfoCenterV2 = this.infoCenter) != null) {
            linkUserInfoCenterV2.LJJIIZI(this.mTargetPosition);
        }
        String str = this.mActiveName;
        if (str == null) {
            str = "";
        }
        C294320BYt.LJ(this.mTargetPosition, str, this.mOnlyShowName, zIsAdmin);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<AbstractC19783912Ly> positionAttribute = ((LinkApi) LiveClient.get().getService(LinkApi.class)).setPositionAttribute(this.mRoom.getId(), this.mTargetPosition, "");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(positionAttribute.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 3), 35), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 4), 35)));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean disableUpdateActionNameAsVerify() {
        /*
            r7 = this;
            X.0Bu7 r0 = X.C307130Bu8.e
            r0.getClass()
            boolean r0 = X.C307120Bu7.LJII()
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L1a
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r0 = r7.infoCenter
            if (r0 == 0) goto L1a
            int r1 = r7.mTargetPosition
            int r0 = r0.LJIIIZ()
            if (r1 != r0) goto L1a
            return r6
        L1a:
            com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2 r0 = r7.infoCenter
            r4 = 0
            if (r0 == 0) goto L68
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r0 = r0.e
            if (r0 == 0) goto L68
            java.util.Iterator r3 = r0.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            int r1 = r0.getUserPositionFlex()
            int r0 = r7.mTargetPosition
            if (r1 != r0) goto L27
        L3c:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r2 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r2
            if (r2 == 0) goto L69
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r2.getUser()
            if (r0 == 0) goto L69
            java.lang.String r1 = r0.getIdString()
        L4a:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r7.mRoom
            if (r0 == 0) goto L52
            java.lang.String r4 = r0.getOwnerUserIdString()
        L52:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            X.0Bu7 r0 = X.C307130Bu8.e
            r0.getClass()
            boolean r0 = X.C307120Bu7.LJII()
            if (r0 == 0) goto L6b
            if (r2 == 0) goto L6b
            if (r1 != 0) goto L6b
            return r6
        L66:
            r2 = r4
            goto L3c
        L68:
            r2 = r4
        L69:
            r1 = r4
            goto L4a
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.EditLinkmicPositionDialog.disableUpdateActionNameAsVerify():boolean");
    }

    private final void logChangePosition() {
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils.LJLZ(map);
        map.put("seat_num", String.valueOf(this.mTargetPosition + 1));
        String str = this.mActiveName;
        if (str == null) {
            str = "";
        }
        map.put("seat_name", str);
        map.put("setting_page", "edit_seat_setting");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_setting_click", map, IRoom.class);
    }

    private final void logLock() {
        String str;
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils.LJLZ(map);
        if (this.mLockStatus == LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal()) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("button_type", str);
        map.put("seat_num", String.valueOf(this.mTargetPosition));
        String str2 = this.mActiveName;
        if (str2 == null) {
            str2 = "";
        }
        map.put("seat_name", str2);
        map.put("setting_page", "edit_seat_setting");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_lock_click", map, IRoom.class);
    }

    private final boolean needHideChangePosition() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        if (C309430Bxq.LJJIJIL() && !C309430Bxq.LJIIZILJ()) {
            return true;
        }
        if (C309430Bxq.LJJIJIL() && C309430Bxq.LJIIZILJ() && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(14) && !C308510BwM.LJ()) {
            return true;
        }
        if (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(this.mRoom)) {
            return true;
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 24) {
            return true;
        }
        return false;
    }

    private final void updateLinkedPosition() {
        if (!C309430Bxq.LJIIZILJ() && !C309430Bxq.LJJIJIIJIL()) {
            if (LinkMicPlayMode.isEqualOnVoice(this.mRoom) || C309430Bxq.LJIILIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLinkedPosition toPosition  : ");
                sb.append(this.mTargetPosition);
                ALogger.d("EditLinkmicPositionDialog", StringBuilderCache.release(sb));
                if (!this.isPositionUpdating && this.mRoom != null) {
                    this.isPositionUpdating = true;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.compositeDisposable.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).updateLinkerPosition(this.mRoom.getId(), this.mRoom.getId(), this.mTargetPosition, 5L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 5), 35), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 6), 35)));
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            interfaceC309910BycLIZ.LLZLLLL(this.mTargetPosition);
        }
        dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:233:0x0521  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initViews() {
        /*
            Method dump skipped, instructions count: 1337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.EditLinkmicPositionDialog.initViews():void");
    }

    public final void setMLockStatus(int i) {
        this.mLockStatus = i;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public final EditLinkmicPositionDialog setParams(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.requestPage = requestPage;
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d396f, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
    }

    public void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog__onClick$___twin___(View v) {
        int iOrdinal;
        int i;
        Intrinsics.checkNotNullParameter(v, "v");
        boolean zLJJJJLI = C309430Bxq.LJJJJLI();
        int id = v.getId();
        if (id == R.id.dbl) {
            if (this.mLockStatus == LinkmicPositionItem.LinkmicPositionStatus.LOCKED.ordinal()) {
                if (this.mIsAnchor) {
                    i = R.string.__res_0x7f11a076;
                } else {
                    i = R.string.__res_0x7f11a075;
                }
                ToastUtil.centerToast(i);
                return;
            }
            updateLinkedPosition();
            logChangePosition();
            return;
        }
        if (id == R.id.xv9) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context, this.mTargetPosition, this.mRoom, "", this.mOnlyShowName, true));
            dismiss();
            C294320BYt.LIZ("name", this.mOnlyShowName, true, zLJJJJLI, this.mTargetPosition);
            return;
        }
        if (id == R.id.hg9) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InputPositionNameDialog(context2, this.mTargetPosition, this.mRoom, this.mActiveName, this.mOnlyShowName, false));
            dismiss();
            int i2 = this.mTargetPosition;
            C294320BYt.LIZ("name", this.mOnlyShowName, C294320BYt.LJFF(i2), zLJJJJLI, i2);
            return;
        }
        if (id == R.id.fvd) {
            deletePositionName();
            return;
        }
        if (id == R.id._3v7_res_0x7f0ac1db) {
            int i3 = this.mTargetPosition;
            int i4 = this.mLockStatus;
            LinkmicPositionItem.LinkmicPositionStatus linkmicPositionStatus = LinkmicPositionItem.LinkmicPositionStatus.LOCKED;
            if (i4 == linkmicPositionStatus.ordinal()) {
                iOrdinal = LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal();
            } else {
                iOrdinal = linkmicPositionStatus.ordinal();
            }
            lockPosition(i3, iOrdinal);
            return;
        }
        if (id == R.id.b5b) {
            dismiss();
            return;
        }
        if (id == R.id._7f_res_0x7f0a058e) {
            showAdjustGuestPositionPanel();
            C294320BYt.LIZ("order", true, true, zLJJJJLI, this.mTargetPosition);
        } else {
            if (id != R.id._7j_res_0x7f0a0592) {
                return;
            }
            TeamFightContext.j.getClass();
            if (C306630BtK.LJ()) {
                InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
                if (interfaceC306620BtJLIZLLL != null) {
                    interfaceC306620BtJLIZLLL.updateTeamFightCamp(this.updateType, this.targetCamp, this.mTargetPosition, null);
                }
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119364));
            }
            dismiss();
        }
    }

    public static void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(EditLinkmicPositionDialog editLinkmicPositionDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(editLinkmicPositionDialog, view);
        } else {
            OperateMonitor.onClick(view, editLinkmicPositionDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(editLinkmicPositionDialog, view);
        }
    }

    public static void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(EditLinkmicPositionDialog editLinkmicPositionDialog, View view) {
        String simpleName;
        editLinkmicPositionDialog.com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(editLinkmicPositionDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.di.EditLinkmicPositionDialog", "com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_EditLinkmicPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void lockPosition(int i, int i2) {
        if (this.mRoom == null) {
            return;
        }
        logLock();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<ILockPositionData>> singleLockPostion = ((LinkApi) LiveClient.get().getService(LinkApi.class)).lockPostion(this.mRoom.getId(), i, i2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(singleLockPostion.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS2S0102100_6(this, i2, i, jCurrentTimeMillis, 0), 35), new AConsumerS94S0100000_6((Function1) new ALambdaS2S0102100_6(i, i2, jCurrentTimeMillis, this, 1), 35)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditLinkmicPositionDialog(Context mContext, boolean z, int i, IRoom iRoom, boolean z2, Boolean bool, Boolean bool2) {
        super(mContext, true);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mIsAnchor = z;
        this.mTargetPosition = i;
        this.mRoom = iRoom;
        this.mOnlyShowName = z2;
        this.isEnlarged = bool;
        this.targetPositionIsAnchor = bool2;
        this.requestPage = "";
        this.mActiveName = "";
        this.targetCamp = -1;
        this.compositeDisposable = new CompositeDisposable();
        this.mLockStatus = LinkmicPositionItem.LinkmicPositionStatus.NORMAL.ordinal();
        this.infoCenter = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
    }
}
