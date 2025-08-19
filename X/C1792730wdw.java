package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.ad.personality.PersonalityAdApi;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792730wdw {
    public static final BehaviorSubject<Boolean> LIZ;
    public static final PersonalityAdApi LIZIZ;
    public static Disposable LIZJ;

    static {
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LIZ = behaviorSubjectCreate;
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ad.zijieapi.com").build().create(PersonalityAdApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (PersonalityAdApi) objCreate;
    }
}
