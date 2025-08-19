package X;

import X.C02E6;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.02iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C704302iE<T> extends C704402iF<T> {
    public final Keva LIZLLL;
    public final String LJ;
    public final Class<T> LJFF;

    @Override // X.C704402iF
    public final void LIZIZ(Object obj, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(property, "property");
        super.LIZIZ(obj, property, t2);
        C02E6.LIZIZ(this.LIZLLL, this.LJFF, this.LJ, t2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C704302iE(final Keva repo, final Class type, final String keyName, final Object obj) {
        super(new Function0<Object>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.backgroundplay.LazyKevaVar$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C02E6.LIZ(repo, type, keyName, obj);
            }
        });
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = repo;
        this.LJ = keyName;
        this.LJFF = type;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C704302iE(String repoName, String keyName, Class type, int i, int i2) {
        i = (i2 & 8) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        Intrinsics.checkNotNullParameter(type, "type");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, i);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, type, keyName, null);
    }
}
