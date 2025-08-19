package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019290cWS extends AbsPagerAdapter {
    public final List<ImageUrlStruct> a;
    public final Map<AbstractC1019300cWT, Integer> b;
    public AbstractC1019300cWT c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 10000;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1019290cWS(Context context) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = new LinkedHashMap();
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final void unbindView(View view) {
        AbstractC1019300cWT abstractC1019300cWT;
        super.unbindView(view);
        Object tag = null;
        if (view != null) {
            tag = view.getTag(R.id.z7o);
        }
        if ((tag instanceof AbstractC1019300cWT) && (abstractC1019300cWT = (AbstractC1019300cWT) tag) != null) {
            abstractC1019300cWT.LIZIZ();
        }
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup parent) throws Throwable {
        AbstractC1019300cWT c1019310cWU;
        int size;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mInflater, R.layout.__res_0x7f0d366a, parent, false);
        }
        Object tag = view.getTag(R.id.z7o);
        if (!(tag instanceof AbstractC1019300cWT) || (c1019310cWU = (AbstractC1019300cWT) tag) == null) {
            Intrinsics.checkNotNull(view);
            c1019310cWU = new C1019310cWU(view);
            view.setTag(R.id.z7o, c1019310cWU);
        }
        c1019310cWU.LIZIZ = i;
        List<ImageUrlStruct> list = this.a;
        if (((ArrayList) list).size() > 0) {
            size = i % ((ArrayList) this.a).size();
        } else {
            size = i;
        }
        ImageUrlStruct imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, size);
        if (((ArrayList) this.a).size() > 0) {
            ((ArrayList) this.a).size();
        }
        c1019310cWU.LIZ(imageUrlStruct);
        this.b.put(c1019310cWU, Integer.valueOf(i));
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            AbstractC1019300cWT abstractC1019300cWT = (AbstractC1019300cWT) entry.getKey();
            if (((Number) entry.getValue()).intValue() == i && !Intrinsics.areEqual(this.c, abstractC1019300cWT)) {
                this.c = abstractC1019300cWT;
                abstractC1019300cWT.getClass();
                return;
            }
        }
    }
}
