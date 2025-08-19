package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270390Aby extends ViewModel implements InterfaceC270250Abk {
    public static final /* synthetic */ int g = 0;
    public final C0PWZ a;
    public final KtvComponentSingleBroadcastStrategy b;
    public final C270510AcA c;
    public final C270450Ac4 d;
    public final C270460Ac5 e;
    public final C270490Ac8 f;

    @Override // X.InterfaceC270250Abk
    public final int nr() {
        if (C270760AcZ.LJIIIIZZ()) {
            return ((Number) C668970Q5s.LLLFF.getValue(null, C668970Q5s.LIZ[160])).intValue();
        }
        return ((Number) C668970Q5s.LLLFFI.getValue(null, C668970Q5s.LIZ[161])).intValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy = this.b;
        ktvComponentSingleBroadcastStrategy.getClass();
        C0C7H.LJIIJ().LJIIIZ((InterfaceC1698806eF) ktvComponentSingleBroadcastStrategy.f.getValue());
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            mutableLiveDataLIZIZ.removeObserver((Observer) ktvComponentSingleBroadcastStrategy.e.getValue());
        }
        Yk1().release();
    }

    public final InterfaceC270220Abh Yk1() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentRoomStrategy: getCurrentKtvStrategy, currentScene=");
        sb.append(currentScene);
        sb.append(", ");
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        if (currentScene != 4) {
            if (currentScene != 5) {
                if (currentScene != 8 && currentScene != 12) {
                    if (currentScene != 16) {
                        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
                        if (C269830Ab4.LIZLLL(this.a.getDataCenter())) {
                            return this.f;
                        }
                        return this.b;
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                        return this.e;
                    }
                    return this.d;
                }
                return this.d;
            }
            return this.e;
        }
        return this.c;
    }

    @Override // X.InterfaceC270250Abk
    public final void pb(C04YE<Boolean> c04ye) {
        Yk1().pb(c04ye);
        if (c04ye != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C271180AdF.LJIIIZ(linkedHashMap);
            linkedHashMap.put("request_page", "live_song_apply_page");
            linkedHashMap.put("is_live_song", ProfileManager.VERSION);
            linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_apply_withdraw", linkedHashMap, new Object[0]);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0AcA] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Ac4] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Ac5] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Ac8] */
    public C270390Aby(final C0PWZ ktvUIStrategy) {
        Intrinsics.checkNotNullParameter(ktvUIStrategy, "ktvUIStrategy");
        this.a = ktvUIStrategy;
        KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy = new KtvComponentSingleBroadcastStrategy(ktvUIStrategy);
        C0C7H.LJIIJ().LJI((InterfaceC1698806eF) ktvComponentSingleBroadcastStrategy.f.getValue());
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            mutableLiveDataLIZIZ.observeForever((Observer) ktvComponentSingleBroadcastStrategy.e.getValue());
        }
        this.b = ktvComponentSingleBroadcastStrategy;
        this.c = new InterfaceC270220Abh(ktvUIStrategy) { // from class: X.0AcA
            @Override // X.InterfaceC270220Abh
            public final void release() {
            }

            @Override // X.InterfaceC270250Abk
            public final int nr() {
                return C270580AcH.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(ktvUIStrategy, "ktvUIStrategy");
            }

            @Override // X.InterfaceC270250Abk
            public final void pb(C04YE<Boolean> c04ye) {
                ALogger.w("KtvComponent_MergeMode", "KtvComponentSingleAudienceStrategy: cancelApply");
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null) {
                        interfaceC307050Bu0LIZ.T4(c04ye, false, false);
                    }
                }
            }

            @Override // X.InterfaceC270250Abk
            public final void W01(Long l, C270240Abj c270240Abj) {
                C270440Ac3.LIZ(c270240Abj);
            }

            @Override // X.InterfaceC270220Abh
            public final void Dk1(IBaseUser user, C270080AbT consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ALogger.w("KtvComponent_MergeMode", "KtvComponentSingleAudienceStrategy: permit");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).permit(user, "live_song_accept_button");
            }

            @Override // X.InterfaceC270250Abk
            public final void rQ0(Context context, IRoom room, C270540AcD listener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                ALogger.w("KtvComponent_MergeMode", "KtvComponentSingleAudienceStrategy: checkPermision");
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null) {
                        interfaceC307050Bu0LIZ.LL(context, room, 2, listener);
                    }
                }
            }

            @Override // X.InterfaceC270250Abk
            public final void Hk(KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
                Intrinsics.checkNotNullParameter(applyType, "applyType");
                ALogger.w("KtvComponent_MergeMode", "KtvComponentSingleAudienceStrategy: ktvApply");
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService() != null) {
                    LinkApplyType linkApplyType = LinkApplyType.SONG;
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ != null) {
                        interfaceC307050Bu0LIZ.LLLLZI(2, 114, "ktv_apply", linkApplyType);
                    }
                }
            }
        };
        this.d = new InterfaceC270220Abh(ktvUIStrategy) { // from class: X.0Ac4
            @Override // X.InterfaceC270220Abh
            public final void release() {
            }

            @Override // X.InterfaceC270250Abk
            public final int nr() {
                return C270580AcH.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(ktvUIStrategy, "ktvUIStrategy");
            }

            @Override // X.InterfaceC270250Abk
            public final void pb(C04YE<Boolean> c04ye) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIJJLI(c04ye);
            }

            @Override // X.InterfaceC270250Abk
            public final void W01(Long l, C270240Abj c270240Abj) {
                C270440Ac3.LIZ(c270240Abj);
            }

            @Override // X.InterfaceC270220Abh
            public final void Dk1(IBaseUser user, C270080AbT consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).permit(user, "live_song_accept_button");
            }

            @Override // X.InterfaceC270250Abk
            public final void rQ0(Context context, IRoom room, C270540AcD listener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJIIZI(context, room, listener);
            }

            @Override // X.InterfaceC270250Abk
            public final void Hk(KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
                Intrinsics.checkNotNullParameter(applyType, "applyType");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJJII(str, 114, applyType, interfaceC270600AcJ);
            }
        };
        this.e = new InterfaceC270220Abh(ktvUIStrategy) { // from class: X.0Ac5
            @Override // X.InterfaceC270220Abh
            public final void release() {
            }

            @Override // X.InterfaceC270250Abk
            public final int nr() {
                return C270580AcH.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(ktvUIStrategy, "ktvUIStrategy");
            }

            @Override // X.InterfaceC270250Abk
            public final void pb(C04YE<Boolean> c04ye) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().V(c04ye);
            }

            @Override // X.InterfaceC270250Abk
            public final void W01(Long l, C270240Abj c270240Abj) {
                C270440Ac3.LIZ(c270240Abj);
            }

            @Override // X.InterfaceC270220Abh
            public final void Dk1(IBaseUser user, C270080AbT consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).permit(user, "live_song_accept_button");
            }

            @Override // X.InterfaceC270250Abk
            public final void rQ0(Context context, IRoom room, C270540AcD listener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().Q(context, room, listener);
            }

            @Override // X.InterfaceC270250Abk
            public final void Hk(KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
                Intrinsics.checkNotNullParameter(applyType, "applyType");
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().ktvApply(ktvMusic, str, applyType, 114, interfaceC270600AcJ);
            }
        };
        this.f = new InterfaceC270220Abh() { // from class: X.0Ac8
            @Override // X.InterfaceC270220Abh
            public final void release() {
            }

            @Override // X.InterfaceC270250Abk
            public final int nr() {
                return C270580AcH.LIZ();
            }

            @Override // X.InterfaceC270250Abk
            public final void pb(C04YE<Boolean> c04ye) {
                ((IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class)).cancelApply();
            }

            @Override // X.InterfaceC270250Abk
            public final void W01(Long l, C270240Abj c270240Abj) {
                C270440Ac3.LIZ(c270240Abj);
            }

            @Override // X.InterfaceC270220Abh
            public final void Dk1(IBaseUser user, C270080AbT consumer) {
                Intrinsics.checkNotNullParameter(user, "user");
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class);
                LinkPlayerInfo linkPlayerInfo = new LinkPlayerInfo();
                linkPlayerInfo.mUser = user;
                iPkAudienceLinkOutService.permit(linkPlayerInfo);
            }

            @Override // X.InterfaceC270250Abk
            public final void rQ0(Context context, IRoom room, final C270540AcD listener) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(listener, "listener");
                OperateType operateType = OperateType.APPLY;
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0AcG
                    @Override // X.InterfaceC315710CJa
                    public final void onResult(LinkCheckResult linkCheckResult) {
                        listener.onSuccess();
                    }

                    @Override // X.InterfaceC315710CJa
                    public final void LIZ(BaseCheckException exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        listener.onFailed(exception);
                    }
                };
                ArrayList arrayList = new ArrayList();
                arrayList.add(C0CP9.LIZ(operateType, 2));
                arrayList.add(new C1GK9(context, operateType, 2));
                arrayList.add(new C1I66(context, operateType, 2));
                arrayList.add(new C1GKM(context));
                arrayList.add(new C1GK3(context, operateType, 2));
                arrayList.add(new C1I65(context, operateType, 2));
                arrayList.add(new C0CP7(context, operateType));
                C0CJY.LIZ(arrayList).LIZIZ(interfaceC315710CJa);
            }

            @Override // X.InterfaceC270250Abk
            public final void Hk(KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
                Intrinsics.checkNotNullParameter(applyType, "applyType");
                IPkAudienceLinkOutService iPkAudienceLinkOutService = (IPkAudienceLinkOutService) ServiceManager.LJIIJ(IPkAudienceLinkOutService.class);
                if (str == null) {
                    str = "";
                }
                iPkAudienceLinkOutService.apply(2, 114, str, LinkApplyType.SONG.getValue());
            }
        };
    }

    @Override // X.InterfaceC270250Abk
    public final void W01(Long l, C270240Abj listener) {
        boolean zBooleanValue;
        long jLongValue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Boolean value;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!C270760AcZ.LJIIIIZZ() && !zBooleanValue) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C655070Pfy.LIZ(-1, jLongValue);
            listener.onFailed(null);
            ToastUtil.centerToast(R.string.__res_0x7f119dd9);
            return;
        }
        listener.onSuccess();
    }

    @Override // X.InterfaceC270250Abk
    public final void rQ0(Context context, IRoom room, C270540AcD listener) {
        boolean zBooleanValue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Boolean value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!C270760AcZ.LJIIIIZZ() && !zBooleanValue) {
            listener.onFailed(null);
            ToastUtil.centerToast(R.string.__res_0x7f119dd8);
        } else {
            Yk1().rQ0(context, room, listener);
        }
    }

    @Override // X.InterfaceC270250Abk
    public final void Hk(KtvMusic ktvMusic, String str, LinkApplyType applyType, InterfaceC270600AcJ interfaceC270600AcJ) {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Yk1().Hk(ktvMusic, str, applyType, interfaceC270600AcJ);
    }
}
