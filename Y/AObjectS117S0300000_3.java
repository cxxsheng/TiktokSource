package Y;

import X.C075K;
import X.C075M;
import X.C07NL;
import X.C07NM;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AObjectS117S0300000_3 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS117S0300000_3 aObjectS117S0300000_3, Object obj) {
        Object data;
        KVData kVData = (KVData) obj;
        if (kVData != null && (data = kVData.getData()) != null && Intrinsics.areEqual(data, ((C075K) aObjectS117S0300000_3.l0).LJ)) {
            C075M c075m = (C075M) aObjectS117S0300000_3.l1;
            if (c075m != null) {
                c075m.LIZIZ();
            }
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            Context context = ((C075K) aObjectS117S0300000_3.l0).LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清晰度已切换至");
            sb.append(((VideoResolutionItem) aObjectS117S0300000_3.l2).getName());
            UIToastUtil.showTextToast$default(uIToastUtil, context, StringBuilderCache.release(sb), 0, false, false, 28, (Object) null);
        }
        C075K c075k = (C075K) aObjectS117S0300000_3.l0;
        c075k.LIZ.removeObserver(c075k.LJFF);
        C075K c075k2 = (C075K) aObjectS117S0300000_3.l0;
        c075k2.LIZ.removeObserver(c075k2.LJI);
    }

    public static final void onChanged$1(AObjectS117S0300000_3 aObjectS117S0300000_3, Object obj) {
        Object data;
        KVData kVData = (KVData) obj;
        if (kVData != null && (data = kVData.getData()) != null && Intrinsics.areEqual(data, ((C07NL) aObjectS117S0300000_3.l0).d)) {
            C07NM c07nm = (C07NM) aObjectS117S0300000_3.l1;
            if (c07nm != null) {
                c07nm.LIZIZ();
            }
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            FragmentActivity activityContext = ((C07NL) aObjectS117S0300000_3.l0).a.getPaidScopeDataProvider().getActivityContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清晰度已切换至");
            sb.append(((VideoResolutionItem) aObjectS117S0300000_3.l2).getName());
            UIToastUtil.showTextToast$default(uIToastUtil, (Context) activityContext, StringBuilderCache.release(sb), 0, false, false, 28, (Object) null);
        }
        ((C07NL) aObjectS117S0300000_3.l0).getDataCenter().removeObserver(((C07NL) aObjectS117S0300000_3.l0).e);
        ((C07NL) aObjectS117S0300000_3.l0).getDataCenter().removeObserver(((C07NL) aObjectS117S0300000_3.l0).f);
    }

    public AObjectS117S0300000_3(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
