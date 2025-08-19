package X;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;

/* renamed from: X.0kRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1323980kRt {
    public View LIZ;
    public InterfaceC1324000kRv LIZIZ;
    public final int LIZJ = Build.VERSION.SDK_INT;

    public final View LIZ() {
        InterfaceC1324000kRv interfaceC1324000kRv = this.LIZIZ;
        if (interfaceC1324000kRv == null) {
            return this.LIZ;
        }
        return interfaceC1324000kRv.LJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean LIZIZ() {
        View viewLIZ = LIZ();
        if (viewLIZ == 0) {
            return false;
        }
        if (viewLIZ.getTag() instanceof InterfaceC1324010kRw) {
            return ((InterfaceC1324010kRw) viewLIZ.getTag()).isTop();
        }
        if (viewLIZ instanceof AdapterView) {
            AdapterView adapterView = (AdapterView) viewLIZ;
            int firstVisiblePosition = adapterView.getFirstVisiblePosition();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(adapterView, 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (firstVisiblePosition != 0 || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() != 0)) {
                return false;
            }
            return true;
        }
        if (viewLIZ instanceof ScrollView) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewLIZ) > 0) {
                return false;
            }
            return true;
        }
        if (viewLIZ instanceof InterfaceC1323950kRq) {
            return ((InterfaceC1323950kRq) viewLIZ).isTop();
        }
        if (viewLIZ instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) viewLIZ;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                    if (iFindFirstVisibleItemPosition != 0) {
                        return false;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getTop() < ((ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams()).topMargin) {
                        return false;
                    }
                }
            } else {
                if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                    return false;
                }
                int i = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)[0];
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                    if (i != 0) {
                        return false;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getTop() < ((ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getLayoutParams()).topMargin) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (viewLIZ instanceof WebView) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewLIZ) > 0) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("scrollableView must be a instance of AdapterView|ScrollView|RecyclerView");
    }

    public final void LIZJ(int i, int i2, int i3) {
        KeyEvent.Callback callbackLIZ = LIZ();
        if (callbackLIZ instanceof AbsListView) {
            AbsListView absListView = (AbsListView) callbackLIZ;
            if (this.LIZJ >= 21) {
                absListView.fling(i);
                return;
            } else {
                absListView.smoothScrollBy(i2, i3);
                return;
            }
        }
        if (callbackLIZ instanceof ScrollView) {
            ((ScrollView) callbackLIZ).fling(i);
            return;
        }
        if (callbackLIZ instanceof RecyclerView) {
            ((RecyclerView) callbackLIZ).fling(0, i);
        } else if (callbackLIZ instanceof WebView) {
            ((WebView) callbackLIZ).flingScroll(0, i);
        } else {
            if (!(callbackLIZ instanceof InterfaceC1323990kRu)) {
                return;
            }
            ((InterfaceC1323990kRu) callbackLIZ).LIZ(i, i2, i3);
        }
    }
}
