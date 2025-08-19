package X;

import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0jPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284160jPf implements IConfigListener {
    public final Map<String, Boolean> a = new ConcurrentHashMap();
    public final Map<String, Boolean> b = new ConcurrentHashMap();
    public final List<String> c;
    public final List<String> d;
    public final List<String> e;
    public final List<String> f;
    public final Map<String, String> g;
    public volatile JSONObject h;

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
    }

    public C1284160jPf() {
        HashMap map = new HashMap();
        this.g = map;
        LinkedList linkedList = new LinkedList();
        this.c = linkedList;
        linkedList.addAll(Arrays.asList("battery", "smooth", "cpu", "disk", "memory", "thread", "fd", "page_load", "page_load_trace", "start", "start_trace", "traffic", "ui"));
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add("enable_upload");
        arrayList.add("drop_enable_upload");
        arrayList.add("serious_block_enable_upload");
        arrayList.add("block_enable_upload");
        arrayList.add("slow_method_enable_upload");
        LinkedList linkedList2 = new LinkedList();
        this.e = linkedList2;
        linkedList2.add("enable_perf_data_collect");
        LinkedList linkedList3 = new LinkedList();
        this.f = linkedList3;
        linkedList3.add("enable_exception_upload");
        map.put("enable_upload", "fps");
        map.put("drop_enable_upload", "fps_drop");
        map.put("block_enable_upload", "block_monitor");
        map.put("slow_method_enable_upload", "drop_frame_stack");
        map.put("serious_block_enable_upload", "serious_block_monitor");
        ((IConfigManager) ServiceManager.getService(IConfigManager.class)).registerConfigListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x016d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0162 A[SYNTHETIC] */
    @Override // com.bytedance.services.slardar.config.IConfigListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefresh(org.json.JSONObject r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284160jPf.onRefresh(org.json.JSONObject, boolean):void");
    }
}
