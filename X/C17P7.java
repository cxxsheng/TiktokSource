package X;

import com.bytedance.android.live.core.resources.ResourceModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17P7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17P7 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final C17UM LIZIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C17P7.class, "mCdnDomainOpt", "getMCdnDomainOpt(Lcom/bytedance/android/live/core/resources/ResourceModel;)Ljava/lang/Boolean;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZIZ = new C17UM(new C17P3(mutablePropertyReference1Impl.getName()));
    }

    public static final List<String> LIZ(ResourceModel resourceModel) {
        Object obj;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(resourceModel, "<this>");
        C17UM c17um = LIZIZ;
        c17um.getClass();
        FlexModelBase flexModelBaseLIZ = C17UM.LIZ(resourceModel);
        if (flexModelBaseLIZ != null) {
            obj = flexModelBaseLIZ.get(c17um.LIZ);
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && resourceModel.getUrlList().isEmpty()) {
            String uri = resourceModel.getUri();
            if (C17P8.LIZJ != null && uri != null) {
                if (((ArrayList) C17P8.LIZ).isEmpty()) {
                    Iterator it = ((ArrayList) C17P8.LIZIZ).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        List<String> list = C17P8.LIZ;
                        String str2 = str + "/obj/";
                        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
                        ((ArrayList) list).add(str2);
                    }
                }
                arrayList = new ArrayList();
                List<String> list2 = C17P8.LIZ;
                if (list2 != null) {
                    Iterator it2 = ((ArrayList) list2).iterator();
                    while (it2.hasNext()) {
                        String str3 = (String) it2.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str3);
                        sb.append(uri);
                        arrayList.add(StringBuilderCache.release(sb));
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            resourceModel.setUrlList(arrayList);
        }
        return resourceModel.getUrlList();
    }

    public static final void LIZIZ(ResourceModel resourceModel, Boolean bool) {
        Intrinsics.checkNotNullParameter(resourceModel, "<this>");
        C17UM c17um = LIZIZ;
        c17um.getClass();
        FlexModelBase flexModelBaseLIZ = C17UM.LIZ(resourceModel);
        if (flexModelBaseLIZ != null) {
            flexModelBaseLIZ.set(c17um.LIZ, bool);
        }
    }
}
