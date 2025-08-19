package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp;
import com.ss.android.ugc.aweme.im.sdk.chat.ecommerce.IMVideoPlayActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoNewYearGreetingExp;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.IMGreetCardComponent;
import com.ss.android.ugc.aweme.im.sdk.game.userinfopanel.MiniGameUserInfoDialog;
import com.ss.android.ugc.aweme.im.sdk.service.ImMiscService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.sub.ecommerce.IMEcommerceGiftManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.NoticeEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarCustomerCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.SideBarNotificationCellComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247391Cr0 extends ImMiscService implements IExternalMiscService {
    public static final C2247391Cr0 LIZJ = new C2247391Cr0();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final Class<?> LJII() {
        return SideBarCustomerCellComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final Class<?> LJIIIIZZ() {
        return SideBarNotificationCellComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final Class<?> LJIIJ() {
        return NoticeEntranceComponent.class;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final void LIZ() {
        EventBusWrapper.post(new C1728530uyO("socialeffect"));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final int LIZIZ() {
        return IMGreetCardInsertExp.LIZJ.LIZIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final int LJIIJJI() {
        return IMGreetCardInsertExp.LIZJ.LIZIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final int LJIILIIL() {
        return IMGreetCardInsertExp.LIZJ.LIZIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final int LJFF() {
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        if (iMGreetCardInsertExp.LJI()) {
            return iMGreetCardInsertExp.LIZIZ().LJIILL();
        }
        return C2247381Cqz.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final int LJIILJJIL() {
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        if (iMGreetCardInsertExp.LJI()) {
            return iMGreetCardInsertExp.LIZIZ().LJIILLIIL();
        }
        return C2247381Cqz.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final boolean LJ(Activity activity) {
        return activity instanceof ImPictureSwitchCameraActivity;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final boolean LIZLLL(String str) {
        if (IMMangoNewYearGreetingExp.LIZ()) {
            MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
            return EffectListStore.LIZIZ(str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final String LJIIIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ConcurrentLinkedDeque<Aweme> concurrentLinkedDeque = IMGreetCardComponent.i;
        return AnonymousClass0345.LIZ(eventType);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final void LJIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IMEcommerceGiftManager.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final void LJIILL(Context context, C1752300vaj data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = IMVideoPlayActivity.c;
        Intent intent = new Intent(context, (Class<?>) IMVideoPlayActivity.class);
        intent.putExtra("video_url", data.LIZ);
        intent.putExtra("video_width", data.LIZIZ);
        intent.putExtra("video_height", data.LIZJ);
        intent.putExtra("image_url", data.LIZLLL);
        intent.putExtra("vid", data.LJ);
        intent.putExtra("is_giver", data.LJFF);
        ContextCompat.startActivity(context, intent, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final void LJI(String str, String str2, String str3, boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/net, sendMangoRequest effectId=");
        sb.append(str);
        sb.append(", taskId=");
        sb.append(str2);
        sb.append(", toAsync=");
        sb.append(z);
        sb.append(", bizType=");
        sb.append(str3);
        IMLog.i(StringBuilderCache.release(sb));
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        EffectListStore.LIZLLL(Integer.valueOf(i), str, str2, str3, null);
        EventBusWrapper.post(new C1728530uyO("toAsync"));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMiscService
    public final void LIZJ(String str, final Activity activity, final C2247441Cr5 c2247441Cr5, final DialogInterface.OnShowListener onShowListener, final DialogInterface.OnDismissListener onDismissListener) {
        if (!TextUtils.isEmpty(str) && activity != null) {
            IMProxy.get().getXrtcService().LIZIZ(null, str, new InterfaceC1849040y6l() { // from class: X.05cR
                @Override // X.InterfaceC1849040y6l
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
                    QmiHandler.setName2(transmitHandler, "MiniAppHelper$showMiniGameUserInfoDialog$1_onQueryError");
                    final InterfaceC1432605cP interfaceC1432605cP = c2247441Cr5;
                    transmitHandler.post(new Runnable() { // from class: X.05cQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1432605cP interfaceC1432605cP2 = interfaceC1432605cP;
                            if (interfaceC1432605cP2 != null) {
                                interfaceC1432605cP2.onOpenFail();
                            }
                        }
                    });
                }

                @Override // X.InterfaceC1849040y6l
                public final void LIZIZ(final User user) {
                    TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
                    QmiHandler.setName2(transmitHandler, "MiniAppHelper$showMiniGameUserInfoDialog$1_onQueryResult");
                    final Activity activity2 = activity;
                    final InterfaceC1432605cP interfaceC1432605cP = c2247441Cr5;
                    final DialogInterface.OnShowListener onShowListener2 = onShowListener;
                    final DialogInterface.OnDismissListener onDismissListener2 = onDismissListener;
                    transmitHandler.post(new Runnable() { // from class: X.05cO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (activity2 != null && user != null) {
                                MiniGameUserInfoDialog miniGameUserInfoDialog = new MiniGameUserInfoDialog(activity2, user);
                                miniGameUserInfoDialog.setLaunchFrom(activity2.getIntent().getStringExtra("launch_from"));
                                miniGameUserInfoDialog.setOnShowListener(onShowListener2);
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(miniGameUserInfoDialog, onDismissListener2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(miniGameUserInfoDialog);
                                return;
                            }
                            InterfaceC1432605cP interfaceC1432605cP2 = interfaceC1432605cP;
                            Intrinsics.checkNotNull(interfaceC1432605cP2);
                            interfaceC1432605cP2.onOpenFail();
                        }
                    });
                }
            });
        } else {
            c2247441Cr5.onOpenFail();
        }
    }
}
