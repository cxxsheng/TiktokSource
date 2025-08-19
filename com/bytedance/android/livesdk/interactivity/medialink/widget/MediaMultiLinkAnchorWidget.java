package com.bytedance.android.livesdk.interactivity.medialink.widget;

import X.AbstractC20956016sl;
import X.C04YG;
import X.C1408090mdY;
import X.C1447230neg;
import X.C1487830oiA;
import X.C14P7;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C17I9;
import X.C17ID;
import X.C17IF;
import X.C17II;
import X.C17IM;
import X.C17IP;
import X.C17IU;
import X.C17IV;
import X.C17IY;
import X.C17J9;
import X.C17JG;
import X.C17JI;
import X.C17JJ;
import X.C17JT;
import X.C183P;
import X.C183Q;
import X.C20881216gh;
import X.C20893716ii;
import X.C20906616kn;
import X.C20908016l1;
import X.C20931516oo;
import X.C20951116ry;
import X.C20991116yQ;
import X.C21043917Go;
import X.C21047817Ib;
import X.C21047917Ic;
import X.C21048217If;
import X.C21049217Ip;
import X.C21049517Is;
import X.C21052017Jr;
import X.C2359291HGy;
import X.C267270ASs;
import X.C274780Aj3;
import X.C293650BWe;
import X.C304610Bq4;
import X.C306500Bt7;
import X.C306510Bt8;
import X.C640880OyB;
import X.C641020OyP;
import X.C672110QHu;
import X.C941030aUE;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import X.InterfaceC20972916vU;
import X.InterfaceC21044417Gt;
import X.InterfaceC21048517Ii;
import X.InterfaceC21050917Jg;
import X.InterfaceC21054617Kr;
import X.InterfaceC306520Bt9;
import X.InterfaceC316240CLb;
import Y.AObjectS180S0100000_43;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.utils.MultiChannelOptManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.MultiAnchorLinkmicRtcLiveCoreData;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkLeaveResult;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.medialink.contract.AnchorLinkInitType;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiAnchorStartDialog;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkAnchorMicDialog;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMultiLinkSelfAnchorMicDialog;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMuteCheckDialogFragment;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentWidget;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiEnlargeWidget;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAnchorWindowManager;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAnchorWidget extends C17I9<AnchorLinkUser> implements InterfaceC21054617Kr, InterfaceC21044417Gt, OnMessageListener {
    public C17IV A;
    public LiveAlertDialog B;
    public C1487830oiA C;
    public MediaMultiAnchorLinkContext D;
    public CommonBottomDialog E;
    public final Rect F;
    public final GestureDetector G;
    public final C17JT H;
    public final C21049217Ip I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS180S0100000_43 f6642J;
    public IMessageManager K;
    public final InterfaceC316240CLb h;
    public final C21043917Go i;
    public final C20991116yQ j;
    public C20906616kn k;
    public C17IU l;

    /* renamed from: m, reason: collision with root package name */
    public C17JI f6643m;
    public MediaMultiLinkAnchorWindowManager n;
    public C21048217If o;
    public long p;
    public Runnable q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public MediaMultiAnchorStartDialog f6644t;
    public MultiAnchorLinkmicRtcLiveCoreData u;
    public MediaInteractCommentWidget v;
    public MultiChannelOptManager w;
    public final CompositeDisposable x;
    public C21047917Ic y;
    public MediaMultiEnlargeWidget z;

    @Override // X.InterfaceC2400371IrA
    public final void LLLZL(int i, int i2, String str, Object obj) {
    }

    @Override // X.InterfaceC21044417Gt
    public final void M7() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f55;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // X.AbstractC316530CMe
    public final int getScene() {
        return 17;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a199";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C17I9, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2400371IrA
    public final void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C17I9
    public final C17J9 Ig() {
        return this.f6643m;
    }

    @Override // X.InterfaceC21044417Gt
    public final C17IV R5() {
        return this.A;
    }

    @Override // X.InterfaceC21044417Gt
    public final MediaMultiLinkAnchorWindowManager vf() {
        return this.n;
    }

    @Override // X.InterfaceC21044417Gt
    public final void LIZLLL() {
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null && interfaceC21048517Ii.isEngineOn()) {
            interfaceC21048517Ii.LIZLLL();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.onPause();
        }
        InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
        if (interfaceC21048517Ii2 != null) {
            interfaceC21048517Ii2.LJII(true);
        }
        C17JI c17ji = this.f6643m;
        if (c17ji != null) {
            c17ji.onEnterBackground();
        }
        super.onPause();
    }

    @Override // X.C17I9, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        InterfaceC21048517Ii interfaceC21048517Ii;
        super.onResume();
        InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
        if (interfaceC21048517Ii2 != null && interfaceC21048517Ii2.isEngineOn() && (interfaceC21048517Ii = this.c) != null) {
            interfaceC21048517Ii.LJII(false);
        }
    }

    @Override // X.InterfaceC21054617Kr
    public final void b70() {
        Map<Long, String> channelMap;
        InterfaceC21048517Ii interfaceC21048517Ii;
        MediaMultiAnchorLinkContext.o.getClass();
        MultiChannelInfo multiChannelInfoLIZLLL = C20893716ii.LIZLLL();
        if (multiChannelInfoLIZLLL != null && multiChannelInfoLIZLLL.getUseMultiChannel() && (channelMap = multiChannelInfoLIZLLL.getChannelMap()) != null && (interfaceC21048517Ii = this.c) != null) {
            interfaceC21048517Ii.LIZJ("updateMultiChannelMsg", channelMap);
        }
    }

    public final void th() {
        int size;
        List<AnchorLinkUser> onlineUserList;
        MediaMultiAnchorStartDialog mediaMultiAnchorStartDialog;
        MediaMultiAnchorStartDialog mediaMultiAnchorStartDialog2 = this.f6644t;
        if (mediaMultiAnchorStartDialog2 != null && mediaMultiAnchorStartDialog2.isShowing() && (mediaMultiAnchorStartDialog = this.f6644t) != null) {
            mediaMultiAnchorStartDialog.dismiss();
        }
        C17JI c17ji = this.f6643m;
        if (c17ji != null && (onlineUserList = c17ji.getOnlineUserList()) != null) {
            size = onlineUserList.size();
        } else {
            size = 0;
        }
        HashMap map = new HashMap();
        map.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
        map.put("room_status", "connection");
        map.put("anchor_cnt", String.valueOf(size));
        map.put("from_media", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_icon_click", map, Room.class);
        MediaMultiAnchorStartDialog.Companion.getClass();
        MediaMultiAnchorStartDialog mediaMultiAnchorStartDialog3 = new MediaMultiAnchorStartDialog();
        this.f6644t = mediaMultiAnchorStartDialog3;
        C1408090mdY.LIZ(this.context, mediaMultiAnchorStartDialog3);
    }

    public final String uh() {
        String str;
        List<AnchorLinkUser> onlineUserList;
        Object next;
        String idString;
        String ownerUserIdString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value2;
        C20991116yQ c20991116yQ = this.j;
        if (c20991116yQ != null && (liveDataLIZIZ = c20991116yQ.LIZIZ()) != null && (value2 = liveDataLIZIZ.getValue()) != null) {
            str = value2.LJ;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C17JI c17ji = this.f6643m;
        if (c17ji == null || (onlineUserList = c17ji.getOnlineUserList()) == null) {
            return null;
        }
        Iterator<T> it = onlineUserList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                User user = ((AnchorLinkUser) next).getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AnchorLinkUser anchorLinkUser = (AnchorLinkUser) next;
        if (anchorLinkUser == null) {
            return null;
        }
        return anchorLinkUser.getInteractId();
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJFF() {
        boolean z;
        InterfaceC21048517Ii interfaceC21048517Ii;
        LiveCore liveCore;
        ILayerControl layerControl;
        String strUh = uh();
        InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
        if (interfaceC21048517Ii2 != null && interfaceC21048517Ii2.LJIILIIL()) {
            z = true;
        } else {
            z = false;
        }
        ILayerControl.ILayer localOriginLayer = null;
        if (z) {
            MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager = this.n;
            if (mediaMultiLinkAnchorWindowManager != null) {
                InterfaceC316240CLb interfaceC316240CLb = this.h;
                if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null) {
                    localOriginLayer = layerControl.getLocalOriginLayer();
                }
                mediaMultiLinkAnchorWindowManager.LJJII(strUh, localOriginLayer, "rtcStartSuccess");
            }
        } else {
            MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager2 = this.n;
            if (mediaMultiLinkAnchorWindowManager2 != null) {
                mediaMultiLinkAnchorWindowManager2.LJJIFFI(null, strUh, "rtcStartSuccess");
            }
        }
        MediaMultiAnchorLinkContext.o.getClass();
        MultiChannelInfo multiChannelInfoLIZLLL = C20893716ii.LIZLLL();
        if (multiChannelInfoLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkAnchorWidget onRtcStartSuccess ");
            sb.append(multiChannelInfoLIZLLL);
            ALogger.w("MediaLinkTracer", StringBuilderCache.release(sb));
            if (multiChannelInfoLIZLLL.getUseMultiChannel() && !new SSettingKey<Boolean>() { // from class: X.0QEK
                {
                    Boolean bool = Boolean.TRUE;
                    Boolean bool2 = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                InterfaceC21048517Ii interfaceC21048517Ii3 = this.c;
                if (interfaceC21048517Ii3 != null && interfaceC21048517Ii3.LJJIII()) {
                    return;
                }
                Map<Long, String> channelMap = multiChannelInfoLIZLLL.getChannelMap();
                if (channelMap != null && (interfaceC21048517Ii = this.c) != null) {
                    interfaceC21048517Ii.LIZ(channelMap);
                }
                MultiChannelOptManager multiChannelOptManager = this.w;
                if (multiChannelOptManager == null) {
                    return;
                }
                MultiChannelOptManager.LIZJ(multiChannelOptManager);
            }
        }
    }

    @Override // X.C17I9, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Boolean boolValueOf;
        InterfaceC1616790s4A interfaceC1616790s4A;
        MultiLiveCoreInfo multiLiveCoreInfo;
        MultiAnchorLinkmicLiveCoreInfo multiAnchorLinkmicLiveCoreInfo;
        Map<Long, String> map;
        String str;
        InterfaceC21048517Ii interfaceC21048517Ii;
        LiveCore liveCore;
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        MediaMultiAnchorStartDialog mediaMultiAnchorStartDialog;
        MutableLiveData mutableLiveData;
        LiveDialog liveDialog;
        MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment;
        InterfaceC1162204Zt<C17IF> interfaceC1162204ZtDY0;
        super.onDestroy();
        Integer num = (Integer) this.dataCenter.get("cmd_stop_live_broadcast");
        if (num != null) {
            int iIntValue = num.intValue();
            MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.D;
            if (mediaMultiAnchorLinkContext != null && (interfaceC1162204ZtDY0 = mediaMultiAnchorLinkContext.dY0()) != null) {
                final String strLIZ = C1447230neg.LIZ(iIntValue);
                interfaceC1162204ZtDY0.setValue(new C17IF(strLIZ) { // from class: X.17IC
                    public final String LIZIZ;

                    @Override // X.C17IF
                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ);
                        sb.append('_');
                        sb.append(this.LIZIZ);
                        return StringBuilderCache.release(sb);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("StopLiveBroadcast");
                        Intrinsics.checkNotNullParameter(strLIZ, "endReason");
                        this.LIZIZ = strLIZ;
                    }
                });
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaMultiLinkAnchorWidget onDestroy channelId:");
        MediaMultiAnchorLinkContext.o.getClass();
        sb.append(C20893716ii.LIZ());
        sb.append(" rtc:");
        InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
        if (interfaceC21048517Ii2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC21048517Ii2.isEngineOn());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.w("MediaLinkTracer", StringBuilderCache.release(sb));
        IMessageManager iMessageManager = this.K;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C20991116yQ c20991116yQ = this.j;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(17, this.I);
        }
        C17IV c17iv = this.A;
        if (c17iv != null) {
            c17iv.LJ.clear();
            ((ArrayList) c17iv.LJFF).clear();
            MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment2 = c17iv.LJI;
            if (mediaMuteCheckDialogFragment2 != null && mediaMuteCheckDialogFragment2.isShowing() && (mediaMuteCheckDialogFragment = c17iv.LJI) != null) {
                mediaMuteCheckDialogFragment.dismiss();
            }
            c17iv.LJII.clear();
            c17iv.LIZ = null;
            c17iv.LIZIZ = null;
            c17iv.LIZJ = null;
            c17iv.LIZLLL = null;
        }
        C1487830oiA c1487830oiA = this.C;
        if (c1487830oiA != null) {
            LiveDialog liveDialog2 = c1487830oiA.LIZIZ;
            if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = c1487830oiA.LIZIZ) != null) {
                liveDialog.dismiss();
            }
            c1487830oiA.LIZJ.clear();
            c1487830oiA.LIZ = null;
        }
        CommonBottomDialog commonBottomDialog = this.E;
        if (commonBottomDialog != null) {
            commonBottomDialog.dismiss();
        }
        MultiChannelOptManager multiChannelOptManager = this.w;
        if (multiChannelOptManager != null && (mutableLiveData = multiChannelOptManager.LJII) != null) {
            mutableLiveData.removeObserver(this.f6642J);
        }
        MultiChannelOptManager multiChannelOptManager2 = this.w;
        if (multiChannelOptManager2 != null) {
            InterfaceC21048517Ii interfaceC21048517Ii3 = multiChannelOptManager2.LIZ;
            if (interfaceC21048517Ii3 != null) {
                interfaceC21048517Ii3.LIZIZ(multiChannelOptManager2.LJIIIIZZ);
            }
            multiChannelOptManager2.LJ.dispose();
        }
        C17JI c17ji = this.f6643m;
        if (c17ji != null) {
            c17ji.LLIZ();
        }
        MediaMultiAnchorStartDialog mediaMultiAnchorStartDialog2 = this.f6644t;
        if (mediaMultiAnchorStartDialog2 != null && mediaMultiAnchorStartDialog2.isShowing() && (mediaMultiAnchorStartDialog = this.f6644t) != null) {
            mediaMultiAnchorStartDialog.dismiss();
        }
        InterfaceC316240CLb interfaceC316240CLb = this.h;
        if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null && (localOriginLayer = layerControl.getLocalOriginLayer()) != null) {
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.setVisibility(true);
            videoMixerDescription.setLeft(0.0f);
            videoMixerDescription.setTop(0.0f);
            videoMixerDescription.setRight(1.0f);
            videoMixerDescription.setBottom(1.0f);
            videoMixerDescription.setMode(2);
            localOriginLayer.updateDescription(videoMixerDescription);
        }
        InterfaceC21048517Ii interfaceC21048517Ii4 = this.c;
        if (interfaceC21048517Ii4 != null && interfaceC21048517Ii4.isEngineOn()) {
            interfaceC21048517Ii4.LJI("anchorLinkFinish");
            MultiAnchorLinkmicRtcLiveCoreData multiAnchorLinkmicRtcLiveCoreData = this.u;
            if (multiAnchorLinkmicRtcLiveCoreData != null && (multiLiveCoreInfo = multiAnchorLinkmicRtcLiveCoreData.mLiveCoreInfo) != null && (multiAnchorLinkmicLiveCoreInfo = multiLiveCoreInfo.multiAnchorLiveCoreInfo) != null && (map = multiAnchorLinkmicLiveCoreInfo.liveCoreExtInfoMap) != null && (str = map.get(0L)) != null && (interfaceC21048517Ii = this.c) != null) {
                interfaceC21048517Ii.LJIJJLI(str, "");
            }
        }
        if (!this.e) {
            C17I9.Jg(this, "unusual_leave", false, 6);
        }
        C21048217If c21048217If = this.o;
        if (c21048217If == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c21048217If = null;
        }
        c21048217If.detachView();
        if (!this.s) {
            C17IY.LIZLLL(this.r, this.p, C21047817Ib.LIZIZ());
        }
        C17JI c17ji2 = this.f6643m;
        if (c17ji2 != null) {
            c17ji2.clear(false);
        }
        C17JI c17ji3 = this.f6643m;
        if (c17ji3 != null) {
            c17ji3.LIZLLL(this.H);
        }
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager = this.n;
        if (mediaMultiLinkAnchorWindowManager != null) {
            ALogger.i("ttlive_media_anchor_link_wm", "end");
            Disposable disposable = mediaMultiLinkAnchorWindowManager.v;
            if (disposable != null) {
                disposable.dispose();
            }
            mediaMultiLinkAnchorWindowManager.q.dispose();
            mediaMultiLinkAnchorWindowManager.c.removeObserver(mediaMultiLinkAnchorWindowManager);
            C17JI c17ji4 = mediaMultiLinkAnchorWindowManager.d;
            if (c17ji4 != null) {
                c17ji4.LIZLLL(mediaMultiLinkAnchorWindowManager);
            }
            mediaMultiLinkAnchorWindowManager.h.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(mediaMultiLinkAnchorWindowManager.a);
            mediaMultiLinkAnchorWindowManager.f6637t.clear();
            C672110QHu c672110QHu = new C672110QHu();
            c672110QHu.LJ = 2;
            mediaMultiLinkAnchorWindowManager.c.lambda$put$1("cmd_multi_state_change", c672110QHu);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_update_sticker_visible", Boolean.TRUE);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) roomContextLIZLLL.a9.LIZ(roomContextLIZLLL, RoomContext.S9[26])) != null) {
            interfaceC1616790s4A.LIZ(new C20881216gh(17, false, false, 2));
        }
        this.x.clear();
        C17IU c17iu = this.l;
        if (c17iu != null) {
            InterfaceC20972916vU interfaceC20972916vU = c17iu.LJI;
            if (interfaceC20972916vU != null) {
                interfaceC20972916vU.dispose();
            }
            c17iu.LJII = false;
        }
    }

    @Override // X.C17I9, X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C17JI linkUserCenter;
        boolean z;
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        InterfaceC21048517Ii interfaceC21048517Ii;
        MultiLiveCoreInfo multiLiveCoreInfo;
        long jOrdinal;
        UILayout uILayout;
        Map<Long, String> map;
        MultiAnchorLinkmicRtcInfo multiAnchorLinkmicRtcInfo;
        RecyclableWidgetManager recyclableWidgetManager;
        boolean z2;
        C20951116ry c20951116ryLJJIFFI;
        C20951116ry c20951116ryLJJIFFI2;
        Map<String, Object> mapLIZJ;
        List<String> listEmptyList;
        C20951116ry c20951116ryLJJIFFI3;
        Map<Long, String> channelMap;
        InterfaceC21048517Ii interfaceC21048517Ii2;
        ILayerControl.ILayer localOriginLayer;
        LiveCore liveCore;
        ILayerControl layerControl;
        InterfaceC20972916vU interfaceC20972916vULJJII;
        String string;
        C306500Bt7 c306500Bt7;
        InterfaceC1702306eo<C293650BWe> interfaceC1702306eoZk1;
        C293650BWe value;
        AnchorLinkInitType anchorLinkInitType;
        C17JI c17ji;
        RecyclableWidgetManager recyclableWidgetManager2;
        C20951116ry c20951116ryLJJIFFI4;
        C20906616kn c20906616knLJLLLL;
        if (this.widgetCallback == null) {
            return;
        }
        super.onCreate();
        ALogger.e("MediaLinkTracer", "MultiLinkAnchorWidget onCreate");
        Map<Long, String> map2 = null;
        if (this.k == null) {
            InterfaceC21050917Jg.W3.getClass();
            InterfaceC21050917Jg interfaceC21050917JgLIZ = C21052017Jr.LIZ();
            if (interfaceC21050917JgLIZ != null) {
                c20906616knLJLLLL = interfaceC21050917JgLIZ.LJLLLL();
            } else {
                c20906616knLJLLLL = null;
            }
            this.k = c20906616knLJLLLL;
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.K = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        Pair pairLIZ = C183P.LIZ(AFLambdaS341S0000000_43.get$arr$(78));
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = (MediaMultiAnchorLinkContext) pairLIZ.getFirst();
        C951570alE c951570alE = mediaMultiAnchorLinkContext.j;
        KProperty<?>[] kPropertyArr = MediaMultiAnchorLinkContext.p;
        ((InterfaceC1162304Zu) c951570alE.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[8])).setValue(this.k);
        ((InterfaceC1702506eq) mediaMultiAnchorLinkContext.b.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[0])).LIZLLL(this);
        ((InterfaceC1702506eq) mediaMultiAnchorLinkContext.c.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[1])).LIZLLL(this);
        C21043917Go c21043917Go = this.i;
        if (c21043917Go != null) {
            mediaMultiAnchorLinkContext.getChannelId().setValue(Long.valueOf(c21043917Go.LIZ));
            ((InterfaceC1162304Zu) mediaMultiAnchorLinkContext.h.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[6])).setValue(c21043917Go.LIZJ);
            ((InterfaceC1162304Zu) mediaMultiAnchorLinkContext.f6631m.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[11])).setValue(Integer.valueOf(c21043917Go.LIZLLL));
            ((InterfaceC1162304Zu) mediaMultiAnchorLinkContext.i.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[7])).setValue(c21043917Go.LJ);
            mediaMultiAnchorLinkContext.al1(c21043917Go.LJFF, false);
            ((InterfaceC1162304Zu) mediaMultiAnchorLinkContext.k.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[9])).setValue(c21043917Go.LJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set launch parameter ");
            sb.append(c21043917Go);
            ALogger.e("MediaLinkTracer", StringBuilderCache.release(sb));
        }
        C183Q.LIZ(MediaMultiAnchorLinkContext.class, mediaMultiAnchorLinkContext);
        this.D = mediaMultiAnchorLinkContext;
        this.x.add((Disposable) pairLIZ.getSecond());
        C21048217If c21048217If = new C21048217If(this.D);
        c21048217If.attachView(this);
        this.o = c21048217If;
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ != null && (linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter()) != null) {
            linkUserCenter.LJ(this.H);
        } else {
            linkUserCenter = null;
        }
        this.f6643m = linkUserCenter;
        C17IV c17iv = new C17IV(this.c, linkUserCenter, getRoom(), this.context);
        InterfaceC21048517Ii interfaceC21048517Ii3 = c17iv.LIZ;
        if (interfaceC21048517Ii3 != null && (c20951116ryLJJIFFI4 = interfaceC21048517Ii3.LJJIFFI()) != null) {
            c17iv.LJII.addAll(c20951116ryLJJIFFI4.LIZIZ());
        }
        ((ArrayList) c17iv.LJFF).clear();
        this.A = c17iv;
        this.C = new C1487830oiA(this.context);
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext2 = this.D;
        if (mediaMultiAnchorLinkContext2 != null && (c17ji = this.f6643m) != null) {
            enableSubWidgetManager();
            this.z = new MediaMultiEnlargeWidget(c17ji, getRoom().getRoomId());
            WidgetManager widgetManager = this.subWidgetManager;
            if ((widgetManager instanceof RecyclableWidgetManager) && (recyclableWidgetManager2 = (RecyclableWidgetManager) widgetManager) != null) {
                recyclableWidgetManager2.f = true;
            }
            this.subWidgetManager.load(this.z);
            ((InterfaceC1702506eq) mediaMultiAnchorLinkContext2.d.LIZ(mediaMultiAnchorLinkContext2, kPropertyArr[2])).LIZLLL(this.z);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4_0_res_0x7f0acad1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager2 = new MediaMultiLinkAnchorWindowManager((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, roomContextLIZLLL, dataCenter, this.f6643m, this.c, this.z, this.D, this);
        mediaMultiLinkAnchorWindowManager2.LJJIIJ();
        this.v = new MediaInteractCommentWidget(new ALambdaS874S0100000_43(mediaMultiLinkAnchorWindowManager2, 91));
        enableSubWidgetManager();
        this.subWidgetManager.load(this.v);
        this.n = mediaMultiLinkAnchorWindowManager2;
        ALogger.w("MediaLinkTracer", "MultiLinkAnchorWidget onCreate " + this.k);
        C17JI c17ji2 = this.f6643m;
        if (c17ji2 != null) {
            c17ji2.LIZJ(4, "multi_anchor_link_widget_create");
        }
        C20991116yQ c20991116yQ = this.j;
        if (c20991116yQ != null) {
            c20991116yQ.LIZ(17, this.I);
        }
        this.p = System.currentTimeMillis();
        C20906616kn c20906616kn = this.k;
        if (c20906616kn != null && ((anchorLinkInitType = c20906616kn.LIZ) == AnchorLinkInitType.REPLY_AGREE_API || anchorLinkInitType == AnchorLinkInitType.REPLY_AGREE_MSG || c20906616kn.LIZJ)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C306500Bt7.d.getClass();
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C306500Bt7.class);
            if (!(c1627510sLSLJFF instanceof C306500Bt7) || (c306500Bt7 = (C306500Bt7) c1627510sLSLJFF) == null || (interfaceC1702306eoZk1 = c306500Bt7.Zk1()) == null || (value = interfaceC1702306eoZk1.getValue()) == null || (string = Long.valueOf(value.LIZIZ).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("invitee_id", string);
            linkedHashMap.put("channel_id", String.valueOf(C21047817Ib.LIZIZ()));
            C17IY.LIZJ(linkedHashMap);
            C2359291HGy.LIZLLL().sendLog("livesdk_connection_success", linkedHashMap, Room.class, C274780Aj3.class);
        }
        InterfaceC21048517Ii interfaceC21048517Ii4 = this.c;
        if (interfaceC21048517Ii4 != null && interfaceC21048517Ii4.isEngineOn()) {
            this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(7));
            InterfaceC21048517Ii interfaceC21048517Ii5 = this.c;
            if (interfaceC21048517Ii5 != null) {
                interfaceC21048517Ii5.LJIIJ(Config.InteractMode.MULTI_ANCHOR);
            }
            if (this.l == null) {
                this.l = new C17IU(this.n, this.c, this.f6643m);
            }
            C17IU c17iu = this.l;
            if (c17iu != null) {
                InterfaceC21048517Ii interfaceC21048517Ii6 = this.c;
                if (interfaceC21048517Ii6 != null) {
                    interfaceC21048517Ii6.LJFF(c17iu);
                }
                if (c17iu.LJI == null) {
                    InterfaceC21048517Ii interfaceC21048517Ii7 = c17iu.LIZIZ;
                    if (interfaceC21048517Ii7 != null) {
                        interfaceC20972916vULJJII = interfaceC21048517Ii7.LJJII();
                    } else {
                        interfaceC20972916vULJJII = null;
                    }
                    c17iu.LJI = interfaceC20972916vULJJII;
                }
            }
            InterfaceC21048517Ii interfaceC21048517Ii8 = this.c;
            if (interfaceC21048517Ii8 != null) {
                interfaceC21048517Ii8.LJ(this);
            }
            String strUh = uh();
            InterfaceC21048517Ii interfaceC21048517Ii9 = this.c;
            if (interfaceC21048517Ii9 != null && interfaceC21048517Ii9.LJIILIIL()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager3 = this.n;
                if (mediaMultiLinkAnchorWindowManager3 != null) {
                    InterfaceC316240CLb interfaceC316240CLb = this.h;
                    if (interfaceC316240CLb != null && (liveCore = interfaceC316240CLb.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null) {
                        localOriginLayer = layerControl.getLocalOriginLayer();
                    } else {
                        localOriginLayer = null;
                    }
                    mediaMultiLinkAnchorWindowManager3.LJJII(strUh, localOriginLayer, "rtcAlreadyStarted");
                }
            } else {
                MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager4 = this.n;
                if (mediaMultiLinkAnchorWindowManager4 != null) {
                    mediaMultiLinkAnchorWindowManager4.LJJIFFI(null, strUh, "rtcAlreadyStarted");
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRtcAlreadyStartedOnCreate ");
            MediaMultiAnchorLinkContext.o.getClass();
            sb2.append(C20893716ii.LIZLLL());
            ALogger.i("MediaLinkTracer", StringBuilderCache.release(sb2));
            MultiChannelInfo multiChannelInfoLIZLLL = C20893716ii.LIZLLL();
            if (multiChannelInfoLIZLLL != null && multiChannelInfoLIZLLL.getUseMultiChannel() && (channelMap = multiChannelInfoLIZLLL.getChannelMap()) != null && (interfaceC21048517Ii2 = this.c) != null) {
                interfaceC21048517Ii2.LIZJ("onCreateRtcOn", channelMap);
            }
            StringBuilder sb3 = new StringBuilder("rtc removeViewMap ");
            InterfaceC21048517Ii interfaceC21048517Ii10 = this.c;
            if (interfaceC21048517Ii10 != null) {
                c20951116ryLJJIFFI = interfaceC21048517Ii10.LJJIFFI();
            } else {
                c20951116ryLJJIFFI = null;
            }
            sb3.append(c20951116ryLJJIFFI);
            ALogger.w("MediaLinkTracer", sb3.toString());
            InterfaceC21048517Ii interfaceC21048517Ii11 = this.c;
            if (interfaceC21048517Ii11 != null && (c20951116ryLJJIFFI2 = interfaceC21048517Ii11.LJJIFFI()) != null && (mapLIZJ = c20951116ryLJJIFFI2.LIZJ()) != null) {
                HashMap map3 = (HashMap) mapLIZJ;
                for (String str : map3.keySet()) {
                    Object obj = map3.get(str);
                    onUserJoined(str);
                    if (obj instanceof SurfaceView) {
                        SurfaceView surfaceView = (SurfaceView) obj;
                        LJIJJ(str, surfaceView, 0, 0);
                        LJJIIZ(str, surfaceView, 0, 0);
                    } else if (obj instanceof TextureView) {
                        TextureView textureView = (TextureView) obj;
                        LJIJI(str, textureView, 0, 0);
                        LJJIFFI(str, textureView, 0, 0);
                    } else if (obj instanceof ILayerControl.ILayer) {
                        LJZ(str, (ILayerControl.ILayer) obj, 0, 0);
                    }
                }
                InterfaceC21048517Ii interfaceC21048517Ii12 = this.c;
                if (interfaceC21048517Ii12 != null && (c20951116ryLJJIFFI3 = interfaceC21048517Ii12.LJJIFFI()) != null) {
                    listEmptyList = c20951116ryLJJIFFI3.LIZ();
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (this.k != null) {
                    listEmptyList.size();
                    map3.size();
                }
                CollectionsKt___CollectionsKt.firstOrNull(map3.values());
            }
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_update_sticker_visible", Boolean.FALSE);
        }
        InterfaceC21048517Ii interfaceC21048517Ii13 = this.c;
        MediaMultiAnchorLinkContext.o.getClass();
        C20893716ii.LIZ();
        MultiChannelOptManager multiChannelOptManager = new MultiChannelOptManager(interfaceC21048517Ii13);
        this.w = multiChannelOptManager;
        MutableLiveData mutableLiveData = multiChannelOptManager.LJII;
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(this.f6642J);
        }
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext3 = this.D;
        if (mediaMultiAnchorLinkContext3 != null && (mediaMultiLinkAnchorWindowManager = this.n) != null && (interfaceC21048517Ii = this.c) != null) {
            enableSubWidgetManager();
            this.y = new C21047917Ic(mediaMultiLinkAnchorWindowManager, interfaceC21048517Ii);
            WidgetManager widgetManager2 = this.subWidgetManager;
            if ((widgetManager2 instanceof RecyclableWidgetManager) && (recyclableWidgetManager = (RecyclableWidgetManager) widgetManager2) != null) {
                recyclableWidgetManager.f = true;
            }
            this.subWidgetManager.load(this.y);
            ((InterfaceC1702506eq) mediaMultiAnchorLinkContext3.e.LIZ(mediaMultiAnchorLinkContext3, MediaMultiAnchorLinkContext.p[3])).LIZLLL(this.y);
            C20906616kn c20906616kn2 = this.k;
            if (c20906616kn2 != null && (multiLiveCoreInfo = c20906616kn2.LJFF) != null) {
                C21047917Ic c21047917Ic = this.y;
                if (c21047917Ic != null) {
                    MultiRtcInfo multiRtcInfo = c20906616kn2.LJI;
                    if (multiRtcInfo != null && (multiAnchorLinkmicRtcInfo = multiRtcInfo.mMultiAnchorLinkmicRtcInfo) != null) {
                        map = multiAnchorLinkmicRtcInfo.pushStreamModeRTCMap;
                    } else {
                        map = null;
                    }
                    MultiAnchorLinkmicLiveCoreInfo multiAnchorLinkmicLiveCoreInfo = multiLiveCoreInfo.multiAnchorLiveCoreInfo;
                    if (multiAnchorLinkmicLiveCoreInfo != null) {
                        map2 = multiAnchorLinkmicLiveCoreInfo.pushStreamModeLiveCoreMap;
                    }
                    c21047917Ic.Jg("switch_scene", "", map, map2);
                }
                C21047917Ic c21047917Ic2 = this.y;
                if (c21047917Ic2 != null) {
                    C20906616kn c20906616kn3 = this.k;
                    if (c20906616kn3 != null) {
                        jOrdinal = c20906616kn3.LJII;
                    } else {
                        jOrdinal = UILayout.Normal.ordinal();
                    }
                    if (((int) jOrdinal) == 1) {
                        uILayout = UILayout.Enlarge;
                    } else {
                        uILayout = UILayout.Normal;
                    }
                    c21047917Ic2.l = uILayout;
                }
            }
        }
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void d(C20931516oo finishParams) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    @Override // X.C17I9
    public final void Kg(String reqSrc) {
        MultiLiveCoreInfo multiLiveCoreInfo;
        MultiAnchorLinkmicLiveCoreInfo multiAnchorLinkmicLiveCoreInfo;
        Map<Long, String> map;
        String str;
        InterfaceC21048517Ii interfaceC21048517Ii;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        super.Kg(reqSrc);
        MultiAnchorLinkmicRtcLiveCoreData multiAnchorLinkmicRtcLiveCoreData = this.u;
        if (multiAnchorLinkmicRtcLiveCoreData != null && (multiLiveCoreInfo = multiAnchorLinkmicRtcLiveCoreData.mLiveCoreInfo) != null && (multiAnchorLinkmicLiveCoreInfo = multiLiveCoreInfo.multiAnchorLiveCoreInfo) != null && (map = multiAnchorLinkmicLiveCoreInfo.liveCoreExtInfoMap) != null && (str = map.get(0L)) != null && (interfaceC21048517Ii = this.c) != null) {
            interfaceC21048517Ii.LJIJJLI(str, "");
        }
    }

    @Override // X.InterfaceC20933516p8
    public final void LJL(C641020OyP c641020OyP) {
        InterfaceC20972916vU interfaceC20972916vULJJII;
        LiveCore liveCore;
        LiveCore liveCore2;
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null && (liveCore2 = interfaceC21048517Ii.getLiveCore()) != null) {
            liveCore2.setPublishPlanarRender(true);
        }
        InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
        if (interfaceC21048517Ii2 != null && (liveCore = interfaceC21048517Ii2.getLiveCore()) != null) {
            liveCore.setDisplayPlanarRender(true);
        }
        if (c641020OyP != null) {
            c641020OyP.LJJIZ = true;
        }
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager = this.n;
        InterfaceC21048517Ii interfaceC21048517Ii3 = this.c;
        C17IU c17iu = new C17IU(mediaMultiLinkAnchorWindowManager, interfaceC21048517Ii3, this.f6643m);
        this.l = c17iu;
        String rtmpPushUrl = null;
        if (c17iu.LJI == null) {
            if (interfaceC21048517Ii3 != null) {
                interfaceC20972916vULJJII = interfaceC21048517Ii3.LJJII();
            } else {
                interfaceC20972916vULJJII = null;
            }
            c17iu.LJI = interfaceC20972916vULJJII;
        }
        if (c641020OyP != null) {
            c641020OyP.LJJJLL = this.l;
            c641020OyP.LJJJLZIJ = "#322542";
            StreamUrl streamUrl = getRoom().getStreamUrl();
            if (streamUrl != null) {
                rtmpPushUrl = streamUrl.getRtmpPushUrl();
            }
            c641020OyP.LJJJLIIL = rtmpPushUrl;
            c641020OyP.LJIIJ(new C640880OyB(272, 480, 15, LivePhotoEditExperiments.DEFAULT));
            c641020OyP.LJIIJJI = Config.Character.ANCHOR;
            c641020OyP.LJIILJJIL = Config.InteractMode.MULTI_ANCHOR;
            c641020OyP.LJJJJZI = 19;
            c641020OyP.LJIIJ = Config.Type.VIDEO;
            c641020OyP.LJIILJJIL = Config.InteractMode.MULTI_ANCHOR;
            c641020OyP.LJJ = 300;
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C17JI c17ji;
        String userIdStr;
        LinkerLeaveContent linkerLeaveContent;
        if (iMessage != null && (iMessage instanceof LinkerMessage)) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            if (linkerMessage.mType == 7 && (c17ji = this.f6643m) != null) {
                LinkerLeaveContent linkerLeaveContent2 = linkerMessage.mLeave;
                String idStr = null;
                if (linkerLeaveContent2 != null) {
                    userIdStr = linkerLeaveContent2.getUserIdStr();
                } else {
                    userIdStr = null;
                }
                AnchorLinkUser guestInfo = c17ji.getGuestInfo(userIdStr, "");
                if (guestInfo != null) {
                    FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(guestInfo);
                    Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser");
                    C17JJ c17jj = new C17JJ((AnchorLinkUser) flexOriginInstance, linkerMessage.mLeave);
                    User user = c17jj.LIZ.getUser();
                    if (user != null) {
                        InterfaceC21050917Jg.W3.getClass();
                        InterfaceC21050917Jg interfaceC21050917JgLIZ = C21052017Jr.LIZ();
                        if (interfaceC21050917JgLIZ != null && interfaceC21050917JgLIZ.LLILLJJLI(C267270ASs.LIZIZ()) && (linkerLeaveContent = c17jj.LIZIZ) != null && linkerLeaveContent.leaveSource == LinkerLeaveContent.LeaveSource.AnchorLeaveSourceOrganizerKickOut.ordinal()) {
                            return;
                        }
                        UserIdCompat.Companion companion = UserIdCompat.Companion;
                        User user2 = c17jj.LIZ.mUser;
                        if (user2 != null) {
                            idStr = user2.getIdStr();
                        }
                        if (companion.compareEqual(idStr, C267270ASs.LIZIZ())) {
                            return;
                        }
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5e0, user.getNickName()));
                    }
                }
            }
        }
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void E(C20908016l1 leaveParams, Throwable th) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        Of(leaveParams, null);
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        super.o(joinChannelParams, th);
    }

    @Override // X.InterfaceC21044417Gt
    public final void r8(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1487830oiA c1487830oiA = this.C;
        if (c1487830oiA != null) {
            c1487830oiA.LIZ(uid, z);
        }
    }

    @Override // X.C17I9
    public final void Lg(String reason, C17IF c17if) {
        InterfaceC1162204Zt<C17IF> interfaceC1162204ZtDY0;
        Intrinsics.checkNotNullParameter(reason, "reason");
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.D;
        if (mediaMultiAnchorLinkContext != null && (interfaceC1162204ZtDY0 = mediaMultiAnchorLinkContext.dY0()) != null) {
            interfaceC1162204ZtDY0.setValue(c17if);
        }
        InterfaceC21050917Jg.W3.getClass();
        InterfaceC21050917Jg interfaceC21050917JgLIZ = C21052017Jr.LIZ();
        if (interfaceC21050917JgLIZ != null) {
            interfaceC21050917JgLIZ.T0(reason, c17if);
        }
    }

    @Override // X.C17I9, X.InterfaceC21047117Hu
    public final void Of(C20908016l1 leaveParams, C941030aUE<LinkLeaveResult> c941030aUE) {
        C17JI c17ji;
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        long j = this.p;
        MediaMultiAnchorLinkContext.o.getClass();
        C17IY.LIZLLL(this.r, j, C20893716ii.LIZ());
        if (leaveParams.LIZLLL && (c17ji = this.f6643m) != null) {
            c17ji.clear(false);
        }
        Runnable runnable = this.q;
        if (runnable != null) {
            runnable.run();
        }
        this.q = null;
        this.s = true;
        super.Of(leaveParams, c941030aUE);
    }

    public final void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIILJJIL;
        if (view != null && motionEvent != null && (mediaMultiLinkAnchorWindowManager = this.n) != null && (mediaMultiAnchorWindowV2LJIILJJIL = mediaMultiLinkAnchorWindowManager.LJIILJJIL()) != null) {
            if (motionEvent.getAction() == 0) {
                mediaMultiAnchorWindowV2LJIILJJIL.getGlobalVisibleRect(this.F);
            }
            if (this.F.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                this.G.onTouchEvent(motionEvent);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.17Ip] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.17JT] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MediaMultiLinkAnchorWidget(X.InterfaceC316240CLb r4, X.InterfaceC21054317Ko r5) {
        /*
            r3 = this;
            r3.<init>()
            r3.h = r4
            r2 = 0
            if (r5 == 0) goto L63
            X.17Gq r1 = r5.LIZ()
        Lc:
            boolean r0 = r1 instanceof X.C21044017Gp
            if (r0 == 0) goto L60
            X.17Gp r1 = (X.C21044017Gp) r1
            if (r1 == 0) goto L61
            X.17Go r0 = r1.LIZ
        L16:
            r3.i = r0
            X.17I5 r0 = X.C17I8.LIZ
            r0.getClass()
            X.16yQ r0 = X.C17I5.LIZ()
            r3.j = r0
            if (r1 == 0) goto L27
            X.16kn r2 = r1.LIZIZ
        L27:
            r3.k = r2
            r0 = 1
            r3.r = r0
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r3.x = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.F = r0
            android.view.GestureDetector r2 = new android.view.GestureDetector
            android.content.Context r1 = r3.context
            X.17IQ r0 = new X.17IQ
            r0.<init>()
            r2.<init>(r1, r0)
            r3.G = r2
            X.17JT r0 = new X.17JT
            r0.<init>()
            r3.H = r0
            X.17Ip r0 = new X.17Ip
            r0.<init>()
            r3.I = r0
            Y.AObjectS180S0100000_43 r1 = new Y.AObjectS180S0100000_43
            r0 = 31
            r1.<init>(r3, r0)
            r3.f6642J = r1
            return
        L60:
            r1 = r2
        L61:
            r0 = r2
            goto L16
        L63:
            r1 = r2
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorWidget.<init>(X.0CLb, X.17Ko):void");
    }

    public final void ES0(Runnable runnable, String reqSrc) {
        InterfaceC1162204Zt<C17IF> interfaceC1162204ZtDY0;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        MediaMultiAnchorLinkContext.o.getClass();
        if (C20893716ii.LIZ() > 0) {
            this.q = null;
            this.e = true;
            C17II c17ii = this.b;
            if (c17ii != null) {
                c17ii.LIZJ(new C20931516oo(17, reqSrc, C21047817Ib.LIZIZ(), 0));
            }
            C20893716ii.LIZ();
            return;
        }
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.D;
        if (mediaMultiAnchorLinkContext != null && (interfaceC1162204ZtDY0 = mediaMultiAnchorLinkContext.dY0()) != null) {
            interfaceC1162204ZtDY0.setValue(new C17ID(reqSrc));
        }
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ == null) {
            return;
        }
        c17jgLIZ.x(256);
    }

    @Override // X.InterfaceC21054617Kr
    public final void YE0(String reqSrc, boolean z) {
        InterfaceC1162204Zt<C17IF> interfaceC1162204ZtDY0;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        MediaMultiAnchorLinkContext.o.getClass();
        if (C20893716ii.LIZ() > 0) {
            this.q = null;
            C17I9.Jg(this, reqSrc, z, 4);
            C20893716ii.LIZ();
            return;
        }
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.D;
        if (mediaMultiAnchorLinkContext != null && (interfaceC1162204ZtDY0 = mediaMultiAnchorLinkContext.dY0()) != null) {
            interfaceC1162204ZtDY0.setValue(new C17ID(reqSrc));
        }
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ == null) {
            return;
        }
        c17jgLIZ.x(256);
    }

    @Override // X.InterfaceC21054617Kr
    public final void LLLZLL(String str, boolean z) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorStateChanged ");
        sb.append(str);
        sb.append(' ');
        if (z) {
            str2 = "foreground";
        } else {
            str2 = "background";
        }
        sb.append(str2);
        ALogger.w("MediaLinkTracer", StringBuilderCache.release(sb));
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null && interfaceC21048517Ii.isEngineOn() && str != null) {
            C17IU c17iu = this.l;
            if (c17iu != null) {
                c17iu.LIZJ.put(str, Boolean.valueOf(!z));
            }
            interfaceC21048517Ii.LIZLLL();
        }
        MediaMultiAnchorLinkContext.o.getClass();
        TextUtils.equals(str, C20893716ii.LIZJ());
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager = this.n;
        if (mediaMultiLinkAnchorWindowManager != null) {
            Iterator<MediaMultiAnchorWindowV2> it = mediaMultiLinkAnchorWindowManager.h.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                MediaMultiAnchorWindowV2 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                if (TextUtils.equals(mediaMultiAnchorWindowV2.getInteractId(), str)) {
                    mediaMultiAnchorWindowV2.LJIILIIL(mediaMultiLinkAnchorWindowManager.h.size(), z);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[PHI: r3
      0x0035: PHI (r3v1 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser) = 
      (r3v0 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser)
      (r3v3 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser)
      (r3v3 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser)
      (r3v3 com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser)
     binds: [B:7:0x001e, B:9:0x0027, B:11:0x002d, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC21044417Gt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O8(java.lang.String r8, com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent.KickOutSource r9) {
        /*
            r7 = this;
            java.lang.String r0 = "uid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "kickOutSource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = X.C21047817Ib.LJI()
            r0 = 2
            r4 = 0
            r6 = 1
            if (r1 > r0) goto L1b
            java.lang.String r1 = "MediaLinkTracer"
            java.lang.String r0 = "drop kick out operation for window count no more than 2"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            return
        L1b:
            X.17JI r0 = r7.f6643m
            r3 = 0
            if (r0 == 0) goto L35
            r8.toString()
            com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser r3 = r0.getGuestInfo(r8, r3)
            if (r3 == 0) goto L35
            com.bytedance.android.live.base.model.user.User r0 = r3.getUser()
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.getNickName()
            if (r0 != 0) goto L37
        L35:
            java.lang.String r0 = ""
        L37:
            android.content.Context r2 = r7.context
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r4] = r0
            r0 = 2131863073(0x7f11a621, float:1.9360065E38)
            java.lang.String r5 = r2.getString(r0, r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.bytedance.android.livesdk.widget.LiveAlertDialog r0 = r7.B
            if (r0 == 0) goto L5a
            boolean r0 = r0.isShowing()
            if (r0 != r6) goto L5a
            com.bytedance.android.livesdk.widget.LiveAlertDialog r0 = r7.B
            if (r0 == 0) goto L5a
            r0.dismiss()
        L5a:
            X.07KC r2 = new X.07KC
            android.content.Context r1 = r7.context
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            r0 = 2131857950(0x7f11921e, float:1.9349674E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r2.LIZLLL = r0
            X.17Kv r0 = new android.content.DialogInterface.OnClickListener() { // from class: X.17Kv
                static {
                    /*
                        X.17Kv r0 = new X.17Kv
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.17Kv) X.17Kv.a X.17Kv
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC21055017Kv.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC21055017Kv.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        r1.dismiss()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC21055017Kv.onClick(android.content.DialogInterface, int):void");
                }
            }
            r2.LIZJ = r0
            r0 = 2131863063(0x7f11a617, float:1.9360045E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r2.LJFF = r0
            Y.ACListenerS26S1300000_43 r1 = new Y.ACListenerS26S1300000_43
            r0 = 0
            r1.<init>(r7, r3, r9, r0)
            r2.LJ = r1
            r2.LJI = r4
            r2.LIZIZ = r5
            com.bytedance.android.livesdk.widget.LiveAlertDialog r0 = r2.LIZJ()
            r7.B = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorWidget.O8(java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent$KickOutSource):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0187 A[Catch: Exception -> 0x018b, TRY_LEAVE, TryCatch #0 {Exception -> 0x018b, blocks: (B:10:0x001e, B:12:0x0023, B:14:0x0029, B:16:0x002f, B:18:0x0033, B:20:0x0039, B:24:0x0047, B:26:0x004b, B:28:0x0051, B:38:0x0087, B:40:0x0094, B:42:0x009a, B:43:0x009e, B:30:0x0059, B:32:0x0066, B:34:0x006c, B:35:0x0070, B:44:0x00b2, B:46:0x00b6, B:47:0x00b9, B:51:0x00c2, B:55:0x00cc, B:57:0x00d7, B:59:0x00dd, B:62:0x00e4, B:64:0x00ea, B:76:0x0127, B:78:0x012b, B:80:0x0131, B:81:0x0135, B:82:0x0138, B:84:0x0143, B:86:0x0149, B:88:0x014f, B:89:0x0157, B:91:0x015d, B:102:0x0175, B:103:0x0179, B:104:0x0180, B:105:0x0183, B:107:0x0187, B:65:0x00f0, B:67:0x00f6, B:69:0x00fc, B:71:0x010f, B:72:0x0113, B:74:0x0119, B:75:0x011d), top: B:118:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f0 A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:10:0x001e, B:12:0x0023, B:14:0x0029, B:16:0x002f, B:18:0x0033, B:20:0x0039, B:24:0x0047, B:26:0x004b, B:28:0x0051, B:38:0x0087, B:40:0x0094, B:42:0x009a, B:43:0x009e, B:30:0x0059, B:32:0x0066, B:34:0x006c, B:35:0x0070, B:44:0x00b2, B:46:0x00b6, B:47:0x00b9, B:51:0x00c2, B:55:0x00cc, B:57:0x00d7, B:59:0x00dd, B:62:0x00e4, B:64:0x00ea, B:76:0x0127, B:78:0x012b, B:80:0x0131, B:81:0x0135, B:82:0x0138, B:84:0x0143, B:86:0x0149, B:88:0x014f, B:89:0x0157, B:91:0x015d, B:102:0x0175, B:103:0x0179, B:104:0x0180, B:105:0x0183, B:107:0x0187, B:65:0x00f0, B:67:0x00f6, B:69:0x00fc, B:71:0x010f, B:72:0x0113, B:74:0x0119, B:75:0x011d), top: B:118:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012b A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:10:0x001e, B:12:0x0023, B:14:0x0029, B:16:0x002f, B:18:0x0033, B:20:0x0039, B:24:0x0047, B:26:0x004b, B:28:0x0051, B:38:0x0087, B:40:0x0094, B:42:0x009a, B:43:0x009e, B:30:0x0059, B:32:0x0066, B:34:0x006c, B:35:0x0070, B:44:0x00b2, B:46:0x00b6, B:47:0x00b9, B:51:0x00c2, B:55:0x00cc, B:57:0x00d7, B:59:0x00dd, B:62:0x00e4, B:64:0x00ea, B:76:0x0127, B:78:0x012b, B:80:0x0131, B:81:0x0135, B:82:0x0138, B:84:0x0143, B:86:0x0149, B:88:0x014f, B:89:0x0157, B:91:0x015d, B:102:0x0175, B:103:0x0179, B:104:0x0180, B:105:0x0183, B:107:0x0187, B:65:0x00f0, B:67:0x00f6, B:69:0x00fc, B:71:0x010f, B:72:0x0113, B:74:0x0119, B:75:0x011d), top: B:118:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014f A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:10:0x001e, B:12:0x0023, B:14:0x0029, B:16:0x002f, B:18:0x0033, B:20:0x0039, B:24:0x0047, B:26:0x004b, B:28:0x0051, B:38:0x0087, B:40:0x0094, B:42:0x009a, B:43:0x009e, B:30:0x0059, B:32:0x0066, B:34:0x006c, B:35:0x0070, B:44:0x00b2, B:46:0x00b6, B:47:0x00b9, B:51:0x00c2, B:55:0x00cc, B:57:0x00d7, B:59:0x00dd, B:62:0x00e4, B:64:0x00ea, B:76:0x0127, B:78:0x012b, B:80:0x0131, B:81:0x0135, B:82:0x0138, B:84:0x0143, B:86:0x0149, B:88:0x014f, B:89:0x0157, B:91:0x015d, B:102:0x0175, B:103:0x0179, B:104:0x0180, B:105:0x0183, B:107:0x0187, B:65:0x00f0, B:67:0x00f6, B:69:0x00fc, B:71:0x010f, B:72:0x0113, B:74:0x0119, B:75:0x011d), top: B:118:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0164  */
    @Override // X.C17I9, X.InterfaceC2400371IrA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(java.lang.String r20, long r21) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorWidget.LJJIL(java.lang.String, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0136 A[PHI: r2
      0x0136: PHI (r2v7 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r2v6 java.util.Map<java.lang.Long, java.lang.String>)
      (r2v9 java.util.Map<java.lang.Long, java.lang.String>)
      (r2v9 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:82:0x0132, B:30:0x006d, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C17I9, X.InterfaceC21047117Hu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bg(X.C14P7 r13, X.C941030aUE<com.bytedance.android.livesdk.chatroom.model.AnchorJoinChannelResult> r14) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorWidget.bg(X.14P7, X.0aUE):void");
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJJIZ(String str, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager = this.n;
        if (mediaMultiLinkAnchorWindowManager != null) {
            Iterator<MediaMultiAnchorWindowV2> it = mediaMultiLinkAnchorWindowManager.h.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                MediaMultiAnchorWindowV2 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                if (Intrinsics.areEqual(mediaMultiAnchorWindowV2.getInteractId(), str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append(" x ");
                    sb.append(i2);
                    mediaMultiAnchorWindowV2.setDebugText(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // X.InterfaceC21044417Gt
    public final void W9(int i, String uid, String linkerID) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        if (Intrinsics.areEqual(uid, C267270ASs.LIZIZ())) {
            CommonBottomDialog commonBottomDialog = this.E;
            if (commonBottomDialog != null && commonBottomDialog.isShowing()) {
                return;
            }
            C17IP c17ip = MediaMultiLinkSelfAnchorMicDialog.Companion;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            c17ip.getClass();
            MediaMultiLinkSelfAnchorMicDialog mediaMultiLinkSelfAnchorMicDialog = new MediaMultiLinkSelfAnchorMicDialog(context, uid);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(mediaMultiLinkSelfAnchorMicDialog);
            this.E = mediaMultiLinkSelfAnchorMicDialog;
            return;
        }
        C17IM c17im = MediaMultiLinkAnchorMicDialog.Companion;
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        c17im.getClass();
        MediaMultiLinkAnchorMicDialog mediaMultiLinkAnchorMicDialog = new MediaMultiLinkAnchorMicDialog(context2, uid, linkerID, dataCenter, i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(mediaMultiLinkAnchorMicDialog);
        this.E = mediaMultiLinkAnchorMicDialog;
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJIJI(String str, TextureView textureView, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        if (str != null && textureView != null && (mediaMultiLinkAnchorWindowManager = this.n) != null) {
            mediaMultiLinkAnchorWindowManager.LJJIFFI(textureView, str, "onFirstFrameTextureView");
        }
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        if (surfaceView != null && str != null && (mediaMultiLinkAnchorWindowManager = this.n) != null) {
            mediaMultiLinkAnchorWindowManager.LJJIFFI(surfaceView, str, "onFirstFrame");
        }
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJJIFFI(String str, TextureView textureView, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        if (str != null && textureView != null && (mediaMultiLinkAnchorWindowManager = this.n) != null) {
            mediaMultiLinkAnchorWindowManager.LJJIFFI(textureView, str, "onFirstFrameRenderTextureView");
        }
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        if (surfaceView != null && str != null && (mediaMultiLinkAnchorWindowManager = this.n) != null) {
            mediaMultiLinkAnchorWindowManager.LJJIFFI(surfaceView, str, "onFirstFrameRender");
        }
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        if (iLayer != null && str != null && (mediaMultiLinkAnchorWindowManager = this.n) != null) {
            mediaMultiLinkAnchorWindowManager.LJJII(str, iLayer, "onFirstFrameRender");
        }
    }

    @Override // X.C17I9, X.InterfaceC2400371IrA
    public final void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManager;
        if (iLayer != null && str != null && (mediaMultiLinkAnchorWindowManager = this.n) != null) {
            mediaMultiLinkAnchorWindowManager.LJJII(str, iLayer, "onFirstFrame");
        }
    }
}
