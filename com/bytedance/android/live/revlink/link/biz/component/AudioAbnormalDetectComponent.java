package com.bytedance.android.live.revlink.link.biz.component;

import X.C0P77;
import X.C0P7O;
import X.C0P7P;
import X.C0P7Q;
import X.C0P8M;
import X.C0P8P;
import X.C1486800ogV;
import X.C17AR;
import X.C20924616nh;
import X.C20974716vm;
import X.C20993716yq;
import X.C21000516zw;
import X.C21198317qk;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20871816fB;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import X.InterfaceC20972716vS;
import X.InterfaceC20989816yD;
import X.InterfaceC20994616yz;
import X.InterfaceC406280Fpf;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class AudioAbnormalDetectComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20923716nY c;
    public final String d;
    public final CompositeDisposable e;
    public Disposable f;
    public Disposable g;
    public final IRoom h;
    public C0P7O i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC20989816yD f6133m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC20972716vS f6134t;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public final C20924616nh LIZ() {
        InterfaceC20901616jz context = getContext();
        if (context != null) {
            return context.A();
        }
        return null;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20994616yz interfaceC20994616yzLJJJLL;
        InterfaceC20989816yD interfaceC20989816yD = this.f6133m;
        if (interfaceC20989816yD != null && (interfaceC20994616yzLJJJLL = interfaceC20989816yD.LJJJLL()) != null) {
            interfaceC20994616yzLJJJLL.LJLLL();
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.e.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC20989816yD interfaceC20989816yD;
        InterfaceC20994616yz interfaceC20994616yzLJJJLL;
        InterfaceC20994616yz interfaceC20994616yzLJJJLL2;
        InterfaceC20994616yz interfaceC20994616yzLJJJLL3;
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7O.class), null);
        if (!(objLIZJ instanceof C0P7O)) {
            objLIZJ = null;
        }
        this.i = (C0P7O) objLIZJ;
        C20993716yq liveCore = this.c.getLiveCore();
        if (liveCore != null) {
            Object obj = liveCore.LIZ;
            if (obj instanceof InterfaceC406280Fpf) {
                if (!(obj instanceof InterfaceC20989816yD)) {
                    obj = null;
                }
                interfaceC20989816yD = (InterfaceC20989816yD) obj;
            } else {
                Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class), liveCore.LIZIZ);
                if (!(objLJ instanceof InterfaceC20989816yD)) {
                    objLJ = null;
                }
                interfaceC20989816yD = (InterfaceC20989816yD) objLJ;
            }
        } else {
            interfaceC20989816yD = null;
        }
        this.f6133m = interfaceC20989816yD;
        DisposableKt.bind(C17AR.LJII(this.a.y().vK(), new AudioAbnormalDetectComponent$attach$1(this)), this.e);
        C0P7O c0p7o = this.i;
        if (c0p7o != null) {
            c0p7o.LJJJJLL(this.f6134t.getDiagnosisLoopCallbackTime());
        }
        C0P7O c0p7o2 = this.i;
        if (c0p7o2 != null) {
            c0p7o2.LLJL(this.f6134t.getDiagnosisDuration());
        }
        C0P7O c0p7o3 = this.i;
        if (c0p7o3 != null) {
            C0P7P.LLLIILIL.getClass();
            c0p7o3.LLILLJJLI(C0P7Q.LIZIZ);
        }
        C0P7O c0p7o4 = this.i;
        if (c0p7o4 != null) {
            InterfaceC20989816yD interfaceC20989816yD2 = this.f6133m;
            if (interfaceC20989816yD2 != null && (interfaceC20994616yzLJJJLL3 = interfaceC20989816yD2.LJJJLL()) != null) {
                interfaceC20994616yzLJJJLL3.LLJJIJIIJIL(c0p7o4);
            }
            String str = this.d;
            StringBuilder sb = new StringBuilder("startAudioKitDiagnosis adm = ");
            InterfaceC20989816yD interfaceC20989816yD3 = this.f6133m;
            if (interfaceC20989816yD3 != null) {
                interfaceC20994616yzLJJJLL2 = interfaceC20989816yD3.LJJJLL();
            } else {
                interfaceC20994616yzLJJJLL2 = null;
            }
            sb.append(interfaceC20994616yzLJJJLL2);
            C21223317um.LIZJ(4, str, sb.toString(), null);
            C20924616nh c20924616nhLIZ = LIZ();
            if (c20924616nhLIZ != null) {
                c20924616nhLIZ.LJIIJJI("live_revlink_start_audiokit_diagnosis", null);
            }
        }
        InterfaceC20989816yD interfaceC20989816yD4 = this.f6133m;
        if (interfaceC20989816yD4 != null && (interfaceC20994616yzLJJJLL = interfaceC20989816yD4.LJJJLL()) != null) {
            interfaceC20994616yzLJJJLL.LJJJJ(new C0P77() { // from class: X.16yy
                /* JADX WARN: Removed duplicated region for block: B:66:0x00ec A[PHI: r5
                  0x00ec: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:64:0x00e9, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0P77
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void LIZIZ(X.InterfaceC643850P7c r22) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 477
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20994516yy.LIZIZ(X.0P7c):void");
                }
            });
        }
    }

    public static void LIZLLL(C0P8P c0p8p) {
        C0P8P.LLLILZ.getClass();
        if (Intrinsics.areEqual(c0p8p, C0P8M.LIZJ)) {
            C21198317qk.LIZIZ("当前麦克风异常，请调整或更换", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LIZLLL)) {
            C21198317qk.LIZIZ("当前设备录音异常，请尝试调整设备或重新开播", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJ)) {
            C21198317qk.LIZIZ("当前设备播放异常，请尝试调整设备或重新开播", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJFF)) {
            C21198317qk.LIZIZ("麦克风无权限，请至手机设置内授权", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJI)) {
            C21198317qk.LIZIZ("麦克风被其他APP占用，请检查并关闭", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJIIIIZZ)) {
            C21198317qk.LIZIZ("播放音量偏低，请调大手机播放音量", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJIIIZ)) {
            C21198317qk.LIZIZ("当前设备收音音量低，请调整或更换", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJIIJ)) {
            C21198317qk.LIZIZ("扬声器音量大，请佩戴耳机或调小音量", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJIIJJI)) {
            C21198317qk.LIZIZ("伴奏音量大，请调整背景音乐音量", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJIIL)) {
            C21198317qk.LIZIZ("检测到声音异常，请重新开播/PK", 0);
            return;
        }
        if (Intrinsics.areEqual(c0p8p, C0P8M.LJIILIIL)) {
            C21198317qk.LIZIZ("录制音量过小，请在右上角音量组件调整音量", 0);
            return;
        }
        if (!Intrinsics.areEqual(c0p8p, C0P8M.LJIILJJIL) && !Intrinsics.areEqual(c0p8p, C0P8M.LJIILL)) {
            return;
        }
        if (((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().getBatteryLevel() <= 20) {
            C21198317qk.LIZIZ("手机电量低，请充电", 0);
        } else {
            C21198317qk.LIZIZ("手机卡顿，请清理手机内存", 0);
        }
    }

    public AudioAbnormalDetectComponent(C20974716vm context, InterfaceC1487320ohL roomService, PkBaseDataContext baseDataContext, InterfaceC20923716nY anchorRtcManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(baseDataContext, "baseDataContext");
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        this.a = context;
        this.b = roomService;
        this.c = anchorRtcManager;
        this.d = "AudioAbnormalDetectComponent";
        this.e = new CompositeDisposable();
        IRoomBase iRoomBaseSF0 = roomService.getRoomContext().sF0();
        Intrinsics.checkNotNull(iRoomBaseSF0, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        this.h = (IRoom) iRoomBaseSF0;
        this.f6134t = C21000516zw.LIZ.LJ();
    }

    public final void LIZJ(int i, int i2, int i3, boolean z, boolean z2, boolean z3) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_consumed", obj);
        jSONObject.put("diagnosis_reason", String.valueOf(i));
        jSONObject.put("diagnosis_level", String.valueOf(i2));
        jSONObject.put("type", String.valueOf(i3));
        jSONObject.put("is_active", z3 ? 1 : 0);
        if (z2) {
            jSONObject.put("last_show_diagnosis_reason", String.valueOf(this.n));
            jSONObject.put("last_show_diagnosis_level", String.valueOf(this.o));
            if (this.p != this.n) {
                str = "0";
            }
            jSONObject.put("is_last_reason_show", str);
        }
        C20924616nh c20924616nhLIZ = LIZ();
        if (c20924616nhLIZ != null) {
            c20924616nhLIZ.LJIIJJI("live_revlink_audio_diagnosis_result", jSONObject);
        }
    }
}
