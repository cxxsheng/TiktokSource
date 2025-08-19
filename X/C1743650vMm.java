package X;

import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743650vMm implements InterfaceC580460Miv {
    public final MessageTask LIZ;

    @Override // X.InterfaceC580460Miv
    public final void LJII() {
        MessageTask messageTask = this.LIZ;
        messageTask.getClass();
        MessageSender.LIZIZ(messageTask);
    }

    @Override // X.InterfaceC580460Miv
    public final void LIZLLL() {
        MessageTask messageTask = this.LIZ;
        messageTask.LJIILJJIL = -1;
        messageTask.LJIIL = false;
        messageTask.LJIILLIIL = 0L;
        messageTask.LJIILL = null;
        messageTask.LIZJ = null;
    }

    @Override // X.InterfaceC580460Miv
    public final C1743650vMm LIZIZ(List list) {
        this.LIZ.LIZJ = list;
        return this;
    }

    @Override // X.InterfaceC580460Miv
    public final C1743650vMm LJ(String str) {
        this.LIZ.LIZIZ = str;
        return this;
    }

    @Override // X.InterfaceC580460Miv
    public final C1743650vMm LJIIIIZZ(ReferenceInfo referenceInfo) {
        this.LIZ.LJIIJJI = referenceInfo;
        return this;
    }

    @Override // X.InterfaceC580460Miv
    public final C1743650vMm LIZJ(String str) {
        this.LIZ.LIZIZ = C1754620veT.LIZJ(str);
        return this;
    }

    @Override // X.InterfaceC580460Miv
    public final void LJFF(InterfaceC1709990uUU callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MessageTask messageTask = this.LIZ;
        messageTask.getClass();
        messageTask.LJIIJ = callback;
        MessageSender.LIZIZ(messageTask);
    }

    @Override // X.InterfaceC580460Miv
    public final C1743650vMm LJI(C1724660us9 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJIIIIZZ = params;
        return this;
    }

    public final C1743650vMm LJIIJ(C1733220v5x c1733220v5x) {
        List<? extends C1733220v5x> listListOf;
        MessageTask messageTask = this.LIZ;
        if (c1733220v5x != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1733220v5x);
        } else {
            listListOf = null;
        }
        messageTask.LIZJ = listListOf;
        return this;
    }

    public final C1743650vMm LJIIJJI(Map extMap) {
        Intrinsics.checkNotNullParameter(extMap, "extMap");
        this.LIZ.LJI = extMap;
        return this;
    }

    public C1743650vMm(Map<String, String> map) {
        MessageTask.LJIIZILJ++;
        this.LIZ = new MessageTask(map, MessageTask.LJIIZILJ);
    }

    public final void LJIIIZ(InterfaceC1754480veF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MessageTask messageTask = this.LIZ;
        messageTask.getClass();
        messageTask.LJIIL = true;
        messageTask.LJIIJ = callback;
        MessageSender.LIZIZ(messageTask);
    }

    @Override // X.InterfaceC580460Miv
    public final void LIZ(List<Message> list) {
        MessageTask messageTask = this.LIZ;
        messageTask.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            for (Message message : list) {
                Object contentObj = message.getContentObj();
                if ((contentObj instanceof C1733220v5x) && contentObj != null) {
                    arrayList.add(message);
                    arrayList2.add(contentObj);
                }
            }
        }
        messageTask.LJIILL = arrayList;
        messageTask.LIZJ = arrayList2;
    }
}
