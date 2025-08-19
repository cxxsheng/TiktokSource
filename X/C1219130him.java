package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0him, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219130him {
    public final ViewGroup LIZ;
    public final RecyclerView LIZIZ;
    public final LinearLayoutManager LIZJ;
    public final int LIZLLL;
    public final HashMap<Integer, Boolean> LJ;
    public InterfaceC1219150hio LJFF;

    public static void LIZ(C1219130him c1219130him) {
        InterfaceC1219150hio interfaceC1219150hio = c1219130him.LJFF;
        int iFindFirstVisibleItemPosition = c1219130him.LIZJ.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = c1219130him.LIZJ.findLastVisibleItemPosition();
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(c1219130him.LIZ, rect);
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c1219130him.LIZIZ.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                View itemView = viewHolderFindViewHolderForAdapterPosition.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView, iArr);
                int height = iArr[1] + itemView.getHeight();
                Boolean bool = c1219130him.LJ.get(Integer.valueOf(iFindFirstVisibleItemPosition));
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                boolean zBooleanValue = bool.booleanValue();
                if (height > c1219130him.LIZLLL && itemView.getLocalVisibleRect(rect)) {
                    if (!zBooleanValue) {
                        c1219130him.LJ.put(Integer.valueOf(iFindFirstVisibleItemPosition), Boolean.TRUE);
                        if (interfaceC1219150hio != null) {
                            interfaceC1219150hio.LIZIZ(viewHolderFindViewHolderForAdapterPosition);
                        }
                    }
                } else if (zBooleanValue) {
                    c1219130him.LJ.put(Integer.valueOf(iFindFirstVisibleItemPosition), Boolean.FALSE);
                    if (interfaceC1219150hio != null) {
                        interfaceC1219150hio.LIZ(viewHolderFindViewHolderForAdapterPosition);
                    }
                }
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    public C1219130him(ViewGroup rootView, RecyclerView recyclerView, int i) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager layout = (LinearLayoutManager) layoutManager;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ = rootView;
        this.LIZIZ = recyclerView;
        this.LIZJ = layout;
        this.LIZLLL = i;
        this.LJ = new HashMap<>();
        this.LJFF = new InterfaceC1219150hio() { // from class: X.0hin
            @Override // X.InterfaceC1219150hio
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // X.InterfaceC1219150hio
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        };
    }
}
