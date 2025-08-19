package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;

/* renamed from: X.0RSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC700250RSa {
    MutableLiveData Ef();

    LiveData<CommonUiState> LJIILIIL();

    int Oa();

    void g3();

    MediatorLiveData getCategoryList();

    void wf0(StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest);
}
