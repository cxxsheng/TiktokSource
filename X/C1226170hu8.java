package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226170hu8 {
    public View LIZ;
    public PopupWindow LIZIZ;
    public RecyclerView LIZJ;
    public TextView LIZLLL;
    public Spinner LJ;
    public final List<String> LJFF = new ArrayList();
    public final Map<Integer, List<String>> LJI = new LinkedHashMap();
    public int LJII;
    public Drawable LJIIIIZZ;

    public final List<String> LIZIZ(int i) {
        List<String> list = (List) ((LinkedHashMap) this.LJI).get(Integer.valueOf(i));
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.LJI.put(Integer.valueOf(i), arrayList);
            return arrayList;
        }
        return list;
    }

    public static View LIZ(View view) {
        if (view instanceof ViewGroup) {
            Iterator<T> it = ViewKt.getChildren(view).iterator();
            while (it.hasNext()) {
                View viewLIZ = LIZ((View) it.next());
                if (viewLIZ instanceof VisibilityControlledImageView) {
                    return viewLIZ;
                }
            }
        }
        if (!(view instanceof VisibilityControlledImageView)) {
            return null;
        }
        return view;
    }

    public final void LIZJ(boolean z) {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        try {
            int size = ((ArrayList) this.LJFF).size() - 1;
            if (size < 0) {
                return;
            }
            if (z) {
                RecyclerView recyclerView2 = this.LIZJ;
                if (recyclerView2 != null) {
                    recyclerView2.smoothScrollToPosition(size);
                    return;
                }
                return;
            }
            RecyclerView recyclerView3 = this.LIZJ;
            if (recyclerView3 != null) {
                recyclerView3.scrollToPosition(size);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.ali8", "nodcha", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJFF(InterfaceC1659530tB6 feedContext) {
        String aid;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        int currentPosition = feedContext.feedDataContext().getCurrentPosition();
        int itemCount = feedContext.feedDataContext().getItemCount();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cur: ");
        sb.append(currentPosition + 1);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("total: ");
        sb2.append(itemCount);
        String strRelease2 = StringBuilderCache.release(sb2);
        View view = this.LIZ;
        if (view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ly__res_0x7f0a50c9)) != null) {
            textView2.setText(strRelease);
        }
        View view2 = this.LIZ;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lzg)) != null) {
            textView.setText(strRelease2);
        }
        TextView textView3 = this.LIZLLL;
        if (textView3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("aid: ");
            Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
            if (currentItem != null) {
                aid = currentItem.getAid();
            } else {
                aid = null;
            }
            sb3.append(aid);
            textView3.setText(StringBuilderCache.release(sb3));
        }
    }

    public final void LIZLLL(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<String> listLIZIZ = LIZIZ(i);
        if (listLIZIZ.size() >= 300) {
            listLIZIZ.remove(0);
        }
        listLIZIZ.add(msg);
        if (i != 0) {
            List<String> listLIZIZ2 = LIZIZ(0);
            if (listLIZIZ2.size() >= 300) {
                listLIZIZ2.remove(0);
            }
            listLIZIZ2.add(msg);
        }
        LJ(Integer.valueOf(i), msg);
    }

    public final void LJ(Integer num, String str) {
        if (str != null) {
            int i = this.LJII;
            if ((num != null && i == num.intValue()) || this.LJII == 0) {
                ArrayList arrayList = (ArrayList) this.LJFF;
                if (arrayList.size() >= 300) {
                    arrayList.remove(0);
                }
                arrayList.add(str);
                LIZJ(true);
                return;
            }
            return;
        }
        List<String> listLIZIZ = LIZIZ(this.LJII);
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJFF).addAll(listLIZIZ);
        LIZJ(false);
    }
}
