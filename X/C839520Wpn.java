package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839520Wpn {
    public final ViewGroup LIZ;
    public final List<CastSelectionItemData> LIZIZ;
    public C839510Wpm LIZJ;
    public RecyclerView LIZLLL;

    public C839520Wpn(Context context, List<CastSelectionItemData> selectItems) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectItems, "selectItems");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0621, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.LIZ = viewGroup;
        this.LIZIZ = selectItems;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c7e);
        this.LIZLLL = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        C839510Wpm c839510Wpm = new C839510Wpm(selectItems);
        this.LIZJ = c839510Wpm;
        RecyclerView recyclerView2 = this.LIZLLL;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c839510Wpm);
        }
    }
}
