package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.closefriends.api.NewMomentFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0w6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1772210w6q {
    LiveData<List<String>> LIZ();

    int LIZIZ();

    Map<String, String> LIZJ(Activity activity, Map<String, String> map);

    boolean LIZLLL();

    DialogFragment LJ(FragmentManager fragmentManager, int i, List list, Function0 function0, String str, Function1 function1, Function1 function12);

    String LJFF(FragmentActivity fragmentActivity);

    int LJI();

    boolean LJII();

    Observable<Boolean> LJIIIIZZ();

    void LJIIIZ(FragmentManager fragmentManager, NewMomentFriendsManageParams newMomentFriendsManageParams, Function0<Unit> function0, boolean z);

    List<IMomentUser> getPartSeeUserList();

    boolean needShowPublishObdBlockDialogV2();
}
