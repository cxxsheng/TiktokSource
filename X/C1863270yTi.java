package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConversationMessageListType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863270yTi extends ViewModel {
    public boolean d;
    public long e;
    public final MutableLiveData<List<Message>> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<IMError> c = new MutableLiveData<>();
    public String f = "";

    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk1() {
        this.b.setValue(Boolean.TRUE);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String conversationId = this.f;
        ConversationMessageListType type = ConversationMessageListType.OWNER_MESSAGE_LIST;
        long j = this.e;
        IPageRequestListener<List<? extends Message>> iPageRequestListener = new IPageRequestListener<List<? extends Message>>() { // from class: X.0yTh
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                this.a.c.setValue(iMError);
            }

            @Override // com.bytedance.im.core.client.callback.IPageRequestListener
            public final void onResult(List<? extends Message> list, long j2, boolean z) {
                boolean z2;
                List arrayList;
                boolean z3;
                List<? extends Message> list2 = list;
                C1863270yTi c1863270yTi = this.a;
                if (c1863270yTi.e != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1863270yTi.e = j2;
                c1863270yTi.d = z;
                ArrayList arrayList2 = new ArrayList();
                if (list2 != null) {
                    for (Message msg : list2) {
                        if (C539450Kyy.LIZLLL(msg)) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            boolean zLIZJ = C539450Kyy.LIZJ(msg);
                            if (C20456814uR.LIZIZ(msg) && !C539450Kyy.LIZ(msg) && !msg.isSelf()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (zLIZJ || z3) {
                            }
                        }
                        if (!msg.isRecalled() && !msg.isDeleted()) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (Intrinsics.areEqual(((Message) next).getUuid(), msg.getUuid())) {
                                    arrayList3.add(next);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                arrayList2.add(msg);
                            }
                        }
                    }
                }
                if (z2) {
                    List<Message> value = c1863270yTi.a.getValue();
                    if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList2.addAll(0, arrayList);
                }
                c1863270yTi.a.setValue(arrayList2);
                c1863270yTi.b.setValue(Boolean.FALSE);
            }
        };
        c20433414qfLIZ.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(type, "type");
        C20433614qh.LJ().getSpecifiedMessageList(conversationId, type, j, 30L, iPageRequestListener);
    }
}
