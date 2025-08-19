package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.android.ttcjpaysdk.base.service.IErrorInfo;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.PayMsg;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17oL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21183417oL implements IPayLifecycle {
    public final C21157217k7 LIZ;

    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onInitStart() {
        ALogger.d("cjComponent", "onInitStart");
    }

    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onRefreshStart() {
        ALogger.d("cjComponent", "onRefreshStart");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onPayMethodChange() {
        Long lValueOf;
        boolean zBooleanValue = ((Boolean) this.LIZ.f.LJIL.c).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPayMethodChange: needBatchQueryCashierInfo=");
        sb.append(zBooleanValue);
        ALogger.i("cjComponent", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            AbstractC21156117jw abstractC21156117jw = this.LIZ.f4438m;
            if (abstractC21156117jw != null) {
                lValueOf = Long.valueOf(abstractC21156117jw.LIZIZ());
            } else {
                lValueOf = null;
            }
            Iterable iterable = (Iterable) this.LIZ.f.LJIIJ.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                long jLIZIZ = ((AbstractC21156117jw) obj).LIZIZ();
                if (lValueOf == null || jLIZIZ != lValueOf.longValue()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((AbstractC21156117jw) it.next()).LJI()));
            }
            this.LIZ.d.LIZJ(Boolean.FALSE);
            Disposable disposableSubscribe = this.LIZ.dl1(1, arrayList2).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 291), 556), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 293), 560));
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZ.b);
            Intrinsics.checkNotNull(disposableSubscribe);
        } else {
            ((Map) this.LIZ.f.LJIJ.c).clear();
        }
        this.LIZ.f.LJJJJ.onNext(13);
    }

    public C21183417oL(C21157217k7 dialogContext) {
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.LIZ = dialogContext;
    }

    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onConfirm(IErrorInfo iErrorInfo) {
        String msg;
        if (iErrorInfo != null && iErrorInfo.getCode() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfirm: 打开收银台失败,退回两步提单, msg:");
        if (iErrorInfo != null) {
            msg = iErrorInfo.getMsg();
        } else {
            msg = null;
        }
        sb.append(msg);
        ALogger.i("cjComponent", StringBuilderCache.release(sb));
        this.LIZ.f.LIZ();
        this.LIZ.i.onNext(Unit.INSTANCE);
    }

    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onInitEnd(IErrorInfo iErrorInfo) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitEnd: errorCode: ");
        String msg = null;
        if (iErrorInfo != null) {
            numValueOf = Integer.valueOf(iErrorInfo.getCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", errorMsg: ");
        if (iErrorInfo != null) {
            msg = iErrorInfo.getMsg();
        }
        sb.append(msg);
        ALogger.d("cjComponent", StringBuilderCache.release(sb));
    }

    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onRefreshEnd(IErrorInfo iErrorInfo) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshEnd: errorCode: ");
        String msg = null;
        if (iErrorInfo != null) {
            numValueOf = Integer.valueOf(iErrorInfo.getCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", errorMsg: ");
        if (iErrorInfo != null) {
            msg = iErrorInfo.getMsg();
        }
        sb.append(msg);
        ALogger.d("cjComponent", StringBuilderCache.release(sb));
    }

    @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
    public final void onPayMsgUpdate(Map<PayMsg, ? extends Object> map) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPayMsgUpdate: ");
        sb.append(map);
        ALogger.i("cjComponent", StringBuilderCache.release(sb));
        HashMap map2 = new HashMap();
        PayMsg payMsg = PayMsg.BTN_DESC;
        Object obj2 = null;
        if (map != null) {
            obj = map.get(payMsg);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        Object obj3 = "";
        if (obj == null) {
            obj = "";
        }
        map2.put(payMsg, obj);
        PayMsg payMsg2 = PayMsg.PAY_AMOUNT;
        if (map != null) {
            obj2 = map.get(payMsg2);
        }
        if ((obj2 instanceof String) && obj2 != null) {
            obj3 = obj2;
        }
        map2.put(payMsg2, obj3);
        this.LIZ.q.LIZJ(map2);
    }
}
