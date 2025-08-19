package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnAttachStateChangeListenerC357260Dsn extends SlcFlexElementViewManager implements View.OnAttachStateChangeListener {
    public final SlcTemplateContext M4;
    public final C357360Dsx N4;
    public final String O4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ View onCreateView(Context context) {
        return onCreateView(context);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C283300Awn onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C357350Dsw c357350Dsw = new C357350Dsw(context, this.M4, this.N4);
        c357350Dsw.addOnAttachStateChangeListener(this);
        return c357350Dsw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        C357350Dsw c357350Dsw;
        Intrinsics.checkNotNullParameter(v, "v");
        VType view = getView();
        if ((view instanceof C357350Dsw) && (c357350Dsw = (C357350Dsw) view) != null) {
            c357350Dsw.LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        C357350Dsw c357350Dsw;
        Intrinsics.checkNotNullParameter(v, "v");
        VType view = getView();
        if ((view instanceof C357350Dsw) && (c357350Dsw = (C357350Dsw) view) != null) {
            c357350Dsw.LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        int iIntValue;
        List listEmptyList;
        C357350Dsw c357350Dsw;
        String string;
        Number number;
        Intrinsics.checkNotNullParameter(props, "props");
        Lazy lazy = CollectCommonLog.LIZ;
        String str = this.O4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateProp: ");
        sb.append(props);
        CollectCommonLog.LIZJ(str, StringBuilderCache.release(sb));
        super.onUpdateProp(props);
        Object obj = props.get("slide_threshold");
        if ((obj instanceof Number) && (number = (Number) obj) != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 210;
        }
        Object obj2 = props.get("bottom_buttons");
        if (!(obj2 instanceof List) || (listEmptyList = (List) obj2) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!(props.get("product_id") instanceof String)) {
        }
        VType view = getView();
        if ((view instanceof C357350Dsw) && (c357350Dsw = (C357350Dsw) view) != null) {
            int iSlcDp = SlcDimensExtensionsKt.slcDp(Integer.valueOf(iIntValue), getTemplateContext().getTemplateDisplayMetrics());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                Object obj3 = ((Map) it.next()).get("key");
                if (obj3 == null || (string = obj3.toString()) == null) {
                    string = "";
                }
                arrayList.add(string);
            }
            c357350Dsw.i = iSlcDp;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC357260Dsn(SlcTemplateContext slcTemplateContext, C357360Dsx c357360Dsx) {
        super(slcTemplateContext);
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        this.M4 = slcTemplateContext;
        this.N4 = c357360Dsx;
        this.O4 = "ProductCardContainerVM";
    }
}
