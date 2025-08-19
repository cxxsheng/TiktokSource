package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.horizon.music.MusicBeatsApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.114R, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114R {
    public final MusicBeatsApi LIZ;

    public C114R() {
        MusicBeatsApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(MusicBeatsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (MusicBeatsApi) objCreate;
    }
}
