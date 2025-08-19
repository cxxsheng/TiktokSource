package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.business;

import X.AbstractC1865907Ck;
import X.InterfaceC1865507Cg;
import Y.AActionS405S0200000_2;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.business.PadBubbleLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PadBubbleLoader extends AbstractC1865907Ck {
    public final String b;
    public final CompositeDisposable c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Keva i;
    public final String j;

    @Override // X.InterfaceC1865607Ch
    public final InterfaceC1865507Cg LIZ() {
        return new InterfaceC1865507Cg(this) { // from class: X.07DK
            public final int LIZ;
            public final ToolbarButton LIZIZ;
            public final IconBubbleCommand LIZJ;
            public final C07DL LIZLLL;

            @Override // X.InterfaceC1865507Cg
            public final ToolbarButton LIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1865507Cg
            public final C07CP getCallback() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1865507Cg
            public final int getId() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1865507Cg
            public final IconBubbleCommand getView() {
                return this.LIZJ;
            }

            /* JADX WARN: Type inference failed for: r0v14, types: [X.07DL] */
            {
                int i;
                RoomContext roomContext = this.a.LIZ;
                if (roomContext != null && roomContext.LLFZ()) {
                    i = 1001;
                } else {
                    i = 1000;
                }
                this.LIZ = i;
                this.LIZIZ = ToolbarButton.PAD_AND_PC_PLAY;
                IconBubbleCommand.Companion.Builder builder = IconBubbleCommand.LJIILJJIL.builder(((C07DZ) this.d.getValue()).LIZIZ());
                builder.duration((int) ((C07DZ) this.d.getValue()).LIZJ());
                this.LIZJ = builder.build();
                this.LIZLLL = new C07CP() { // from class: X.07DL
                    @Override // X.C07CP
                    public final void LIZIZ(InterfaceC1865507Cg bubble) {
                        Intrinsics.checkNotNullParameter(bubble, "bubble");
                    }

                    @Override // X.C07CP
                    public final void LIZ(InterfaceC1865507Cg bubble) {
                        Intrinsics.checkNotNullParameter(bubble, "bubble");
                        C07D8 c07d8LJFF = this.a.LIZ().LJFF(bubble.getId());
                        if (c07d8LJFF != null) {
                            PadBubbleLoader padBubbleLoader = this;
                            c07d8LJFF.LJII();
                            padBubbleLoader.a.LIZ().LJI(c07d8LJFF);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
                    @Override // X.C07CP
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZJ(X.InterfaceC1865507Cg r14) {
                        /*
                            r13 = this;
                            java.lang.String r0 = "bubble"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                            int r1 = r14.getId()
                            r0 = 1001(0x3e9, float:1.403E-42)
                            if (r1 != r0) goto La4
                            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.business.PadBubbleLoader r3 = r1
                            com.bytedance.keva.Keva r2 = r3.i
                            java.lang.String r1 = r3.j
                            java.lang.String r0 = ""
                            java.lang.String r7 = r2.getString(r1, r0)
                            com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil r0 = com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil.INSTANCE
                            boolean r0 = r0.isNotNullOrEmpty(r7)
                            r12 = 0
                            if (r0 == 0) goto L83
                            if (r7 == 0) goto L83
                            java.lang.String r0 = ","
                            java.lang.String[] r8 = new java.lang.String[]{r0}
                            r9 = 0
                            r11 = 6
                            r6 = 0
                            r10 = r9
                            java.util.List r0 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)
                            if (r0 == 0) goto L83
                            java.util.ArrayList r2 = new java.util.ArrayList
                            r2.<init>()
                            java.util.Iterator r1 = r0.iterator()
                        L3d:
                            boolean r0 = r1.hasNext()
                            if (r0 == 0) goto L53
                            java.lang.Object r0 = r1.next()
                            java.lang.String r0 = (java.lang.String) r0
                            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
                            if (r0 == 0) goto L3d
                            r2.add(r0)
                            goto L3d
                        L53:
                            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r2)
                            if (r2 == 0) goto L83
                            long r0 = java.lang.System.currentTimeMillis()
                            java.lang.Long r0 = java.lang.Long.valueOf(r0)
                            r2.add(r0)
                            r0 = 3
                            java.util.List r4 = kotlin.collections.CollectionsKt.takeLast(r2, r0)
                            if (r4 == 0) goto L83
                            boolean r0 = r4.isEmpty()
                            r0 = r0 ^ 1
                            if (r0 == 0) goto L83
                            java.lang.String r5 = ","
                            r8 = 0
                            r11 = 62
                            r7 = r6
                            r9 = r6
                            r10 = r6
                            r12 = r6
                            java.lang.String r2 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                            if (r2 == 0) goto L83
                            goto L8b
                        L83:
                            long r0 = java.lang.System.currentTimeMillis()
                            java.lang.String r2 = java.lang.String.valueOf(r0)
                        L8b:
                            com.bytedance.keva.Keva r1 = r3.i     // Catch: java.lang.Exception -> L93
                            java.lang.String r0 = r3.j     // Catch: java.lang.Exception -> L93
                            r1.storeString(r0, r2)     // Catch: java.lang.Exception -> L93
                            return
                        L93:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.b.a.li.ch.vie2.to.bub.bu.pad30"
                            java.lang.String r0 = "savslat5stim1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            java.lang.String r0 = "PadBubbleLoader: 保存近3次展示时间差失败"
                            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
                        La4:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C07DL.LIZJ(X.07Cg):void");
                    }
                };
            }
        };
    }

    @Override // X.InterfaceC1865607Ch
    public final void onUnload() {
        this.c.clear();
    }

    public final void LIZJ() {
        Object second;
        boolean zLJIIIIZZ = LivePadAndPcPlayUtil.LJIIIIZZ(this.a.LIZIZ);
        boolean zLJI = LivePadAndPcPlayUtil.LJI(this.a.LIZIZ);
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL(this.b);
        simpleAlogArgsBuilder.LIZJ("check2ShowBubble");
        int i = 0;
        Pair[] pairArr = {TuplesKt.to("isTimeToShow", Boolean.valueOf(this.f)), TuplesKt.to("hasDevices", Boolean.valueOf(this.g)), TuplesKt.to("hasNotify2Show", Boolean.valueOf(this.h)), TuplesKt.to("pcRoomAuthEnable", Boolean.valueOf(zLJIIIIZZ)), TuplesKt.to("padRoomAuthEnable", Boolean.valueOf(zLJI))};
        do {
            Pair pair = pairArr[i];
            if (pair != null && (second = pair.getSecond()) != null) {
                simpleAlogArgsBuilder.LIZ(second, (String) pair.getFirst());
            }
            i++;
        } while (i < 5);
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        if (this.f && this.g && !this.h && zLJIIIIZZ && zLJI) {
            this.h = true;
            LIZIZ();
        }
    }

    @Override // X.InterfaceC1865607Ch
    public final void onLoad() {
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub;
        this.g = ((IHostBusiness) this.e.getValue()).hasPadDevice();
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL(this.b);
        simpleAlogArgsBuilder.LIZJ("checkDevices");
        simpleAlogArgsBuilder.LIZ(Boolean.valueOf(this.g), "hasDevices");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        if (!this.g) {
            Pair<Disposable, Observable<Map<String, Object>>> pairStartScanPadDevice = ((IHostBusiness) this.e.getValue()).startScanPadDevice();
            if (pairStartScanPadDevice != null) {
                this.c.add(pairStartScanPadDevice.getFirst());
                Observable<Map<String, Object>> second = pairStartScanPadDevice.getSecond();
                Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
                RxUtilKt.LIZIZ(RxUtilKt.LJ(second).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 606), 379), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(388), 379)), this.c);
            }
        } else {
            LIZJ();
        }
        final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 272);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (eventHub = currentClient.getEventHub()) != null) {
            firstFrame = eventHub.getFirstFrame();
            if (firstFrame != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
                aLambdaS834S0100000_3.invoke();
                return;
            }
        } else {
            firstFrame = null;
        }
        Observer observer = new Observer() { // from class: X.01WU
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    aLambdaS834S0100000_3.invoke();
                }
            }
        };
        if (firstFrame != null) {
            firstFrame.observeForever(observer);
        }
        this.c.add(Disposables.LIZ(new AActionS405S0200000_2(firstFrame, observer, 0)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0105, code lost:
    
        if (r9 == false) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    @Override // X.InterfaceC1865607Ch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkCanLoad() {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.business.PadBubbleLoader.checkCanLoad():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadBubbleLoader(BubbleEnv env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.b = "PadBubbleLoader";
        this.c = new CompositeDisposable();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(204));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(203));
        this.i = Keva.getRepo("PadBubble");
        this.j = "PadCastForVs";
    }
}
