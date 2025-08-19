package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.List;

/* renamed from: X.0UCM, reason: invalid class name */
/* loaded from: classes11.dex */
public interface C0UCM extends InterfaceC383470Ety {
    C0RDW B4(int i);

    MutableLiveData Bf1(C0RDW c0rdw);

    void Cd0(Integer num, boolean z);

    void J71(C0RDW c0rdw, float f);

    MutableLiveData K40();

    int Pj1();

    MutableLiveData SK0(OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition);

    void WA(OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition, int i);

    void WF0(boolean z, C0RDW c0rdw, Long l);

    MutableLiveData bd1(C0RDW c0rdw);

    void cl(C0RDW c0rdw, boolean z);

    int getPageType();

    MutableLiveData gq0();

    boolean hasMore();

    MutableLiveData in0(C0RDW c0rdw);

    void jI(C0RDW c0rdw, boolean z);

    LiveData<Boolean> no();

    void of1(OptimizedRecordToolbarLocalPosition optimizedRecordToolbarLocalPosition);

    boolean p50(C0RDW c0rdw);

    boolean u6();

    void vR0(SmartImageView smartImageView, AbsToolbarItemConfiguration absToolbarItemConfiguration, List list);

    void vx0(boolean z);

    MutableLiveData x00(C0RDW c0rdw);
}
