package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.hunter.component.live.HunterLiveContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.multilink.LivePreviewMultiLinkLoader;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZT3, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZT3 implements C0Q80, C0Q92, InterfaceC909040Zed {
    public final FrameLayout a;
    public final String b;
    public LivePreviewMultiLinkLoader c;
    public final FrameLayout d;
    public InterfaceC904320ZSx e;
    public InterfaceC311710C3q f;
    public boolean g;
    public MessageHub h;
    public Room i;
    public InterfaceC909370ZfA j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2666m;
    public String n;
    public final Lazy o;
    public final C0ZOM p;
    public final C670650QCe q;

    @Override // X.C0Q80
    public final int LJJLIIIJLJLI() {
        return 9;
    }

    @Override // X.C0Q80
    public final int S6() {
        return 9;
    }

    @Override // X.C0Q80
    public final String Kc() {
        return this.n;
    }

    @Override // X.C0Q80
    public final boolean X8() {
        return this.f2666m;
    }

    @Override // X.C0Q80
    public final FrameLayout getContainerView() {
        return this.d;
    }

    @Override // X.C0Q80
    public final MessageHub getMessageHub() {
        return this.q;
    }

    @Override // X.C0Q80
    public final InterfaceC311710C3q z5() {
        return this.f;
    }

    @Override // X.InterfaceC909040Zed
    public final InterfaceC904320ZSx z6() {
        return this.e;
    }

    @Override // X.C0Q80
    public final int getDesiredTopSpaceHeight() {
        return C14HE.LJIIJJI();
    }

    @Override // X.C0Q80
    public final String getEnterFromMerge() {
        String str = this.k;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean LIZ() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    @Override // X.C0Q80
    public final InterfaceC669630Q8g LJJIIJZLJL() {
        InterfaceC909370ZfA interfaceC909370ZfA = this.j;
        if (interfaceC909370ZfA != null) {
            return interfaceC909370ZfA.LJJIIJZLJL();
        }
        return null;
    }

    @Override // X.C0Q80
    public final Context getContext() {
        Context context = this.d.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.C0Q80
    public final String getEnterMethod() {
        String str = this.l;
        if (str != null && str.length() != 0) {
            return this.l;
        }
        return "live_cell";
    }

    @Override // X.C0Q80
    public final ILivePlayerClient getLivePlayerClient() {
        InterfaceC909370ZfA interfaceC909370ZfA = this.j;
        if (interfaceC909370ZfA != null) {
            return interfaceC909370ZfA.getLivePlayClient();
        }
        return null;
    }

    @Override // X.C0Q80
    public final LivePlayerView getLivePlayerView() {
        InterfaceC909370ZfA interfaceC909370ZfA = this.j;
        if (interfaceC909370ZfA != null) {
            return interfaceC909370ZfA.getPlayerView();
        }
        return null;
    }

    @Override // X.C0Q80
    public final IRoom getRoom() {
        Room room = this.i;
        if (room == null) {
            return new Room();
        }
        return room;
    }

    @Override // X.C0Q80
    public final void z8() {
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LIZLLL();
        }
    }

    public final void LIZIZ() {
        if (!LIZ()) {
            return;
        }
        this.g = false;
        InterfaceC904320ZSx interfaceC904320ZSx = this.e;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJI();
        }
        MessageHub messageHub = this.h;
        if (messageHub != null) {
            messageHub.removeWRDSListener(PreviewSyncDataType.KTV_DRESS_SYNC_DATA, this.p);
        }
        MessageHub messageHub2 = this.h;
        if (messageHub2 != null) {
            messageHub2.removeWRDSListener(PreviewSyncDataType.KTV_STREAM_SING_SYNC_DATA, this.p);
        }
        this.d.setVisibility(8);
    }

    @Override // X.InterfaceC909040Zed
    public final void O3() {
        String str = this.b;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call unloadMultiLinkCommonWidget: multiLinkCommonWidget = ");
        sb.append(this.e);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.e;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJI();
        }
        this.e = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        UIUtils.setViewVisibility(this.d, 8);
    }

    @Override // X.InterfaceC909040Zed
    public final void u4() {
        InterfaceC904320ZSx livePreviewMultiLinkCommonWidget;
        String str = this.b;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call loadMultiLinkCommonWidget: multiLinkCommonWidget = ");
        sb.append(this.e);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        if (this.e != null) {
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            livePreviewMultiLinkCommonWidget = liveService.getLivePreviewMultiLinkCommonWidget();
        } else {
            livePreviewMultiLinkCommonWidget = null;
        }
        this.e = livePreviewMultiLinkCommonWidget;
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF = livePreviewMultiLinkCommonWidget;
        }
        if (livePreviewMultiLinkCommonWidget != null) {
            ((LivePreviewMultiLinkCommonWidget) livePreviewMultiLinkCommonWidget).LJIILJJIL(this, this, false, 0L);
        }
        if (this.g) {
            InterfaceC904320ZSx interfaceC904320ZSx = this.e;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
            }
        } else {
            InterfaceC904320ZSx interfaceC904320ZSx2 = this.e;
            if (interfaceC904320ZSx2 != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx2).LJIJI();
            }
        }
        UIUtils.setViewVisibility(this.a, 0);
        UIUtils.setViewVisibility(this.d, 0);
    }

    @Override // X.InterfaceC909040Zed
    public final void K(String str) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (str != null && (interfaceC311710C3q = this.f) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJI(str);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
        InterfaceC311710C3q interfaceC311710C3q;
        if (videoStateSeiData != null && (interfaceC311710C3q = this.f) != null) {
            ((C670050Q9w) interfaceC311710C3q).LJFF(videoStateSeiData);
        }
    }

    @Override // X.InterfaceC909040Zed
    public final void c5(ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJII(parseSeiData);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0QCe] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ZOM] */
    public C0ZT3(HunterLiveContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.b = "HunterLivePreviewMultiLinkWidget";
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        this.d = frameLayout;
        this.n = "";
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(587));
        this.p = new OnWRDSDataUpdateListener() { // from class: X.0ZOM
            public OnRoomDataSyncListener a;

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final OnRoomDataSyncListener getDataSyncListener() {
                return this.a;
            }

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
                this.a = onRoomDataSyncListener;
            }

            @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
            public final void LIZLLL(Object obj, String syncKey) {
                InterfaceC669510Q7u interfaceC669510Q7u;
                Intrinsics.checkNotNullParameter(syncKey, "syncKey");
                C0ZT3 c0zt3 = this.b;
                String str = c0zt3.b;
                int iHashCode = c0zt3.hashCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWRDSDataUpdate, syncKey: ");
                sb.append(syncKey);
                c0zt3.a8(iHashCode, str, StringBuilderCache.release(sb), false);
                InterfaceC904320ZSx interfaceC904320ZSx = this.b.e;
                if (interfaceC904320ZSx != null && (interfaceC669510Q7u = ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).s) != null) {
                    interfaceC669510Q7u.LJLIIL(obj, syncKey);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        container.addView(frameLayout);
        UIUtils.setViewVisibility(frameLayout, 8);
        this.q = new MessageHub() { // from class: X.0QCe
            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addMessageListener(int i, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.addMessageListener(i, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeMessageListener(int i, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.removeMessageListener(i, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final <T extends IMessage> T LJ(String messageMethod, String str) {
                Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    return (T) messageHub.LJ(messageMethod, str);
                }
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addMessageListener(String method, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.addMessageListener(method, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeMessageListener(String method, OnMessageListener listener) {
                Intrinsics.checkNotNullParameter(method, "method");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.removeMessageListener(method, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.removeWRDSListener(type, listener);
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.MessageHub
            public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
                MessageHub messageHub = this.a.h;
                if (messageHub != null) {
                    messageHub.addWRDSListener(type, listener, z);
                }
            }
        };
    }

    @Override // X.InterfaceC909040Zed
    public final void ba(int i, int i2, ParseSeiData parseSeiData) {
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        String str = this.b;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateUILayout: targetUILayout = ");
        sb.append(i);
        sb.append(", fromUILayout = ");
        sb.append(i2);
        sb.append(", parseSeiData = ");
        sb.append(parseSeiData);
        a8(iHashCode, str, StringBuilderCache.release(sb), true);
        InterfaceC904320ZSx interfaceC904320ZSx = this.e;
        if (interfaceC904320ZSx != null) {
            ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJJIFFI(i, i2, parseSeiData);
        }
        InterfaceC311710C3q interfaceC311710C3q = this.f;
        if (interfaceC311710C3q != null) {
            ((C670050Q9w) interfaceC311710C3q).LJ(getRoom());
        }
        InterfaceC311710C3q interfaceC311710C3q2 = this.f;
        if (interfaceC311710C3q2 != null) {
            ((C670050Q9w) interfaceC311710C3q2).LJII(parseSeiData);
        }
    }

    @Override // X.C0Q80
    public final void a8(int i, String subTag, String content, boolean z) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append('#');
            sb.append(i);
            sb.append(", ");
            sb.append(content);
            ALogger.e("LPSMultiLink", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(subTag);
        sb2.append('#');
        sb2.append(i);
        sb2.append(", ");
        sb2.append(content);
        ALogger.i("LPSMultiLink", StringBuilderCache.release(sb2));
    }
}
