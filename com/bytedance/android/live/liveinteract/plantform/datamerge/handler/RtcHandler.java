package com.bytedance.android.live.liveinteract.plantform.datamerge.handler;

import X.C0CHR;
import X.C0CI3;
import X.C0CI6;
import X.C307660Buz;
import X.C309360Bxj;
import X.C315210CHc;
import X.C315220CHd;
import X.C315280CHj;
import X.C315290CHk;
import X.C315300CHl;
import X.C315370CHs;
import X.C315380CHt;
import X.InterfaceC1162704Zy;
import X.InterfaceC315330CHo;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class RtcHandler extends C0CHR {
    public InterfaceC315330CHo b;
    public final List<C0CI3> c;
    public C315290CHk d;
    public C315220CHd e;
    public int f;
    public boolean g;
    public final CompositeDisposable h;
    public final C315280CHj i;

    @Override // X.C0CHV
    public final void detach() {
        this.b.LJJIIJZLJL(this.i);
        this.h.clear();
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        this.e = LIZ().LJIJI();
        this.b.LJJJZ(this.i);
        RxUtilKt.LIZIZ(LIZ().LJI().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 277), 123)), this.h);
    }

    public final void LJI(boolean z) {
        if (z) {
            LJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0CHj] */
    public RtcHandler(InterfaceC315330CHo rtcManagerForDataMerge) {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        this.b = rtcManagerForDataMerge;
        this.c = new CopyOnWriteArrayList();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.h = compositeDisposable;
        if (compositeDisposable.isDisposed()) {
            this.h = new CompositeDisposable();
        }
        C315380CHt.h.getClass();
        C315380CHt c315380CHtLIZ = C315370CHs.LIZ();
        if (c315380CHtLIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c315380CHtLIZ.b.LIZ(c315380CHtLIZ, C315380CHt.i[0])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 276), 123))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
        this.i = new C315300CHl() { // from class: X.0CHj
            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIL() {
                C307660Buz.LIZ("RtcListener", "call onLocalUserLeaved", true);
                C315220CHd c315220CHd = this.LIZ.e;
                if (c315220CHd == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentUserMergeData");
                    c315220CHd = null;
                }
                RtcHandler rtcHandler = this.LIZ;
                rtcHandler.getClass();
                C315290CHk c315290CHk = new C315290CHk("", 0, 0, 0, 0);
                rtcHandler.d = c315290CHk;
                Intrinsics.checkNotNull(c315290CHk);
                this.LIZ.LJFF(true, C315220CHd.LIZ(c315220CHd, 0, 0, c315290CHk, 7));
                RtcHandler rtcHandler2 = this.LIZ;
                if (true ^ ((CopyOnWriteArrayList) rtcHandler2.c).isEmpty()) {
                    C307660Buz.LIZ("RtcListener", "clear", false);
                    ((CopyOnWriteArrayList) rtcHandler2.c).clear();
                    rtcHandler2.LJ();
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJI(int i) {
                boolean z = true;
                C307660Buz.LIZ("RtcListener", "call onLocalUserAudioPublishStateChanged", true);
                C315220CHd c315220CHdLIZ = this.LIZ.e;
                if (c315220CHdLIZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentUserMergeData");
                    c315220CHdLIZ = null;
                }
                C315290CHk c315290CHk = this.LIZ.d;
                if (c315290CHk != null && c315290CHk.LJ != i) {
                    c315290CHk.LJ = i;
                    Intrinsics.checkNotNull(c315290CHk);
                    c315220CHdLIZ = C315220CHd.LIZ(c315220CHdLIZ, 0, 0, c315290CHk, 7);
                } else {
                    z = false;
                }
                this.LIZ.LJFF(z, c315220CHdLIZ);
                LJIILJJIL(z, c315220CHdLIZ);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIILIIL(int i) {
                RtcHandler rtcHandler = this.LIZ;
                if (rtcHandler.f == i) {
                    return;
                }
                rtcHandler.f = i;
                Iterator it = ((CopyOnWriteArrayList) rtcHandler.c).iterator();
                while (it.hasNext()) {
                    C0CI3 c0ci3 = (C0CI3) it.next();
                    C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, false, rtcHandler.f, 63);
                    ((CopyOnWriteArrayList) rtcHandler.c).remove(c0ci3);
                    ((CopyOnWriteArrayList) rtcHandler.c).add(c0ci3LIZ);
                }
                this.LIZ.LJI(true);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onLocalUserVideoCaptureStateChanged, status: ");
                sb.append(i);
                boolean z = true;
                C307660Buz.LIZ("RtcListener", StringBuilderCache.release(sb), true);
                C315220CHd c315220CHdLIZ = this.LIZ.e;
                if (c315220CHdLIZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentUserMergeData");
                    c315220CHdLIZ = null;
                }
                C315290CHk c315290CHk = this.LIZ.d;
                if (c315290CHk != null && c315290CHk.LIZIZ != i) {
                    c315290CHk.LIZIZ = i;
                    Intrinsics.checkNotNull(c315290CHk);
                    c315220CHdLIZ = C315220CHd.LIZ(c315220CHdLIZ, 0, 0, c315290CHk, 7);
                } else {
                    z = false;
                }
                this.LIZ.LJFF(z, c315220CHdLIZ);
                LJIILL(z, c315220CHdLIZ);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
            @Override // X.C315300CHl, X.C0CLD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(java.lang.String r12) {
                /*
                    r11 = this;
                    java.lang.String r1 = "RtcListener"
                    java.lang.String r0 = "call onLocalUserJoined"
                    r9 = 1
                    X.C307660Buz.LIZ(r1, r0, r9)
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r11.LIZ
                    X.0CHd r4 = r0.e
                    r3 = 0
                    java.lang.String r2 = "currentUserMergeData"
                    if (r4 != 0) goto L15
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r4 = r3
                L15:
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r1 = r11.LIZ
                    r7 = 0
                    r6 = r12
                    if (r6 == 0) goto L4d
                    X.0CHd r0 = r1.e
                    if (r0 != 0) goto L4b
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                L22:
                    X.0CHk r0 = r3.LIZLLL
                    java.lang.String r0 = r0.LIZ
                    boolean r0 = android.text.TextUtils.equals(r6, r0)
                    if (r0 != 0) goto L4d
                    X.0CHk r5 = new X.0CHk
                    r8 = r7
                    r10 = r9
                    r5.<init>(r6, r7, r8, r9, r10)
                    r1.d = r5
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                    r0 = 7
                    X.0CHd r4 = X.C315220CHd.LIZ(r4, r7, r7, r5, r0)
                L3d:
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r11.LIZ
                    r0.LJFF(r9, r4)
                    if (r6 == 0) goto L4a
                    r11.LJII(r6)
                    r11.onFirstRemoteVideoFrame(r6)
                L4a:
                    return
                L4b:
                    r3 = r0
                    goto L22
                L4d:
                    r9 = 0
                    goto L3d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C315280CHj.LJ(java.lang.String):void");
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJII(String interactId) {
                boolean z;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onRemoteUserJoined, interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RtcListener", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.c).iterator();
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
                ((CopyOnWriteArrayList) this.LIZ.c).add(new C0CI3(interactId, true, true, this.LIZ.f));
                this.LIZ.LJI(z);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onLocalUserVideoPublishStateChanged videoPublishStatus = ");
                sb.append(i);
                boolean z = true;
                C307660Buz.LIZ("RtcListener", StringBuilderCache.release(sb), true);
                C315220CHd c315220CHdLIZ = this.LIZ.e;
                if (c315220CHdLIZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentUserMergeData");
                    c315220CHdLIZ = null;
                }
                C315290CHk c315290CHk = this.LIZ.d;
                if (c315290CHk != null && c315290CHk.LIZLLL != i) {
                    c315290CHk.LIZLLL = i;
                    Intrinsics.checkNotNull(c315290CHk);
                    c315220CHdLIZ = C315220CHd.LIZ(c315220CHdLIZ, 0, 0, c315290CHk, 7);
                } else {
                    z = false;
                }
                this.LIZ.LJFF(z, c315220CHdLIZ);
                LJIILL(z, c315220CHdLIZ);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIJ(String interactId) {
                boolean z;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onRemoteUserLeaved, interactId: ");
                sb.append(interactId);
                C307660Buz.LIZ("RtcListener", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.c).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C0CI3) next).LIZ, interactId)) {
                        if (next != null) {
                            ((CopyOnWriteArrayList) this.LIZ.c).remove(next);
                            z = true;
                        }
                    }
                }
                z = false;
                this.LIZ.LJI(z);
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJIIJJI(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onLocalUserAudioCaptureStateChanged, status: ");
                sb.append(i);
                boolean z = true;
                C307660Buz.LIZ("RtcListener", StringBuilderCache.release(sb), true);
                C315220CHd c315220CHdLIZ = this.LIZ.e;
                if (c315220CHdLIZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentUserMergeData");
                    c315220CHdLIZ = null;
                }
                C315290CHk c315290CHk = this.LIZ.d;
                if (c315290CHk != null && c315290CHk.LIZJ != i) {
                    c315290CHk.LIZJ = i;
                    Intrinsics.checkNotNull(c315290CHk);
                    c315220CHdLIZ = C315220CHd.LIZ(c315220CHdLIZ, 0, 0, c315290CHk, 7);
                } else {
                    z = false;
                }
                this.LIZ.LJFF(z, c315220CHdLIZ);
                LJIILJJIL(z, c315220CHdLIZ);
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
                    java.lang.String r0 = "RtcListener"
                    r5 = 0
                    X.C307660Buz.LIZ(r0, r1, r5)
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.c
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
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r2 = r10.LIZ
                    boolean r0 = r3.LIZJ
                    if (r0 == 0) goto L63
                    r4 = 0
                    r9 = 123(0x7b, float:1.72E-43)
                    r6 = r5
                    r7 = r5
                    r8 = r5
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.c
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.c
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L5d:
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r10.LIZ
                    r0.LJI(r1)
                    return
                L63:
                    r1 = 0
                    goto L5d
                L65:
                    r3 = 0
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C315280CHj.onFirstRemoteVideoFrame(java.lang.String):void");
            }

            public final void LJIILJJIL(boolean z, C315220CHd c315220CHd) {
                boolean z2;
                boolean z3;
                if (z) {
                    C315290CHk c315290CHk = c315220CHd.LIZLLL;
                    int i = c315290CHk.LIZJ;
                    boolean z4 = false;
                    if (i != 2 && i != 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (c315290CHk.LJ == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String str = c315290CHk.LIZ;
                    if (!z2 || !z3) {
                        z4 = true;
                    }
                    LJFF(str, z4);
                }
            }

            public final void LJIILL(boolean z, C315220CHd c315220CHd) {
                boolean z2;
                boolean z3;
                if (z) {
                    C315290CHk c315290CHk = c315220CHd.LIZLLL;
                    int i = c315290CHk.LIZIZ;
                    boolean z4 = false;
                    if (i != 2 && i != 3 && i != 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (c315290CHk.LIZLLL == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String str = c315290CHk.LIZ;
                    if (!z2 || !z3) {
                        z4 = true;
                    }
                    LJLLJ(str, z4);
                }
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
                    java.lang.String r0 = "RtcListener"
                    r5 = 0
                    X.C307660Buz.LIZ(r0, r1, r5)
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.c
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
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r2 = r10.LIZ
                    android.view.View r0 = r3.LIZIZ
                    if (r0 == r4) goto L70
                    r9 = 125(0x7d, float:1.75E-43)
                    r6 = r5
                    r7 = r5
                    r8 = r5
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.c
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.c
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L6a:
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r10.LIZ
                    r0.LJI(r1)
                    return
                L70:
                    r1 = 0
                    goto L6a
                L72:
                    r3 = 0
                    goto L48
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C315280CHj.LIZIZ(android.view.View, java.lang.String):void");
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
                    java.lang.String r0 = "RtcListener"
                    r5 = 0
                    X.C307660Buz.LIZ(r0, r1, r5)
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r10.LIZ
                    java.util.List<X.0CI3> r0 = r0.c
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
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r2 = r10.LIZ
                    boolean r0 = r3.LIZLLL
                    if (r0 == r6) goto L6b
                    r4 = 0
                    r9 = 119(0x77, float:1.67E-43)
                    r7 = r5
                    r8 = r5
                    X.0CI3 r1 = X.C0CI3.LIZ(r3, r4, r5, r6, r7, r8, r9)
                    java.util.List<X.0CI3> r0 = r2.c
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.remove(r3)
                    java.util.List<X.0CI3> r0 = r2.c
                    java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
                    r0.add(r1)
                    r1 = 1
                L65:
                    com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r10.LIZ
                    r0.LJI(r1)
                    return
                L6b:
                    r1 = 0
                    goto L65
                L6d:
                    r3 = 0
                    goto L43
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C315280CHj.LJFF(java.lang.String, boolean):void");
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
                        Iterator it = ((CopyOnWriteArrayList) this.LIZ.c).iterator();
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
                            RtcHandler rtcHandler = this.LIZ;
                            if (c0ci3.LJ != z2) {
                                C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, false, false, z2, 0, 111);
                                ((CopyOnWriteArrayList) rtcHandler.c).remove(c0ci3);
                                ((CopyOnWriteArrayList) rtcHandler.c).add(c0ci3LIZ);
                                if (z2) {
                                    c0ci3LIZ.LJFF = System.currentTimeMillis();
                                } else {
                                    c0ci3LIZ.LJFF = 0L;
                                }
                                z = true;
                            }
                        }
                    }
                    this.LIZ.LJI(z);
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJLLJ(String interactId, boolean z) {
                String interactId2;
                Object next;
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
                boolean z2 = z;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call onRemoteVideoMute, interactId: ");
                sb.append(interactId);
                sb.append(", isMuteVideo: ");
                sb.append(z2);
                C307660Buz.LIZ("RtcListener", StringBuilderCache.release(sb), false);
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.c).iterator();
                while (true) {
                    interactId2 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C0CI3) next).LIZ, interactId)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0CI3 c0ci3 = (C0CI3) next;
                boolean z3 = false;
                if (c0ci3 != null) {
                    RtcHandler rtcHandler = this.LIZ;
                    if (c0ci3.LIZJ != z2) {
                        C0CI6 c0ci6LJIIIIZZ = rtcHandler.LIZ().LJIIIIZZ();
                        if (c0ci6LJIIIIZZ != null && (iLinkPlayerInfoBridge = c0ci6LJIIIIZZ.LIZ) != null) {
                            interactId2 = iLinkPlayerInfoBridge.getInteractId();
                        }
                        if (Intrinsics.areEqual(interactId2, interactId) && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
                            z2 = false;
                        }
                        C0CI3 c0ci3LIZ = C0CI3.LIZ(c0ci3, null, z2, false, false, 0, 123);
                        ((CopyOnWriteArrayList) rtcHandler.c).remove(c0ci3);
                        ((CopyOnWriteArrayList) rtcHandler.c).add(c0ci3LIZ);
                        z3 = true;
                    }
                }
                this.LIZ.LJI(z3);
            }
        };
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        Object next;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        boolean z = false;
        if (!this.g && Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            Iterator<T> it = oldMergeDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user = ((C0CI6) next).LIZ.getUser();
                    if (user != null) {
                        idString2 = user.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0CI6 c0ci6 = (C0CI6) next;
            if (c0ci6 != null) {
                String interactId = c0ci6.LIZ.getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                C0CI3 c0ci3 = new C0CI3(interactId, false, false, 1);
                this.g = true;
                ((CopyOnWriteArrayList) this.c).add(c0ci3);
                C307660Buz.LIZ("RtcListener", "initAnchorRtcRemoteUserInfo success", false);
            }
        }
        List<C0CI3> list = this.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it2 = ((CopyOnWriteArrayList) list).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            linkedHashMap.put(((C0CI3) next2).LIZ, next2);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci62 = null;
        for (C0CI6 c0ci63 : oldMergeDataList) {
            C0CI3 c0ci32 = (C0CI3) linkedHashMap.get(c0ci63.LIZ.getInteractId());
            if (c0ci63.LIZJ(c0ci32)) {
                c0ci6LIZ = c0ci63;
            } else {
                c0ci6LIZ = C0CI6.LIZ(c0ci63, null, c0ci32, null, null, 13);
                z = true;
            }
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci63) {
                c0ci62 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(z, arrayList, c0ci62);
    }

    public final void LJFF(boolean z, C315220CHd c315220CHd) {
        if (z) {
            LIZ().LJ(c315220CHd);
        }
    }
}
