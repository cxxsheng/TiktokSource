package X;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.anchor.settings.PublishPageItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16KF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16KF extends PagerAdapter {
    public HashMap<String, Object> b;
    public int d;
    public List<PublishPageItem> a = new ArrayList();
    public final SparseArray<C16KD> c = new SparseArray<>();

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        PublishPageItem publishPageItem = this.a.get(i);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C16KD c16kd = new C16KD(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c16kd, new ViewGroup.LayoutParams(-1, -1));
        boolean zAreEqual = Intrinsics.areEqual(publishPageItem.getType(), "lynx");
        String tag = publishPageItem.getTag();
        if (tag == null) {
            tag = "";
        }
        String schema = publishPageItem.getSchema();
        HashMap<String, Object> map = this.b;
        c16kd.a = zAreEqual;
        c16kd.b = schema;
        c16kd.g = tag;
        c16kd.d = map;
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        BulletContext orCreateContext = companion.getOrCreateContext("default_bid", uri, null, false, null);
        BulletContainerContext containerContext = orCreateContext.getContainerContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (orCreateContext.getContainerContext().getGlobalProps() != null) {
            Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
            Intrinsics.checkNotNull(globalProps);
            linkedHashMap.putAll(globalProps);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (zAreEqual) {
            linkedHashMap.put("poi_lynx_open_time", Long.valueOf(System.currentTimeMillis()));
        }
        containerContext.setGlobalProps(linkedHashMap);
        c16kd.c = orCreateContext;
        c16kd.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c16kd.getContext(), R.color.BGPrimary));
        if (i == 0) {
            c16kd.LJJ();
        }
        this.c.put(i, c16kd);
        container.addView(c16kd);
        return c16kd;
    }
}
