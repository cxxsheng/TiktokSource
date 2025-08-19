package X;

import android.content.Context;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452990nny {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final CommonAlertDialog LIZ(Context context, InterfaceC1818706xa cancelListener, InterfaceC1818706xa okListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        Intrinsics.checkNotNullParameter(okListener, "okListener");
        C1263404qD c1263404qD = new C1263404qD();
        c1263404qD.LIZIZ = "暂不缓存";
        c1263404qD.LIZJ = cancelListener;
        C1263404qD c1263404qD2 = new C1263404qD();
        c1263404qD2.LIZIZ = "继续缓存";
        c1263404qD2.LIZJ = okListener;
        List<? extends C1263404qD> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
        C1872707Fa c1872707Fa = new C1872707Fa(context);
        c1872707Fa.LIZJ = "您当前正在使用移动网络，是否继续缓存？";
        c1872707Fa.LJFF = listListOf;
        return c1872707Fa.LIZ();
    }
}
