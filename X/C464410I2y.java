package X;

import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser;
import com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C464410I2y implements C0I30<InterfaceC568000M9j> {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final InterfaceC567600M7v<InterfaceC568000M9j> LIZJ;
    public final C0M9A LIZLLL;
    public final Function2<Long, Long, Long> LJ;

    public C0I32<InterfaceC568000M9j> LIZIZ() {
        DefaultVideoCursorParser defaultVideoCursorParser = new DefaultVideoCursorParser(this.LIZ, this.LIZIZ, this.LIZJ);
        C0M9A c0m9a = this.LIZLLL;
        if (c0m9a != null) {
            defaultVideoCursorParser.LJIJI = c0m9a;
        }
        Function2<Long, Long, Long> function2 = this.LJ;
        if (function2 != null) {
            defaultVideoCursorParser.LJIJJ = function2;
        }
        return defaultVideoCursorParser;
    }

    @Override // X.C0I30
    public final C0I32<InterfaceC568000M9j> LIZ(C0M9M queryParam) {
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        int i = C464420I2z.LIZ[queryParam.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LIZIZ();
            }
            throw new NoWhenBranchMatchedException();
        }
        final boolean z = this.LIZ;
        final boolean z2 = this.LIZIZ;
        final InterfaceC567600M7v<InterfaceC568000M9j> interfaceC567600M7v = this.LIZJ;
        AbstractMediaCursorParser<InterfaceC568000M9j> abstractMediaCursorParser = new AbstractMediaCursorParser<InterfaceC568000M9j>(z, z2, interfaceC567600M7v) { // from class: X.0I2w
            @Override // com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser
            public final Object LJI(long j, String path) {
                long jLongValue;
                int iIntValue;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(path, "path");
                long j2 = LIZLLL().getLong(((Number) this.LJI.getValue()).intValue());
                int i2 = LIZLLL().getInt(((Number) this.LJIIIZ.getValue()).intValue());
                int i3 = LIZLLL().getInt(((Number) this.LJIIJ.getValue()).intValue());
                String string = LIZLLL().getString(((Number) this.LJIIL.getValue()).intValue());
                String string2 = LIZLLL().getString(((Number) this.LJIIIIZZ.getValue()).intValue());
                String string3 = LIZLLL().getString(((Number) this.LJIIZILJ.getValue()).intValue());
                String string4 = LIZLLL().getString(((Number) this.LJIILLIIL.getValue()).intValue());
                Integer numValueOf = null;
                if (((Number) this.LJIJ.getValue()).intValue() >= 0) {
                    numValueOf = Integer.valueOf(LIZLLL().getInt(((Number) this.LJIJ.getValue()).intValue()));
                }
                BuiltInMaterialType builtInMaterialType = BuiltInMaterialType.IMAGE;
                MediaType mediaType = MediaType.IMAGE;
                long jLJ = LJ();
                if (((Number) this.LJIILIIL.getValue()).intValue() >= 0 && (lValueOf = Long.valueOf(LIZLLL().getLong(((Number) this.LJIILIIL.getValue()).intValue()))) != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                return new MediaItemInternal(builtInMaterialType, mediaType, jLJ, jLongValue, j2, path, i2, i3, j, 0L, string4, string3, string, iIntValue, string2, LJFF(path), LIZJ(j2, path), 197120);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC567600M7v, "cursorParseFilter");
                MediaType mediaType = MediaType.IMAGE;
            }
        };
        C0M9A c0m9a = this.LIZLLL;
        if (c0m9a != null) {
            abstractMediaCursorParser.LJIJI = c0m9a;
        }
        Function2<Long, Long, Long> function2 = this.LJ;
        if (function2 == null) {
            return abstractMediaCursorParser;
        }
        abstractMediaCursorParser.LJIJJ = function2;
        return abstractMediaCursorParser;
    }

    public C464410I2y(boolean z, InterfaceC567600M7v cursorParseFilter, C0M9A c0m9a, Function2 function2) {
        Intrinsics.checkNotNullParameter(cursorParseFilter, "cursorParseFilter");
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = cursorParseFilter;
        this.LIZLLL = c0m9a;
        this.LJ = function2;
    }
}
