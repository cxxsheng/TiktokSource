package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908000Zcx implements OnMessageListener {
    public final MessageHub a;
    public final Map<String, InterfaceC908010Zcy> b;
    public final Map<String, ArrayList<InterfaceC908010Zcy>> c;

    public final void LIZJ() {
        Iterator it = ((HashMap) this.c).keySet().iterator();
        while (it.hasNext()) {
            this.a.removeMessageListener((String) it.next(), this);
        }
        ((HashMap) this.b).clear();
        ((HashMap) this.c).clear();
    }

    public C908000Zcx(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
        this.b = new HashMap();
        this.c = new HashMap();
    }

    public final Map<String, InterfaceC908010Zcy> LIZIZ(List<String> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        HashMap map = new HashMap();
        for (Object obj : tags) {
            Object obj2 = ((HashMap) this.b).get(obj);
            if (obj2 != null) {
                map.put(obj, obj2);
            }
        }
        return map;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        ArrayList arrayList;
        if ((iMessage instanceof BaseLiveMessage) && (messageMethod = ((AbstractC1602990rhu) iMessage).getMessageMethod()) != null && (arrayList = (ArrayList) ((HashMap) this.c).get(messageMethod)) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC908010Zcy) it.next()).LIZ(iMessage);
            }
        }
    }

    public final void LIZ(List<? extends InterfaceC908010Zcy> units) {
        Intrinsics.checkNotNullParameter(units, "units");
        for (InterfaceC908010Zcy unit : units) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            if (!((HashMap) this.b).containsKey(unit.getTag())) {
                ((HashMap) this.b).put(unit.getTag(), unit);
                String messageMethod = unit.getMessageMethod();
                if (!((HashMap) this.c).containsKey(messageMethod)) {
                    this.a.addMessageListener(messageMethod, this);
                }
                HashMap map = (HashMap) this.c;
                ArrayList arrayList = (ArrayList) map.get(messageMethod);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(unit);
                map.put(messageMethod, arrayList);
            }
        }
    }
}
