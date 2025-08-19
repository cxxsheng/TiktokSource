package X;

import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.data.DataMessageSourceType;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CI8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CI8 extends C0CHT {
    public final InterfaceC315330CHo LIZIZ;
    public final List<C0CI3> LIZJ;
    public final List<C0CI3> LIZLLL;
    public int LJ;
    public final CompositeDisposable LJFF;
    public final C0CI9 LJI;

    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZIZ.LJJJZ(this.LJI);
    }

    @Override // X.C0CHM
    public final void detach() {
        this.LIZIZ.LJJIIJZLJL(this.LJI);
        this.LJFF.clear();
    }

    public final void LJ(boolean z) {
        if (z) {
            LIZLLL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0CI9] */
    public C0CI8(InterfaceC315330CHo rtcManagerForDataMerge) {
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        this.LIZIZ = rtcManagerForDataMerge;
        this.LIZJ = new CopyOnWriteArrayList();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJFF = new CompositeDisposable();
        this.LJI = new C315300CHl() { // from class: X.0CI9
            @Override // X.C315300CHl, X.C0CLD
            public final void LIZ(int i) {
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJ(String str) {
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJI(int i) {
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIIZ(int i) {
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIJJI(int i) {
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIL() {
                C0CI8 c0ci8 = this.LIZ;
                if (!((CopyOnWriteArrayList) c0ci8.LIZJ).isEmpty()) {
                    C307660Buz.LIZ("RemoteRtcHandler", "clear", false);
                    ((CopyOnWriteArrayList) c0ci8.LIZJ).clear();
                    c0ci8.LIZLLL();
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIILIIL(int i) {
                C0CI8 c0ci8 = this.LIZ;
                if (c0ci8.LJ == i) {
                    return;
                }
                c0ci8.LJ = i;
                Iterator it = ((CopyOnWriteArrayList) c0ci8.LIZJ).iterator();
                while (it.hasNext()) {
                    C0CI3 c0ci3 = (C0CI3) it.next();
                    C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, false, c0ci8.LJ, 63);
                    ((CopyOnWriteArrayList) c0ci8.LIZJ).remove(c0ci3);
                    ((CopyOnWriteArrayList) c0ci8.LIZJ).add(c0ci3LIZ);
                }
                this.LIZ.LJ(true);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJII(String interactId) {
                boolean z;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onRemoteUserJoined, interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RemoteRtcHandler", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZJ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0CI3) next).LIZ, interactId)) {
                        if (next != null) {
                            z = false;
                        }
                    }
                }
                z = true;
                ((CopyOnWriteArrayList) this.LIZ.LIZJ).add(new C0CI3(interactId, true, true, this.LIZ.LJ));
                this.LIZ.LJ(z);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIJ(String interactId) {
                boolean z;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onRemoteUserLeaved, interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RemoteRtcHandler", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZJ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0CI3) next).LIZ, interactId)) {
                        if (next != null) {
                            ((CopyOnWriteArrayList) this.LIZ.LIZJ).remove(next);
                            z = true;
                        }
                    }
                }
                z = false;
                this.LIZ.LJ(z);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
            @Override // X.C315300CHl, X.C0CLD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFirstRemoteVideoFrame(java.lang.String r11) {
                /*
                    r10 = this;
                    java.lang.String r0 = "interactId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "call onFirstRemoteVideoFrame, interactId: "
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "RemoteRtcHandler"
                    r5 = 0
                    X.C307660Buz.LIZ(r0, r1, r5)
                    X.0CI8 r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    java.util.Iterator r1 = r0.iterator()
                L25:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L65
                    java.lang.Object r3 = r1.next()
                    r0 = r3
                    X.0CI3 r0 = (X.C0CI3) r0
                    java.lang.String r0 = r0.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
                    if (r0 == 0) goto L25
                L3a:
                    X.0CI3 r3 = (X.C0CI3) r3
                    if (r3 == 0) goto L63
                    X.0CI8 r2 = r10.LIZ
                    boolean r0 = r3.LIZJ
                    if (r0 == 0) goto L63
                    r4 = 0
                    r9 = 123(0x7b, float:1.72E-43)
                    r6 = r5
                    r7 = r5
                    r8 = r5
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L5d:
                    X.0CI8 r0 = r10.LIZ
                    r0.LJ(r1)
                    return
                L63:
                    r1 = 0
                    goto L5d
                L65:
                    r3 = 0
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CI9.onFirstRemoteVideoFrame(java.lang.String):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
            @Override // X.C315300CHl, X.C0CLD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(android.view.View r11, java.lang.String r12) {
                /*
                    r10 = this;
                    java.lang.String r0 = "interactId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "surfaceView"
                    r4 = r11
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "call onFirstRemoteVideoFrame, interactId: "
                    r1.append(r0)
                    r1.append(r12)
                    java.lang.String r0 = ", view: "
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "RemoteRtcHandler"
                    r5 = 0
                    X.C307660Buz.LIZ(r0, r1, r5)
                    X.0CI8 r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    java.util.Iterator r1 = r0.iterator()
                L33:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L72
                    java.lang.Object r3 = r1.next()
                    r0 = r3
                    X.0CI3 r0 = (X.C0CI3) r0
                    java.lang.String r0 = r0.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r12)
                    if (r0 == 0) goto L33
                L48:
                    X.0CI3 r3 = (X.C0CI3) r3
                    if (r3 == 0) goto L70
                    X.0CI8 r2 = r10.LIZ
                    android.view.View r0 = r3.LIZIZ
                    if (r0 == r4) goto L70
                    r9 = 125(0x7d, float:1.75E-43)
                    r6 = r5
                    r7 = r5
                    r8 = r5
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L6a:
                    X.0CI8 r0 = r10.LIZ
                    r0.LJ(r1)
                    return
                L70:
                    r1 = 0
                    goto L6a
                L72:
                    r3 = 0
                    goto L48
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CI9.LIZIZ(android.view.View, java.lang.String):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
            @Override // X.C315300CHl, X.C0CLD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(java.lang.String r11, boolean r12) {
                /*
                    r10 = this;
                    java.lang.String r0 = "interactId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "call onRemoteAudioMute, interactId: "
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r0 = ", isMuteAudio: "
                    r1.append(r0)
                    r6 = r12
                    r1.append(r6)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "RemoteRtcHandler"
                    r5 = 0
                    X.C307660Buz.LIZ(r0, r1, r5)
                    X.0CI8 r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    java.util.Iterator r1 = r0.iterator()
                L2e:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L6d
                    java.lang.Object r3 = r1.next()
                    r0 = r3
                    X.0CI3 r0 = (X.C0CI3) r0
                    java.lang.String r0 = r0.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
                    if (r0 == 0) goto L2e
                L43:
                    X.0CI3 r3 = (X.C0CI3) r3
                    if (r3 == 0) goto L6b
                    X.0CI8 r2 = r10.LIZ
                    boolean r0 = r3.LIZLLL
                    if (r0 == r6) goto L6b
                    r4 = 0
                    r9 = 119(0x77, float:1.67E-43)
                    r7 = r5
                    r8 = r5
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L65:
                    X.0CI8 r0 = r10.LIZ
                    r0.LJ(r1)
                    return
                L6b:
                    r1 = 0
                    goto L65
                L6d:
                    r3 = 0
                    goto L43
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CI9.LJFF(java.lang.String, boolean):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
            @Override // X.C315300CHl, X.C0CLD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLLJ(java.lang.String r11, boolean r12) {
                /*
                    r10 = this;
                    java.lang.String r0 = "interactId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "call onRemoteVideoMute, interactId: "
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r0 = ", isMuteVideo: "
                    r1.append(r0)
                    r5 = r12
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "RemoteRtcHandler"
                    r6 = 0
                    X.C307660Buz.LIZ(r0, r1, r6)
                    X.0CI8 r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    java.util.Iterator r1 = r0.iterator()
                L2e:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L6d
                    java.lang.Object r3 = r1.next()
                    r0 = r3
                    X.0CI3 r0 = (X.C0CI3) r0
                    java.lang.String r0 = r0.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
                    if (r0 == 0) goto L2e
                L43:
                    X.0CI3 r3 = (X.C0CI3) r3
                    if (r3 == 0) goto L6b
                    X.0CI8 r2 = r10.LIZ
                    boolean r0 = r3.LIZJ
                    if (r0 == r5) goto L6b
                    r4 = 0
                    r9 = 123(0x7b, float:1.72E-43)
                    r7 = r6
                    r8 = r6
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.LIZJ
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L65:
                    X.0CI8 r0 = r10.LIZ
                    r0.LJ(r1)
                    return
                L6b:
                    r1 = 0
                    goto L65
                L6d:
                    r3 = 0
                    goto L43
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0CI9.LJLLJ(java.lang.String, boolean):void");
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void onTalkStateUpdated(String[] strArr, boolean[] zArr) {
                Object next;
                if (strArr.length == zArr.length) {
                    int length = strArr.length;
                    boolean z = false;
                    for (int i = 0; i < length; i++) {
                        String str = strArr[i];
                        boolean z2 = zArr[i];
                        Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZJ).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((C0CI3) next).LIZ, str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C0CI3 c0ci3 = (C0CI3) next;
                        if (c0ci3 != null) {
                            C0CI8 c0ci8 = this.LIZ;
                            if (c0ci3.LJ != z2) {
                                C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, z2, 0, 111);
                                ((CopyOnWriteArrayList) c0ci8.LIZJ).remove(c0ci3);
                                ((CopyOnWriteArrayList) c0ci8.LIZJ).add(c0ci3LIZ);
                                z = true;
                            }
                        }
                    }
                    this.LIZ.LJ(z);
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LIZJ(ByteBuffer byteBuffer, int i) {
                if (i == DataMessageSourceType.DATA_MESSAGE_SOURCE_TYPE_SYSTEM.value() && byteBuffer != null) {
                    C0CI8 c0ci8 = this.LIZ;
                    SimpleDateFormat simpleDateFormat = C212667184g.LIZ;
                    String strLIZ = C1GI2.LIZ(byteBuffer);
                    if (strLIZ != null) {
                        try {
                            if (strLIZ.length() != 0 && LiveSeiUtil.INSTANCE.isJSONType(strLIZ)) {
                                GsonUtil.LIZ.getClass();
                                C0CIA c0cia = (C0CIA) GsonUtil.LIZ(strLIZ, C0CIA.class);
                                String strLIZIZ = c0cia.LIZIZ();
                                if (strLIZIZ != null) {
                                    int iHashCode = strLIZIZ.hashCode();
                                    if (iHashCode != -860629884) {
                                        if (iHashCode != -341104496) {
                                            if (iHashCode == 772629099 && strLIZIZ.equals("VolumeInfos")) {
                                                List<C0CJ8> listLIZJ = c0cia.LIZJ();
                                                if (listLIZJ == null) {
                                                    listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                                                }
                                                c0ci8.LJI(listLIZJ);
                                                return;
                                            }
                                            return;
                                        }
                                        if (strLIZIZ.equals("StreamPublishStats")) {
                                            List<C0CJ7> listLIZ = c0cia.LIZ();
                                            if (listLIZ == null) {
                                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                                            }
                                            c0ci8.LJFF(listLIZ);
                                            return;
                                        }
                                        return;
                                    }
                                    strLIZIZ.equals("UserCaptureStats");
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.datamerge.ha.RemoteRtcHandler$rtcCallbackForDataMerge$1", "onPublicStreamSEIMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("link_room_fight", "onPublicStreamSEIMessageReceived error " + e);
                        }
                    }
                }
            }
        };
    }

    public final void LJI(List<C0CJ8> list) {
        boolean z;
        Object next;
        boolean z2 = false;
        for (C0CJ8 c0cj8 : list) {
            String strLIZIZ = c0cj8.LIZIZ();
            if (c0cj8.LIZ() >= 30) {
                z = true;
            } else {
                z = false;
            }
            Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0CI3) next).LIZ, strLIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0CI3 c0ci3 = (C0CI3) next;
            if (c0ci3 != null && c0ci3.LJ != z) {
                C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, z, 0, 111);
                ((CopyOnWriteArrayList) this.LIZLLL).remove(c0ci3);
                ((CopyOnWriteArrayList) this.LIZLLL).add(c0ci3LIZ);
                z2 = true;
            }
        }
        LJ(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.util.List<X.C0CJ7> r14) {
        /*
            r13 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r5 = r14.iterator()
            r10 = 0
            r3 = 0
        Lb:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r1 = r5.next()
            X.0CJ7 r1 = (X.C0CJ7) r1
            java.lang.String r4 = r1.LIZIZ()
            int r0 = r1.LIZJ()
            if (r0 != 0) goto L96
            r8 = 1
        L22:
            int r0 = r1.LIZ()
            if (r0 != 0) goto L94
            r9 = 1
        L29:
            java.util.List<X.0CI3> r0 = r13.LIZLLL
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L31:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r6 = r1.next()
            r0 = r6
            X.0CI3 r0 = (X.C0CI3) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L31
        L46:
            X.0CI3 r6 = (X.C0CI3) r6
            if (r6 != 0) goto L7a
            X.0CI3 r1 = new X.0CI3
            if (r4 != 0) goto L50
            java.lang.String r4 = ""
        L50:
            int r0 = r13.LJ
            r1.<init>(r4, r8, r9, r0)
            r2.add(r1)
        L58:
            r3 = 1
        L59:
            int r1 = r2.size()
            java.util.List<X.0CI3> r0 = r13.LIZLLL
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            int r0 = r0.size()
            if (r1 == r0) goto L68
            r3 = 1
        L68:
            java.util.List<X.0CI3> r0 = r13.LIZLLL
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.clear()
            java.util.List<X.0CI3> r0 = r13.LIZLLL
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.addAll(r2)
            r13.LJ(r3)
            goto Lb
        L7a:
            boolean r0 = r6.LIZJ
            if (r0 != r8) goto L86
            boolean r0 = r6.LIZLLL
            if (r0 != r9) goto L86
            r2.add(r6)
            goto L59
        L86:
            r7 = 0
            r12 = 115(0x73, float:1.61E-43)
            r11 = r10
            X.0CI3 r0 = X.C0CI3.LIZ(r6, r7, r8, r9, r10, r11, r12)
            r2.add(r0)
            goto L58
        L92:
            r6 = 0
            goto L46
        L94:
            r9 = 0
            goto L29
        L96:
            r8 = 0
            goto L22
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CI8.LJFF(java.util.List):void");
    }

    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        C0CI6 c0ci6LIZ2;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        Object objLIZJ = C311230C1u.LIZJ("is_public_stream_pulling");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRemoteLinkUserMergeData isPullingPublicStream ");
        sb.append(objLIZJ);
        ALogger.w("RemoteRtcHandler", StringBuilderCache.release(sb));
        boolean z = false;
        if (Intrinsics.areEqual(objLIZJ, Boolean.TRUE)) {
            List<C0CI3> list = this.LIZLLL;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap.put(((C0CI3) next).LIZ, next);
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
            C0CI6 c0ci6 = null;
            for (C0CI6 c0ci62 : oldMergeDataList) {
                C0CI3 c0ci3 = (C0CI3) linkedHashMap.get(c0ci62.LIZ.getInteractId());
                if (c0ci62.LIZJ(c0ci3)) {
                    c0ci6LIZ2 = c0ci62;
                } else {
                    c0ci6LIZ2 = C0CI6.LIZ(c0ci62, null, c0ci3, null, null, 13);
                    z = true;
                }
                IBaseUser user = c0ci6LIZ2.LIZ.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ()) && c0ci6LIZ2 != c0ci62) {
                    c0ci6 = c0ci6LIZ2;
                }
                arrayList.add(c0ci6LIZ2);
            }
            return new C315210CHc(z, arrayList, c0ci6);
        }
        List<C0CI3> list2 = this.LIZJ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
        Iterator it2 = ((CopyOnWriteArrayList) list2).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            linkedHashMap2.put(((C0CI3) next2).LIZ, next2);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci63 = null;
        for (C0CI6 c0ci64 : oldMergeDataList) {
            C0CI3 c0ci32 = (C0CI3) linkedHashMap2.get(c0ci64.LIZ.getInteractId());
            if (c0ci64.LIZJ(c0ci32)) {
                c0ci6LIZ = c0ci64;
            } else {
                c0ci6LIZ = C0CI6.LIZ(c0ci64, null, c0ci32, null, null, 13);
                z = true;
            }
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci64) {
                c0ci63 = c0ci6LIZ;
            }
            arrayList2.add(c0ci6LIZ);
        }
        return new C315210CHc(z, arrayList2, c0ci63);
    }
}
