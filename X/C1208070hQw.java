package X;

import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208070hQw {
    public final Activity LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final View LIZLLL;
    public final List<C1208080hQx<C1208070hQw>> LJ;
    public final View LJFF;
    public final C1208010hQq LJI;
    public PopupWindow LJII;
    public final Function0<Unit> LJIIIIZZ;

    public C1208070hQw() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208070hQw)) {
            return false;
        }
        C1208070hQw c1208070hQw = (C1208070hQw) obj;
        return Intrinsics.areEqual(this.LIZ, c1208070hQw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1208070hQw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1208070hQw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1208070hQw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1208070hQw.LJ) && Intrinsics.areEqual(this.LJFF, c1208070hQw.LJFF) && Intrinsics.areEqual(this.LJI, c1208070hQw.LJI) && Intrinsics.areEqual(this.LJII, c1208070hQw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1208070hQw.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        PopupWindow popupWindow = this.LJII;
        int iHashCode2 = (iHashCode + (popupWindow == null ? 0 : popupWindow.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIIZZ;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPopupContext(activity=");
        sb.append(this.LIZ);
        sb.append(", topRawPair=");
        sb.append(this.LIZIZ);
        sb.append(", bottomRawPair=");
        sb.append(this.LIZJ);
        sb.append(", anchorView=");
        sb.append(this.LIZLLL);
        sb.append(", menuInfoList=");
        sb.append(this.LJ);
        sb.append(", rootView=");
        sb.append(this.LJFF);
        sb.append(", uiStyle=");
        sb.append(this.LJI);
        sb.append(", popupWindow=");
        sb.append(this.LJII);
        sb.append(", onShow=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1208070hQw(FragmentActivity activity, Pair topRawPair, Pair bottomRawPair, View anchorView, List menuInfoList, View rootView, C1208010hQq uiStyle, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(topRawPair, "topRawPair");
        Intrinsics.checkNotNullParameter(bottomRawPair, "bottomRawPair");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(menuInfoList, "menuInfoList");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.LIZ = activity;
        this.LIZIZ = topRawPair;
        this.LIZJ = bottomRawPair;
        this.LIZLLL = anchorView;
        this.LJ = menuInfoList;
        this.LJFF = rootView;
        this.LJI = uiStyle;
        this.LJII = null;
        this.LJIIIIZZ = function0;
    }
}
