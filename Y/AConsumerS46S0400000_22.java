package Y;

import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.model.ErrorBackendItem;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes16.dex */
public class AConsumerS46S0400000_22 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS46S0400000_22 aConsumerS46S0400000_22, Object obj) {
        Object data;
        BackendItem backendItem = (BackendItem) obj;
        if (backendItem instanceof ErrorBackendItem) {
            Function2 function2 = (Function2) aConsumerS46S0400000_22.l0;
            if (function2 != null) {
                ErrorBackendItem errorBackendItem = (ErrorBackendItem) backendItem;
                function2.invoke(Long.valueOf(errorBackendItem.errorCode), errorBackendItem.errorMsg);
            }
            Function0 function0 = (Function0) aConsumerS46S0400000_22.l1;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (backendItem != null && (data = backendItem.getData((Class) aConsumerS46S0400000_22.l2)) != null) {
            Function3 function3 = (Function3) aConsumerS46S0400000_22.l3;
            if (function3 == null) {
                return;
            }
            function3.invoke(data, null, backendItem);
            return;
        }
        Function0 function02 = (Function0) aConsumerS46S0400000_22.l1;
        if (function02 != null) {
            function02.invoke();
        }
        Function2 function22 = (Function2) aConsumerS46S0400000_22.l0;
        if (function22 == null) {
            return;
        }
        function22.invoke(0L, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$1(Y.AConsumerS46S0400000_22 r6, java.lang.Object r7) {
        /*
            com.bytedance.android.livesdkapi.model.BackendGeneratedData r7 = (com.bytedance.android.livesdkapi.model.BackendGeneratedData) r7
            r5 = 0
            if (r7 == 0) goto L2f
            java.lang.Object r0 = r6.l0
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Object r1 = r7.getTypedData(r0)
            java.lang.Object r0 = r6.l0
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Long r0 = r7.getTypedErrorCode(r0)
            if (r0 == 0) goto L30
            long r3 = r0.longValue()
        L1b:
            java.lang.Object r0 = r6.l0
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.String r2 = r7.getTypedErrorMsgMap(r0)
            if (r1 == 0) goto L35
            java.lang.Object r0 = r6.l3
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            if (r0 == 0) goto L2e
            r0.invoke(r1, r7, r5)
        L2e:
            return
        L2f:
            r1 = r5
        L30:
            r3 = 0
            if (r7 != 0) goto L1b
            r2 = r5
        L35:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L3e
            r0.invoke()
        L3e:
            java.lang.Object r1 = r6.l2
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            if (r1 == 0) goto L2e
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1.invoke(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS46S0400000_22.accept$1(Y.AConsumerS46S0400000_22, java.lang.Object):void");
    }

    public static final void accept$2(AConsumerS46S0400000_22 aConsumerS46S0400000_22, Object obj) {
        List dataList;
        BackendItem backendItem = (BackendItem) obj;
        if (backendItem instanceof ErrorBackendItem) {
            Function2 function2 = (Function2) aConsumerS46S0400000_22.l0;
            if (function2 != null) {
                ErrorBackendItem errorBackendItem = (ErrorBackendItem) backendItem;
                function2.invoke(Long.valueOf(errorBackendItem.errorCode), errorBackendItem.errorMsg);
            }
            Function0 function0 = (Function0) aConsumerS46S0400000_22.l1;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (backendItem != null && (dataList = backendItem.getDataList((Class) aConsumerS46S0400000_22.l2)) != null) {
            Function3 function3 = (Function3) aConsumerS46S0400000_22.l3;
            if (function3 == null) {
                return;
            }
            function3.invoke(dataList, null, backendItem);
            return;
        }
        Function0 function02 = (Function0) aConsumerS46S0400000_22.l1;
        if (function02 != null) {
            function02.invoke();
        }
        Function2 function22 = (Function2) aConsumerS46S0400000_22.l0;
        if (function22 == null) {
            return;
        }
        function22.invoke(0L, "errorMsg");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$3(Y.AConsumerS46S0400000_22 r6, java.lang.Object r7) {
        /*
            com.bytedance.android.livesdkapi.model.BackendGeneratedData r7 = (com.bytedance.android.livesdkapi.model.BackendGeneratedData) r7
            r5 = 0
            if (r7 == 0) goto L2f
            java.lang.Object r0 = r6.l0
            java.lang.Class r0 = (java.lang.Class) r0
            java.util.List r1 = r7.getTypedDataList(r0)
            java.lang.Object r0 = r6.l0
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Long r0 = r7.getTypedErrorCode(r0)
            if (r0 == 0) goto L30
            long r3 = r0.longValue()
        L1b:
            java.lang.Object r0 = r6.l0
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.String r2 = r7.getTypedErrorMsgMap(r0)
            if (r1 == 0) goto L35
            java.lang.Object r0 = r6.l3
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            if (r0 == 0) goto L2e
            r0.invoke(r1, r7, r5)
        L2e:
            return
        L2f:
            r1 = r5
        L30:
            r3 = 0
            if (r7 != 0) goto L1b
            r2 = r5
        L35:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L3e
            r0.invoke()
        L3e:
            java.lang.Object r1 = r6.l2
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            if (r1 == 0) goto L2e
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1.invoke(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS46S0400000_22.accept$3(Y.AConsumerS46S0400000_22, java.lang.Object):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AConsumerS46S0400000_22(java.lang.Class r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function3 r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            switch(r6) {
                case 0: goto L12;
                case 1: goto L5;
                case 2: goto L12;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            r0.l2 = r4
            r0.l3 = r5
        Le:
            r0.<init>()
            return
        L12:
            r0 = r1
            r0.l0 = r4
            r0.l1 = r3
            r0.l2 = r2
            r0.l3 = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS46S0400000_22.<init>(java.lang.Class, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, int):void");
    }
}
