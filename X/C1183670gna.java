package X;

import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0gna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183670gna extends AbstractSearchRequest<SearchMusicList> {
    public static final /* synthetic */ KProperty<Object>[] LJIILJJIL;
    public final C1183900gnx LIZLLL;
    public final C1183900gnx LJ;
    public final C1183900gnx LJFF;
    public final C1183910gny LJI;
    public final C1183900gnx LJII;
    public final C1183910gny LJIIIIZZ;
    public final C1183910gny LJIIIZ;
    public final C1183900gnx LJIIJ;
    public final C1183900gnx LJIIJJI;
    public final C1183910gny LJIIL;
    public final C1183910gny LJIILIIL;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1183670gna.class, "cursor", "getCursor()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1183670gna.class, "pullRefresh", "getPullRefresh()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1183670gna.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1183670gna.class, "source", "getSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1183670gna.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1183670gna.class, "uiMode", "getUiMode()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1183670gna.class, "shootType", "getShootType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1183670gna.class, "shootDuration", "getShootDuration()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1183670gna.class, "isAuthorSearch", "isAuthorSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1183670gna.class, "onlyLynx", "getOnlyLynx()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(C1183670gna.class, "musicFormatType", "getMusicFormatType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        LJIILJJIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11};
    }

    public final void LJJIL(int i) {
        this.LJII.setValue(this, LJIILJJIL[4], Integer.valueOf(i));
    }

    public final void LJJIZ(int i) {
        this.LIZLLL.setValue(this, LJIILJJIL[0], Integer.valueOf(i));
    }

    public C1183670gna(String str) {
        super(str);
        this.LIZLLL = LIZJ(0, "cursor");
        this.LJ = LIZJ(0, "is_pull_refresh");
        this.LJFF = LIZJ(0, "hot_search");
        this.LJI = LIZLLL(null, "source");
        this.LJII = LIZJ(0, "query_correct_type");
        this.LJIIIIZZ = LIZLLL(null, "mode");
        this.LJIIIZ = LIZLLL(null, "shoot_type");
        this.LJIIJ = LIZJ(0, "shoot_duration");
        this.LJIIJJI = LIZJ(0, "is_author_search");
        this.LJIIL = LIZLLL(null, "only_lynx");
        this.LJIILIIL = LIZLLL(null, "music_format_type");
        LJJII("music");
    }
}
