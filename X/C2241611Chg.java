package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1Chg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241611Chg extends BaseNoticeVM<C159N> {
    public int e = -1;
    public final Map<Integer, Integer> f = new LinkedHashMap();
    public List<C2241861Ci5> g;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C159N();
    }

    public final void fl1(int i, int i2, int i3, boolean z) {
        MutableLiveData<?> mutableLiveData;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        this.e = i;
        this.f.put(Integer.valueOf(i), Integer.valueOf(i3));
        C1364990lW2 c1364990lW2 = new C1364990lW2(i2, i3, i);
        String qualifiedName = Reflection.getOrCreateKotlinClass(C1364990lW2.class).getQualifiedName();
        if (qualifiedName != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = Zk1();
            MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk1.get(qualifiedName);
            if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                mutableLiveData2 = mutableLiveDataPutIfAbsent;
            }
            if ((mutableLiveData2 instanceof MutableLiveData) && (mutableLiveData = mutableLiveData2) != null) {
                C280560AsN.LIZIZ(mutableLiveData, c1364990lW2);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSelectGroup oldGroup: ");
        sb.append(i2);
        sb.append(" newGroup:");
        sb.append(i3);
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (z) {
            HashMap map = new HashMap();
            map.put("event_type", C20280414Gx.LIZ(i3));
            map.put("fans_num_5000", C2241851Ci4.LIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("select_notification_notice", map, "com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeFilterPopAVM", "com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeFilterPopAVM", "logSelectTab", "(I)V", "0");
        }
    }
}
