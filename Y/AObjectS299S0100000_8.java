package Y;

import X.AnonymousClass0974;
import X.C0ET8;
import X.C0EV2;
import X.C0EV9;
import X.C0EVZ;
import X.C0F3M;
import X.C0F3W;
import X.C0F40;
import X.C0F45;
import X.C0F47;
import X.C0F5S;
import X.C0F6K;
import X.C0F81;
import X.C0F93;
import X.C0F98;
import X.C0F99;
import X.C0FCX;
import X.C0FGA;
import X.C0FGB;
import X.C0FTL;
import X.C0FTM;
import X.C1745020vOz;
import X.C2321721Fnb;
import X.C370240EWt;
import X.C370450EXo;
import X.C371070EZy;
import X.C372010EbU;
import X.C383870Euc;
import X.C386750EzG;
import X.C387380F0r;
import X.C388590F5i;
import X.C388740F5x;
import X.C388840F6h;
import X.C389590F9e;
import X.C390480FCp;
import X.InterfaceC372210Ebo;
import X.InterfaceC384950EwM;
import X.InterfaceC385220Ewn;
import X.InterfaceC385310Eww;
import X.InterfaceC387190Ezy;
import X.InterfaceC388400F4p;
import X.InterfaceC389720F9r;
import X.InterfaceC389740F9t;
import X.InterfaceC390490FCq;
import Y.AObjectS462S0200000_8;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.network.KmpNetworkManager;
import com.bytedance.kmp.performance.model.KPerfMemoryData;
import com.bytedance.kmp.performance.model.KPerfPageLoadMetrics;
import com.bytedance.kmp.performance.model.PerformanceMetrics;
import com.bytedance.kmp.shopping.live.pop_card.intent.AuctionIntentHandler;
import com.bytedance.kmp.shopping.live.pop_card.intent.SliceIntentHandler;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.DisturbStatus;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.PermissionControl;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerFilterBlock;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerFilterBlock$pageSelectCallback$1$invoke$1;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.github.alexzhirkevich.compottie.internal.shapes.RepeaterShape;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.ClosedRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class AObjectS299S0100000_8 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$16(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual((InterfaceC389740F9t) obj, (InterfaceC389740F9t) aObjectS299S0100000_8.l0));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            default:
                return null;
        }
    }

    public AObjectS299S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$10(AObjectS299S0100000_8 aObjectS299S0100000_8, Object screenShot) {
        SnapshotStateList snapshotStateList = (SnapshotStateList) aObjectS299S0100000_8.l0;
        Intrinsics.checkNotNullParameter(screenShot, "screenShot");
        snapshotStateList.add(screenShot);
        return Unit.INSTANCE;
    }

    public static final Object invoke$20(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C0FTL c0ftl = (C0FTL) aObjectS299S0100000_8.l0;
        ((Integer) obj).intValue();
        c0ftl.getClass();
        return Unit.INSTANCE;
    }

    public static final Object invoke$28(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C0FTL c0ftl = (C0FTL) aObjectS299S0100000_8.l0;
        ((Integer) obj).intValue();
        c0ftl.getClass();
        return Unit.INSTANCE;
    }

    public static final Object invoke$30(AObjectS299S0100000_8 aObjectS299S0100000_8, Object DisposableEffect) {
        final C372010EbU c372010EbU = (C372010EbU) aObjectS299S0100000_8.l0;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new InterfaceC385310Eww() { // from class: X.0F2f
            @Override // X.InterfaceC385310Eww
            public final void dispose() {
                c372010EbU.getClass();
            }
        };
    }

    public static final Object invoke$31(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Function0 function0 = (Function0) aObjectS299S0100000_8.l0;
        ((Boolean) obj).booleanValue();
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS299S0100000_8 aObjectS299S0100000_8, Object issue) {
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS299S0100000_8.l0;
        Intrinsics.checkNotNullParameter(issue, "issue");
        anonymousClass0974.setValue(issue);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS299S0100000_8 aObjectS299S0100000_8, Object it) {
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS299S0100000_8.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        anonymousClass0974.setValue(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        ((C0F3M) aObjectS299S0100000_8.l0).LJ(((Integer) obj).intValue());
        return Unit.INSTANCE;
    }

    public AObjectS299S0100000_8(Ref.ObjectRef objectRef, int i) {
        this.$t = i;
        if (11 - i != 0) {
            this.l0 = objectRef;
        } else {
            this.l0 = objectRef;
        }
    }

    public static final Object invoke$1(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS299S0100000_8.l0;
        KPerfPageLoadMetrics it = (KPerfPageLoadMetrics) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC390490FCq.LIZ(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        AuctionIntentHandler auctionIntentHandler = (AuctionIntentHandler) aObjectS299S0100000_8.l0;
        C0FGB cardData = (C0FGB) obj;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        auctionIntentHandler.LIZ.LIZ(new C0FGA(cardData, MapsKt__MapsKt.emptyMap()));
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        SliceIntentHandler sliceIntentHandler = (SliceIntentHandler) aObjectS299S0100000_8.l0;
        C0FGB responseCard = (C0FGB) obj;
        Intrinsics.checkNotNullParameter(responseCard, "responseCard");
        sliceIntentHandler.LIZ.LIZ(new C0FGA(responseCard, MapsKt__MapsKt.emptyMap()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$14(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C2321721Fnb c2321721Fnb;
        if ((obj instanceof CancellationException) && (c2321721Fnb = (C2321721Fnb) ((Ref.ObjectRef) aObjectS299S0100000_8.l0).element) != null) {
            KmpNetworkManager kmpNetworkManager = KmpNetworkManager.LIZ;
            KmpNetworkManager.LIZIZ.LJJJJJL(c2321721Fnb);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$15(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C2321721Fnb c2321721Fnb;
        if ((obj instanceof CancellationException) && (c2321721Fnb = (C2321721Fnb) ((Ref.ObjectRef) aObjectS299S0100000_8.l0).element) != null) {
            KmpNetworkManager kmpNetworkManager = KmpNetworkManager.LIZ;
            KmpNetworkManager.LIZIZ.LJJJJJL(c2321721Fnb);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS299S0100000_8 aObjectS299S0100000_8, Object it) {
        InterfaceC389720F9r interfaceC389720F9r = (InterfaceC389720F9r) aObjectS299S0100000_8.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, interfaceC389720F9r));
    }

    public static final Object invoke$19(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Function0 function0 = (Function0) aObjectS299S0100000_8.l0;
        C389590F9e it = (C389590F9e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZLLL) {
            return Unit.INSTANCE;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS299S0100000_8.l0;
        KPerfPageLoadMetrics it = (KPerfPageLoadMetrics) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC390490FCq.LIZLLL(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$24(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C383870Euc page = (C383870Euc) obj;
        Intrinsics.checkNotNullParameter(page, "page");
        ContactPickerFilterBlock contactPickerFilterBlock = (ContactPickerFilterBlock) aObjectS299S0100000_8.l0;
        BuildersKt__Builders_commonKt.launch$default(contactPickerFilterBlock, null, null, new ContactPickerFilterBlock$pageSelectCallback$1$invoke$1(contactPickerFilterBlock, page, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS299S0100000_8.l0;
        PerformanceMetrics it = (PerformanceMetrics) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC390490FCq.LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$32(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Lazy lazy = (Lazy) aObjectS299S0100000_8.l0;
        ((C0F93) lazy.getValue()).dl1(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static final Object invoke$33(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Function1 function1 = (Function1) aObjectS299S0100000_8.l0;
        InterfaceC372210Ebo it = (InterfaceC372210Ebo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Integer.valueOf(C0F47.LIZIZ(it.LIZ())));
        return Unit.INSTANCE;
    }

    public static final Object invoke$34(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Function1 function1 = (Function1) aObjectS299S0100000_8.l0;
        InterfaceC372210Ebo it = (InterfaceC372210Ebo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Integer.valueOf(C0F47.LIZIZ(it.LIZ())));
        return Unit.INSTANCE;
    }

    public static final Object invoke$35(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Lazy lazy = (Lazy) aObjectS299S0100000_8.l0;
        ((C0F93) lazy.getValue()).dl1(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static final Object invoke$36(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C0FCX c0fcx = (C0FCX) aObjectS299S0100000_8.l0;
        C0F45 layout = (C0F45) obj;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        C0F45.LJI(layout, c0fcx, 0, 0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$37(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C0FTL c0ftl = (C0FTL) aObjectS299S0100000_8.l0;
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGloballyPositioned, height = ");
        sb.append(obj);
        C0F81.LIZIZ(StringBuilderCache.release(sb), false);
        c0ftl.getClass();
        return Unit.INSTANCE;
    }

    public static final Object invoke$39(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        C0ET8 c0et8 = (C0ET8) aObjectS299S0100000_8.l0;
        C0EV2 it = (C0EV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C0EVZ.LIZ(c0et8.LIZ(it));
    }

    public static final Object invoke$4(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS299S0100000_8.l0;
        KPerfMemoryData it = (KPerfMemoryData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC390490FCq.LIZJ(it);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        SnapshotStateList snapshotStateList = (SnapshotStateList) aObjectS299S0100000_8.l0;
        String uri = (String) obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        CollectionsKt__MutableCollectionsKt.removeAll((List) snapshotStateList, (Function1) new AObjectS21S1000000_8(uri, 0));
        return Unit.INSTANCE;
    }

    public AObjectS299S0100000_8(Function1 function1, int i) {
        this.$t = i;
        if (26 - i != 0) {
            this.l0 = function1;
        } else {
            this.l0 = function1;
        }
    }

    public static final Object invoke$0(AObjectS299S0100000_8 aObjectS299S0100000_8, Object offset) {
        C0EV9 c0ev9 = (C0EV9) aObjectS299S0100000_8.l0;
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return new C387380F0r(C371070EZy.LIZ(MathKt__MathJVMKt.roundToInt(((Number) c0ev9.getValue()).floatValue()), 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$11(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS299S0100000_8.l0;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanCommit(selectedItems)  + ");
        sb.append(it.size());
        C370450EXo.LIZ(StringBuilderCache.release(sb));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            ((SnapshotStateList) objectRef.element).add(it2.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$17(Y.AObjectS299S0100000_8 r3, java.lang.Object r4) {
        /*
            java.lang.Object r3 = r3.l0
            X.0F9x r3 = (X.InterfaceC389780F9x) r3
            X.0F9e r4 = (X.C389590F9e) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4.LIZLLL
            if (r0 == 0) goto L12
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L12:
            java.lang.Integer r2 = r4.LIZ
            if (r2 == 0) goto L34
            int r1 = r2.intValue()
            r0 = -2003(0xfffffffffffff82d, float:NaN)
            if (r1 != r0) goto L26
            java.lang.String r0 = "page_change_close"
            r3.dismiss(r0)
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            int r1 = r2.intValue()
            r0 = -2006(0xfffffffffffff82a, float:NaN)
            if (r1 != r0) goto L34
            java.lang.String r0 = "biz_close"
            r3.dismiss(r0)
            goto L23
        L34:
            r0 = 0
            r3.dismiss(r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS299S0100000_8.invoke$17(Y.AObjectS299S0100000_8, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$23(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Lazy lazy = (Lazy) aObjectS299S0100000_8.l0;
        InterfaceC384950EwM LazyColumn = (InterfaceC384950EwM) obj;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final ArrayList arrayList = (ArrayList) ((C0F99) lazy.getValue()).i;
        LazyColumn.LIZIZ(arrayList.size(), null, new ALambdaS885S0100000_1(arrayList, (List<Long>) 39), new ComposableLambdaImpl(-1091073711, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$lambda$12$lambda$11$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                int i;
                float f;
                InterfaceC388400F4p interfaceC388400F4pLIZJ;
                int i2;
                int i3;
                InterfaceC385220Ewn interfaceC385220Ewn2 = interfaceC385220Ewn;
                int iIntValue = num.intValue();
                C0F5S c0f5s2 = c0f5s;
                int iIntValue2 = num2.intValue();
                if ((iIntValue2 & 14) == 0) {
                    if (c0f5s2.LJIIJJI(interfaceC385220Ewn2)) {
                        i3 = 4;
                    } else {
                        i3 = 2;
                    }
                    i = iIntValue2 | i3;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 112) == 0) {
                    if (c0f5s2.LJJIIJ(iIntValue)) {
                        i2 = 32;
                    } else {
                        i2 = 16;
                    }
                    i |= i2;
                }
                if ((i & 731) == 146 && c0f5s2.LJIIZILJ()) {
                    c0f5s2.LJIJ();
                } else {
                    C388740F5x c388740F5x = (C388740F5x) arrayList.get(iIntValue);
                    c0f5s2.LJIILJJIL(-796857398);
                    ServiceAccount serviceAccount = c388740F5x.LIZIZ;
                    if (serviceAccount == null) {
                        c0f5s2.LJIILJJIL(-796805567);
                        String str = c388740F5x.LIZ;
                        if (str == null) {
                            str = "";
                        }
                        C388590F5i.LIZJ(0, c0f5s2, str);
                        c0f5s2.LJJIJIIJI();
                    } else {
                        c0f5s2.LJIILJJIL(-796677692);
                        InterfaceC387190Ezy interfaceC387190EzyLIZLLL = C0F3W.LIZLLL(InterfaceC387190Ezy.LIZ);
                        if (c388740F5x.LIZLLL) {
                            f = 12;
                        } else {
                            f = 0;
                        }
                        InterfaceC387190Ezy interfaceC387190EzyLJFF = PaddingKt.LJFF(PaddingKt.LJII(interfaceC387190EzyLIZLLL, 0.0f, 0.0f, 0.0f, f, 7), 16, 0.0f, 2);
                        long jLJIIJ = C0F6K.LIZ(c0f5s2).LJIIJ();
                        if (c388740F5x.LIZJ) {
                            float f2 = 8;
                            interfaceC388400F4pLIZJ = C388840F6h.LIZJ(f2, f2, 0.0f, 0.0f, 12);
                        } else if (c388740F5x.LIZLLL) {
                            float f3 = 8;
                            interfaceC388400F4pLIZJ = C388840F6h.LIZJ(0.0f, 0.0f, f3, f3, 3);
                        } else {
                            interfaceC388400F4pLIZJ = C0F40.LIZ;
                        }
                        SurfaceKt.LIZ(interfaceC387190EzyLJFF, interfaceC388400F4pLIZJ, jLJIIJ, 0L, null, 0.0f, C0FTM.LIZIZ(c0f5s2, 13663564, new AObjectS462S0200000_8(serviceAccount, c388740F5x, 0)), c0f5s2, 1572864, 56);
                        c0f5s2.LJJIJIIJI();
                    }
                    c0f5s2.LJJIJIIJI();
                }
                return Unit.INSTANCE;
            }
        }, true));
        return Unit.INSTANCE;
    }

    public static final Object invoke$25(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C1745020vOz.LJII(((GroupSettingDialog) aObjectS299S0100000_8.l0).getContext(), R.string.__res_0x7f112c3b, 0, 12);
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkServerBeforeOpenVipEntryLimit error: ");
        sb.append(throwable.getMessage());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$27(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        RepeaterShape repeaterShape = (RepeaterShape) aObjectS299S0100000_8.l0;
        C0EV2 it = (C0EV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((Boolean) C370240EWt.LIZ(null, it, Boolean.valueOf(repeaterShape.LJFF))).booleanValue());
    }

    public static final Object invoke$29(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        int i;
        C0EV2 c0ev2 = (C0EV2) aObjectS299S0100000_8.l0;
        ClosedRange it = (ClosedRange) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (c0ev2.LIZLLL < ((Number) it.getStart()).floatValue()) {
            i = 1;
        } else if (c0ev2.LIZLLL > ((Number) it.getEndInclusive()).floatValue()) {
            i = -1;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static final Object invoke$38(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        Function1 function1 = (Function1) aObjectS299S0100000_8.l0;
        InterfaceC372210Ebo it = (InterfaceC372210Ebo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (function1 != null) {
            function1.invoke(new C386750EzG(C0F47.LIZIZ(it.LIZ())));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS299S0100000_8.l0;
        C390480FCp KPerfPageLoadCollector = (C390480FCp) obj;
        Intrinsics.checkNotNullParameter(KPerfPageLoadCollector, "$this$KPerfPageLoadCollector");
        AObjectS299S0100000_8 aObjectS299S0100000_82 = new AObjectS299S0100000_8(interfaceC390490FCq, 1);
        KPerfPageLoadCollector.getClass();
        KPerfPageLoadCollector.LIZ = aObjectS299S0100000_82;
        KPerfPageLoadCollector.LIZIZ = new AObjectS299S0100000_8(interfaceC390490FCq, 2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        SubscribeStatus subscribeStatus;
        String str;
        PermissionControl permissionControl;
        Lazy lazy = (Lazy) aObjectS299S0100000_8.l0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C0F98 c0f98 = (C0F98) lazy.getValue();
        c0f98.getClass();
        if (zBooleanValue) {
            subscribeStatus = SubscribeStatus.SUB;
        } else {
            subscribeStatus = SubscribeStatus.UN_SUB;
        }
        ServiceAccount value = c0f98.f.getValue();
        if (value != null && (permissionControl = value.LJ) != null) {
            permissionControl.LJ = subscribeStatus.getValue();
        }
        c0f98.k.setValue(Boolean.valueOf(zBooleanValue));
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        c0f98.fl1(new SubscribeSetRequest(Integer.valueOf(subscribeStatus.getValue()), (Integer) null, str, (List) null, 12));
        return Unit.INSTANCE;
    }

    public static final Object invoke$22(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        DisturbStatus disturbStatus;
        String str;
        PermissionControl permissionControl;
        Lazy lazy = (Lazy) aObjectS299S0100000_8.l0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C0F98 c0f98 = (C0F98) lazy.getValue();
        c0f98.getClass();
        if (zBooleanValue) {
            disturbStatus = DisturbStatus.UN_DISTURB;
        } else {
            disturbStatus = DisturbStatus.DISTURB;
        }
        ServiceAccount value = c0f98.f.getValue();
        if (value != null && (permissionControl = value.LJ) != null) {
            permissionControl.LJFF = disturbStatus.getValue();
        }
        c0f98.l.setValue(Boolean.valueOf(zBooleanValue));
        if (value != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        c0f98.fl1(new SubscribeSetRequest((Integer) null, Integer.valueOf(disturbStatus.getValue()), str, (List) null, 10));
        return Unit.INSTANCE;
    }

    public static final Object invoke$26(AObjectS299S0100000_8 aObjectS299S0100000_8, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null) {
            Function1 function1 = (Function1) aObjectS299S0100000_8.l0;
            if (function1 != null) {
                function1.invoke(new Pair(-1, -1));
            }
        } else {
            int followStatus = iMUser.getFollowStatus();
            int i = 1;
            if (followStatus == 0) {
                if (iMUser.getFollowerStatus() == 1) {
                    i = 3;
                } else {
                    i = 0;
                }
            } else if (followStatus != 3) {
                i = followStatus;
            }
            Function1 function12 = (Function1) aObjectS299S0100000_8.l0;
            if (function12 != null) {
                function12.invoke(new Pair(Integer.valueOf(followStatus), Integer.valueOf(i)));
            }
        }
        return Unit.INSTANCE;
    }
}
