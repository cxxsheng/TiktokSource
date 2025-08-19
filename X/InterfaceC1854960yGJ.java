package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.List;
import java.util.Map;

/* renamed from: X.0yGJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1854960yGJ {
    AbstractC1855290yGq LIZ();

    MutableLiveData LIZJ();

    MutableLiveData LJ();

    MutableLiveData LJFF(String str, boolean z, boolean z2);

    String LJI(String str, boolean z);

    MutableLiveData<String> LJIIIZ();

    MutableLiveData LJIIJJI(String str);

    C1855920yHr LJIILLIIL();

    Map<String, ChatRelation> LJIJ(ActivityType activityType, int i);

    boolean LJIJI(int i, String str);

    MutableLiveData LJIJJLI(String str, boolean z);

    C1855180yGf LJIL(boolean z, boolean z2);

    MutableLiveData LJJIII();

    MutableLiveData LJJIIJ(String str, boolean z);

    MutableLiveData LJJIIJZLJL();

    MutableLiveData LJJIIZI(boolean z);

    MutableLiveData LJJIJIIJIL();

    ChatRelation LJJIJIL(String str);

    List<C536801wJ> getTaskList();

    C1854690yFs getUIConfig();
}
