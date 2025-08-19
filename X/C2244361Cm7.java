package X;

import android.content.Context;
import com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244361Cm7 implements InterfaceC2244381Cm9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final SettingSearchRootSectionType LJ;
    public final boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public Function1<? super Context, Unit> LJIIIIZZ;

    public C2244361Cm7() {
        throw null;
    }

    public C2244361Cm7(String title, String titlePinyin, String titlePinyinInitial, String path, SettingSearchRootSectionType sectionType, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titlePinyin, "titlePinyin");
        Intrinsics.checkNotNullParameter(titlePinyinInitial, "titlePinyinInitial");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.LIZ = title;
        this.LIZIZ = titlePinyin;
        this.LIZJ = titlePinyinInitial;
        this.LIZLLL = path;
        this.LJ = sectionType;
        this.LJFF = z;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = null;
    }
}
