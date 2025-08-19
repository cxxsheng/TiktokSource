package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C0AZG;
import X.C0CB2;
import X.C0CC3;
import X.C0CF1;
import X.C0PQL;
import X.C0PVZ;
import X.C0PWP;
import X.C12M5;
import X.C1637570sbg;
import X.C269920AbD;
import X.C270760AcZ;
import X.C310600Bzj;
import X.C313670CBe;
import X.C314320CDr;
import X.C648820PQf;
import X.C648840PQh;
import X.C648850PQi;
import X.C648950PQs;
import X.C662830PsU;
import X.C936650aNA;
import X.C945080aal;
import X.HandlerC648830PQg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC304590Bq2;
import X.InterfaceC648860PQj;
import X.InterfaceC649360PSh;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.JoinRealTimeChorusResponse;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RealTimeChorusInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.RealTimeChorusUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS47S1300000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class RealTimeChorusViewModel extends ViewModel implements Observer<KVData> {
    public static final /* synthetic */ int E = 0;
    public final HandlerC648830PQg A;
    public final C648840PQh B;
    public String C;
    public MusicPanel D;
    public boolean a;
    public boolean b;
    public final CompositeDisposable c;
    public final NextLiveData<String> d;
    public String e;
    public final NextLiveData<Boolean> f;
    public final NextLiveData<String> g;
    public int h;
    public C648820PQf i;
    public C648820PQf j;
    public final NextLiveData<Boolean> k;
    public final NextLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<ArrayList<String>> f6796m;
    public final NextLiveData<Integer> n;
    public boolean o;
    public final NextLiveData<Integer> p;
    public final NextLiveData<Boolean> q;
    public boolean r;
    public RealTimeChorusUIInfo s;

    /* renamed from: t, reason: collision with root package name */
    public MusicPanel f6797t;
    public MusicPanel u;
    public boolean v;
    public boolean w;
    public long x;
    public boolean y;
    public final Lazy z;

    public final C648950PQs el1() {
        int i = C648950PQs.g;
        return C269920AbD.LIZ();
    }

    public final String Zk1() {
        return (String) this.z.getValue();
    }

    public final String dl1() {
        String value = this.d.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final int al1() {
        Integer value = this.n.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    public final int bl1() {
        Integer value = this.p.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    public final boolean jl1() {
        Boolean value = this.k.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final boolean ll1() {
        C0CF1.LLLIIIIL.getClass();
        C0CF1 c0cf1LIZ = C0CC3.LIZ();
        if ((c0cf1LIZ == null || !c0cf1LIZ.isEngineOn()) && !C270760AcZ.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    public final boolean kl1() {
        if (bl1() == 2) {
            Integer value = this.l.getValue();
            if (value == null || value.intValue() != 3) {
                Integer value2 = this.l.getValue();
                if (value2 != null && value2.intValue() == 4) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void hl1() {
        MusicPanel musicPanelCl1;
        boolean z;
        MusicPanel musicPanel;
        KtvMusic music;
        C648950PQs c648950PQsEl1 = el1();
        if (c648950PQsEl1 != null) {
            musicPanelCl1 = c648950PQsEl1.cl1();
        } else {
            musicPanelCl1 = null;
        }
        if (musicPanelCl1 != null && (musicPanel = this.j.LIZ) != null && (music = musicPanel.getMusic()) != null && KtvUtilsKt.LJIJJLI(music, musicPanelCl1.getMusic())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPreJoined ");
            sb.append(this.j.LIZIZ);
            C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            z = this.j.LIZIZ;
        } else {
            z = false;
        }
        if (z) {
            C0AZG.LIZ("RealTimeChorusViewModel", "handleLinkSuccessEvent isPreJoined so update role now");
            C648820PQf c648820PQf = new C648820PQf();
            c648820PQf.LIZ = musicPanelCl1;
            c648820PQf.LIZIZ = true;
            this.i = c648820PQf;
            C648820PQf c648820PQf2 = new C648820PQf();
            c648820PQf2.LIZ = musicPanelCl1;
            c648820PQf2.LIZIZ = false;
            this.j = c648820PQf2;
        }
        if (this.a) {
            rl1(1, "set link guest");
        }
        QmiHandler.removeMessages2(this.A, 1);
        sendEmptyMessageDelayed(1, 100L);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL2;
        IMessageManager value2;
        super.onCleared();
        this.c.dispose();
        C648850PQi.LJIIIZ();
        C310600Bzj.LIZ = false;
        C310600Bzj.LIZIZ = false;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epLJIIL2 = interfaceC1591810rPsLJ.LJIIL()) != null && (value2 = interfaceC1702406epLJIIL2.getValue()) != null) {
            value2.removeMessageListener(MessageType.REAL_TIME_CHORUS_MESSAGE.getIntType(), this.B);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ2 != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJ2.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getIntType(), this.B);
        }
    }

    public final void Yk1() throws JSONException {
        MusicPanel musicPanelLIZIZ;
        IRoom value;
        String multiStreamData;
        String multiStreamData2;
        IRoom value2;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value3;
        C0PVZ curState;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value3 = interfaceC1162704ZyOl1.getValue()) != null && (curState = value3.getCurState()) != null) {
            musicPanelLIZIZ = curState.LIZIZ();
        } else {
            musicPanelLIZIZ = null;
        }
        C648820PQf c648820PQf = new C648820PQf();
        c648820PQf.LIZ = musicPanelLIZIZ;
        c648820PQf.LIZIZ = false;
        this.i = c648820PQf;
        tl1(4, "leaveRealTimeChorus");
        C662830PsU c662830PsU = C662830PsU.a;
        ILivePlayerClient currentClient = c662830PsU.getCurrentClient();
        String str = "";
        if (currentClient != null) {
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
            if (room == null || (value2 = room.getValue()) == null || (multiStreamData2 = value2.getMultiStreamData()) == null) {
                multiStreamData2 = "";
            }
            currentClient.switchStreamData(multiStreamData2);
        }
        ILivePlayerClient currentClient2 = c662830PsU.getCurrentClient();
        if (currentClient2 != null) {
            currentClient2.setPlayerVolume(1.0f);
        }
        C314320CDr c314320CDr = InterfaceC648860PQj.LLLIIIL;
        c314320CDr.getClass();
        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
        if (interfaceC648860PQjLIZ != null) {
            interfaceC648860PQjLIZ.xb();
        }
        if (!C270760AcZ.LJIIIIZZ()) {
            c314320CDr.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ2 = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ2 != null) {
                interfaceC648860PQjLIZ2.LJJLIIIIJ("leaveRealTimeChorus");
            }
        }
        rl1(0, "leaveRealTimeChorus");
        InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null && (multiStreamData = value.getMultiStreamData()) != null) {
            str = multiStreamData;
        }
        C0PQL.LJII(str, "cdnSingerLeave");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int fl1() {
        /*
            r7 = this;
            boolean r0 = r7.ll1()
            r3 = 3
            if (r0 != 0) goto L29
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Integer> r0 = r7.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L17
            int r0 = r0.intValue()
            if (r0 == r3) goto L29
        L17:
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Integer> r0 = r7.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 4
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            if (r0 == r1) goto L29
        L28:
            return r1
        L29:
            X.0PQs r0 = r7.el1()
            r6 = 0
            if (r0 == 0) goto La5
            java.util.List r5 = r0.fl1()
        L34:
            r0 = 0
            if (r5 == 0) goto La2
            java.lang.Object r4 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJLIJ(r0, r5)
            com.bytedance.android.livesdk.message.model.MusicPanel r4 = (com.bytedance.android.livesdk.message.model.MusicPanel) r4
            if (r4 == 0) goto La3
            java.lang.String r2 = r4.getTopUserIdString()
        L43:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getUserChorusRole orderSongList : "
            r1.append(r0)
            if (r5 == 0) goto La0
            int r0 = r5.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L56:
            r1.append(r0)
            java.lang.String r0 = " topMusic : "
            r1.append(r0)
            if (r4 == 0) goto L6a
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            if (r0 == 0) goto L6a
            java.lang.String r6 = r0.LJIJJ()
        L6a:
            r1.append(r6)
            java.lang.String r0 = " topUserId "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " curUserId "
            r1.append(r0)
            java.lang.String r0 = r7.Zk1()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RealTimeChorusViewModel"
            X.C0AZG.LIZ(r0, r1)
            if (r4 != 0) goto La7
            kotlin.Lazy r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJJJJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La7
            return r3
        La0:
            r0 = r6
            goto L56
        La2:
            r4 = r6
        La3:
            r2 = r6
            goto L43
        La5:
            r5 = r6
            goto L34
        La7:
            java.lang.String r0 = r7.Zk1()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lcd
            boolean r0 = r7.ll1()
            if (r0 == 0) goto Lcd
            kotlin.Lazy r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJJJJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lcb
            boolean r0 = r7.ml1(r4)
            if (r0 == 0) goto Lcd
        Lcb:
            r3 = 1
        Lcc:
            return r3
        Lcd:
            boolean r0 = r7.ml1(r4)
            if (r0 != 0) goto Lf3
            boolean r0 = r7.jl1()
            if (r0 == 0) goto Lcc
            java.lang.String r1 = r7.Zk1()
            kotlin.Lazy r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJJJJJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lf3
            if (r4 == 0) goto Lcc
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto Lcc
        Lf3:
            boolean r0 = r7.jl1()
            r7.v = r0
            r3 = 2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel.fl1():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void il1() {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel.il1():void");
    }

    public final void sl1(String str) {
        if (!Intrinsics.areEqual(str, this.d.getValue()) && (!StringsKt__StringsKt.isBlank(str))) {
            this.d.getValue();
            this.d.setValue(str);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1093702240 && key.equals("data_online_changed_list")) {
            C0AZG.LIZ("RealTimeChorusViewModel", "DATA_ONLINE_CHANGED_LIST");
            QmiHandler.removeMessages2(this.A, 1);
            sendEmptyMessageDelayed(1, 100L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040 A[EDGE_INSN: B:35:0x0040->B:19:0x0040 BREAK  A[LOOP:0: B:11:0x0022->B:36:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String cl1(java.lang.String r5) {
        /*
            r4 = this;
            X.0CC2 r0 = X.C0PQW.LLLIIII
            r0.getClass()
            X.0PQW r0 = X.C0CC2.LIZ()
            r3 = 0
            if (r0 == 0) goto L4f
            X.0PQW r0 = X.C0CC2.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
        L16:
            if (r0 == 0) goto L4a
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L4a
            java.util.Iterator r2 = r0.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.getIdString()
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L22
            r3 = r1
        L40:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r3 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r3
            if (r3 == 0) goto L4a
            java.lang.String r0 = r3.getInteractId()
            if (r0 != 0) goto L4c
        L4a:
            java.lang.String r0 = ""
        L4c:
            return r0
        L4d:
            r0 = r3
            goto L39
        L4f:
            X.0CC3 r0 = X.C0CF1.LLLIIIIL
            r0.getClass()
            X.0CF1 r0 = X.C0CC3.LIZ()
            if (r0 == 0) goto L65
            X.0CF1 r0 = X.C0CC3.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            goto L16
        L65:
            X.0CDr r0 = X.InterfaceC648860PQj.LLLIIIL
            r0.getClass()
            X.0PQj r0 = X.C314320CDr.LIZ()
            if (r0 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel.cl1(java.lang.String):java.lang.String");
    }

    public final boolean ml1(MusicPanel musicPanel) {
        boolean zLJIJJLI;
        KtvMusic music;
        KtvMusic music2;
        MusicPanel musicPanel2 = this.i.LIZ;
        if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
            if (musicPanel != null) {
                music2 = musicPanel.getMusic();
            } else {
                music2 = null;
            }
            zLJIJJLI = KtvUtilsKt.LJIJJLI(music, music2);
        } else {
            zLJIJJLI = false;
        }
        Integer value = this.l.getValue();
        if ((value == null || value.intValue() != 1) && !((Boolean) KtvSettingHelper.LJJJJ.getValue()).booleanValue()) {
            return this.i.LIZIZ;
        }
        if (!zLJIJJLI) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLocalJoined ");
        sb.append(this.i.LIZIZ);
        C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
        return this.i.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(com.bytedance.android.livesdk.message.model.MusicPanel r10) {
        /*
            r9 = this;
            boolean r0 = r9.y
            if (r0 == 0) goto L1c
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r9.u
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L24
            com.bytedance.android.livesdk.message.model.KtvMusic r1 = r0.getMusic()
            if (r1 == 0) goto L24
            if (r10 == 0) goto L22
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r10.getMusic()
        L16:
            boolean r0 = r1.LJJIJIIJIL(r0)
            if (r0 != r4) goto L24
        L1c:
            if (r10 != 0) goto L21
            X.C648850PQi.LJIIIZ()
        L21:
            return
        L22:
            r0 = 0
            goto L16
        L24:
            r9.y = r5
            r9.u = r10
            X.C648850PQi.LJIIIZ()
            boolean r8 = r9.v
            long r6 = X.C648850PQi.LIZ
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 != 0) goto L1c
            long r0 = java.lang.System.currentTimeMillis()
            X.C648850PQi.LIZ = r0
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r6 = "1"
            java.lang.String r2 = "0"
            if (r8 == 0) goto L95
            r1 = r6
        L47:
            java.lang.String r0 = "is_auto_join"
            r3.put(r0, r1)
            X.C648850PQi.LIZ(r3)
            X.C648850PQi.LIZJ(r3)
            X.C648850PQi.LIZIZ(r3)
            boolean r0 = X.C648850PQi.LJII()
            if (r0 != 0) goto L5c
            r6 = r2
        L5c:
            java.lang.String r0 = "is_fixed_guest"
            r3.put(r0, r6)
            int r0 = X.C648850PQi.LIZJ
            java.lang.String r1 = X.C648850PQi.LJFF(r0)
            java.lang.String r0 = "order_limit"
            r3.put(r0, r1)
            int r0 = X.C648850PQi.LIZLLL
            java.lang.String r1 = X.C648850PQi.LJFF(r0)
            java.lang.String r0 = "join_limit"
            r3.put(r0, r1)
            java.lang.String r1 = X.C648850PQi.LJI()
            java.lang.String r0 = "stage_level"
            r3.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r5] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r1[r4] = r0
            java.lang.String r0 = "livesdk_chorus_join_success"
            r2.sendLog(r0, r3, r1)
            goto L1c
        L95:
            r1 = r2
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel.gl1(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    public final void rl1(int i, String source) {
        MusicPanel musicPanelLIZIZ;
        Object objValueOf;
        String strLJIJJ;
        KtvMusic music;
        KtvMusic music2;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        C0PVZ curState;
        Intrinsics.checkNotNullParameter(source, "source");
        Integer value2 = this.l.getValue();
        if (value2 == null || i != value2.intValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateChorusUserType ");
            sb.append(i);
            sb.append(' ');
            sb.append(source);
            C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            Long chorusID = null;
            if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (curState = value.getCurState()) != null) {
                musicPanelLIZIZ = curState.LIZIZ();
            } else {
                musicPanelLIZIZ = null;
            }
            int iBl1 = bl1();
            JSONObject jSONObject = new JSONObject();
            if (musicPanelLIZIZ != null && (music2 = musicPanelLIZIZ.getMusic()) != null) {
                objValueOf = Long.valueOf(music2.LJIILIIL());
            } else {
                objValueOf = "0";
            }
            jSONObject.put("music_id", objValueOf);
            if (musicPanelLIZIZ == null || (music = musicPanelLIZIZ.getMusic()) == null || (strLJIJJ = music.LJIJJ()) == null) {
                strLJIJJ = "";
            }
            jSONObject.put("music_name", strLJIJJ);
            jSONObject.put("is_visible", String.valueOf(true));
            jSONObject.put("cur_chorus_role", String.valueOf(iBl1));
            jSONObject.put("source", source);
            C0PQL.LJFF(jSONObject);
            MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = MultiTraceData$TraceBusiness.RTChorus;
            C936650aNA.LIZIZ(multiTraceData$TraceBusiness, MultiTraceData$TraceEvent.ChorusFlow, "SetUserVisibility", 0, null, jSONObject, 88);
            this.l.setValue(Integer.valueOf(i));
            RealTimeChorusUIInfo realTimeChorusUIInfo = this.s;
            if (realTimeChorusUIInfo != null) {
                chorusID = realTimeChorusUIInfo.getChorusID();
            }
            String chorusId = String.valueOf(chorusID);
            Intrinsics.checkNotNullParameter(chorusId, "chorusId");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("chorusId", chorusId);
            jSONObject2.put("source", source);
            C0PQL.LJFF(jSONObject2);
            C936650aNA.LIZIZ(multiTraceData$TraceBusiness, MultiTraceData$TraceEvent.ChorusInfoUpdate, "UpdateUserType", 0, null, jSONObject2, 88);
        }
    }

    public final void tl1(int i, String source) {
        int iIntValue;
        Long chorusID;
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        Integer value = this.p.getValue();
        if (value == null || i != value.intValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRole ");
            sb.append(i);
            sb.append(' ');
            sb.append(source);
            C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            Integer value2 = this.p.getValue();
            if (value2 != null) {
                iIntValue = value2.intValue();
            } else {
                iIntValue = 0;
            }
            this.h = iIntValue;
            this.p.setValue(Integer.valueOf(i));
            RealTimeChorusUIInfo realTimeChorusUIInfo = this.s;
            MusicPanel musicPanelCl1 = null;
            if (realTimeChorusUIInfo != null) {
                chorusID = realTimeChorusUIInfo.getChorusID();
            } else {
                chorusID = null;
            }
            String chorusId = String.valueOf(chorusID);
            String leaderSingerId = dl1();
            String leaderSingerInteractId = cl1(dl1());
            boolean zLl1 = ll1();
            String value3 = this.g.getValue();
            String rtcEncodeConfig = KtvSettingHelper.LJJ();
            Intrinsics.checkNotNullParameter(chorusId, "chorusId");
            Intrinsics.checkNotNullParameter(leaderSingerId, "leaderSingerId");
            Intrinsics.checkNotNullParameter(leaderSingerInteractId, "leaderSingerInteractId");
            Intrinsics.checkNotNullParameter(rtcEncodeConfig, "rtcEncodeConfig");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("chorusId", chorusId);
            jSONObject.put("lead_singer_uid", leaderSingerId);
            jSONObject.put("lead_singer_interactId", leaderSingerInteractId);
            if (zLl1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_engine_on", str);
            jSONObject.put("sub_rtc_token", value3);
            jSONObject.put("rtc_encode_config", rtcEncodeConfig);
            jSONObject.put("source", source);
            C0PQL.LJFF(jSONObject);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusInfoUpdate, "updateRole", 0, null, jSONObject, 88);
            if (i == 4) {
                C648950PQs c648950PQsEl1 = el1();
                if (c648950PQsEl1 != null) {
                    musicPanelCl1 = c648950PQsEl1.cl1();
                }
                C648820PQf c648820PQf = new C648820PQf();
                c648820PQf.LIZ = musicPanelCl1;
                c648820PQf.LIZIZ = false;
                this.i = c648820PQf;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d8 A[PHI: r3
      0x00d8: PHI (r3v10 X.0PZH) = (r3v1 X.0PZH), (r3v13 X.0PZH) binds: [B:14:0x00d6, B:5:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PQh, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RealTimeChorusViewModel(android.content.Context r9, com.bytedance.ies.sdk.widgets.DataCenter r10) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public final void ql1(String str, boolean z, boolean z2) {
        if (!z2 || !Intrinsics.areEqual(this.k.getValue(), Boolean.valueOf(z))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAssignLead ");
            sb.append(z);
            sb.append(" ;; source ");
            sb.append(str);
            C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            this.k.setValue(Boolean.valueOf(z));
        }
    }

    public final void pl1(Function1 function1, int i, long j) throws JSONException {
        MusicPanel musicPanelLIZIZ;
        Integer value;
        KtvMusic music;
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager;
        String multiStreamData;
        IRoom value2;
        String multiStreamData2;
        String multiStreamData3;
        IRoom value3;
        IRoom value4;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value5;
        C0PVZ curState;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null && (value5 = interfaceC1162704ZyOl1.getValue()) != null && (curState = value5.getCurState()) != null) {
            musicPanelLIZIZ = curState.LIZIZ();
        } else {
            musicPanelLIZIZ = null;
        }
        C648820PQf c648820PQf = new C648820PQf();
        c648820PQf.LIZ = musicPanelLIZIZ;
        c648820PQf.LIZIZ = false;
        this.i = c648820PQf;
        C648820PQf c648820PQf2 = new C648820PQf();
        c648820PQf2.LIZ = musicPanelLIZIZ;
        c648820PQf2.LIZIZ = false;
        this.j = c648820PQf2;
        Integer value6 = this.l.getValue();
        if ((value6 != null && value6.intValue() == 3) || ((value = this.l.getValue()) != null && value.intValue() == 4)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" isCDNViceSinger switchStream ");
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
            String str = "";
            if (room == null || (value4 = room.getValue()) == null || (multiStreamData = value4.getMultiStreamData()) == null) {
                multiStreamData = "";
            }
            sb.append(multiStreamData);
            C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            tl1(4, "leaveRealTimeChorus");
            C314320CDr c314320CDr = InterfaceC648860PQj.LLLIIIL;
            c314320CDr.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
                if (room2 == null || (value3 = room2.getValue()) == null || (multiStreamData3 = value3.getMultiStreamData()) == null) {
                    multiStreamData3 = "";
                }
                interfaceC648860PQjLIZ.We(multiStreamData3);
            }
            ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
            if (currentClient != null) {
                currentClient.setPlayerVolume(1.0f);
            }
            InterfaceC1162204Zt<IRoom> room3 = C313670CBe.LJ().getRoom();
            if (room3 != null && (value2 = room3.getValue()) != null && (multiStreamData2 = value2.getMultiStreamData()) != null) {
                str = multiStreamData2;
            }
            C0PQL.LJII(str, "leaveChorus");
            if (!C270760AcZ.LJIIIIZZ()) {
                c314320CDr.getClass();
                InterfaceC648860PQj interfaceC648860PQjLIZ2 = C314320CDr.LIZ();
                if (interfaceC648860PQjLIZ2 != null) {
                    interfaceC648860PQjLIZ2.LJJLIIIIJ("leaveRealTimeChorus");
                }
            }
        } else {
            tl1(3, "leaveRealTimeChorus");
        }
        Integer value7 = this.l.getValue();
        if (value7 != null && value7.intValue() == 2) {
            C0AZG.LIZ("RealTimeChorusViewModel", " need silenceCloseLink");
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ3 = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ3 != null) {
                interfaceC648860PQjLIZ3.T5("leaveRealTimeChorus");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("leaveType", String.valueOf(i));
            jSONObject.put("chorusId", String.valueOf(j));
            C0PQL.LJFF(jSONObject);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusFlow, "SilenceLeave", 0, null, jSONObject, 88);
        }
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        rl1(0, "leaveRealTimeChorus");
        if (jl1() && (i == 1 || i == 2)) {
            ql1("leaveRealTimeChorus", false, true);
        }
        if (this.a) {
            rl1(1, "leaveRealTimeChorus");
            this.f.setValue(Boolean.TRUE);
            if (this.b) {
                InterfaceC648860PQj.LLLIIIL.getClass();
                InterfaceC648860PQj interfaceC648860PQjLIZ4 = C314320CDr.LIZ();
                if (interfaceC648860PQjLIZ4 != null && (interfaceC304590Bq2MuteManager = interfaceC648860PQjLIZ4.muteManager()) != null) {
                    interfaceC304590Bq2MuteManager.LJ("reset last silence", new C0CB2() { // from class: X.0PQl
                        @Override // X.C0CB2
                        public final void onError(Throwable th) {
                        }

                        @Override // X.C0CB2
                        public final void onSuccess() {
                            ToastUtil.centerToast(R.string.__res_0x7f119e4a);
                        }
                    });
                }
                this.b = false;
            }
        } else {
            rl1(0, "leaveRealTimeChorus");
        }
        this.o = false;
        MusicPanel musicPanel = this.f6797t;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && music.LJJIJ(Zk1())) {
            MusicPanel musicPanel2 = this.f6797t;
            Intrinsics.checkNotNull(musicPanel2);
            nl1(musicPanel2, AFLambdaS369S0000000_15.get$arr$(250), AFLambdaS369S0000000_15.get$arr$(251), "isOrderedBy curUserId so auto join");
        }
    }

    public final void nl1(MusicPanel panel, Function1<Object, Unit> successCallback, Function1<? super Throwable, Unit> failCallback, String source) {
        Integer value;
        Integer value2;
        long id;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value3;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.w || (((value = this.p.getValue()) != null && value.intValue() == 1) || ((value2 = this.p.getValue()) != null && value2.intValue() == 2 && !kl1()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("joinRealTimeChorus ");
            sb.append(this.p.getValue());
            sb.append("  isCDNViceSinger ");
            sb.append(kl1());
            C0AZG.LIZ("RealTimeChorusViewModel", StringBuilderCache.release(sb));
            successCallback.invoke("");
            return;
        }
        C0AZG.LIZ("RealTimeChorusViewModel", "joinRealTimeChorus -----------");
        this.v = false;
        this.w = true;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        long chorusID = 0;
        if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value3 = room.getValue()) != null) {
            id = value3.getId();
        } else {
            id = 0;
        }
        RealTimeChorusInfo realTimeChorusInfo = panel.getRealTimeChorusInfo();
        if (realTimeChorusInfo != null) {
            chorusID = realTimeChorusInfo.getChorusID();
        }
        Observable<C12M5<JoinRealTimeChorusResponse>> observableJoinChorus = ((RealTimeChorusApi) LiveClient.get().getService(RealTimeChorusApi.class)).joinChorus(id, chorusID, panel.getMusic().LJIILIIL());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableJoinChorus.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS47S1300000_15((Function1) successCallback, (Function1<Object, Unit>) this, (RealTimeChorusViewModel) panel, (MusicPanel) source, (String) 1), 301), new AConsumerS102S0100000_15((Function1) new ALambdaS47S1300000_15(this, (RealTimeChorusViewModel) failCallback, (Function1<? super Throwable, Unit>) panel, (MusicPanel) source, (String) 2), 301)), this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ol1(double r19, final int r21, final long r22, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusViewModel.ol1(double, int, long, kotlin.jvm.functions.Function1):void");
    }
}
