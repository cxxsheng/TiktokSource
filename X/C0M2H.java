package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2H, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2H {
    public static final MixVideoParam LIZ(FragmentActivity fragmentActivity) {
        Object obj;
        CompilationPageParam compilationPageParam;
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        MixVideoParam mixVideoParam = (MixVideoParam) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) fragmentActivity, "mix_video_list_params", 35)).getValue();
        if (mixVideoParam == null) {
            Map map = (Map) ((LinkedHashMap) C564150Lxi.a).get(C551480LdH.LIZ(fragmentActivity));
            if (map != null) {
                obj = map.get(DetailFeedParam.NAME);
            } else {
                obj = null;
            }
            if (!(obj instanceof CompilationPageParam) || (compilationPageParam = (CompilationPageParam) obj) == null) {
                return null;
            }
            return compilationPageParam.getMixParam();
        }
        return mixVideoParam;
    }
}
