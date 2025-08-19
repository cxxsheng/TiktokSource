package com.bytedance.android.live.liveinteract.plantform.camera;

import X.C0C1Q;
import X.C0C58;
import X.C0C5M;
import X.C0C7H;
import X.C0C8C;
import X.C0C8G;
import X.C0CCE;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C311630C3i;
import X.C313670CBe;
import X.C315810CJk;
import X.C945080aal;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC312730C7o;
import X.InterfaceC313400CAd;
import X.InterfaceC314420CEb;
import X.InterfaceC316240CLb;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import com.bytedance.android.live.api.exceptions.local.ApiLocalException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.AnchorInviteOpenCameraDialog;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS4S1101100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class SwitchCameraManager implements C0C1Q, OnMessageListener {
    public final Context a;
    public final DataCenter b;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> c;
    public final InterfaceC314420CEb d;
    public final C0C8C e;
    public final CompositeDisposable f;
    public IMessageManager g;
    public AnchorInviteOpenCameraDialog h;
    public IRoom i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final C315810CJk f5913m;

    @Override // X.C0C1Q
    public final boolean LJ() {
        return this.k;
    }

    @Override // X.C0C1Q
    public final boolean LIZ() {
        if (!LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue() || this.k) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        this.i = (IRoom) this.b.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        Object obj = this.b.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.j = ((Boolean) obj).booleanValue();
        IMessageManager iMessageManager = (IMessageManager) this.b.get("data_message_manager");
        this.g = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.g;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC.getKey(), this);
        }
        Pair pairLIZ = C183P.LIZ(SwitchCameraManager$start$pair$1.INSTANCE);
        SwitchCameraContext switchCameraContext = (SwitchCameraContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) switchCameraContext.b.LIZ(switchCameraContext, SwitchCameraContext.c[0])).LIZLLL(this);
        C183Q.LIZ("ISwitchCameraManager", (C1627510sLS) pairLIZ.getFirst());
        this.f.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C0C1Q
    public final int LIZJ(String interactId) {
        List<T> onlineUserList;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (Intrinsics.areEqual(interactId, C0C58.LJIIL().LJFF)) {
            return C0C7H.LJIIJ().LJI;
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.c;
        if (iLinkUserInfoCenter != null && (onlineUserList = iLinkUserInfoCenter.getOnlineUserList()) != 0) {
            for (T t2 : onlineUserList) {
                if (Intrinsics.areEqual(t2.getInteractId(), interactId)) {
                    return t2.getLinkType();
                }
            }
            return 2;
        }
        return 2;
    }

    @Override // X.C0C1Q
    public final boolean LIZLLL(String str) {
        List<T> onlineUserList;
        if (Intrinsics.areEqual(str, C0C58.LJIIL().LJFF)) {
            return this.d.LLLLIILLL();
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter = this.c;
        if (iLinkUserInfoCenter == null || (onlineUserList = iLinkUserInfoCenter.getOnlineUserList()) == 0) {
            return false;
        }
        for (T t2 : onlineUserList) {
            if (Intrinsics.areEqual(t2.getInteractId(), str)) {
                if (t2.getLinkType() != 1) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJII(String str) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        HashMap map = new HashMap();
        map.put("selection", str);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(c0c5mLJJIII2.LIZ), null, map);
            TalkRoomLogUtils.LJLJLLL(c0c5mLJJIII2.LIZ, map);
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
            map.put("play_type", "video_friend");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_open_popup_click", map, C274780Aj3.class, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.bytedance.android.livesdk.link.model.ILinkerUpdateLinkTypeApplyContent] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraManager.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public final void LJIIIIZZ(int i, String targetUid) {
        long id;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkCameraApi linkCameraApi = (LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class);
        IRoom iRoom = this.i;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        Single<C12M5<UpdateLinkTypeReplyResponse>> singleUpdateLinkTypeReply = linkCameraApi.updateLinkTypeReply(id, targetUid, targetUid, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f.add(singleUpdateLinkTypeReply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(targetUid, i, jCurrentTimeMillis, this, 2), 117), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(targetUid, i, jCurrentTimeMillis, this, 3), 117)));
    }

    @Override // X.C0C1Q
    public final void LIZIZ(String targetUid, boolean z) throws JSONException {
        int i;
        long id;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        if (!this.f5913m.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        intRef.element = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJLIIIJLLLLLLLZ(intRef.element, targetUid);
        LinkCameraApi linkCameraApi = (LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class);
        IRoom iRoom = this.i;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        this.f.add(linkCameraApi.updateLinkTypeApply(id, targetUid, targetUid, intRef.element, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(targetUid, intRef, jCurrentTimeMillis, 8), 117), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(intRef, targetUid, jCurrentTimeMillis, 9), 117)));
    }

    public SwitchCameraManager(Context mContext, DataCenter mDataCenter, ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, InterfaceC314420CEb mSwitchCamera, C0C8C scopeProvider) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(mSwitchCamera, "mSwitchCamera");
        Intrinsics.checkNotNullParameter(scopeProvider, "scopeProvider");
        this.a = mContext;
        this.b = mDataCenter;
        this.c = iLinkUserInfoCenter;
        this.d = mSwitchCamera;
        this.e = scopeProvider;
        this.f = new CompositeDisposable();
        this.l = 2;
        this.f5913m = new C315810CJk();
    }

    @Override // X.C0C1Q
    public final void LJFF(boolean z, boolean z2, boolean z3, boolean z4, InterfaceC312730C7o interfaceC312730C7o) {
        if (this.j) {
            if (interfaceC312730C7o != null) {
                interfaceC312730C7o.onSuccess();
            }
        } else {
            if (!this.f5913m.LIZ() && !z3 && !z4) {
                ToastUtil.centerToast(R.string.__res_0x7f119b0e);
                if (interfaceC312730C7o != null) {
                    interfaceC312730C7o.onSuccess();
                    return;
                }
                return;
            }
            this.d.td(z, z2, z3, z4, interfaceC312730C7o);
        }
    }

    @Override // X.C0C1Q
    public final void LJI(VideoShowMode newShowMode, VideoShowMode oldShowMode, boolean z, InterfaceC312730C7o interfaceC312730C7o, String str) {
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        InterfaceC316240CLb interfaceC316240CLbLLILIL;
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(newShowMode, "newShowMode");
        Intrinsics.checkNotNullParameter(oldShowMode, "oldShowMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCameraManager openShowMode: ");
        sb.append(newShowMode);
        sb.append(" -> ");
        sb.append(oldShowMode);
        sb.append(", skipFrequency=");
        sb.append(z);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        if (!z && !this.f5913m.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("操作太频繁，showMode=");
            sb2.append(newShowMode);
            interfaceC312730C7o.onError(new ApiLocalException(-10, new Exception(StringBuilderCache.release(sb2))));
            return;
        }
        this.d.l7(newShowMode, oldShowMode, interfaceC312730C7o, str);
        if (C311630C3i.LJI() && C311630C3i.LIZ(C313670CBe.LJ().getCurrentRoom()) && newShowMode.getType() == VideoShowMode.AUDIO.getType() && (c0c8g = (C0C8G) this.e.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null && (interfaceC316240CLbLLILIL = iLinkMediaManagerLIZ.LLILIL()) != null && (liveCore = interfaceC316240CLbLLILIL.getLiveCore()) != null) {
            this.l = liveCore.getBuilder().getVideoCaptureDevice();
            if (!HeliosOptimize.shouldSkip(9200021, liveCore)) {
                Object[] objArr = {5};
                if (!HeliosOptimize.shouldSkip(9200021, liveCore, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                    extraInfo.setHashTokenValue(78602932);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveCore.switchVideoCapture(5);
        }
    }
}
