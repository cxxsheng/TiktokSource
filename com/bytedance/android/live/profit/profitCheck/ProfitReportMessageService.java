package com.bytedance.android.live.profit.profitCheck;

import X.C07VH;
import X.C1486650ogG;
import X.C2481609hD;
import X.InterfaceC1413680mmZ;
import X.InterfaceC1641580si9;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.livesdk.message.model.IProfitReportMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes51.dex */
public final class ProfitReportMessageService implements C07VH {
    public final InterfaceC1641580si9 a;
    public final CompositeDisposable b;

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.a;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJIL, false, null).subscribe(new AConsumerS93S0100000_5((Function1) new AnonymousClass1(this), 10)), this.b);
    }

    /* renamed from: com.bytedance.android.live.profit.profitCheck.ProfitReportMessageService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<IProfitReportMessage, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ProfitReportMessageService.class, "onReceiveMessage", "onReceiveMessage(Lcom/bytedance/android/livesdk/message/model/IProfitReportMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IProfitReportMessage iProfitReportMessage) {
            invoke2(iProfitReportMessage);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(IProfitReportMessage p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            ProfitCheckConfig profitCheckConfig = p0.getProfitCheckConfig();
            if (profitCheckConfig != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("trace_id", String.valueOf(System.currentTimeMillis() + Random.Default.nextLong()));
                ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).LLLI(linkedHashMap, profitCheckConfig);
            }
        }
    }

    public ProfitReportMessageService(InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = roomMessageService;
        this.b = new CompositeDisposable();
    }
}
