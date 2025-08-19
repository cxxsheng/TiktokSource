package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.notice.api.TeenNoticeApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k8M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311870k8M extends ViewModel {
    public long a;
    public long b;
    public boolean c;
    public int d = 1;
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<C1305130jxU<BaseNotice>> h = new MutableLiveData<>();

    public final List<BaseNotice> al1() {
        List<BaseNotice> list;
        C1305130jxU<BaseNotice> value = this.h.getValue();
        if (value == null || (list = value.LIZIZ) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final void Yk1(List<? extends BaseNotice> list) {
        int i;
        MutableLiveData<Integer> mutableLiveData = this.f;
        boolean z = false;
        int i2 = 0;
        if (list != null && (!list.isEmpty())) {
            z = true;
        }
        if (z) {
            MutableLiveData<Integer> mutableLiveData2 = this.g;
            if (this.c) {
                i = 0;
            } else {
                i = -1;
            }
            mutableLiveData2.setValue(i);
        } else {
            i2 = -1;
        }
        mutableLiveData.setValue(i2);
    }

    public final void Zk1(int i, long j, long j2) {
        String strRelease;
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        int iLIZIZ2 = C1294110jfi.LIZIZ();
        int[] iArrLIZ = C10K4.LIZ(101);
        String strRelease2 = null;
        if (iArrLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        int[] iArrLIZ2 = C10K4.LIZ(LivePhotoEditExperiments.DEFAULT);
        if (iArrLIZ2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iArrLIZ2[0]);
            sb2.append('_');
            sb2.append(iArrLIZ2[1]);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        TeenNoticeApi.LIZ.getClass();
        TeenNoticeApi value = TeenNoticeApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        UiExtKt.LJFF(value.fetchNotice(j, j2, 20, 480, 0, 1, Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZIZ2), 1, strRelease, strRelease2, 1), new ALambdaS129S0101000_28(this, i, 11), new ALambdaS129S0101000_28(this, i, 12));
    }
}
