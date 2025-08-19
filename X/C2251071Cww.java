package X;

import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import Y.AObjectS331S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.invite.api.FamiliarInviteApi;
import com.ss.android.ugc.aweme.invite.calling.DirectInviteNotificationWidget;
import com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteShareConfig;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.invite.multiselect.FamiliarInvitePanelV2;
import com.ss.android.ugc.aweme.invite.util.FamiliarInviteShareHelper;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251071Cww implements InterfaceC2251081Cwx {
    public static Disposable LIZIZ;
    public static WeakReference<FamiliarInviteDialog> LIZLLL;
    public static SoftReference<InvitePanelConfig> LJ;
    public static final C2251071Cww LIZ = new C2251071Cww();
    public static final Map<String, Long> LIZJ = new LinkedHashMap();

    @Override // X.InterfaceC2251081Cwx
    public final void LIZJ() {
        LJ = null;
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC2251081Cwx
    public final void dismissInvitePanel() {
        FamiliarInviteDialog familiarInviteDialog;
        Activity activity;
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        WeakReference<FamiliarInviteDialog> weakReference = LIZLLL;
        if (weakReference != null && (familiarInviteDialog = weakReference.get()) != null) {
            Context context = familiarInviteDialog.getContext();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null || activity.isFinishing()) {
                return;
            }
            try {
                familiarInviteDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.im.fam3", "disinv3pan", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.InterfaceC2251081Cwx
    public final boolean LIZ(AbstractC2246591Cpi abstractC2246591Cpi) {
        return abstractC2246591Cpi instanceof DirectInviteNotificationWidget;
    }

    public static IMContact LJIJ(Object obj) {
        if (!(obj instanceof IMUser) && !(obj instanceof IMConversation)) {
            if (obj instanceof C2251091Cwy) {
                return C2251101Cwz.LIZLLL((C2251091Cwy) obj);
            }
            return null;
        }
        return (IMContact) obj;
    }

    public static boolean LJIJI(DIAweTypeEnum dIAweTypeEnum) {
        if (dIAweTypeEnum == null) {
            return false;
        }
        for (DIAweTypeEnum dIAweTypeEnum2 : DIAweTypeEnum.values()) {
            if (dIAweTypeEnum.getAweType() == dIAweTypeEnum2.getAweType()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2251081Cwx
    public final Observable<InviteFriendResp> inviteFriend(Map<String, Object> queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        FamiliarInviteApi familiarInviteApi = C1295650jiC.LIZ;
        Observable<InviteFriendResp> observableSubscribeOn = C1295650jiC.LIZ.inviteFriend(queryMap).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.sharer.ui.SharePackage LJIJJ(com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r12) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2251071Cww.LJIJJ(com.ss.android.ugc.aweme.invite.model.InvitePanelConfig):com.ss.android.ugc.aweme.sharer.ui.SharePackage");
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJ(Context context, FamiliarInviteShareConfig familiarInviteShareConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        FamiliarInviteShareHelper.LIZIZ(context, familiarInviteShareConfig);
    }

    @Override // X.InterfaceC2251081Cwx
    public final DirectInviteNotificationWidget LJFF(Context context, NoticePushMessage message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        DirectInviteNotificationWidget directInviteNotificationWidget = new DirectInviteNotificationWidget(context);
        directInviteNotificationWidget.LJIIJJI(message);
        return directInviteNotificationWidget;
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJIIJJI(C2250901Cwf user, Room room) {
        FamiliarInviteDialog familiarInviteDialog;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(room, "room");
        WeakReference<FamiliarInviteDialog> weakReference = LIZLLL;
        if (weakReference != null && (familiarInviteDialog = weakReference.get()) != null) {
            familiarInviteDialog.refreshAfterInvite(user);
        }
    }

    @Override // X.InterfaceC2251081Cwx
    public final View LJIIL(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1076, parent, false);
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LIZLLL(Context context, C2251161Cx5 params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!TextUtils.isEmpty(params.LIZ)) {
            LIZJ.put(params.LIZ, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJII(List<C2250901Cwf> userList, Room room) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(room, "room");
        Iterator<T> it = userList.iterator();
        while (it.hasNext()) {
            LIZ.LJIIJJI((C2250901Cwf) it.next(), room);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2251081Cwx
    public final void LJIIJ(InvitePanelConfig panelConfig, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        LJ = new SoftReference<>(panelConfig);
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(new C2251111Cx0());
        }
        SharePackage sharePackageLJIJJ = LJIJJ(panelConfig);
        IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
        EnterRelationParams.V2.getClass();
        EnterRelationParams enterRelationParams = EnterRelationParams.Companion.LIZ(1, null).LIZ;
        enterRelationParams.b = sharePackageLJIJJ;
        contactSelectPanelService.enterChooseContact(context, enterRelationParams);
    }

    @Override // X.InterfaceC2251081Cwx
    public final FamiliarInvitePanelV2 LJIILLIIL(InvitePanelConfig invitePanelConfig, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isFinishing()) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (supportFragmentManager.isStateSaved()) {
                    return null;
                }
                FamiliarInvitePanelV2 familiarInvitePanelV2 = new FamiliarInvitePanelV2();
                familiarInvitePanelV2.setConfig(invitePanelConfig);
                if (invitePanelConfig.LJIIJ) {
                    try {
                        familiarInvitePanelV2.show(supportFragmentManager, "FamiliarInvitePanelV2");
                        return familiarInvitePanelV2;
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inv.im.fam3", "sinv3panv2", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        ALog.e("familiar invite", "invite panel v2 error", e);
                        return null;
                    }
                }
                return familiarInvitePanelV2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    @Override // X.InterfaceC2251081Cwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r8, java.util.List r9) {
        /*
            r7 = this;
            java.lang.String r0 = "userList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r6 = r9.iterator()
        Le:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r5 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r5
            boolean r4 = r5 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            if (r4 != 0) goto L22
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto Le
        L22:
            X.1Cwf r3 = new X.1Cwf
            r3.<init>()
            java.lang.String r1 = ""
            if (r4 == 0) goto L34
            r0 = r5
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto L35
        L34:
            r0 = r1
        L35:
            r3.LIZ = r0
            if (r4 == 0) goto L3d
            java.lang.String r0 = r5.getSecUid()
        L3d:
            r3.LIZJ = r5
            r3.LIZLLL = r8
            r2.add(r3)
            goto Le
        L45:
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog> r0 = X.C2251071Cww.LIZLLL
            if (r0 == 0) goto L82
            java.lang.Object r0 = r0.get()
            android.app.Dialog r0 = (android.app.Dialog) r0
            if (r0 == 0) goto L82
            boolean r1 = r0.isShowing()
            r0 = 1
            if (r1 != r0) goto L82
        L58:
            r1 = 0
            if (r0 == 0) goto L77
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog> r0 = X.C2251071Cww.LIZLLL
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog r0 = (com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog) r0
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r0.getConfig()
        L6b:
            if (r0 == 0) goto L74
            X.1Cx2 r0 = r0.LJIJ
            if (r0 == 0) goto L74
            r0.LIZ(r2)
        L74:
            X.C2251071Cww.LJ = r1
            return
        L77:
            java.lang.ref.SoftReference<com.ss.android.ugc.aweme.invite.model.InvitePanelConfig> r0 = X.C2251071Cww.LJ
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = (com.ss.android.ugc.aweme.invite.model.InvitePanelConfig) r0
            goto L6b
        L82:
            r0 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2251071Cww.LIZIZ(java.lang.String, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2251081Cwx
    public final void LJIILL(InvitePanelConfig invitePanelConfig, Context context) {
        Activity activity;
        int i;
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        dismissInvitePanel();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && activity.isFinishing()) {
            return;
        }
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(new C2251111Cx0());
        }
        Map<String, Long> invitedFriendMap = LIZJ;
        Intrinsics.checkNotNullParameter(invitedFriendMap, "invitedFriendMap");
        invitePanelConfig.LJIJJ = invitedFriendMap;
        if (invitePanelConfig.LIZJ()) {
            i = 150;
        } else {
            i = 50;
        }
        boolean zLIZJ = invitePanelConfig.LIZJ();
        FamiliarInviteApi familiarInviteApi = C1295650jiC.LIZ;
        Integer num = invitePanelConfig.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        LIZIZ = C1295650jiC.LIZ.getRecommendInviteFriends(0, i, iIntValue, zLIZJ ? 1 : 0).onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(86), 17)).map(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(invitePanelConfig, 253), 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(invitePanelConfig, context, 68), 42), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(invitePanelConfig, 254), 42));
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJIIZILJ(Context context, C2250901Cwf user, InvitePanelConfig panelConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        IMContact iMContactLJIJ = LJIJ(user.LIZJ);
        if (iMContactLJIJ != null) {
            LJIJJLI(context, iMContactLJIJ, panelConfig);
        }
    }

    public static void LJIJJLI(Context context, IMContact user, InvitePanelConfig panelConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        if (!LJIJI(panelConfig.LJJIJIL)) {
            return;
        }
        IMProxy.get().getShareService().LJJIJ(context, user, LJIJJ(panelConfig), new Callback() { // from class: X.038R
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                ((Boolean) obj).booleanValue();
            }
        });
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJIILJJIL(final Context context, List<C2250901Cwf> userList, InvitePanelConfig panelConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        if (!LJIJI(panelConfig.LJJIJIL)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = userList.iterator();
        while (it.hasNext()) {
            IMContact iMContactLJIJ = LJIJ(((C2250901Cwf) it.next()).LIZJ);
            if (iMContactLJIJ != null) {
                arrayList.add(iMContactLJIJ);
            }
        }
        IMProxy.get().getShareService().LJJIIJ(context, arrayList, LJIJJ(panelConfig), new Callback() { // from class: X.0LgP
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f112df6).show();
                }
            }
        });
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJI(Context context, Bundle bundle, Object obj, C20520215Bd c20520215Bd) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
        if (shareServiceLIZIZ != null) {
            shareServiceLIZIZ.genShareCode(context, bundle, obj, c20520215Bd);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2251081Cwx
    public final void LJIIIIZZ(Context context, String str, Boolean bool, InvitePanelConfig panelConfig) {
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        if (bool != null) {
            bool.booleanValue();
            if (str == null) {
                return;
            }
            if (bool.booleanValue()) {
                IMConversation iMConversation = new IMConversation();
                iMConversation.setConversationId(str);
                iMUser = iMConversation;
            } else {
                IMUser iMUser2 = new IMUser();
                iMUser2.setUid(str);
                iMUser = iMUser2;
            }
            LJIJJLI(context, iMUser, panelConfig);
        }
    }

    @Override // X.InterfaceC2251081Cwx
    public final void LJIIIZ(Context context, List userList, Bundle bundle, SharePackage sharePackage, final AObjectS331S0100000_42 aObjectS331S0100000_42) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userList, "userList");
        if (bundle == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = userList.iterator();
        while (it.hasNext()) {
            IMContact iMContactLJIJ = LJIJ(((C2250901Cwf) it.next()).LIZJ);
            if (iMContactLJIJ != null) {
                arrayList.add(iMContactLJIJ);
            }
        }
        IMProxy.get().getShareService().LJJIIJ(context, arrayList, sharePackage, new Callback() { // from class: X.14Nu
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                Function1<Boolean, Unit> function1 = aObjectS331S0100000_42;
                if (function1 != null) {
                    Intrinsics.checkNotNull(obj);
                    function1.invoke(obj);
                }
            }
        });
    }
}
