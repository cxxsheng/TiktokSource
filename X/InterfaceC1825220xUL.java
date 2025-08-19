package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0xUL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1825220xUL<DATA> {
    MutableLiveData AC();

    LiveData<CommonUiState> LJIILIIL();

    Pair<CommonDataState, Integer> Uz0(DATA data, boolean z);

    MutableLiveData Y40();

    int Zg(DATA data);

    MutableLiveData ax();

    LiveData<C702950Rb0<DATA>> fK();

    LiveData<List<DATA>> getListData();

    MutableLiveData ji1();

    void loadData(String str);

    void requestSelectSticker(C709000Rkl<DATA> c709000Rkl);
}
