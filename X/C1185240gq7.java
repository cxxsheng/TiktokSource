package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTabManager;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185240gq7 extends AbsSearchViewHolder {
    public static final /* synthetic */ int l = 0;
    public final C0ZHL h;
    public final HotSpotDynamicTabManager i;
    public ItemMobParam j;
    public boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1185240gq7(View itemView, CachalotContext cachalotContext) {
        C1193520h3T c1193520h3T;
        Fragment fragment;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        C0ZHL c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class);
        this.h = c0zhl;
        if (c0zhl != null && (fragment = c0zhl.LIZIZ) != null) {
            c1193520h3T = (C1193520h3T) ViewModelProviders.of(fragment, new C1185250gq8(c0zhl)).get(C1193520h3T.class);
        } else {
            c1193520h3T = null;
        }
        this.i = new HotSpotDynamicTabManager(c0zhl, c1193520h3T);
    }
}
