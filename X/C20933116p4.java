package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20933116p4 implements InterfaceC21048517Ii {
    public final InterfaceC20923716nY LIZ;
    public final Map<InterfaceC2400371IrA, InterfaceC20991816yX> LIZIZ;

    @Override // X.InterfaceC21048517Ii
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIIL() {
        this.LIZ.LJIIL();
    }

    @Override // X.InterfaceC21048517Ii
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    public final void LJIILLIIL() {
        this.LIZ.LJJLIIIJLLLLLLLZ();
    }

    public final String LJIIZILJ() {
        return this.LIZ.LLJJIJI();
    }

    public final String LJIJ() {
        return this.LIZ.LLIFFJFJJ();
    }

    public final String LJIJI() {
        return this.LIZ.LLJJJJ();
    }

    @Override // X.InterfaceC21048517Ii
    public final InterfaceC20972916vU LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // X.InterfaceC21048517Ii
    public final boolean LJJIII() {
        return this.LIZ.LJJIII();
    }

    public final boolean LJJIIJ() {
        return this.LIZ.LJJLL();
    }

    public final void LJJIIJZLJL() {
        this.LIZ.LJJLIIIJLJLI();
    }

    @Override // X.InterfaceC21048517Ii
    public final boolean isEngineOn() {
        return this.LIZ.isEngineOn();
    }

    @Override // X.InterfaceC21048517Ii
    public final void onPause() {
        this.LIZ.onPause();
    }

    @Override // X.InterfaceC21048517Ii
    public final void onResume() {
        this.LIZ.onResume();
    }

    @Override // X.InterfaceC21048517Ii
    public final C20951116ry LJJIFFI() {
        return new C20951116ry(this.LIZ.LJJIFFI());
    }

    @Override // X.InterfaceC21048517Ii
    public final LiveCore getLiveCore() {
        Object obj;
        C20993716yq liveCore = this.LIZ.getLiveCore();
        if (liveCore != null) {
            obj = liveCore.LIZIZ;
        } else {
            obj = null;
        }
        return (LiveCore) obj;
    }

    @Override // X.InterfaceC21048517Ii
    public final List<C641940Ozt> LJJ() {
        List<C20993716yq> listLJJ = this.LIZ.LJJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10));
        Iterator<T> it = listLJJ.iterator();
        while (it.hasNext()) {
            Object obj = ((C20993716yq) it.next()).LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livelinksdk.Client.ForwardRoomInfo");
            arrayList.add(obj);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJII(boolean z) {
        this.LIZ.LJII(z);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIIIIZZ(long j) {
        this.LIZ.LLJJJIL(j, "");
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJJI(boolean z) {
        this.LIZ.LLIIJI(z, "");
    }

    @Override // X.InterfaceC21048517Ii
    public final Integer LIZ(Map rtcInfoMap) {
        Intrinsics.checkNotNullParameter(rtcInfoMap, "rtcInfoMap");
        return this.LIZ.LLILLIZIL(rtcInfoMap, "multiLinkRtcStartSuccess", "");
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJFF(C17IU streamMixer) {
        Intrinsics.checkNotNullParameter(streamMixer, "streamMixer");
        this.LIZ.LJJJIL(new C20993716yq(streamMixer));
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJI(String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ.LJZL(reqSrc, false);
    }

    public final void LJJIIZ(String waterMarkId) {
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        this.LIZ.LJJLIIIJL(waterMarkId);
    }

    @Override // X.InterfaceC21048517Ii
    public final void sendSdkControlMsg(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.sendSdkControlMsg(message);
    }

    public C20933116p4(InterfaceC20923716nY real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
        this.LIZIZ = new HashMap();
    }

    @Override // X.InterfaceC21048517Ii
    public final void LIZIZ(InterfaceC2400371IrA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC20991816yX interfaceC20991816yX = (InterfaceC20991816yX) ((HashMap) this.LIZIZ).remove(listener);
        if (interfaceC20991816yX != null) {
            this.LIZ.LJLILLLLZI(interfaceC20991816yX);
        }
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIIJ(Config.InteractMode interactMode) {
        Intrinsics.checkNotNullParameter(interactMode, "interactMode");
        this.LIZ.LLJJ(new C20993716yq(interactMode), 17, 19);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJ(final InterfaceC2400371IrA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((HashMap) this.LIZIZ).containsKey(listener)) {
            return;
        }
        InterfaceC20991816yX interfaceC20991816yX = new InterfaceC20991816yX(listener) { // from class: X.1Ir9
            public final InterfaceC2400371IrA a;

            @Override // X.InterfaceC20991816yX
            public final void LLZIL() {
            }

            @Override // X.InterfaceC20991816yX
            public final void LLZILL(String str) {
            }

            @Override // X.InterfaceC20991816yX
            public final void LJFF() {
                this.a.LJFF();
            }

            @Override // X.InterfaceC20991816yX
            public final void LJIILLIIL(long j) {
                this.a.LJIILLIIL(j);
            }

            @Override // X.InterfaceC20991816yX
            public final void onFirstRemoteAudioFrame(String str) {
                this.a.onFirstRemoteAudioFrame(str);
            }

            {
                Intrinsics.checkNotNullParameter(listener, "real");
                this.a = listener;
            }

            @Override // X.InterfaceC20991816yX
            public final void onUserJoined(String interactId) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                this.a.onUserJoined(interactId);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJII(long j, Exception exc) {
                this.a.LJII(j, exc);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJJI(long j, Exception exc) {
                this.a.LJJI(j, exc);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJJIL(String str, long j) {
                this.a.LJJIL(str, j);
            }

            @Override // X.InterfaceC20991816yX
            public final void LLI(int i, int i2) {
                this.a.LLI(i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void onPushStreamQuality(long j, long j2) {
                this.a.onPushStreamQuality(j, j2);
            }

            @Override // X.InterfaceC20991816yX
            public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
                this.a.onUserBinaryMessageReceived(str, byteBuffer);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJIIIIZZ(String interactId, Boolean bool) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                this.a.LJIIIIZZ(interactId, bool);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJJ(String interactId, Boolean bool) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                this.a.LJJ(interactId, bool);
            }

            @Override // X.InterfaceC20991816yX
            public final void LLIIIILZ(String str, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.a.LLIIIILZ(str, message);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
                this.a.LJIIJJI(strArr, zArr, iArr);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJJIZ(String str, int i, int i2) {
                this.a.LJJIZ(str, i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJIJI(String str, TextureView textureView, int i, int i2) {
                this.a.LJIJI(str, textureView, i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
                this.a.LJIJJ(str, surfaceView, i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJJIFFI(String str, TextureView textureView, int i, int i2) {
                this.a.LJJIFFI(str, textureView, i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
                this.a.LJJIIZ(str, surfaceView, i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void LLLZL(int i, int i2, String str, Object obj) {
                this.a.LLLZL(i, i2, str, obj);
            }

            @Override // X.InterfaceC20991816yX
            public final void LLLZLL(String str, C20993716yq c20993716yq, int i, int i2) {
                Object obj;
                InterfaceC2400371IrA interfaceC2400371IrA = this.a;
                if (c20993716yq != null) {
                    obj = c20993716yq.LIZIZ;
                } else {
                    obj = null;
                }
                interfaceC2400371IrA.LJZ(str, (ILayerControl.ILayer) obj, i, i2);
            }

            @Override // X.InterfaceC20991816yX
            public final void LLLZZIL(String str, C20993716yq c20993716yq, int i, int i2) {
                Object obj;
                InterfaceC2400371IrA interfaceC2400371IrA = this.a;
                if (c20993716yq != null) {
                    obj = c20993716yq.LIZIZ;
                } else {
                    obj = null;
                }
                interfaceC2400371IrA.LJJJ(str, (ILayerControl.ILayer) obj, i, i2);
            }
        };
        this.LIZ.LLIZ(interfaceC20991816yX);
        ((HashMap) this.LIZIZ).put(listener, interfaceC20991816yX);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIJJ(String str, String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ.LJIJJ(str, src);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIJJLI(String str, String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ.LJIJJLI(str, src);
    }

    @Override // X.InterfaceC21048517Ii
    public final void setRemoteAudioPlaybackVolume(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LJLJI(uid, i, "");
    }

    @Override // X.InterfaceC21048517Ii
    public final Integer LIZJ(String reqFrom, Map rtcInfoMap) {
        Intrinsics.checkNotNullParameter(rtcInfoMap, "rtcInfoMap");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        return this.LIZ.LJJJ(rtcInfoMap, reqFrom, "");
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIIJJI(String interactId, String reason) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LLJJIJIL(interactId, true, reason);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIIIZ(String interactId, boolean z, String reason) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LJIIIZ(interactId, z, reason);
    }

    public final void LJIILL(String waterMarkId, Client.RTCWaterMarkRegion region, long j) {
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        Intrinsics.checkNotNullParameter(region, "region");
        this.LIZ.LJJLJLI(waterMarkId, new C20993716yq(region), j);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIL(String str, String src, int i, int i2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ.LJIL(str, src, i, i2, map);
    }

    @Override // X.InterfaceC21048517Ii
    public final void LJIILJJIL(InterfaceC316240CLb interfaceC316240CLb, final InterfaceC20933516p8 configInvocation, String rtcExtInfo, int i, C20933216p5 params) {
        C20993716yq c20993716yq;
        Intrinsics.checkNotNullParameter(configInvocation, "configInvocation");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC20923716nY interfaceC20923716nY = this.LIZ;
        if (interfaceC316240CLb != null) {
            c20993716yq = new C20993716yq(interfaceC316240CLb);
        } else {
            c20993716yq = null;
        }
        interfaceC20923716nY.LLJJIII(c20993716yq, new InterfaceC20948916rc(configInvocation) { // from class: X.16p7
            public final InterfaceC20933516p8 a;

            {
                Intrinsics.checkNotNullParameter(configInvocation, "real");
                this.a = configInvocation;
            }

            @Override // X.InterfaceC20948916rc
            public final void LIZ(C20993716yq c20993716yq2) {
                this.a.LJL((C641020OyP) c20993716yq2.LIZIZ);
            }
        }, rtcExtInfo, i, new C20933316p6(params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL));
    }
}
