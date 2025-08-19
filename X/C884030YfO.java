package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.HotspotConfig;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.hotspot.SearchMixBottomBarConfigFix;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884030YfO extends ViewModel {
    public String b;
    public final MutableLiveData<HotspotConfig> d;
    public final MutableLiveData<BottomBarConfig> e;
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();

    public final BottomBarConfig Yk1() {
        return this.e.getValue();
    }

    public C884030YfO() {
        new HashMap();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }

    public final void Zk1(BottomBarConfig bottomBarConfig) {
        if (((Boolean) SearchMixBottomBarConfigFix.LIZ.getValue()).booleanValue()) {
            C094Z.LJFF(this.e, bottomBarConfig);
        } else {
            this.e.postValue(bottomBarConfig);
        }
    }

    public final void al1(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length() == 0) {
            this.d.postValue(null);
            if (((Boolean) SearchMixBottomBarConfigFix.LIZ.getValue()).booleanValue()) {
                C094Z.LJFF(this.e, null);
            } else {
                this.e.postValue(null);
            }
        }
        if (!TextUtils.equals(value, this.a.getValue())) {
            SearchMediaCenter.LIZ.LJIIJJI();
            StringUtilsKt.isNonNullOrEmpty(this.b);
            this.b = this.a.getValue();
            this.a.postValue(value);
        }
    }
}
