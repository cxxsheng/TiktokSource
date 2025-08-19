package com.bytedance.android.live.liveinteract.videotalk.utils;

import X.AbstractC19783912Ly;
import X.C0CAV;
import X.C0Q35;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C295200Bat;
import X.C297540Bef;
import X.C297850BfA;
import X.C306630BtK;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313820CBt;
import X.C313830CBu;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC287750B9m;
import X.InterfaceC309820ByT;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EnlargeCPositionHelper {
    @JvmStatic
    public static final boolean LIZ(IRoom iRoom, String userId, boolean z) {
        C0CAV c0cavCommonWindowManager;
        int iC;
        Integer numLJI;
        Integer numLJI2;
        C0CAV c0cavCommonWindowManager2;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (!C0Q35.LIZJ(iRoom)) {
            return false;
        }
        if ((!z && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminSetCPosition()) || TextUtils.isEmpty(userId)) {
            return false;
        }
        if (z) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null && (c0cavCommonWindowManager2 = interfaceC309820ByTLIZ.commonWindowManager()) != null) {
                iC = c0cavCommonWindowManager2.c(userId);
                if (iC == 0 || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout() != 27) {
                    return false;
                }
                TeamFightContext.j.getClass();
                if (C306630BtK.LJIIIIZZ() || (((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 24) || C309430Bxq.LJIILIIL() || ((numLJI2 = C309430Bxq.LJI()) != null && numLJI2.intValue() == 28))) {
                    return false;
                }
                Integer numLJI3 = C309430Bxq.LJI();
                if (numLJI3 == null || numLJI3.intValue() != 27) {
                    Integer numLJI4 = C309430Bxq.LJI();
                    if (numLJI4 == null || numLJI4.intValue() != 30) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
        } else {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null && (c0cavCommonWindowManager = iVoiceChatGuestServiceLIZ.commonWindowManager()) != null) {
                iC = c0cavCommonWindowManager.c(userId);
                if (iC == 0) {
                    return false;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(Context context, final boolean z, final IRoom iRoom, final String userId, final CompositeDisposable dispose, final InterfaceC287750B9m listener) {
        String strLJJIII;
        String strLJJIII2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(dispose, "dispose");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b291);
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b290);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b28e);
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b28d);
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 5);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LIZJ = strLJJIII;
        c297850BfA.LIZLLL = strLJJIII2;
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS535S0100000_6(listener, 44));
        builder.LIZIZ(0, R.string.__res_0x7f119414, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.utils.EnlargeCPositionHelper$showEnlargeCPositionDialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(final DialogInterface dialogInterface, int i) {
                long id;
                LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                IRoom iRoom2 = iRoom;
                if (iRoom2 != null) {
                    id = iRoom2.getId();
                } else {
                    id = 0;
                }
                Single<AbstractC19783912Ly> singleUpdateEnlargeStageSettings = linkApi.updateEnlargeStageSettings(id, z, true);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Single<R> singleCompose = singleUpdateEnlargeStageSettings.compose(new C945080aal());
                final InterfaceC287750B9m interfaceC287750B9m = listener;
                final boolean z2 = z;
                final IRoom iRoom3 = iRoom;
                final String str = userId;
                dispose.add(singleCompose.subscribe(new AConsumerS94S0100000_6((Function1) new Function1<AbstractC19783912Ly, Unit>() { // from class: com.bytedance.android.live.liveinteract.videotalk.utils.EnlargeCPositionHelper$showEnlargeCPositionDialog$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC19783912Ly abstractC19783912Ly) {
                        int i2;
                        String ownerUserIdString;
                        String string;
                        String ownerUserIdString2;
                        String str2;
                        String str3;
                        IRoom value;
                        dialogInterface.dismiss();
                        interfaceC287750B9m.onFinish();
                        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                        boolean z3 = z2;
                        IRoom iRoom4 = iRoom3;
                        String str4 = str;
                        if (z3) {
                            i2 = 30;
                        } else {
                            i2 = 27;
                        }
                        C309430Bxq.LIZJ();
                        C297540Bef.LJFF(Integer.valueOf(i2), Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout()), null, null);
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("live_type", "voice_live");
                        String str5 = "";
                        if (iRoom4 == null || (ownerUserIdString = iRoom4.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "";
                        }
                        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
                        if (iRoom4 == null || (string = Long.valueOf(iRoom4.getRoomId()).toString()) == null) {
                            string = "";
                        }
                        pairArr[2] = TuplesKt.to("room_id", string);
                        pairArr[3] = TuplesKt.to("layout_type", "stage_enlarge");
                        if (str4 != null) {
                            str5 = str4;
                        }
                        pairArr[4] = TuplesKt.to("enlarge_user_id", str5);
                        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                        if (room != null && (value = room.getValue()) != null) {
                            ownerUserIdString2 = value.getOwnerUserIdString();
                        } else {
                            ownerUserIdString2 = null;
                        }
                        if (Intrinsics.areEqual(ownerUserIdString2, str4)) {
                            str2 = "anchor";
                        } else {
                            str2 = "guest";
                        }
                        pairArr[5] = TuplesKt.to("enlarge_user_type", str2);
                        if (z3) {
                            str3 = "begin_enlarge";
                        } else {
                            str3 = "end_enlarge";
                        }
                        pairArr[6] = TuplesKt.to("action_type", str3);
                        pairArr[7] = TuplesKt.to("play_mode", C295200Bat.LIZ());
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, mapMutableMapOf);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_stage_enlarge_setting_click", mapMutableMapOf, IRoom.class, C274780Aj3.class);
                        return Unit.INSTANCE;
                    }
                }, 198), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(dialogInterface, listener, 45), 198)));
            }
        });
        builder.LJII();
    }
}
