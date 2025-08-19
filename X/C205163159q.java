package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLiteLiveExp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.ShortVideoRoomType;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.159q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205163159q implements InterfaceC1858670yMI {
    public static final C205163159q LIZ = new C205163159q();
    public static final ILiveOuterService LIZIZ = LiveOuterService.LLLLLLIL();
    public static final String LIZJ = "im_tracker_extra";
    public static final String LIZLLL = "share_user_id";
    public static final String LJ = "live.intent.extra.EXTRA_PARAMS";
    public static final String LJFF = "anchor_id";
    public static final int LJI = 2;
    public static final int LJII = 1;
    public static final int LJIIIIZZ = 7;
    public static final String LJIIIZ = "live_common_share_params";

    @Override // X.InterfaceC1858670yMI
    public final int LJI() {
        return LJII;
    }

    @Override // X.InterfaceC1858670yMI
    public final String LJIIIZ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1858670yMI
    public final int LJIIL() {
        return LJI;
    }

    @Override // X.InterfaceC1858670yMI
    public final String LJIILIIL() {
        return LIZJ;
    }

    @Override // X.InterfaceC1858670yMI
    public final String LJIIZILJ() {
        return LJIIIZ;
    }

    @Override // X.InterfaceC1858670yMI
    public final int LJIJJLI() {
        return LJIIIIZZ;
    }

    @Override // X.InterfaceC1858670yMI
    public final String LJIL() {
        return LJ;
    }

    @Override // X.InterfaceC1858670yMI
    public final void LIZJ() {
        LiveOuterService.LLLLLLIL().LIZJ();
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean LJ() {
        return C928740aAP.LIZIZ(-1L);
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJJIII() {
        LIZIZ.notifyIMFansManagePageDestory();
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean inLivingRoom() {
        return LIZIZ.inLivingRoom();
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean isAudienceLinkEngineOn() {
        return LIZIZ.isAudienceLinkEngineOn();
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean isLiveAvailable() {
        return LIZIZ.isLiveAvailable();
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean isStreaming() {
        return LIZIZ.isStreaming();
    }

    @Override // X.InterfaceC1858670yMI
    public final void LIZ() {
        LIZIZ.getLive().resumeLivePlayController();
    }

    @Override // X.InterfaceC1858670yMI
    public final String LJIJ() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            return liveService.getLiveFloatWindowTypeForLog();
        }
        return null;
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean isLiveTalkRoomFloatWindowShowing() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || !liveService.isLiveTalkRoomFloatWindowShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1858670yMI
    public final void pauseLive() {
        LIZIZ.getLive().pauseLivePlayController();
    }

    @Override // X.InterfaceC1858670yMI
    public final Boolean showUserCellularEnable() {
        return Boolean.valueOf(LIZIZ.showUserCellularEnable());
    }

    @Override // X.InterfaceC1858670yMI
    public final void stopShowFloat() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.stopShowFloat();
        }
    }

    @Override // X.InterfaceC1858670yMI
    public final C1290240jZT LJFF() {
        LIZIZ.LLL().getClass();
        return new C1290240jZT(C1119570f8C.LIZ);
    }

    @Override // X.InterfaceC1858670yMI
    public final String LJIIIIZZ() {
        Pair<Integer, String> livePushOpenType;
        String second;
        ILiveOuterService iLiveOuterService = LIZIZ;
        if (iLiveOuterService == null || (livePushOpenType = iLiveOuterService.getLivePushOpenType()) == null || (second = livePushOpenType.getSecond()) == null) {
            return "";
        }
        return second;
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean floatWindowIsShowing() {
        IInnerLiveFloatWindowService iInnerLiveFloatWindowService = (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class);
        if (iInnerLiveFloatWindowService == null || !iInnerLiveFloatWindowService.floatWindowIsShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1858670yMI
    public final Long getRoomId() {
        ILiveRoomService iLiveRoomServiceRoomService;
        Room currentRoomFromRoomContext;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null && (currentRoomFromRoomContext = iLiveRoomServiceRoomService.getCurrentRoomFromRoomContext()) != null) {
            return Long.valueOf(currentRoomFromRoomContext.getRoomId());
        }
        return null;
    }

    @Override // X.InterfaceC1858670yMI
    public final Long LIZIZ() {
        String ownerUserIdString;
        ILiveRoomService iLiveRoomServiceRoomService;
        Room currentRoomFromRoomContext;
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null && (currentRoomFromRoomContext = iLiveRoomServiceRoomService.getCurrentRoomFromRoomContext()) != null) {
            ownerUserIdString = currentRoomFromRoomContext.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        return Long.valueOf(companion.toAwemeUserId(ownerUserIdString));
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ.LLILL();
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJIJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1297810jlg.LIZIZ(activity);
    }

    @Override // X.InterfaceC1858670yMI
    public final void matchRoomOnDismissDialog(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ.matchRoomOnDismissDialog(key);
    }

    @Override // X.InterfaceC1858670yMI
    public final Object LJII(Object obj) {
        C1295040jhD c1295040jhDLLJJJJ;
        ILiveOuterService iLiveOuterService = LIZIZ;
        if (iLiveOuterService != null && (c1295040jhDLLJJJJ = iLiveOuterService.LLJJJJ()) != null) {
            Intrinsics.checkNotNull(obj);
            return c1295040jhDLLJJJJ.LIZ("live_anchor_announcement_opt_switch", obj);
        }
        return null;
    }

    @Override // X.InterfaceC1858670yMI
    public final void dismissFloatWindow(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        IInnerLiveFloatWindowService iInnerLiveFloatWindowService = (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class);
        if (iInnerLiveFloatWindowService != null) {
            iInnerLiveFloatWindowService.dismissFloatWindow(reason);
        }
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean isFaceLiveSdkActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.isFaceLiveSdkActivity(activity)) {
            return true;
        }
        return false;
    }

    public static String LJJIIJZLJL(IMSessionInteract iMSessionInteract) {
        if (!(iMSessionInteract instanceof IMSessionInteract)) {
            iMSessionInteract = null;
        }
        if (iMSessionInteract != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_list");
            sb.append('_');
            sb.append(iMSessionInteract.LJJIIJ().LJ);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "im_list";
    }

    @Override // X.InterfaceC1858670yMI
    public final C2249311Cu6 LJIILLIIL(ViewGroup parentView, int i) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        return new C2249311Cu6(parentView, i);
    }

    @Override // X.InterfaceC1858670yMI
    public final void showDefaultNotificationSettingDialog(Context context, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.showDefaultNotificationSettingDialog(context, scene);
        }
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJIIJJI(String key, DialogFragment dialogFragment) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        LIZIZ.matchRoomOnShowDialog(key, dialogFragment, -1);
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJJ(DialogFragment fragment, FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.startShowFloat(fragment, rootView, new InnerContextEntity.InnerFloatExtra());
        }
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJJI(FragmentActivity context, final Function1<? super Boolean, Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        C205166159t.LIZIZ(LIZIZ.LLD(), context, !PlatformAbility.LIZIZ.getApplication().isNightMode(), false, new InterfaceC205164159r() { // from class: X.11IW
            @Override // X.InterfaceC205164159r
            public final void onDialogDismiss(boolean z) {
                onDismiss.invoke(Boolean.valueOf(z));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1858670yMI
    public final void LJJIFFI(Activity activity, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity instanceof InterfaceC1053130dP2) {
            InterfaceC1053130dP2 interfaceC1053130dP2 = (InterfaceC1053130dP2) activity;
            if (interfaceC1053130dP2.LLJJIJI().compareTo(ShortVideoRoomType.NORMAL_ROOM) > 0) {
                callback.invoke(Boolean.valueOf(interfaceC1053130dP2.isAnchor()));
            }
        }
    }

    @Override // X.InterfaceC1858670yMI
    public final C1860180yOj LJJIIJ(FragmentActivity activity, InterfaceC1857280yK3 sessionInteract) {
        C20455514uE c20455514uECl1;
        final Set<String> set;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sessionInteract, "sessionInteract");
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL = LIZIZ.LLJLLL(activity);
        final C1860180yOj c1860180yOj = null;
        if (iMLiveStatusViewModelLLJLLL != null && (c20455514uECl1 = iMLiveStatusViewModelLLJLLL.cl1(sessionInteract)) != null) {
            c1860180yOj = new C1860180yOj(c20455514uECl1.LIZ, c20455514uECl1.LJFF, String.valueOf(c20455514uECl1.LIZJ), String.valueOf(c20455514uECl1.LIZLLL), 16);
            C20455414uD c20455414uD = c20455514uECl1.LJ;
            if (c20455414uD != null && (set = c20455414uD.LIZIZ) != null && !set.isEmpty()) {
                return new C1860180yOj(set, c1860180yOj) { // from class: X.0yOi
                    public final Set<String> LJFF;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c1860180yOj.LIZ, c1860180yOj.LIZIZ, c1860180yOj.LIZJ, c1860180yOj.LIZLLL, c1860180yOj.LJ);
                        Intrinsics.checkNotNullParameter(set, "visibleGroupIdSet");
                        Intrinsics.checkNotNullParameter(c1860180yOj, "superInfo");
                        this.LJFF = set;
                    }
                };
            }
        }
        return c1860180yOj;
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean LJIIJ(FragmentActivity activity, IMSessionInteract interact) {
        C20455514uE c20455514uECl1;
        C0KKF c0kkfLIZ;
        C923160a1P c923160a1P;
        Room roomBl1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(interact, "interact");
        ILiveOuterService iLiveOuterService = LIZIZ;
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL = iLiveOuterService.LLJLLL(activity);
        if (iMLiveStatusViewModelLLJLLL == null || (c20455514uECl1 = iMLiveStatusViewModelLLJLLL.cl1(interact)) == null || c20455514uECl1.LIZ != 1 || (c0kkfLIZ = C0KKG.LIZ()) == null || !c0kkfLIZ.LIZ() || 1 == 0) {
            return false;
        }
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL2 = iLiveOuterService.LLJLLL(activity);
        if (iMLiveStatusViewModelLLJLLL2 != null && (roomBl1 = iMLiveStatusViewModelLLJLLL2.bl1(c20455514uECl1.LIZJ, LJJIIJZLJL(interact))) != null) {
            c923160a1P = new C923160a1P(activity, roomBl1);
        } else {
            c923160a1P = new C923160a1P(activity, c20455514uECl1.LIZJ);
        }
        c923160a1P.LIZIZ.LJ = "message";
        c923160a1P.LIZIZ.LJFF = LJJIIJZLJL(interact);
        Bundle bundle = new Bundle();
        bundle.putString("anchor_id", String.valueOf(c20455514uECl1.LIZLLL));
        c923160a1P.LIZIZ.LJII = bundle;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SERVER).replace(string, "").toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1A");
        sb.append(upperCase);
        c923160a1P.LIZIZ.LJI = StringBuilderCache.release(sb);
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
        return true;
    }

    @Override // X.InterfaceC1858670yMI
    public final void openLiveBrowser(String url, Bundle bundle, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ.LLL().LIZ(url, bundle, context);
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJIILL(FragmentActivity activity, long j, Map<String, String> map) {
        C786320UmB c786320UmB;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL = LIZIZ.LLJLLL(activity);
        if (iMLiveStatusViewModelLLJLLL != null && (c786320UmB = iMLiveStatusViewModelLLJLLL.Zk1().get(Long.valueOf(j))) != null) {
            try {
                Room room = (Room) C09E0.LIZ().fromJson((JsonElement) c786320UmB.LIZ, Room.class);
                C920910Zxm c920910Zxm = LiveLogParam.LJIIIZ;
                Intrinsics.checkNotNull(room);
                LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(c920910Zxm, room);
                String str2 = null;
                if (map != null) {
                    str2 = map.get("enter_from");
                }
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                liveLogParamFromRoom.getClass();
                liveLogParamFromRoom.LIZIZ = str2;
                if (map != null && (str = map.get("enter_from_merge")) != null) {
                    str3 = str;
                }
                liveLogParamFromRoom.LIZ = str3;
                liveLogParamFromRoom.LIZLLL(map);
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZJ(liveLogParamFromRoom);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.l.iml", "llivsdlivs", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean LIZLLL(FragmentActivity activity, InterfaceC1857400yKF session, Function0<String> userNameGetter) {
        C20455514uE c20455514uECl1;
        int iLJJ;
        int i;
        C0KKF c0kkfLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(userNameGetter, "userNameGetter");
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL = LIZIZ.LLJLLL(activity);
        if (iMLiveStatusViewModelLLJLLL == null || (c20455514uECl1 = iMLiveStatusViewModelLLJLLL.cl1(session)) == null || ((iLJJ = ((AbstractC1859050yMu) session).LJJ()) == 0 ? !((i = c20455514uECl1.LIZ) == 1 || i == 7 || i == 2) : !(iLJJ == 20 && c20455514uECl1.LIZ == 1)) || (c0kkfLIZ = C0KKG.LIZ()) == null || !c0kkfLIZ.LIZ()) {
            return false;
        }
        C923160a1P c923160a1P = new C923160a1P(activity, c20455514uECl1.LIZJ);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "message";
        abstractC922680a0d.LJFF = "im_list";
        if (c20455514uECl1.LIZ == 2) {
            String strInvoke = userNameGetter.invoke();
            Bundle bundle = new Bundle();
            String strValueOf = String.valueOf(c20455514uECl1.LIZLLL);
            if (strValueOf == null) {
                strValueOf = "";
            }
            bundle.putString("link_user_id", strValueOf);
            bundle.putLong("im_enter_linker_uid", c20455514uECl1.LIZLLL);
            bundle.putString("im_enter_linker_nickName", strInvoke);
            c923160a1P.LIZIZ.LJII = bundle;
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong(LJFF, c20455514uECl1.LIZLLL);
            c923160a1P.LIZIZ.LJII = bundle2;
        }
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
        return true;
    }

    @Override // X.InterfaceC1858670yMI
    public final boolean LJIJJ(FragmentActivity activity, IMSessionInteract session, Function0 userNameGetter) {
        C20455514uE c20455514uECl1;
        int i;
        C0KKF c0kkfLIZ;
        C923160a1P c923160a1P;
        Room roomBl1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(userNameGetter, "userNameGetter");
        ILiveOuterService iLiveOuterService = LIZIZ;
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL = iLiveOuterService.LLJLLL(activity);
        if (iMLiveStatusViewModelLLJLLL == null || (c20455514uECl1 = iMLiveStatusViewModelLLJLLL.cl1(session)) == null || (((i = c20455514uECl1.LIZ) != 1 && i != 7 && i != 2) || (c0kkfLIZ = C0KKG.LIZ()) == null || !c0kkfLIZ.LIZ() || 1 == 0)) {
            return false;
        }
        IMLiveStatusViewModel iMLiveStatusViewModelLLJLLL2 = iLiveOuterService.LLJLLL(activity);
        if (iMLiveStatusViewModelLLJLLL2 != null && (roomBl1 = iMLiveStatusViewModelLLJLLL2.bl1(c20455514uECl1.LIZJ, LJJIIJZLJL(session))) != null) {
            c923160a1P = new C923160a1P(activity, roomBl1);
        } else {
            c923160a1P = new C923160a1P(activity, c20455514uECl1.LIZJ);
        }
        c923160a1P.LIZ(EntranceTag.TAG_IM_LIST);
        c923160a1P.LIZIZ.LJ = "message";
        c923160a1P.LIZIZ.LJFF = LJJIIJZLJL(session);
        int i2 = c20455514uECl1.LIZ;
        if (i2 == 2) {
            Bundle bundle = new Bundle();
            bundle.putString("link_user_id", String.valueOf(c20455514uECl1.LIZLLL));
            bundle.putLong("im_enter_linker_uid", c20455514uECl1.LIZLLL);
            bundle.putString("im_enter_linker_nickName", (String) userNameGetter.invoke());
            c923160a1P.LIZIZ.LJII = bundle;
        } else if (i2 == 7) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("together_live_uid", String.valueOf(c20455514uECl1.LIZLLL));
            c923160a1P.LIZIZ.LJII = bundle2;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putString("anchor_id", String.valueOf(c20455514uECl1.LIZLLL));
            c923160a1P.LIZIZ.LJII = bundle3;
        }
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable() && JxLiteLiveExp.LIZ()) {
            LiveOuterService.LLLLLLIL().LJJJLZIJ(activity, Long.valueOf(c923160a1P.LIZIZ.LIZ), null, c923160a1P.LIZIZ());
            return true;
        }
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
        return true;
    }

    @Override // X.InterfaceC1858670yMI
    public final void LJJII(Context ctx, User user, Bundle bundle, String str, String str2, String str3, String str4, Object obj) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (obj != null && (obj instanceof Room)) {
            user.setRoom((IRoom) obj);
            user.roomIsManualSet = true;
        }
        LIZIZ.LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        C923160a1P c923160a1P = new C923160a1P(ctx, user);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = str;
        abstractC922680a0d.LJFF = str2;
        abstractC922680a0d.LJIIL = str3;
        abstractC922680a0d.LJI = str4;
        abstractC922680a0d.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
    }
}
