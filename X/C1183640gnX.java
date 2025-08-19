package X;

import com.ss.android.ugc.aweme.discover.model.SearchUserList;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0gnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183640gnX extends AbstractSearchRequest<SearchUserList> {
    public static final /* synthetic */ KProperty<Object>[] LJIIIZ;
    public final C1183900gnx LIZLLL;
    public final C1183900gnx LJ;
    public final C1183900gnx LJFF;
    public final C1183900gnx LJI;
    public final C1183910gny LJII;
    public final C1183910gny LJIIIIZZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1183640gnX.class, "cursor", "getCursor()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1183640gnX.class, "type", "getType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1183640gnX.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1183640gnX.class, "queryCorrectType", "getQueryCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1183640gnX.class, "isFilterSearch", "isFilterSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1183640gnX.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1183640gnX.class, "searchFilterValue", "getSearchFilterValue()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        LJIIIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7};
    }

    public C1183640gnX(String str) {
        super(str);
        this.LIZLLL = LIZJ(0L, "cursor");
        LIZJ(1, "type");
        this.LJ = LIZJ(0, "hot_search");
        this.LJFF = LIZJ(0, "query_correct_type");
        this.LJI = LIZJ(0, "is_filter_search");
        this.LJII = LIZLLL(null, "bcm_chain");
        this.LJIIIIZZ = LIZLLL(null, "search_filter_value");
        LJJII("user");
    }
}
