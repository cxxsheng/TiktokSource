package X;

import com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.FlashSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashTagSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.LyricSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MentionSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PoiSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Sticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import com.ss.ugc.aweme.sticker.HashtagStickerConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LA5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LA5 {
    public static final boolean LIZIZ(C0LE5 c0le5) {
        Float first;
        Float first2;
        Intrinsics.checkNotNullParameter(c0le5, "<this>");
        Pair<Float, Float> pair = c0le5.LJFF;
        Float second = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (first != null) {
            Pair<Float, Float> pair2 = c0le5.LJFF;
            if (pair2 != null) {
                first2 = pair2.getFirst();
            } else {
                first2 = null;
            }
            if (!Intrinsics.areEqual(first2, 0.0f)) {
                return true;
            }
        }
        Pair<Float, Float> pair3 = c0le5.LJFF;
        if (pair3 != null && pair3.getSecond() != null) {
            Pair<Float, Float> pair4 = c0le5.LJFF;
            if (pair4 != null) {
                second = pair4.getSecond();
            }
            if (!Intrinsics.areEqual(second, 0.0f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final C0LA6 LIZ(ArrayList<Sticker> arrayList) {
        if (arrayList == null) {
            return null;
        }
        C0LA6 c0la6 = new C0LA6();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Sticker> it = arrayList.iterator();
        while (it.hasNext()) {
            Sticker next = it.next();
            if ((next instanceof InfoSticker) && !(next instanceof LyricSticker)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Sticker sticker = (Sticker) it2.next();
            Intrinsics.checkNotNull(sticker, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker");
            arrayList3.add(C0LEA.LJIILL((InfoSticker) sticker));
        }
        List<C0G9A> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        c0la6.LIZ = mutableList;
        ArrayList arrayList4 = new ArrayList();
        Iterator<Sticker> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Sticker next2 = it3.next();
            if (next2 instanceof TextSticker) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            arrayList5.add(C0LEA.LJIJJ((TextSticker) it4.next()));
        }
        List<C0LE5> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList5);
        Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
        c0la6.LIZLLL = mutableList2;
        ArrayList arrayList6 = new ArrayList();
        Iterator<Sticker> it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Sticker next3 = it5.next();
            if (next3 instanceof CustomSticker) {
                arrayList6.add(next3);
            }
        }
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            arrayList7.add(C0LEA.LJIILIIL((CustomSticker) it6.next()));
        }
        List<C0LEG> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList7);
        Intrinsics.checkNotNullParameter(mutableList3, "<set-?>");
        c0la6.LIZJ = mutableList3;
        ArrayList arrayList8 = new ArrayList();
        Iterator<Sticker> it7 = arrayList.iterator();
        while (it7.hasNext()) {
            Sticker next4 = it7.next();
            if (next4 instanceof LyricSticker) {
                arrayList8.add(next4);
            }
        }
        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
        Iterator it8 = arrayList8.iterator();
        while (it8.hasNext()) {
            arrayList9.add(C0LEA.LJIIZILJ((LyricSticker) it8.next()));
        }
        List<C0G9D> mutableList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList9);
        Intrinsics.checkNotNullParameter(mutableList4, "<set-?>");
        c0la6.LIZIZ = mutableList4;
        ArrayList arrayList10 = new ArrayList();
        Iterator<Sticker> it9 = arrayList.iterator();
        while (it9.hasNext()) {
            Sticker next5 = it9.next();
            if (next5 instanceof HashTagSticker) {
                arrayList10.add(next5);
            }
        }
        ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList10, 10));
        Iterator it10 = arrayList10.iterator();
        while (it10.hasNext()) {
            HashTagSticker hashTagSticker = (HashTagSticker) it10.next();
            Intrinsics.checkNotNullParameter(hashTagSticker, "<this>");
            arrayList11.add(new C0L9C(new HashtagStickerConfig(C0LEA.LJIIL(hashTagSticker), hashTagSticker.getName())));
        }
        List<C0L9C> mutableList5 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList11);
        Intrinsics.checkNotNullParameter(mutableList5, "<set-?>");
        c0la6.LJ = mutableList5;
        ArrayList arrayList12 = new ArrayList();
        Iterator<Sticker> it11 = arrayList.iterator();
        while (it11.hasNext()) {
            Sticker next6 = it11.next();
            if (next6 instanceof MentionSticker) {
                arrayList12.add(next6);
            }
        }
        ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList12, 10));
        Iterator it12 = arrayList12.iterator();
        while (it12.hasNext()) {
            arrayList13.add(C0LEA.LJIJ((MentionSticker) it12.next()));
        }
        List<C0L99> mutableList6 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList13);
        Intrinsics.checkNotNullParameter(mutableList6, "<set-?>");
        c0la6.LJFF = mutableList6;
        ArrayList arrayList14 = new ArrayList();
        Iterator<Sticker> it13 = arrayList.iterator();
        while (it13.hasNext()) {
            Sticker next7 = it13.next();
            if (next7 instanceof PoiSticker) {
                arrayList14.add(next7);
            }
        }
        ArrayList arrayList15 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList14, 10));
        Iterator it14 = arrayList14.iterator();
        while (it14.hasNext()) {
            arrayList15.add(C0LEA.LJIJI((PoiSticker) it14.next()));
        }
        List<C0G9C> mutableList7 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList15);
        Intrinsics.checkNotNullParameter(mutableList7, "<set-?>");
        c0la6.LJI = mutableList7;
        ArrayList arrayList16 = new ArrayList();
        Iterator<Sticker> it15 = arrayList.iterator();
        while (it15.hasNext()) {
            Sticker next8 = it15.next();
            if (next8 instanceof FlashSticker) {
                arrayList16.add(next8);
            }
        }
        if (!arrayList16.isEmpty()) {
            ArrayList arrayList17 = new ArrayList();
            Iterator<Sticker> it16 = arrayList.iterator();
            while (it16.hasNext()) {
                Sticker next9 = it16.next();
                if (next9 instanceof FlashSticker) {
                    arrayList17.add(next9);
                }
            }
            c0la6.LJII = (FlashSticker) CollectionsKt___CollectionsKt.first((List) arrayList17);
        }
        return c0la6;
    }
}
