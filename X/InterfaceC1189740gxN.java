package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.host.search.Word;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0gxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1189740gxN extends InterfaceC1019070cW6 {
    @Override // X.InterfaceC1019070cW6
    List<String> LJI();

    void LJIIL(FragmentActivity fragmentActivity, C1189710gxK c1189710gxK, Function2<? super List<Word>, ? super String, Unit> function2, Function1<? super Exception, Unit> function1);

    Map LJJIFFI(Activity activity);

    void LJJIIJZLJL(Context context, String str, C1189720gxL c1189720gxL, Function1<? super C1189720gxL, Unit> function1);
}
