package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.sticker.FeedStickerReverseExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234940i8H {
    public static final List<InterfaceC1234960i8J<Aweme>> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        if (FeedStickerReverseExperiment.LIZ() == 2) {
            arrayList.add(new InterfaceC1234960i8J<Aweme>() { // from class: X.0i8I
                @Override // X.InterfaceC1234960i8J
                public final boolean LIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return FeedStickerReverseExperiment.LIZIZ(aweme);
                }
            });
        }
        LIZ = arrayList;
    }

    public static void LIZ(FeedItemList feedItemList) {
        List<Aweme> items;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && (!items.isEmpty())) {
            List<Aweme> items2 = feedItemList.getItems();
            Intrinsics.checkNotNull(items2);
            Iterator<Aweme> it = items2.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                Iterator it2 = ((ArrayList) LIZ).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        Intrinsics.checkNotNull(next);
                        if (((InterfaceC1234960i8J) next2).LIZ(next)) {
                            if (next2 != null) {
                                it.remove();
                            }
                        }
                    }
                }
            }
        }
    }
}
