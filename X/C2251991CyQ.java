package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251991CyQ {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Function2<View, SettingBottomPushSwitchDialog, Unit> LIZLLL;
    public final MutableLiveData<Integer> LJ;

    public C2251991CyQ() {
        throw null;
    }

    public final boolean LIZ() {
        Integer value = this.LJ.getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    public C2251991CyQ(String title, String str, Integer num, Function2 clickCallback, int i) {
        boolean z;
        str = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        num = (i & 8) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.LIZ = title;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = clickCallback;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.LJ = mutableLiveData;
        if (num != null) {
            num.intValue();
            mutableLiveData.setValue(num);
        }
    }
}
