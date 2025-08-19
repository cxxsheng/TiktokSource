package Y;

import X.C0RLL;
import X.C0RPQ;
import X.C0RZ0;
import X.C702060RYz;
import X.C705360Ret;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.ScanQRIntermediateScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AContinuationS665S0100000_16 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            default:
                return null;
        }
    }

    public AContinuationS665S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        ((C0RLL) aContinuationS665S0100000_16.l0).s0();
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        ((C0RLL) aContinuationS665S0100000_16.l0).s0();
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        ((C0RLL) aContinuationS665S0100000_16.l0).s0();
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        AVChallenge aVChallenge;
        ShortVideoContext shortVideoContext;
        if (task != null && (aVChallenge = (AVChallenge) task.getResult()) != null && (shortVideoContext = ((MvChoosePhotoScene) aContinuationS665S0100000_16.l0).shortVideoContext) != null) {
            shortVideoContext.LJL(aVChallenge);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        ArrayList<QRCodeItem> arrayList;
        ScanQRIntermediateScene scanQRIntermediateScene = ((C0RLL) aContinuationS665S0100000_16.l0).p;
        synchronized (scanQRIntermediateScene) {
            arrayList = scanQRIntermediateScene.l;
        }
        ScanQRIntermediateScene.LLJLLL(scanQRIntermediateScene, arrayList);
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        Function1 function1 = (Function1) aContinuationS665S0100000_16.l0;
        if (C0RZ0.LIZIZ) {
            return function1.invoke(C0RZ0.LIZJ);
        }
        return function1.invoke(task.getResult());
    }

    public static final Object then$7(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        Function1 function1 = (Function1) aContinuationS665S0100000_16.l0;
        if (C702060RYz.LIZIZ) {
            return function1.invoke(C702060RYz.LIZJ);
        }
        return function1.invoke(task.getResult());
    }

    public static final Object then$8(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ArrayList arrayList = (ArrayList) task.getResult();
        if (arrayList != null) {
            ((C705360Ret) aContinuationS665S0100000_16.l0).LJIIZILJ.addMultiImages(arrayList);
            return null;
        }
        return null;
    }

    public static final Object then$9(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        C0RPQ c0rpq;
        if (((Boolean) task.getResult()).booleanValue() && (c0rpq = (C0RPQ) aContinuationS665S0100000_16.l0) != null) {
            c0rpq.onSuccess();
        }
        return task.getResult();
    }

    public static final Object then$4(AContinuationS665S0100000_16 aContinuationS665S0100000_16, Task task) {
        ArrayList<QRCodeItem> arrayList;
        ScanQRIntermediateScene scanQRIntermediateScene = ((C0RLL) aContinuationS665S0100000_16.l0).p;
        synchronized (scanQRIntermediateScene) {
            arrayList = scanQRIntermediateScene.l;
        }
        if (arrayList.size() > 0) {
            ScanQRIntermediateScene scanQRIntermediateScene2 = ((C0RLL) aContinuationS665S0100000_16.l0).p;
            QRCodeItem qRCodeItem = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(qRCodeItem, "get(...)");
            scanQRIntermediateScene2.LLL(qRCodeItem);
        }
        return Unit.INSTANCE;
    }
}
