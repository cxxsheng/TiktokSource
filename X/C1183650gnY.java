package X;

import com.ss.android.ugc.aweme.discover.model.SearchChallengeList;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0gnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183650gnY extends AbstractSearchRequest<SearchChallengeList> {
    public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
    public final C1183900gnx LIZLLL;
    public final C1183900gnx LJ;
    public final C1183900gnx LJFF;
    public final C1183910gny LJI;
    public final C1183900gnx LJII;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1183650gnY.class, "cursor", "getCursor()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1183650gnY.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1183650gnY.class, "pullRefresh", "getPullRefresh()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1183650gnY.class, "source", "getSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1183650gnY.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        LJIIIIZZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5};
    }

    public C1183650gnY(String str) {
        super(str);
        this.LIZLLL = LIZJ(0, "cursor");
        this.LJ = LIZJ(0, "hot_search");
        this.LJFF = LIZJ(0, "is_pull_refresh");
        this.LJI = LIZLLL(null, "source");
        this.LJII = LIZJ(0, "query_correct_type");
        LJJII("hashtag");
    }
}
