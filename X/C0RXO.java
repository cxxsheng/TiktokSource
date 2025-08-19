package X;

import com.ss.android.ugc.aweme.flow.RefactorStage;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXO extends RefactorStage {
    public static final C0RXO LIZ = new C0RXO();

    public static void LIZ(final C0RXP pageAction) {
        Intrinsics.checkNotNullParameter(pageAction, "pageAction");
        PhotoMvGoNextImpl photoMvGoNextImpl = new PhotoMvGoNextImpl(pageAction.LIZ, pageAction.LIZIZ, false, false, pageAction.LJFF, pageAction.LJI, 24);
        ShortVideoContext shortVideoContext = pageAction.LIZJ;
        ArrayList<MediaModel> arrayList = pageAction.LIZLLL;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<MediaModel> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getFileLocalUriPath());
        }
        photoMvGoNextImpl.LJ(shortVideoContext, arrayList2, new PhotoMvGoNextImpl.PhotoMvGoNextListener() { // from class: X.0RXQ
            @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
            public final void onFinish() {
                LIZ(-1, false);
            }

            @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
            public final void onFinish(int i) {
                boolean z;
                if (i != -1) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ(i, z);
            }

            @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener
            public final void LIZ(int i, boolean z) {
                if (z) {
                    ((C0RXP) pageAction).LJIIIIZZ.invoke(Integer.valueOf(i));
                } else {
                    ((C0RXP) pageAction).LJIIIZ.invoke();
                }
            }
        }, false, null, pageAction.LJ, null, null, false, pageAction.LJII, pageAction.LIZLLL, pageAction.LJIIJ);
    }
}
