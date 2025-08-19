package X;

import X.C1596880rY3;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.live.richcontent.model.style.ImageStyle;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1596830rXy<T extends C1596880rY3> implements InterfaceC1593020rRp<T> {
    public static final ImageStyle LIZ = new ImageStyle(null, 0, 0, 0.0f, 0, 0, null, null, null, 0, 0, null, 0, 0, 0, 2097151);

    @Override // X.InterfaceC1593020rRp
    public final List LJFF(InterfaceC1589480rM7 interfaceC1589480rM7) {
        C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
        Intrinsics.checkNotNullParameter(content, "content");
        return CollectionsKt__CollectionsJVMKt.listOf(content.LIZJ());
    }

    @Override // X.InterfaceC1593020rRp
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public String LJI(T content) {
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        ImageStyle imageStyleLIZLLL = content.LIZLLL();
        if (imageStyleLIZLLL == null || (str = imageStyleLIZLLL.LJIIIIZZ) == null || TextUtils.isEmpty(str)) {
            return "$";
        }
        return str;
    }

    @Override // X.InterfaceC1593020rRp
    public final void LJ(InterfaceC1596820rXx editor, InterfaceC1589480rM7 content) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(content, "content");
    }

    @Override // X.InterfaceC1593020rRp
    public final void LIZJ(InterfaceC1596820rXx editor, InterfaceC1589480rM7 interfaceC1589480rM7) {
        C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC1586960rI3 interfaceC1586960rI3LIZIZ = content.LIZIZ();
        if (interfaceC1586960rI3LIZIZ != null) {
            editor.LIZIZ(content, new C1595930rWW(interfaceC1586960rI3LIZIZ));
        }
    }

    @Override // X.InterfaceC1593020rRp
    public final void LIZ(C1592990rRm editor, InterfaceC1589480rM7 interfaceC1589480rM7, C039O resourceInfo) {
        C1596900rY5 c1596900rY5;
        C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        ImageStyle imageStyleLIZLLL = content.LIZLLL();
        if (imageStyleLIZLLL == null) {
            imageStyleLIZLLL = LIZ;
        }
        ImageStyle.PlaceHolderType placeHolderType = imageStyleLIZLLL.LJI;
        ImageStyle imageStyleLIZLLL2 = content.LIZLLL();
        if (imageStyleLIZLLL2 == null) {
            imageStyleLIZLLL2 = LIZ;
        }
        if (placeHolderType != imageStyleLIZLLL2.LJII) {
            ImageStyle imageStyleLIZLLL3 = content.LIZLLL();
            if (imageStyleLIZLLL3 == null) {
                imageStyleLIZLLL3 = LIZ;
            }
            int i = C1596060rWj.LIZIZ[imageStyleLIZLLL3.LJII.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c1596900rY5 = new C1596900rY5();
                        C1596870rY2.LIZ(c1596900rY5, imageStyleLIZLLL3);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c1596900rY5 = new C1596900rY5();
                }
            } else {
                c1596900rY5 = null;
            }
            editor.LIZ(content, c1596900rY5);
        }
    }

    @Override // X.InterfaceC1593020rRp
    public final void LIZLLL(InterfaceC1596820rXx editor, InterfaceC1589480rM7 interfaceC1589480rM7, C039O resourceInfo) {
        C1596900rY5 c1596900rY5;
        C1596880rY3 content = (C1596880rY3) interfaceC1589480rM7;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        ImageStyle imageStyleLIZLLL = content.LIZLLL();
        if (imageStyleLIZLLL == null) {
            imageStyleLIZLLL = LIZ;
        }
        int i = C1596060rWj.LIZ[imageStyleLIZLLL.LJI.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c1596900rY5 = new C1596900rY5();
                    C1596870rY2.LIZ(c1596900rY5, imageStyleLIZLLL);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c1596900rY5 = new C1596900rY5();
            }
        } else {
            c1596900rY5 = null;
        }
        editor.LIZ(content, c1596900rY5);
    }

    @Override // X.InterfaceC1593020rRp
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(InterfaceC1596820rXx editor, T content, C039O resourceInfo, Drawable drawable) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageStyle imageStyleLIZLLL = content.LIZLLL();
        if (imageStyleLIZLLL == null) {
            imageStyleLIZLLL = LIZ;
        }
        C1602220rgf c1602220rgf = new C1602220rgf(drawable);
        C1596870rY2.LIZIZ(c1602220rgf, imageStyleLIZLLL, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        editor.LIZ(content, c1602220rgf);
    }
}
