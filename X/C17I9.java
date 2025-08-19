package X;

import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.model.AnchorJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkLeaveResult;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17I9, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17I9<T extends ILinkUserInfo> extends AbstractC316530CMe implements InterfaceC2400371IrA, InterfaceC21047117Hu, InterfaceC20933516p8 {
    public Room a;
    public C17II b;
    public InterfaceC21048517Ii c;
    public boolean d;
    public boolean e;
    public C17IA f;
    public final C20991116yQ g;

    @Override // X.InterfaceC21047117Hu
    public void E(C20908016l1 leaveParams, Throwable th) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
    }

    public abstract C17J9 Ig();

    @Override // X.InterfaceC2400371IrA
    public void LJFF() {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC2400371IrA
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJIILLIIL(long j) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJIJI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJJ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIFFI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIL(String str, long j) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIZ(String str, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LLI(int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LLIIIILZ(String str, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC21047117Hu
    public final void LLZZLLIL(C20931516oo finishParams, Throwable th) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    public abstract void Lg(String str, C17IF c17if);

    @Override // X.InterfaceC21047117Hu
    public void d(C20931516oo finishParams) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    @Override // X.InterfaceC2400371IrA
    public final void onFirstRemoteAudioFrame(String str) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void onPushStreamQuality(long j, long j2) {
    }

    @Override // X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2400371IrA
    public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
    }

    public C17I9() {
        C17I8.LIZ.getClass();
        this.g = C17I5.LIZ();
    }

    public final Room getRoom() {
        Room room = this.a;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        if (this.d) {
            InterfaceC21048517Ii interfaceC21048517Ii = this.c;
            if (interfaceC21048517Ii != null && interfaceC21048517Ii.isEngineOn()) {
                interfaceC21048517Ii.onResume();
            }
            C17J9 c17j9Ig = Ig();
            if (c17j9Ig != null) {
                c17j9Ig.onEnterForeground();
            }
        }
    }

    @Override // X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        C20991116yQ c20991116yQ;
        super.onDestroy();
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LIZIZ(this);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this.f);
        }
        if (this.d && (c20991116yQ = this.g) != null) {
            int scene = getScene();
            InterfaceC20957416sz interfaceC20957416sz = (InterfaceC20957416sz) ((HashMap) c20991116yQ.LIZLLL).remove(this);
            if (interfaceC20957416sz != null) {
                c20991116yQ.LIZIZ.Xd1(scene, interfaceC20957416sz);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.17IA, androidx.lifecycle.Observer] */
    @Override // X.AbstractC316530CMe, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C20933116p4 c20933116p4LJLJLJ;
        C17II c17ii;
        long j;
        AbstractC20956016sl abstractC20956016sl;
        super.onCreate();
        Object obj = this.dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Room room = (Room) obj;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.a = room;
        Object obj2 = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        this.d = zBooleanValue;
        if (zBooleanValue) {
            C20991116yQ c20991116yQ = this.g;
            if (c20991116yQ != null) {
                this.b = new C17IE(c20991116yQ.LIZIZ.em0());
            }
            C0CPA.LIZ.getClass();
            C0CPA c0cpaLIZ = C0CPB.LIZ();
            if (c0cpaLIZ != null) {
                c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ();
            } else {
                c20933116p4LJLJLJ = null;
            }
            this.c = c20933116p4LJLJLJ;
            C20991116yQ c20991116yQ2 = this.g;
            if (c20991116yQ2 != null) {
                int scene = getScene();
                InterfaceC20957416sz interfaceC20957416sz = new InterfaceC20957416sz(this) { // from class: X.17Ht
                    public final InterfaceC21047117Hu a;

                    {
                        Intrinsics.checkNotNullParameter(this, "real");
                        this.a = this;
                    }

                    @Override // X.InterfaceC20957416sz
                    public final void d(C20931516oo finishParams) {
                        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
                        this.a.d(finishParams);
                    }

                    @Override // X.InterfaceC20957416sz
                    public final void E(C20908016l1 leaveParams, Throwable th) {
                        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
                        this.a.E(leaveParams, th);
                    }

                    @Override // X.InterfaceC20957416sz
                    public final void LLZZLLIL(C20931516oo finishParams, Throwable th) {
                        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
                        this.a.LLZZLLIL(finishParams, th);
                    }

                    @Override // X.InterfaceC20957416sz
                    public final void o(C14P7 joinChannelParams, Throwable th) {
                        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
                        this.a.o(joinChannelParams, th);
                    }

                    /* JADX WARN: Type inference failed for: r0v5, types: [EXTRA extends com.bytedance.android.live.base.model.Extra, R extends com.bytedance.android.live.base.model.Extra] */
                    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.bytedance.tools.kcp.modelx.runtime.FlexModel, java.lang.Object] */
                    @Override // X.InterfaceC20957416sz
                    public final void F(C14P7 joinChannelParams, ExtraResponse<IAnchorJoinChannelResultBridge, Extra> response) {
                        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
                        Intrinsics.checkNotNullParameter(response, "response");
                        InterfaceC21047117Hu interfaceC21047117Hu = this.a;
                        C941030aUE<AnchorJoinChannelResult> c941030aUE = new C941030aUE<>();
                        ?? LIZ = C21045717Hg.LIZ(response.LIZJ);
                        Intrinsics.checkNotNull(LIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.AnchorJoinChannelResult");
                        c941030aUE.data = LIZ;
                        c941030aUE.extra = response.LIZLLL;
                        c941030aUE.logId = response.logId;
                        c941030aUE.traceId = response.LIZIZ;
                        c941030aUE.requestType = response.LIZ;
                        interfaceC21047117Hu.bg(joinChannelParams, c941030aUE);
                    }

                    /* JADX WARN: Type inference failed for: r0v4, types: [EXTRA extends com.bytedance.android.live.base.model.Extra, R extends com.bytedance.android.live.base.model.Extra] */
                    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.bytedance.tools.kcp.modelx.runtime.FlexModel, java.lang.Object] */
                    @Override // X.InterfaceC20957416sz
                    public final void G(C20908016l1 leaveParams, ExtraResponse<ILinkLeaveResultBridge, Extra> extraResponse) {
                        C941030aUE<LinkLeaveResult> c941030aUE;
                        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
                        InterfaceC21047117Hu interfaceC21047117Hu = this.a;
                        if (extraResponse != null) {
                            c941030aUE = new C941030aUE<>();
                            ?? LIZ = C21045717Hg.LIZ(extraResponse.LIZJ);
                            Intrinsics.checkNotNull(LIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.LinkLeaveResult");
                            c941030aUE.data = LIZ;
                            c941030aUE.extra = extraResponse.LIZLLL;
                            c941030aUE.logId = extraResponse.logId;
                            c941030aUE.traceId = extraResponse.LIZIZ;
                            c941030aUE.requestType = extraResponse.LIZ;
                        } else {
                            c941030aUE = null;
                        }
                        interfaceC21047117Hu.Of(leaveParams, c941030aUE);
                    }
                };
                c20991116yQ2.LIZIZ.hC(scene, interfaceC20957416sz);
                ((HashMap) c20991116yQ2.LIZLLL).put(this, interfaceC20957416sz);
            }
            final InterfaceC21048517Ii interfaceC21048517Ii = this.c;
            ?? r2 = new Observer<KVData>(interfaceC21048517Ii) { // from class: X.17IA
                public final InterfaceC21048517Ii a;

                {
                    this.a = interfaceC21048517Ii;
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj3) {
                    String key;
                    String str;
                    InterfaceC21048517Ii interfaceC21048517Ii2;
                    KVData kVData = (KVData) obj3;
                    if (kVData != null) {
                        key = kVData.getKey();
                    } else {
                        key = null;
                    }
                    if (Intrinsics.areEqual(key, "data_interact_anchor_param_change") && kVData != null && (str = (String) kVData.getData()) != null && (interfaceC21048517Ii2 = this.a) != null) {
                        interfaceC21048517Ii2.sendSdkControlMsg(str);
                    }
                }
            };
            this.f = r2;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != 0) {
                dataCenter.observeForever("data_interact_anchor_param_change", r2);
            }
            InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
            if (interfaceC21048517Ii2 != null && !interfaceC21048517Ii2.isEngineOn() && (c17ii = this.b) != null) {
                LiveData liveDataLIZ = C17IG.LIZ();
                if (liveDataLIZ != null && (abstractC20956016sl = (AbstractC20956016sl) liveDataLIZ.getValue()) != null) {
                    j = abstractC20956016sl.LIZ;
                } else {
                    j = 0;
                }
                c17ii.LIZ(new C14P7(getScene(), 0, 24, j));
            }
        }
        C17J9 c17j9Ig = Ig();
        if (c17j9Ig != null) {
            c17j9Ig.LIZIZ();
        }
    }

    public void Kg(final String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Lg("rtcEndSuccess", new C17IF(reqSrc) { // from class: X.17IB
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
                super("RTCEndSuccess");
                Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
                this.LIZIZ = reqSrc;
            }
        });
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJII(long j, Exception exc) {
        Jg(this, "rtc_start_error", false, 6);
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJJI(long j, Exception exc) {
        Jg(this, "rtc_error", false, 6);
    }

    @Override // X.InterfaceC21047117Hu
    public void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        Lg("onJoinFailed", new C17IF() { // from class: X.17IJ
        });
    }

    @Override // X.InterfaceC21047117Hu
    public void bg(C14P7 joinChannelParams, C941030aUE<AnchorJoinChannelResult> response) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        Intrinsics.checkNotNullParameter(response, "response");
        this.dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(7));
        InterfaceC21048517Ii interfaceC21048517Ii = this.c;
        if (interfaceC21048517Ii != null) {
            interfaceC21048517Ii.LJ(this);
        }
    }

    @Override // X.InterfaceC21047117Hu
    public void Of(C20908016l1 leaveParams, C941030aUE<LinkLeaveResult> c941030aUE) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        if (this.d) {
            InterfaceC21048517Ii interfaceC21048517Ii = this.c;
            if (interfaceC21048517Ii != null && interfaceC21048517Ii.isEngineOn()) {
                InterfaceC21048517Ii interfaceC21048517Ii2 = this.c;
                if (interfaceC21048517Ii2 != null) {
                    interfaceC21048517Ii2.LJI("leaveSuccess");
                }
                Kg(leaveParams.LIZJ);
                return;
            }
            Kg(leaveParams.LIZJ);
        }
    }

    public static void Jg(C17I9 c17i9, String reqSrc, boolean z, int i) {
        String isManager;
        long j;
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value;
        boolean z2 = z;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            isManager = "0";
        } else {
            isManager = null;
        }
        c17i9.getClass();
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(isManager, "isManager");
        c17i9.e = true;
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ = C17I5.LIZ();
        if (c20991116yQLIZ != null && (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
            j = value.LIZ;
        } else {
            j = 0;
        }
        C17II c17ii = c17i9.b;
        if (c17ii != null) {
            c17ii.LIZIZ(new C20908016l1(j, c17i9.getScene(), reqSrc, z2, isManager, C20926016nv.LIZ(reqSrc), 192));
        }
    }
}
