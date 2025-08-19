package X;

import android.graphics.Bitmap;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.cut_ui_impl.textedit.PlayerTextThumbCreator$getThumb$1;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0bJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973010bJo {
    public final HandlerC973000bJn LIZ;
    public int LIZIZ;
    public List<C1113820eyv> LIZJ;
    public C1378270lrS LIZLLL;
    public InterfaceC972620bJB LJ;
    public final HashMap<String, Bitmap> LJFF = new HashMap<>();

    public C973010bJo() {
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0bJn
            public final WeakReference<C973010bJo> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (this.r.get() != null && msg.what == 1000) {
                    C973010bJo c973010bJo = this.r.get();
                    Intrinsics.checkNotNull(c973010bJo);
                    C973010bJo c973010bJo2 = c973010bJo;
                    Intrinsics.checkNotNullExpressionValue(c973010bJo2, "!!");
                    c973010bJo2.LIZIZ++;
                    C973010bJo c973010bJo3 = this.r.get();
                    Intrinsics.checkNotNull(c973010bJo3);
                    Intrinsics.checkNotNullExpressionValue(c973010bJo3, "creatorObj.get()!!");
                    int i = c973010bJo3.LIZIZ;
                    C973010bJo c973010bJo4 = this.r.get();
                    Intrinsics.checkNotNull(c973010bJo4);
                    Intrinsics.checkNotNullExpressionValue(c973010bJo4, "creatorObj.get()!!");
                    List<C1113820eyv> list = c973010bJo4.LIZJ;
                    Intrinsics.checkNotNull(list);
                    if (i == list.size()) {
                        C973010bJo c973010bJo5 = this.r.get();
                        Intrinsics.checkNotNull(c973010bJo5);
                        Intrinsics.checkNotNullExpressionValue(c973010bJo5, "creatorObj.get()!!");
                        if (c973010bJo5.LJ != null) {
                            C973010bJo c973010bJo6 = this.r.get();
                            Intrinsics.checkNotNull(c973010bJo6);
                            Intrinsics.checkNotNullExpressionValue(c973010bJo6, "creatorObj.get()!!");
                            InterfaceC972620bJB interfaceC972620bJB = c973010bJo6.LJ;
                            Intrinsics.checkNotNull(interfaceC972620bJB);
                            C973010bJo c973010bJo7 = this.r.get();
                            Intrinsics.checkNotNull(c973010bJo7);
                            Intrinsics.checkNotNullExpressionValue(c973010bJo7, "creatorObj.get()!!");
                            interfaceC972620bJB.LIZ(c973010bJo7.LJFF);
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PlayerTextThumbCreator_<init>");
        this.LIZ = (HandlerC973000bJn) transmitHandler;
    }

    public final void LIZ(List dataList, int i, int i2, C1377970lqy c1377970lqy) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (this.LIZLLL == null || dataList.isEmpty()) {
            return;
        }
        this.LJ = c1377970lqy;
        this.LIZJ = dataList;
        this.LIZIZ = 0;
        int size = dataList.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = (int) ((C1113820eyv) dataList.get(i3)).LJFF;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PlayerTextThumbCreator$getThumb$1(this, iArr, i, i2, null), 2, null);
    }
}
