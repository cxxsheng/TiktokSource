package com.bytedance.android.livesdk.interactivity.medialink.widget;

import X.C068O;
import X.C1503405np;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C17I0;
import X.C17JG;
import X.C17JI;
import X.C17JJ;
import X.C17JU;
import X.C17JW;
import X.C17L9;
import X.C183P;
import X.C183Q;
import X.C21047417Hx;
import X.C21047717Ia;
import X.C21047917Ic;
import X.C21048017Id;
import X.C21049517Is;
import X.C21051717Jo;
import X.C2359291HGy;
import X.C306510Bt8;
import X.C672110QHu;
import X.C951570alE;
import X.InterfaceC1702506eq;
import X.InterfaceC21053217Kd;
import X.InterfaceC21054317Ko;
import X.InterfaceC21056917Lo;
import X.InterfaceC306520Bt9;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentWidget;
import com.bytedance.android.livesdk.interactivity.medialink.logs.MediaMultiEnterRoomTracer;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAudienceWindowManager;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAudienceWidget;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAudienceWidget extends C068O implements C17L9, Observer<KVData>, OnMessageListener {
    public final C17JW b;
    public final CompositeDisposable c;
    public C21048017Id d;
    public C17JI e;
    public int f;
    public MediaMultiLinkAudienceWindowManager g;
    public String h;
    public MediaInteractCommentWidget i;
    public long j;
    public C21047917Ic k;
    public final C17JU l;

    /* renamed from: m, reason: collision with root package name */
    public IMessageManager f6645m;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f55;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        long j;
        C17JI c17ji;
        InterfaceC21053217Kd interfaceC21053217Kd;
        super.onDestroy();
        ALogger.w("MediaLinkTracer", "MultiLinkAudienceWidget onDestroy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset source=");
        sb.append(MediaMultiEnterRoomTracer.LIZ);
        ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb));
        MediaMultiEnterRoomTracer.LIZ = null;
        MediaMultiEnterRoomTracer.LIZIZ = 0L;
        MediaMultiEnterRoomTracer.LIZJ = 0L;
        MediaMultiEnterRoomTracer.LIZLLL = 0L;
        MediaMultiEnterRoomTracer.LJ = 0L;
        MediaMultiEnterRoomTracer.LJFF = 0L;
        MediaMultiEnterRoomTracer.LJI = 0L;
        MediaMultiEnterRoomTracer.LJII = 0L;
        MediaMultiEnterRoomTracer.LJIIIIZZ = 0L;
        MediaMultiEnterRoomTracer.LJIIIZ = 0L;
        MediaMultiEnterRoomTracer.LJIIJ = false;
        MediaMultiEnterRoomTracer.LJIIJJI = false;
        this.c.clear();
        C21048017Id c21048017Id = this.d;
        if (c21048017Id != null) {
            c21048017Id.detachView();
        }
        C17JW c17jw = this.b;
        if (c17jw != null) {
            j = c17jw.LIZ;
        } else {
            j = 0;
        }
        long j2 = this.j;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
        linkedHashMap.put("from_media", ProfileManager.VERSION);
        linkedHashMap.put("channel_id", String.valueOf(j));
        linkedHashMap.put("watch_connection_duration", String.valueOf(jCurrentTimeMillis));
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_watch_duration", linkedHashMap, Room.class);
        C17JI c17ji2 = this.e;
        if (c17ji2 != null) {
            c17ji2.LLIZ();
        }
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager = this.g;
        if (mediaMultiLinkAudienceWindowManager != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("end switchToPK=");
            sb2.append(false);
            ALogger.e("ttlive_anchor_link_wm", StringBuilderCache.release(sb2));
            CompositeDisposable compositeDisposable = mediaMultiLinkAudienceWindowManager.l;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            DataCenter dataCenter = mediaMultiLinkAudienceWindowManager.c;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_first_frame_sei", "");
            }
            DataCenter dataCenter2 = mediaMultiLinkAudienceWindowManager.c;
            if (dataCenter2 != null) {
                dataCenter2.removeObserver(mediaMultiLinkAudienceWindowManager);
            }
            C17JI c17ji3 = mediaMultiLinkAudienceWindowManager.d;
            if (c17ji3 != null) {
                c17ji3.LIZLLL(mediaMultiLinkAudienceWindowManager);
            }
            mediaMultiLinkAudienceWindowManager.i.clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(mediaMultiLinkAudienceWindowManager.a);
            mediaMultiLinkAudienceWindowManager.w.clear();
            C672110QHu c672110QHu = new C672110QHu();
            c672110QHu.LJ = 2;
            mediaMultiLinkAudienceWindowManager.c.lambda$put$1("cmd_multi_state_change", c672110QHu);
            mediaMultiLinkAudienceWindowManager.c.removeObserver("cmd_gift_dialog_switch", mediaMultiLinkAudienceWindowManager.B);
            mediaMultiLinkAudienceWindowManager.c.removeObserver("data_video_size_pair", mediaMultiLinkAudienceWindowManager.B);
        }
        InterfaceC21053217Kd.Y3.getClass();
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if ((!(interfaceC306520Bt9LIZ instanceof InterfaceC21053217Kd) || (interfaceC21053217Kd = (InterfaceC21053217Kd) interfaceC306520Bt9LIZ) == null || interfaceC21053217Kd.getChannelId() == 0) && (c17ji = this.e) != null) {
            c17ji.clear(false);
        }
        C17JI c17ji4 = this.e;
        if (c17ji4 != null) {
            c17ji4.LIZLLL(this.l);
        }
        C17JI c17ji5 = this.e;
        if (c17ji5 != null) {
            c17ji5.clear(false);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("cmd_update_sticker_visible", Boolean.TRUE);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        long j;
        C17JI linkUserCenter;
        List<AnchorLinkUser> onlineUserList;
        RecyclableWidgetManager recyclableWidgetManager;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        MediaMultiEnterRoomTracer.LIZJ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiLinkLoaded source=");
        sb.append(MediaMultiEnterRoomTracer.LIZ);
        ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb));
        MediaMultiEnterRoomTracer.LJIIJ = false;
        if (this.widgetCallback == null) {
            return;
        }
        super.onCreate();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiLinkAudienceWidget onCreate channelId:");
        C17JW c17jw = this.b;
        long j2 = 0;
        if (c17jw != null) {
            j = c17jw.LIZ;
        } else {
            j = 0;
        }
        sb2.append(j);
        sb2.append(" sei:");
        sb2.append(this.h);
        ALogger.e("MediaLinkTracer", StringBuilderCache.release(sb2));
        Pair pairLIZ = C183P.LIZ(AFLambdaS341S0000000_43.get$arr$(79));
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = (MediaMultiAnchorLinkContext) pairLIZ.getFirst();
        C951570alE c951570alE = mediaMultiAnchorLinkContext.c;
        KProperty<?>[] kPropertyArr = MediaMultiAnchorLinkContext.p;
        ((InterfaceC1702506eq) c951570alE.LIZ(mediaMultiAnchorLinkContext, kPropertyArr[1])).LIZLLL(this);
        pairLIZ.getFirst();
        C183Q.LIZ(MediaMultiAnchorLinkContext.class, (C1627510sLS) pairLIZ.getFirst());
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext2 = (MediaMultiAnchorLinkContext) pairLIZ.getFirst();
        C17JW c17jw2 = this.b;
        if (c17jw2 != null) {
            j2 = c17jw2.LIZ;
        }
        mediaMultiAnchorLinkContext2.Zk1(j2);
        this.c.add((Disposable) pairLIZ.getSecond());
        C21048017Id c21048017Id = new C21048017Id((MediaMultiAnchorLinkContext) pairLIZ.getFirst());
        this.d = c21048017Id;
        c21048017Id.attachView(this);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.f6645m = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ != null) {
            linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        this.e = linkUserCenter;
        if (linkUserCenter != null) {
            linkUserCenter.LJ(this.l);
        }
        this.dataCenter.observe("data_pk_renderview_width", this);
        if (!LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE() && C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            View view = this.contentView;
            UIUtils.updateLayoutMargin(view, -3, -C1503405np.LIZ(view.getContext()), -3, -3);
            ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4_0_res_0x7f0acad1);
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(false);
            }
            View view2 = this.contentView;
            if ((view2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view2) != null) {
                viewGroup2.setClipChildren(false);
            }
            ViewParent parent = this.contentView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.setClipChildren(false);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4_0_res_0x7f0acad1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RoomContext roomContext = this.a;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.g = new MediaMultiLinkAudienceWindowManager((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, roomContext, dataCenter, this.e, (MediaMultiAnchorLinkContext) pairLIZ.getFirst(), this);
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext3 = (MediaMultiAnchorLinkContext) pairLIZ.getFirst();
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager = this.g;
        if (mediaMultiLinkAudienceWindowManager != null) {
            enableSubWidgetManager();
            this.k = new C21047917Ic(mediaMultiLinkAudienceWindowManager, null);
            WidgetManager widgetManager = this.subWidgetManager;
            if ((widgetManager instanceof RecyclableWidgetManager) && (recyclableWidgetManager = (RecyclableWidgetManager) widgetManager) != null) {
                recyclableWidgetManager.f = true;
            }
            this.subWidgetManager.load(this.k);
            ((InterfaceC1702506eq) mediaMultiAnchorLinkContext3.e.LIZ(mediaMultiAnchorLinkContext3, kPropertyArr[3])).LIZLLL(this.k);
        }
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager2 = this.g;
        if (mediaMultiLinkAudienceWindowManager2 != null) {
            mediaMultiLinkAudienceWindowManager2.LJIJJLI();
        }
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager3 = this.g;
        if (mediaMultiLinkAudienceWindowManager3 != null) {
            if (!TextUtils.isEmpty(this.h)) {
                MediaMultiLinkAudienceWindowManager.LJIJI(mediaMultiLinkAudienceWindowManager3, this.h, true, false, 4);
            }
            this.i = new MediaInteractCommentWidget(new ALambdaS874S0100000_43(mediaMultiLinkAudienceWindowManager3, 92));
            enableSubWidgetManager();
            this.subWidgetManager.load(this.i);
        }
        C17JI c17ji = this.e;
        if (c17ji != null && (onlineUserList = c17ji.getOnlineUserList()) != null && onlineUserList.isEmpty()) {
            MediaMultiEnterRoomTracer.LJ = System.currentTimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("linkListCall source=");
            sb3.append(MediaMultiEnterRoomTracer.LIZ);
            ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb3));
            C17JI c17ji2 = this.e;
            if (c17ji2 != null) {
                c17ji2.LIZJ(2, "multi_anchor_link_widget_create");
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("linkListSkip source=");
            sb4.append(MediaMultiEnterRoomTracer.LIZ);
            ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb4));
            MediaMultiEnterRoomTracer.LJ = jCurrentTimeMillis;
            MediaMultiEnterRoomTracer.LJFF = jCurrentTimeMillis;
            MediaMultiEnterRoomTracer.LIZ();
        }
        this.j = System.currentTimeMillis();
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_update_sticker_visible", Boolean.FALSE);
        }
        MediaMultiEnterRoomTracer.LIZLLL = System.currentTimeMillis();
        MediaMultiEnterRoomTracer.LIZ();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("multiLinkCreated source=");
        sb5.append(MediaMultiEnterRoomTracer.LIZ);
        ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb5));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.17JU] */
    public MediaMultiLinkAudienceWidget(InterfaceC21054317Ko interfaceC21054317Ko) {
        InterfaceC21056917Lo interfaceC21056917LoRh;
        if (interfaceC21054317Ko != null) {
            interfaceC21056917LoRh = interfaceC21054317Ko.rh();
        } else {
            interfaceC21056917LoRh = null;
        }
        this.b = interfaceC21056917LoRh instanceof C17JW ? (C17JW) interfaceC21056917LoRh : null;
        this.c = new CompositeDisposable();
        this.f = 1;
        this.h = "";
        this.l = new C21051717Jo() { // from class: X.17JU
            @Override // X.C21051717Jo, X.C17JX
            public final void LIZJ(int i, List<? extends AnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                if (!list.isEmpty()) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                    int size = copyOnWriteArrayList.size();
                    MediaMultiLinkAudienceWidget mediaMultiLinkAudienceWidget = this.a;
                    if (size > mediaMultiLinkAudienceWidget.f) {
                        mediaMultiLinkAudienceWidget.f = copyOnWriteArrayList.size();
                    }
                }
            }
        };
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1797384049 && key.equals("data_pk_renderview_width") && (mediaMultiLinkAudienceWindowManager = this.g) != null) {
                mediaMultiLinkAudienceWindowManager.onSeiUpdated(mediaMultiLinkAudienceWindowManager.s);
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        C21047417Hx c21047417Hx;
        int i;
        super.onConfigurationChanged(configuration);
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager = this.g;
        if (mediaMultiLinkAudienceWindowManager != null) {
            if (configuration != null) {
                i = configuration.orientation;
            } else {
                i = -1;
            }
            mediaMultiLinkAudienceWindowManager.q = i;
            boolean zIsPortrait = mediaMultiLinkAudienceWindowManager.isPortrait();
            mediaMultiLinkAudienceWindowManager.v = zIsPortrait;
            C21047417Hx c21047417Hx2 = mediaMultiLinkAudienceWindowManager.y;
            if (c21047417Hx2 != null) {
                c21047417Hx2.LIZIZ(zIsPortrait);
            }
        }
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager2 = this.g;
        if (mediaMultiLinkAudienceWindowManager2 != null && (c21047417Hx = mediaMultiLinkAudienceWindowManager2.y) != null) {
            C21047717Ia c21047717IaLIZ = c21047417Hx.LIZ();
            c21047417Hx.LJ = c21047717IaLIZ;
            C17I0 c17i0 = c21047417Hx.LJFF;
            if (c17i0 != null) {
                c17i0.LJI(c21047717IaLIZ);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C17JI c17ji;
        String userIdStr;
        if (iMessage != null && (iMessage instanceof LinkerMessage)) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            if (linkerMessage.mType == 7 && (c17ji = this.e) != null) {
                LinkerLeaveContent linkerLeaveContent = linkerMessage.mLeave;
                if (linkerLeaveContent != null) {
                    userIdStr = linkerLeaveContent.getUserIdStr();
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
                        LinkerLeaveContent linkerLeaveContent2 = c17jj.LIZIZ;
                        if (linkerLeaveContent2 != null && linkerLeaveContent2.leaveSource == LinkerLeaveContent.LeaveSource.AnchorLeaveSourceOrganizerKickOut.ordinal()) {
                            return;
                        }
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5e0, user.getNickName()));
                    }
                }
            }
        }
    }

    @Override // X.C17L9
    public final void pL(String reqSrc, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiAudienceLinkWidget call finishInernal reqSrc=");
        sb.append(reqSrc);
        sb.append(", clearAfterSuccess=");
        sb.append(z);
        ALogger.w("MediaLinkTracer", StringBuilderCache.release(sb));
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null) {
            c17jgLIZ.x(256);
        }
    }

    @Override // X.C17L9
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
        MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager = this.g;
        if (mediaMultiLinkAudienceWindowManager != null) {
            Iterator<MediaMultiAnchorWindowV2> it = mediaMultiLinkAudienceWindowManager.i.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                MediaMultiAnchorWindowV2 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                if (TextUtils.equals(mediaMultiAnchorWindowV2.getInteractId(), str)) {
                    mediaMultiAnchorWindowV2.LJIILIIL(mediaMultiLinkAudienceWindowManager.i.size(), z);
                }
            }
        }
    }
}
