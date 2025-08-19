package X;

import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.internal.fetcher.DefaultMaterialItemLocalFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567900M8z implements C0M95<InterfaceC568000M9j, C0IFC> {
    public final Function0<C0IFB> LIZ;
    public final Function0<C0I30<InterfaceC568000M9j>> LIZIZ;
    public final Function0<C0M9M> LIZJ;
    public final Function0<C0M9M> LIZLLL;
    public final C0M95<InterfaceC568000M9j, C0IFC> LJ;
    public final Lazy LJFF;

    public final DefaultMaterialItemLocalFetcher LIZIZ(Function0 function0) {
        C0M9M queryParam = (C0M9M) function0.invoke();
        C0IFB cursorProvider = this.LIZ.invoke();
        C0I30 cursorParserProvider = (C0I30) this.LJFF.getValue();
        Intrinsics.checkNotNullParameter(cursorProvider, "cursorProvider");
        Intrinsics.checkNotNullParameter(cursorParserProvider, "cursorParserProvider");
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        return new DefaultMaterialItemLocalFetcher(cursorProvider, cursorParserProvider, queryParam);
    }

    @Override // X.C0M95
    public final C0M96<InterfaceC568000M9j, C0IFC> LIZ(C0GRD sourceType, C567770M8m materialRange) {
        C0M96<InterfaceC568000M9j, C0IFC> c0m96LIZ;
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(materialRange, "materialRange");
        if (sourceType == BuiltInMaterialType.VIDEO) {
            c0m96LIZ = LIZIZ(this.LIZLLL);
        } else if (sourceType == BuiltInMaterialType.IMAGE) {
            c0m96LIZ = LIZIZ(this.LIZJ);
        } else {
            C0M95<InterfaceC568000M9j, C0IFC> c0m95 = this.LJ;
            if (c0m95 != null) {
                c0m96LIZ = c0m95.LIZ(sourceType, materialRange);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AlbumKit: FetcherProvider error, current source type is ");
            sb.append(sourceType);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        if (c0m96LIZ != null) {
            return c0m96LIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AlbumKit: FetcherProvider error, current source type is ");
        sb2.append(sourceType);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }

    public C567900M8z(Function0 cursorProvider, Function0 cursorParserProvider, Function0 imageQueryParamProvider, Function0 videoQueryParamProvider, C0M90 c0m90) {
        Intrinsics.checkNotNullParameter(cursorProvider, "cursorProvider");
        Intrinsics.checkNotNullParameter(cursorParserProvider, "cursorParserProvider");
        Intrinsics.checkNotNullParameter(imageQueryParamProvider, "imageQueryParamProvider");
        Intrinsics.checkNotNullParameter(videoQueryParamProvider, "videoQueryParamProvider");
        this.LIZ = cursorProvider;
        this.LIZIZ = cursorParserProvider;
        this.LIZJ = imageQueryParamProvider;
        this.LIZLLL = videoQueryParamProvider;
        this.LJ = c0m90;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 25));
    }
}
