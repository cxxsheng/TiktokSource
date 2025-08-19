package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.model.AutoNewNodeMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0N7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592960N7j extends ViewModel {
    public boolean c;
    public String g;
    public Long i;
    public String a = "1099,1031";
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final Set<String> d = new LinkedHashSet();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<C583870MoQ> f = new MutableLiveData<>();
    public final AutoNewNodeMap h = new AutoNewNodeMap();

    public final HashMap<String, String> Yk1() {
        long jLongValue;
        Long l = this.i;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("res_version", String.valueOf(jLongValue)), TuplesKt.to("is_native_mall", ProfileManager.VERSION));
    }
}
