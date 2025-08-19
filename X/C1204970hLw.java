package X;

import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204970hLw extends BaseModule implements InterfaceC1204950hLu {
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        InterfaceC1205450hMi interfaceC1205450hMi;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC1205450hMi = (InterfaceC1205450hMi) interfaceC891850Ys0.LLZLI(InterfaceC1205450hMi.class)) != null) {
                interfaceC1205450hMi.LIZJ(this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        InterfaceC1205450hMi interfaceC1205450hMi;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
        if (interfaceC891850Ys0 != null && (interfaceC1205450hMi = (InterfaceC1205450hMi) interfaceC891850Ys0.LLZLI(InterfaceC1205450hMi.class)) != null) {
            interfaceC1205450hMi.LJ(this);
        }
    }

    @Override // X.InterfaceC1204950hLu
    public final void LJLJJI(String str, AiStreamState aiStreamState) {
        int i;
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        if (str != null && aiStreamState != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("search_id", str);
            linkedHashMap.put("stream_state", aiStreamState.name());
            if (aiStreamState != AiStreamState.NETWORK_ERROR && aiStreamState != AiStreamState.TIMEOUT) {
                i = 0;
            } else {
                i = 1;
            }
            linkedHashMap.put("is_error", Integer.valueOf(i));
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(linkedHashMap);
            if (jSONObjectMap2Json != null) {
                defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
            } else {
                defaultXReadableMapImpl = null;
            }
            EventCenter.enqueueEvent(new Event("search_ai_client_stream_state_change", jCurrentTimeMillis, defaultXReadableMapImpl));
        }
    }
}
