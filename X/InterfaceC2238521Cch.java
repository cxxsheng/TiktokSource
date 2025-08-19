package X;

import android.view.View;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtListState;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtListType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1Cch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2238521Cch {
    void LIZ(String str);

    void LIZIZ(List<String> list);

    void LIZJ(C2238481Ccd c2238481Ccd);

    void LIZLLL(Function1<? super AtListState, Unit> function1);

    void LJ(List<String> list);

    List<User> getAllUsers();

    AtListType getListType();

    View getView();
}
