package X;

import Y.AConsumerS91S0100000_3;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdk.chatroom.game.player.RoomGamePlayerHelper;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget;
import com.bytedance.android.livesdk.message.model.PullStreamChangeMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.TEBundle;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.064N, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064N extends AbstractC1621006Gf<C1567305y8> implements InterfaceC1621406Gj<C1567305y8>, C06A3<C1567305y8> {
    @Override // X.InterfaceC1621406Gj
    public final Class<? extends Widget> LJII() {
        return null;
    }

    @Override // X.C06A3
    public final /* synthetic */ void LJIILIIL() {
    }

    @Override // X.InterfaceC1621406Gj
    public final void LJIILJJIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.AbstractC1621006Gf
    public final C06A3 LJJ() {
        return this;
    }

    @Override // X.AbstractC1621006Gf
    public final InterfaceC15944065z LJJI() {
        return this;
    }

    @Override // X.C06A3
    public final boolean LIZJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.InterfaceC1621406Gj
    public final boolean LJIIIIZZ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return false;
    }

    @Override // X.InterfaceC15944065z
    public final ElementType LJIIJJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return C15909064q.LJJLJLI;
    }

    @Override // X.InterfaceC1621406Gj
    public final Widget LJIIL(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(layerContext);
        if (interfaceC1540405tnLIZIZ != null && interfaceC1540405tnLIZIZ.LP0()) {
            return new PlayerCompositeWidget() { // from class: X.0626
                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
                public final void onDestroy() {
                    super.onDestroy();
                }

                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                public final void onCreate() {
                    super.onCreate();
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null) {
                        dataCenter.observeForever("cmd_widget_loaded", this);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                    onChanged((KVData) obj);
                }

                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
                public final void uh(C079R event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    super.uh(event);
                    C1543505uI.LIZ(this.dataCenter, "updateVideoDirection");
                }

                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
                public final boolean Kg(String messageType) {
                    Intrinsics.checkNotNullParameter(messageType, "messageType");
                    if (TextUtils.isEmpty(messageType)) {
                        return false;
                    }
                    return Intrinsics.areEqual("push", messageType);
                }

                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
                public final void onChanged(KVData kVData) {
                    String key;
                    super.onChanged(kVData);
                    InterfaceC1540405tn interfaceC1540405tn = this.a;
                    if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData) && AnonymousClass0632.LIZ.getValue().getEnable()) {
                        ((InterfaceC1419010mvA) Single.timer(3L, TimeUnit.SECONDS).observeOn(Schedulers.single()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 528), 313));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
                @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void Lg(java.lang.String r12, X.C062L r13) {
                    /*
                        Method dump skipped, instructions count: 415
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0626.Lg(java.lang.String, X.062L):void");
                }

                public static void vh(TEBundle tEBundle, JsonObject jsonObject, String str) {
                    if (jsonObject.has(str)) {
                        tEBundle.setInt(str, jsonObject.get(str).getAsInt());
                    }
                }
            };
        }
        return new PlayerCompositeWidget() { // from class: X.05xD
            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onDestroy() {
                super.onDestroy();
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.removeObserver(this);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onCreate() {
                super.onCreate();
                InterfaceC1540405tn interfaceC1540405tn = this.a;
                if (interfaceC1540405tn == null || interfaceC1540405tn.isAudiencePortrait()) {
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null) {
                        dataCenter.observe("cmd_current_sub_camera_state", this);
                    }
                    DataCenter dataCenter2 = this.dataCenter;
                    if (dataCenter2 != null) {
                        dataCenter2.observe("cmd_current_sub_camera_exit_online", this);
                    }
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((KVData) obj);
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
            public final void Ig(PullStreamChangeMessage message) {
                Room room;
                Intrinsics.checkNotNullParameter(message, "message");
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                    long roomId = room.getRoomId();
                    if (roomId <= 0) {
                        return;
                    }
                    RoomGamePlayerHelper.LIZ(roomId, message, this, this.dataCenter);
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
            public final boolean Kg(String messageType) {
                Intrinsics.checkNotNullParameter(messageType, "messageType");
                if (TextUtils.isEmpty(messageType)) {
                    return false;
                }
                return Intrinsics.areEqual("pull", messageType);
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
            public final void uh(C079R event) {
                InterfaceC1558805wl interfaceC1558805wl;
                final ViewGroup viewGroupSz;
                Intrinsics.checkNotNullParameter(event, "event");
                super.uh(event);
                if (this.c >= C1563605xX.LIZ && (interfaceC1558805wl = this.b) != null && (viewGroupSz = interfaceC1558805wl.Sz()) != null) {
                    TimonTransmit.android_view_View_post(viewGroupSz, new Runnable() { // from class: X.05xC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Rect rect = new Rect();
                            viewGroupSz.getGlobalVisibleRect(rect);
                            int i = rect.bottom - rect.top;
                            C1561605xD c1561605xD = this;
                            c1561605xD.dataCenter.lambda$put$1("data_abs_bottom_to_video_height", Integer.valueOf(i - c1561605xD.c));
                        }
                    });
                }
                C1543505uI.LIZIZ(this.dataCenter, "updateVideoDirection");
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: NumberFormatException -> 0x0071, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0071, blocks: (B:28:0x006c, B:23:0x005d, B:25:0x0061, B:27:0x0067), top: B:34:0x005d }] */
            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void Jg(java.lang.String r13) throws java.lang.NumberFormatException {
                /*
                    r12 = this;
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r12.dataCenter
                    if (r0 == 0) goto L5b
                    com.bytedance.android.livesdkapi.depend.model.live.Room r5 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
                L8:
                    X.05tn r0 = r12.a
                    if (r0 == 0) goto L59
                    boolean r2 = r0.Qj0()
                L10:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "handleStreamControlMessage controlMessage: "
                    r1.append(r0)
                    r7 = r13
                    r1.append(r7)
                    java.lang.String r0 = ", mRoom: "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", mIsViewValid: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "PlayerCompositeWidget"
                    com.bytedance.android.live.core.log.ALogger.d(r0, r1)
                    if (r2 == 0) goto L84
                    if (r5 == 0) goto L84
                    if (r7 == 0) goto L84
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L84
                    com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r6 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
                    if (r6 == 0) goto L84
                    long r10 = r5.getStreamId()
                    boolean r0 = r5.isCompoundScene()
                    if (r0 == 0) goto L7d
                    com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r5.getStreamUrl()
                    if (r0 == 0) goto L6c
                    goto L5d
                L59:
                    r2 = 0
                    goto L10
                L5b:
                    r5 = 0
                    goto L8
                L5d:
                    com.bytedance.android.livesdkapi.depend.model.live.StreamUrl$PlaySetting r0 = r0.play     // Catch: java.lang.NumberFormatException -> L71
                    if (r0 == 0) goto L6c
                    java.lang.String r0 = r0.getVertical()     // Catch: java.lang.NumberFormatException -> L71
                    if (r0 == 0) goto L6c
                    long r10 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L71
                    goto L7d
                L6c:
                    long r10 = r5.getStreamId()     // Catch: java.lang.NumberFormatException -> L71
                    goto L7d
                L71:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.li.ch.ui.fra1.w.pl.AudiencePlayerCompositeWidget"
                    java.lang.String r2 = "hstr1con10me"
                    java.lang.String r1 = "java/lang/NumberFormatException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L7d:
                    long r8 = r5.getId()
                    r6.handleControlMessage(r7, r8, r10)
                L84:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1561605xD.Jg(java.lang.String):void");
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
            public final void onChanged(KVData kVData) {
                String key;
                View viewBm0;
                SubStreamState subStreamState;
                View viewBm02;
                View viewAp;
                View viewBm03;
                View viewAp2;
                super.onChanged(kVData);
                InterfaceC1540405tn interfaceC1540405tn = this.a;
                if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
                    View viewAp3 = null;
                    Room room = null;
                    Room room2 = null;
                    if (kVData != null && (key = kVData.getKey()) != null) {
                        int iHashCode = key.hashCode();
                        if (iHashCode != -297648124) {
                            if (iHashCode == 795622401 && key.equals("cmd_current_sub_camera_state") && (subStreamState = (SubStreamState) kVData.getData()) != null) {
                                if (subStreamState instanceof SubStreamState.SubStreamShowing) {
                                    InterfaceC1558805wl interfaceC1558805wl = this.b;
                                    if (interfaceC1558805wl != null) {
                                        viewBm03 = interfaceC1558805wl.bm0();
                                    } else {
                                        viewBm03 = null;
                                    }
                                    UIUtils.setViewVisibility(viewBm03, 4);
                                    InterfaceC1558805wl interfaceC1558805wl2 = this.b;
                                    if (interfaceC1558805wl2 != null) {
                                        viewAp2 = interfaceC1558805wl2.ap();
                                    } else {
                                        viewAp2 = null;
                                    }
                                    UIUtils.setViewVisibility(viewAp2, 4);
                                    AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
                                    DataCenter dataCenter = this.dataCenter;
                                    if (dataCenter != null) {
                                        room = DataCenterExtensionsKt.room(dataCenter);
                                    }
                                    long streamId = subStreamState.getStreamId();
                                    audienceVideoResolutionManager.getClass();
                                    AudienceVideoResolutionManager.LJJIIZI(streamId, room);
                                    return;
                                }
                                if (!(subStreamState instanceof SubStreamState.SubStreamOut)) {
                                    return;
                                }
                                InterfaceC1558805wl interfaceC1558805wl3 = this.b;
                                if (interfaceC1558805wl3 != null) {
                                    viewBm02 = interfaceC1558805wl3.bm0();
                                } else {
                                    viewBm02 = null;
                                }
                                UIUtils.setViewVisibility(viewBm02, 0);
                                InterfaceC1558805wl interfaceC1558805wl4 = this.b;
                                if (interfaceC1558805wl4 != null) {
                                    viewAp = interfaceC1558805wl4.ap();
                                } else {
                                    viewAp = null;
                                }
                                UIUtils.setViewVisibility(viewAp, 0);
                                AudienceVideoResolutionManager audienceVideoResolutionManager2 = AudienceVideoResolutionManager.LIZ;
                                DataCenter dataCenter2 = this.dataCenter;
                                if (dataCenter2 != null) {
                                    room2 = DataCenterExtensionsKt.room(dataCenter2);
                                }
                                audienceVideoResolutionManager2.getClass();
                                AudienceVideoResolutionManager.LJJIIJZLJL(room2);
                                return;
                            }
                            return;
                        }
                        if (!key.equals("cmd_current_sub_camera_exit_online")) {
                            return;
                        }
                        InterfaceC1558805wl interfaceC1558805wl5 = this.b;
                        if (interfaceC1558805wl5 != null) {
                            viewBm0 = interfaceC1558805wl5.bm0();
                        } else {
                            viewBm0 = null;
                        }
                        UIUtils.setViewVisibility(viewBm0, 0);
                        InterfaceC1558805wl interfaceC1558805wl6 = this.b;
                        if (interfaceC1558805wl6 != null) {
                            viewAp3 = interfaceC1558805wl6.ap();
                        }
                        UIUtils.setViewVisibility(viewAp3, 0);
                    }
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.player.PlayerCompositeWidget
            public final void Lg(String controlMessage, C062L controlParams) {
                Intrinsics.checkNotNullParameter(controlMessage, "controlMessage");
                Intrinsics.checkNotNullParameter(controlParams, "controlParams");
                super.Lg(controlMessage, controlParams);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleStreamControlMessage type: ");
                sb.append(controlParams.LIZ);
                sb.append(", mIsAnchor: false");
                ALogger.d("PlayerCompositeWidget", StringBuilderCache.release(sb));
                String str = controlParams.LIZ;
                if (str == null || !Intrinsics.areEqual("pull", str)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleStreamControlMessage type is error: ");
                    sb2.append(str);
                    ALogger.e("PlayerCompositeWidget", StringBuilderCache.release(sb2));
                }
            }
        };
    }
}
