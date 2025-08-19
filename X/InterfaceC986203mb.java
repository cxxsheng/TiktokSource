package X;

import android.content.res.Configuration;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.List;

/* renamed from: X.03mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public interface InterfaceC986203mb {
    void FI(int i);

    boolean Js(FamiliarFeed familiarFeed);

    void Nr0(FamiliarFeed familiarFeed);

    void OI0(View view, int[] iArr);

    MutableLiveData Q30();

    boolean R80(int i, FamiliarFeed familiarFeed);

    boolean cF();

    boolean deleteItemByUid(String str);

    void eV(View view);

    MutableLiveData gO();

    int getItemCount();

    List<FamiliarFeed> getItems();

    boolean iD(String str);

    void k40();

    void q81(Configuration configuration);

    MutableLiveData rc0();

    void rh0(int i, int[] iArr);

    boolean u11();

    QArchLiveData<Configuration> x20();

    LiveData<Integer> zb();
}
