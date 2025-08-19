package X;

import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771070U6k {
    public final GenericTemplate LIZ;
    public final GenericTemplate LIZIZ;
    public final C0U6I LIZJ;
    public final C771160U6t LIZLLL;

    public C771070U6k(GenericTemplate genericTemplate, GenericTemplate removeModel, C0U6I commonConfig, C771160U6t c771160U6t, int i) {
        c771160U6t = (i & 8) != 0 ? null : c771160U6t;
        Intrinsics.checkNotNullParameter(removeModel, "removeModel");
        Intrinsics.checkNotNullParameter(commonConfig, "commonConfig");
        this.LIZ = genericTemplate;
        this.LIZIZ = removeModel;
        this.LIZJ = commonConfig;
        this.LIZLLL = c771160U6t;
    }
}
