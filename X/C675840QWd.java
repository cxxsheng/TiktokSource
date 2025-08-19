package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.DmLikeBottomDialog;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675840QWd extends AbstractC675860QWf {
    public final List<C1707080uPn> e;
    public Map<Integer, View> f;

    public C675840QWd() {
        this((List) null, 3);
    }

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/readedpage/bottom/DmLikeBottomSingleEmojiFragment";
    }

    @Override // X.AbstractC675860QWf, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DmLikeBottomSingleEmojiFragment";
    }

    @Override // X.AbstractC675860QWf
    public final int uV() {
        return R.string.__res_0x7f1143a8;
    }

    @Override // X.AbstractC675860QWf
    public final void _$_clearFindViewByIdCache() {
        this.f.clear();
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // X.AbstractC675860QWf
    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C675840QWd(List list, int i) {
        boolean z;
        list = (i & 1) != 0 ? null : list;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this((List<? extends C1707080uPn>) list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C675840QWd(List<? extends C1707080uPn> list, boolean z) {
        super(z);
        this.e = list;
        this.f = new LinkedHashMap();
    }

    @Override // X.AbstractC675860QWf, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.yfj);
        if (this.e == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1707090uPo c1707090uPo = new C1707090uPo(context);
            DmLikeBottomDialog.Companion.getClass();
            List<? extends C1707080uPn> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) DmLikeBottomDialog.likeItemList);
            mutableList.add(new C1707100uPp());
            mutableList.add(new C1707100uPp());
            c1707090uPo.setData(mutableList);
            recyclerView.setAdapter(c1707090uPo);
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Context context2 = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1707090uPo c1707090uPo2 = new C1707090uPo(context2);
        List<? extends C1707080uPn> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) this.e);
        mutableList2.add(new C1707100uPp());
        mutableList2.add(new C1707100uPp());
        c1707090uPo2.setData(mutableList2);
        recyclerView.setAdapter(c1707090uPo2);
    }
}
