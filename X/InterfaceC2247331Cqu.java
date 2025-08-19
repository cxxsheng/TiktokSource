package X;

import android.content.res.Configuration;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1Cqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2247331Cqu {
    void LIZ(Configuration configuration);

    void LIZIZ(User user);

    void LIZJ();

    void LJI(FragmentActivity fragmentActivity, String str, LifecycleOwner lifecycleOwner, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super Integer, Unit> function12, Function1<? super Integer, Unit> function13, Function0<Boolean> function02, C057X c057x);

    void onViewHolderSelected(int i);

    void unbind();
}
