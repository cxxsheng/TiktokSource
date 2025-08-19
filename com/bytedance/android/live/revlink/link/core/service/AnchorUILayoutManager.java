package com.bytedance.android.live.revlink.link.core.service;

import X.AbstractC20975316vs;
import X.C07VH;
import X.C0AKV;
import X.C17AR;
import X.C20889616i3;
import X.C20898216jR;
import X.C20900316jm;
import X.C20903116kE;
import X.C20907916l0;
import X.C20952016s7;
import X.C20974716vm;
import X.C20975116vq;
import X.C20975216vr;
import X.C20975416vt;
import X.C20975916vy;
import X.C20976016vz;
import X.C20976116w0;
import X.C20976216w1;
import X.C20976816w7;
import X.C21198317qk;
import X.C21223317um;
import X.C212673184m;
import X.C212675184o;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1636450sZs;
import X.InterfaceC1641590siA;
import X.InterfaceC20900416jn;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS1S1200100_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorUILayoutManager implements C07VH, InterfaceC20900416jn {
    public final InterfaceC1641590siA a;
    public final InterfaceC1636450sZs b;
    public final C20975116vq c;
    public final C20974716vm d;
    public final CompositeDisposable e;
    public final NextLiveData<C0AKV> f;
    public final C20975416vt g;
    public long h;
    public AbstractC20975316vs i;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.d;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.d;
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.d;
    }

    @Override // X.C07VH
    public final void onStop() {
        C20975416vt c20975416vt = this.g;
        c20975416vt.d.clear();
        c20975416vt.e = false;
        this.e.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C20975416vt c20975416vt = this.g;
        DisposableKt.bind(c20975416vt.b.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new LayoutChangeManager$attach$1(c20975416vt), 879)), c20975416vt.d);
        DisposableKt.bind(C17AR.LJI(c20975416vt.c.LJJIII(), new LayoutChangeManager$attach$2(c20975416vt)), c20975416vt.d);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new AnonymousClass1(this)), this.e);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, AnchorUILayoutManager.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
            invoke(list, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            AnchorUILayoutManager anchorUILayoutManager = (AnchorUILayoutManager) this.receiver;
            AbstractC20975316vs abstractC20975316vs = anchorUILayoutManager.i;
            int i2 = abstractC20975316vs.LIZ.LIZIZ;
            int i3 = C212675184o.LJ.LIZIZ;
            if (i2 == i3) {
                int iOrdinal = abstractC20975316vs.LIZJ.ordinal();
                int iOrdinal2 = anchorUILayoutManager.i.LIZLLL.ordinal();
                String strLIZIZ = C20976016vz.LIZIZ(anchorUILayoutManager.i);
                C0AKV value = anchorUILayoutManager.f.getValue();
                if (value == null) {
                    value = new C0AKV(MapKt.kmpMapOf(new Pair[0]));
                }
                anchorUILayoutManager.LJFF(new C20975216vr(i3, iOrdinal, iOrdinal2, false, strLIZIZ, value), "onlineListChange");
            }
        }
    }

    public final void LIZ(C0AKV layoutDetails, String source) {
        Intrinsics.checkNotNullParameter(layoutDetails, "layoutDetails");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayoutDetails ");
        sb.append(layoutDetails);
        sb.append(" from ");
        sb.append(source);
        C21223317um.LIZJ(4, "xuzr_position", StringBuilderCache.release(sb), null);
        this.f.setValue(layoutDetails);
    }

    public final void LJFF(C20975216vr c20975216vr, String source) {
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange;
        IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType;
        AbstractC20975316vs abstractC20975316vsLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (c20975216vr == null) {
            AbstractC20975316vs abstractC20975316vsLIZ2 = C20907916l0.LIZ(this.d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("empty layoutInfo fallback to default ");
            sb.append(C20907916l0.LIZ(this.d));
            sb.append(" from ");
            sb.append(source);
            LIZLLL(abstractC20975316vsLIZ2, StringBuilderCache.release(sb));
            return;
        }
        LIZ(c20975216vr.LJFF, source);
        C20952016s7 c20952016s7 = C20952016s7.LIZ;
        c20952016s7.getClass();
        if (!((Boolean) C20952016s7.LJI.getValue(c20952016s7, C20952016s7.LIZIZ[4])).booleanValue()) {
            C21223317um.LIZJ(4, "AnchorUILayoutManager", "refuse change uiLayout for not support enlarge", null);
            return;
        }
        String str = c20975216vr.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        boolean z = true;
        if (c20975216vr.LIZIZ == 1) {
            anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
        } else {
            anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        }
        int i = c20975216vr.LIZJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown;
                        } else {
                            updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UnEnlargeMyStream;
                        }
                    } else {
                        updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.EnlargeMyStream;
                    }
                } else {
                    updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UnEnlargeAllStream;
                }
            } else {
                updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.EnlargeAllStream;
            }
        } else {
            updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown;
        }
        int i2 = c20975216vr.LIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    abstractC20975316vsLIZ = C20907916l0.LIZ(this.d);
                } else {
                    if (this.d.getRoom().getStreamType() != LiveMode.SCREEN_RECORD) {
                        z = false;
                    }
                    if (z) {
                        boolean z2 = c20975216vr.LIZLLL;
                        String strLIZ = C20889616i3.LIZ(this, str);
                        if (strLIZ != null) {
                            str2 = strLIZ;
                        }
                        abstractC20975316vsLIZ = new C20976116w0(z2, str, str2);
                    } else {
                        String strLIZ2 = C20889616i3.LIZ(this, str);
                        if (strLIZ2 != null) {
                            str2 = strLIZ2;
                        }
                        abstractC20975316vsLIZ = new C20976216w1(str, str2, anchorLayoutRange, updateAnchorLayoutType);
                    }
                }
            } else {
                abstractC20975316vsLIZ = new C20975916vy(str, str, anchorLayoutRange, updateAnchorLayoutType);
            }
        } else if (C20898216jR.LIZ(this.d)) {
            abstractC20975316vsLIZ = C20903116kE.LIZ(this);
        } else {
            abstractC20975316vsLIZ = C20976816w7.LJ;
        }
        LIZLLL(abstractC20975316vsLIZ, source);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.AbstractC20975316vs r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager.LIZLLL(X.16vs, java.lang.String):void");
    }

    public final void LIZJ(String str, boolean z, boolean z2) {
        IAnchorUpdateLayoutContent.AnchorUIOperationType operateType;
        IAnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.h;
        C20952016s7 c20952016s7 = C20952016s7.LIZ;
        c20952016s7.getClass();
        boolean z3 = false;
        if (j > ((Number) C20952016s7.LJIIIZ.getValue(c20952016s7, C20952016s7.LIZIZ[7])).longValue()) {
            this.h = jCurrentTimeMillis;
            C20975416vt c20975416vt = this.g;
            boolean z4 = !z2;
            IRoomSpecificSceneTypeInfo sceneTypeInfo = this.b.k6().getSceneTypeInfo();
            if (sceneTypeInfo != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                z3 = true;
            }
            if (!c20952016s7.LIZ(z3) && Intrinsics.areEqual(this.i.LIZ, C212673184m.LJ)) {
                operateType = IAnchorUpdateLayoutContent.AnchorUIOperationType.OperationSmall;
            } else if (this.d.getScene() == 1) {
                if (C20900316jm.LJI(this).LIZ(1)) {
                    operateType = IAnchorUpdateLayoutContent.AnchorUIOperationType.OperationSmall;
                } else {
                    operateType = IAnchorUpdateLayoutContent.AnchorUIOperationType.OperationUnknown;
                }
            } else if (C20900316jm.LJI(this).LIZ(7)) {
                operateType = IAnchorUpdateLayoutContent.AnchorUIOperationType.OperationSmall;
            } else {
                operateType = IAnchorUpdateLayoutContent.AnchorUIOperationType.Operation1V3Enlarge;
            }
            c20975416vt.getClass();
            Intrinsics.checkNotNullParameter(operateType, "operateType");
            if (!c20975416vt.e) {
                c20975416vt.e = true;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (z) {
                    if (z4) {
                        updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.EnlargeMyStream;
                    } else {
                        updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.EnlargeAllStream;
                    }
                } else if (z4) {
                    updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UnEnlargeMyStream;
                } else {
                    updateAnchorLayoutType = IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UnEnlargeAllStream;
                }
                DisposableKt.bind(C17AR.LIZ(c20975416vt.c.LLZ().LJIIIIZZ(updateAnchorLayoutType.ordinal(), c20975416vt.c.getRoomID(), operateType.ordinal(), c20975416vt.c.getChannelID(), str)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S1200100_43(c20975416vt, str, updateAnchorLayoutType, jCurrentTimeMillis2, 0), 880), new AConsumerS130S0100000_43((Object) new AObjectS1S1200100_43(c20975416vt, str, updateAnchorLayoutType, jCurrentTimeMillis2, 1), 881)), c20975416vt.d);
                return;
            }
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f11a70b, 0);
    }

    public AnchorUILayoutManager(InterfaceC1641590siA messageService, InterfaceC1636450sZs roomDataService, C20975116vq dynamicLayoutManger, C20974716vm context) {
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(dynamicLayoutManger, "dynamicLayoutManger");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = messageService;
        this.b = roomDataService;
        this.c = dynamicLayoutManger;
        this.d = context;
        this.e = new CompositeDisposable();
        this.f = context.LIZIZ();
        this.g = new C20975416vt(this, messageService, context);
        this.i = C20907916l0.LIZ(context);
    }
}
