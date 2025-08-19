package X;

import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.quickcomment.QuickCommentShowWord;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0r1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576600r1L implements InterfaceC1576150r0c {
    public final List<IQuickCommentShowWord> LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    @Override // X.InterfaceC1576150r0c
    public final int getDuration() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1576150r0c
    public final int getType() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1576150r0c
    public final List<IQuickCommentShowWord> getWords() {
        return this.LIZIZ;
    }

    public C1576600r1L(C1576720r1X syncData) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = 30;
        List<String> list = syncData.LJFF;
        if (list != null) {
            int i = syncData.LIZ;
            this.LIZLLL = i;
            InterfaceC1576150r0c.LIZ.getClass();
            if (i == 1 && list.size() > 2) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list);
                Random.Default r4 = Random.Default;
                String str = (String) CollectionsKt___CollectionsKt.random(arrayList2, r4);
                arrayList.add(new QuickCommentShowWord(str, syncData.LIZ, syncData.LJ));
                arrayList2.remove(str);
                arrayList.add(new QuickCommentShowWord((String) CollectionsKt___CollectionsKt.random(arrayList2, r4), syncData.LIZ, syncData.LJ));
                return;
            }
            for (String str2 : list) {
                Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                this.LIZIZ.add(new QuickCommentShowWord(str2, syncData.LIZ, syncData.LJ));
            }
        }
    }
}
