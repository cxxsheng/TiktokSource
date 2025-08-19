package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;

/* renamed from: X.0RGC, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RGC {
    void LIZJ();

    MutableLiveData LIZLLL();

    void hideKeyboard();

    LiveData<SearchPropMobEvent> observerSearchMobEvent();

    void requestFocus();
}
