package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;

/* renamed from: X.0xUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1825430xUg<DATA> extends InterfaceC1825220xUL<DATA> {
    MutableLiveData G3();

    void Jw0(C0G6P c0g6p);

    LiveData<String> QZ();

    AbstractC1825360xUZ U41();

    MutableLiveData Up();

    MutableLiveData b51();

    void dd0(String str);

    LiveData<SearchPropMobEvent> getMobData();

    LiveData<Triple<String, String, List<Pair<String, Long>>>> hE0();

    void setEnterMethod(String str);

    void wn();
}
