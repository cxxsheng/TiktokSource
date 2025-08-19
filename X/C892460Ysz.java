package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.shortvideo.model.SearchMusicMiddlePageLynxBean;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ysz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892460Ysz implements InterfaceC2258751DMg {
    public final Fragment LIZ;
    public final Context LIZIZ;
    public C893560Yul LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC2258751DMg
    public final C893560Yul LIZIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C893560Yul c893560Yul = this.LIZJ;
        if (c893560Yul != null) {
            Intrinsics.checkNotNull(c893560Yul);
            return c893560Yul;
        }
        C893560Yul c893560YulLIZ = ((DynamicDocument) this.LIZLLL.getValue()).i.LIZ();
        Intrinsics.checkNotNull(c893560YulLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
        this.LIZJ = c893560YulLIZ;
        Intrinsics.checkNotNull(c893560YulLIZ);
        return c893560YulLIZ;
    }

    public C892460Ysz(Context context, ChooseMusicFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = fragment;
        this.LIZIZ = context;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 990));
    }

    @Override // X.InterfaceC2258751DMg
    public final void sendEvent(String eventName, JSONObject jSONObject) {
        DynamicCardEngine dynamicCardEngine;
        C890430Ypi c890430YpiLJII;
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C893560Yul c893560Yul = this.LIZJ;
        if (c893560Yul != null && (dynamicCardEngine = c893560Yul.i) != null && (c890430YpiLJII = dynamicCardEngine.LJII()) != null && (annieXLynxView = c890430YpiLJII.getAnnieXLynxView()) != null) {
            annieXLynxView.sendEvent(eventName, jSONObject, true);
        }
    }

    @Override // X.InterfaceC2258751DMg
    public final void LIZ(int i, RecyclerView.ViewHolder viewHolder, SearchMusicMiddlePageLynxBean searchMusicMiddlePageLynxBean) {
        Object tag;
        View view;
        if (viewHolder != null && (view = viewHolder.itemView) != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, searchMusicMiddlePageLynxBean.LIZIZ())) {
            return;
        }
        DynamicPatch dynamicPatch = new DynamicPatch();
        dynamicPatch.setSchema(searchMusicMiddlePageLynxBean.LIZIZ());
        dynamicPatch.setRawData(searchMusicMiddlePageLynxBean.LIZ());
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        if (viewHolder instanceof C893560Yul) {
            DynamicCardData dynamicCardData = new DynamicCardData();
            dynamicCardData.setDynamicPatch(C892470Yt0.LIZ(dynamicPatch));
            C893560Yul c893560Yul = (C893560Yul) viewHolder;
            c893560Yul.LJJII(itemMobParam);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("position", Integer.valueOf(i));
            linkedHashMap.put("itemMobParam", itemMobParam);
            linkedHashMap.put("logPbBean", itemMobParam.LJIILL);
            c893560Yul.t2(new C893960YvP(dynamicCardData, null, new LinkedHashMap(), linkedHashMap, null, 101), i);
            c893560Yul.itemView.setTag(searchMusicMiddlePageLynxBean.LIZIZ());
        }
    }
}
