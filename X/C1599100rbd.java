package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EggItem;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1599100rbd extends AbstractC1599010rbU<C1599120rbf> {
    public final InterfaceC1599000rbT<C1599120rbf> LIZJ;
    public final BarrageWidgetContext LIZLLL;
    public final Deque<C1599120rbf> LJ;

    @Override // X.AbstractC1599010rbU
    public InterfaceC1599000rbT<C1599120rbf> LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1599010rbU
    public final Queue<C1599120rbf> LJII() {
        return this.LJ;
    }

    @Override // X.AbstractC1599010rbU
    public final C1599120rbf LJIIIZ() {
        return this.LJ.pollFirst();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(C1599120rbf danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        this.LJ.add(danmaku);
        LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1599100rbd(InterfaceC1599000rbT<C1599120rbf> danmakuReceiver, BarrageWidgetContext barrageWidgetContext) {
        Deque<C1599120rbf> linkedList;
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = danmakuReceiver;
        this.LIZLLL = barrageWidgetContext;
        C1599140rbh value = C1599130rbg.LIZ.getValue();
        if (value.LIZ.booleanValue()) {
            linkedList = new LimitQueue<>(value.LIZJ);
        } else {
            linkedList = new LinkedList<>();
        }
        this.LJ = linkedList;
    }

    @Override // X.AbstractC1599010rbU
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C1599120rbf data, InterfaceC1598320raN<C1599120rbf> notifier) {
        int size;
        BarrageWidgetContext barrageWidgetContext;
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        ChatCarnivalMessage value;
        List<EggItem> list;
        EggItem eggItem;
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs2;
        ChatCarnivalMessage value2;
        List<EggItem> list2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        boolean z = false;
        int i = data.LIZ;
        BarrageWidgetContext barrageWidgetContext2 = this.LIZLLL;
        if (barrageWidgetContext2 != null && (interfaceC1162704ZyGs2 = barrageWidgetContext2.gs()) != null && (value2 = interfaceC1162704ZyGs2.getValue()) != null && (list2 = value2.o) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (i < size && (barrageWidgetContext = this.LIZLLL) != null && (interfaceC1162704ZyGs = barrageWidgetContext.gs()) != null && (value = interfaceC1162704ZyGs.getValue()) != null && (list = value.o) != null && (eggItem = (EggItem) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            long j = eggItem.e;
            C21247717yi c21247717yi = EggItem.g;
            if (j == EggItem.h) {
                z = true;
            }
            data.LIZJ = z;
            LJIIL(data, eggItem.b, UtilityKotlinExtentionsKt.LJIIJ((int) eggItem.d), UtilityKotlinExtentionsKt.LJIIJ((int) eggItem.c));
        }
    }

    public final void LJIIL(final C1599120rbf data, IImageModel iImageModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZJ) {
            data.LJ = LiveImageUtils.LJ(true, iImageModel);
            data.LJFF = new C959960ayl(i, i2);
            data.LIZJ = true;
            this.LIZIZ.LIZ(data);
            return;
        }
        data.LIZJ = false;
        ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(iImageModel, new InterfaceC915670ZpK() { // from class: X.0rbb
            @Override // X.InterfaceC915670ZpK
            public final void LIZ(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && !bitmap.isRecycled() && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true)) != null && !bitmapCopy.isRecycled()) {
                    C1599120rbf c1599120rbf = data;
                    if ((c1599120rbf instanceof C1599120rbf) && c1599120rbf != null) {
                        c1599120rbf.LJI = bitmapCopy;
                    }
                    this.LIZIZ.LIZ(c1599120rbf);
                }
            }
        });
    }
}
