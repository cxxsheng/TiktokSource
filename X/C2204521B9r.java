package X;

import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.PresenterAction;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.1B9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204521B9r {
    public static final Map<Object, KClass<? extends C2Section>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(C2204581B9x.LIZ, Reflection.getOrCreateKotlinClass(C1BA6.class)), TuplesKt.to(C2204561B9v.LIZ, Reflection.getOrCreateKotlinClass(C1BA7.class)));

    public static final boolean LIZLLL(AbstractC2204171B8i abstractC2204171B8i) {
        Intrinsics.checkNotNullParameter(abstractC2204171B8i, "<this>");
        if (abstractC2204171B8i.getPageContext().getArguments().LIZ.LIZ.LJI.LIZIZ == LayoutConfig.Alignment.WATER_FALL) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 101) {
            if (!HotsoonC2ReplaceExp.LIZIZ() || !C1975207hj.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 68 && !C1975207hj.LIZ(aweme) && !C1BCM.LJI(aweme)) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(C2CardContext c2CardContext) {
        Intrinsics.checkNotNullParameter(c2CardContext, "<this>");
        List<Pair<Function1<C2CardContext, Unit>, Set<String>>> list = c2CardContext.LJ().LJIILIIL;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((Set) pair.getSecond()).isEmpty()) {
                ((Function1) pair.getFirst()).invoke(c2CardContext);
                return true;
            }
            List list2 = CollectionsKt___CollectionsKt.toList((Iterable) pair.getSecond());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            if (arrayList.contains(c2CardContext.j)) {
                ((Function1) pair.getFirst()).invoke(c2CardContext);
                return true;
            }
        }
        return false;
    }

    public static final boolean LJI(C2CardContext c2CardContext) {
        Intrinsics.checkNotNullParameter(c2CardContext, "<this>");
        List<Pair<Function1<C2CardContext, Unit>, Function1<Aweme, Boolean>>> list = c2CardContext.LJ().LJIILJJIL;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Function1 function1 = (Function1) pair.getSecond();
                if (function1 != null && ((Boolean) function1.invoke(c2CardContext.l)).booleanValue()) {
                    ((Function1) pair.getFirst()).invoke(c2CardContext);
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 101 && aweme.getAwemeType() != 68 && aweme.getAwemeType() != 163 && !C1BCM.LJI(aweme) && !C1BKR.LIZIZ.LJIIZILJ(aweme) && aweme.getAwemeType() != 145) {
            if (!HotsoonC2ReplaceExp.LIZIZ() || !C1975207hj.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final void LJIIIZ(C1BAA c1baa, KClass targetClass) {
        C2204551B9u type = C2204551B9u.LIZ;
        Intrinsics.checkNotNullParameter(c1baa, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Pair<KClass<? extends C2Section>, Integer> pair = c1baa.n.get(type);
        if (pair != null) {
            c1baa.n.put(type, TuplesKt.to(targetClass, pair.getSecond()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZIZ(List list, C1BAA host) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(host, "host");
        for (Object obj : host.LJIJ().LJ().LJIIJJI.keySet()) {
            Pair<KClass<? extends C2Section>, Integer> pair = host.n.get(obj);
            List<AbstractC2204541B9t> listEmptyList = host.LJIJ().LJ().LJIIJJI.get(obj);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (AbstractC2204541B9t abstractC2204541B9t : listEmptyList) {
                if (pair != null) {
                    if (!abstractC2204541B9t.LIZ.isEmpty()) {
                        Set<String> set = abstractC2204541B9t.LIZ;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                        if (arrayList.contains(host.LJIJ().j)) {
                        }
                    }
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(next.getClass()), pair.getFirst())) {
                                if (abstractC2204541B9t instanceof C2204531B9s) {
                                    int iIndexOf = list.indexOf(next);
                                    list.remove(next);
                                    C2Section c2SectionInvoke = ((C2204531B9s) abstractC2204541B9t).LIZIZ.invoke();
                                    list.add(iIndexOf, c2SectionInvoke);
                                    host.n.put(obj, TuplesKt.to(Reflection.getOrCreateKotlinClass(c2SectionInvoke.getClass()), pair.getSecond()));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static final float LIZJ(AbstractC2204171B8i abstractC2204171B8i, Aweme aweme) {
        int height;
        int width;
        float f;
        IBaseStreamUrl streamUrl;
        IStreamUrlExtra extra;
        UrlModel cover;
        Video video;
        Intrinsics.checkNotNullParameter(abstractC2204171B8i, "<this>");
        if (aweme != null && (video = aweme.getVideo()) != null) {
            width = video.getWidth();
            height = video.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        if (aweme != null) {
            Video video2 = aweme.getVideo();
            if (video2 != null && (cover = video2.getCover()) != null && cover.getWidth().intValue() > 0 && cover.getHeight().intValue() > 0) {
                Integer width2 = cover.getWidth();
                Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                width = width2.intValue();
                Integer height2 = cover.getHeight();
                Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                height = height2.intValue();
            }
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null && (streamUrl = liveRoom.getStreamUrl()) != null && (extra = streamUrl.getExtra()) != null && extra.getWidth() > 0 && extra.getHeight() > 0) {
                width = extra.getWidth();
                height = extra.getHeight();
            }
        }
        if (width > 0 && height > 0) {
            f = height / width;
        } else {
            f = 1.3333334f;
        }
        C1BA0 c1ba0 = abstractC2204171B8i.getCardContext().LJ().LIZIZ.LIZ.LIZIZ.get(abstractC2204171B8i.getCardContext().j);
        if (c1ba0 == null) {
            c1ba0 = abstractC2204171B8i.getCardContext().LJ().LIZIZ.LIZ.LIZ;
        }
        if (LIZLLL(abstractC2204171B8i)) {
            int i = C775020ULp.LIZ[c1ba0.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (f < 1.0f) {
                        return 0.75f;
                    }
                    if (f != 1.0f) {
                        return 1.3333334f;
                    }
                    return 1.0f;
                }
                float f2 = c1ba0.LIZJ;
                if (f >= f2) {
                    f2 = c1ba0.LIZIZ;
                    if (f <= f2) {
                        return f;
                    }
                }
                return f2;
            }
            return c1ba0.LIZIZ;
        }
        if (C775020ULp.LIZ[c1ba0.LIZ.ordinal()] == 1) {
            return c1ba0.LIZIZ;
        }
        C2ViewHelper.LIZ.getClass();
        return C2ViewHelper.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<AbstractC2204171B8i> LIZ(C2Section c2Section, C1BAG section, List<? extends AbstractC2204171B8i> presenters) {
        Object next;
        Intrinsics.checkNotNullParameter(c2Section, "<this>");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(presenters, "presenters");
        List<C1B9M> list = c2Section.LJIJ().LJ().LJIIJ.get(section);
        if (list == null) {
            return presenters;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1B9M) next).LIZ == PresenterAction.REPLACE) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1B9M c1b9m = (C1B9M) next;
        if (c1b9m != null) {
            if (c1b9m.LIZJ.isEmpty()) {
                return CollectionsKt__CollectionsJVMKt.listOf(c1b9m.LIZIZ.invoke());
            }
            Set<String> set = c1b9m.LIZJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it2 = set.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            if (!arrayList.contains(c2Section.LJIJ().j)) {
                return presenters;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(c1b9m.LIZIZ.invoke());
        }
        List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) presenters);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            C1B9M c1b9m2 = (C1B9M) obj;
            if (!c1b9m2.LIZJ.isEmpty()) {
                Set<String> set2 = c1b9m2.LIZJ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
                Iterator<T> it3 = set2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(it3.next());
                }
                if (arrayList3.contains(c2Section.LJIJ().j)) {
                }
            }
            arrayList2.add(obj);
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((C1B9M) it4.next()).LIZIZ.invoke());
        }
        mutableList.addAll(arrayList4);
        return mutableList;
    }
}
