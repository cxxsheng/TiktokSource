package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.privacy.model.UserSelectSceneConfig;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "UserSelectData.build()", imports = {""}))
/* renamed from: X.05pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1512405pH {
    public final Fragment LIZ;
    public final String LIZIZ;
    public final UserSelectSceneConfig LIZJ;
    public Function3<? super Integer, Object, ? super Boolean, Unit> LIZLLL;
    public Function3<? super Integer, ? super C01IZ, ? super Boolean, Unit> LJ;

    public C1512405pH(Fragment mFragment, String mEnterFrom, UserSelectSceneConfig userSelectSceneConfig) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        this.LIZ = mFragment;
        this.LIZIZ = mEnterFrom;
        this.LIZJ = userSelectSceneConfig;
    }
}
