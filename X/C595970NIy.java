package X;

import X.C0NPE;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595970NIy<DTO, VO extends C0NPE> {
    public final int LIZ;
    public final Class<DTO> LIZIZ;
    public final Function1<DTO, VO> LIZJ;
    public final Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C595970NIy(int i, Class<DTO> dtoClazz, Function1<? super DTO, ? extends VO> transformer, Function2<? super Fragment, ? super C606080Nj9, ? extends C0NL6<? extends C0NPE>> creator) {
        Intrinsics.checkNotNullParameter(dtoClazz, "dtoClazz");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = i;
        this.LIZIZ = dtoClazz;
        this.LIZJ = transformer;
        this.LIZLLL = creator;
    }
}
