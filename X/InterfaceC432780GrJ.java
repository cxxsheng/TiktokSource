package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0GrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC432780GrJ {
    MvApi LIZ();

    void LIZIZ(Activity activity);

    void LIZJ(Activity activity, NewMvItem newMvItem, Function1<? super Boolean, Unit> function1, String str, Bundle bundle);

    void LIZLLL(Context context, InterfaceC433860Gt3 interfaceC433860Gt3);

    void LJ(Context context, User user);

    void LJFF(String str, Map<String, String> map, boolean z);

    C434090GtQ LJI();
}
