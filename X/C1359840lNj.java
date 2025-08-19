package X;

import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.learning.page.XTabInterestSelectionDialogFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359840lNj extends QViewModel implements InterfaceC1359090lMW {
    public final MutableLiveData<Integer> a;
    public final MutableLiveData<List<Integer>> b;

    public C1359840lNj() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = new MutableLiveData<>();
        mutableLiveData.setValue(0);
    }

    @Override // X.InterfaceC1359090lMW
    public final void onItemClick(int i) {
        int iIntValue;
        C1359780lNd c1359780lNd = XTabInterestSelectionDialogFragment.Companion;
        c1359780lNd.getClass();
        List<Integer> list = XTabInterestSelectionDialogFragment.COLORS;
        int size = list.size();
        Integer value = this.a.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = i;
        }
        int i2 = (iIntValue + 1) % size;
        List<Integer> value2 = this.b.getValue();
        if (value2 != null) {
            int iIntValue2 = value2.get(i).intValue();
            c1359780lNd.getClass();
            int i3 = XTabInterestSelectionDialogFragment.LABEL_BG_DEFAULT_COLOR;
            Integer numValueOf = null;
            if (iIntValue2 != i3) {
                c1359780lNd.getClass();
                value2.set(i, Integer.valueOf(i3));
                MutableLiveData<Integer> mutableLiveData = this.a;
                if (mutableLiveData.getValue() != null) {
                    numValueOf = Integer.valueOf(r0.intValue() - 1);
                }
                mutableLiveData.setValue(numValueOf);
            } else {
                c1359780lNd.getClass();
                int iIntValue3 = list.get(i2).intValue();
                c1359780lNd.getClass();
                value2.set(i, Integer.valueOf(ColorUtils.setAlphaComponent(iIntValue3, XTabInterestSelectionDialogFragment.ALPHAS.get(i2).intValue())));
                MutableLiveData<Integer> mutableLiveData2 = this.a;
                Integer value3 = mutableLiveData2.getValue();
                if (value3 != null) {
                    numValueOf = Integer.valueOf(value3.intValue() + 1);
                }
                mutableLiveData2.setValue(numValueOf);
            }
        }
        MutableLiveData<List<Integer>> mutableLiveData3 = this.b;
        Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
        mutableLiveData3.setValue(mutableLiveData3.getValue());
    }
}
