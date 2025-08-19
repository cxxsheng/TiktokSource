package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC426260Ggn<Element> {
    public ArrayList<AwemeDraft> LIZ;

    public abstract boolean LIZIZ(AwemeDraft awemeDraft);

    public final void LIZ(AwemeDraft awemeDraft) {
        ArrayList<AwemeDraft> arrayList = this.LIZ;
        if (arrayList == null) {
            ArrayList<AwemeDraft> arrayList2 = new ArrayList<>();
            this.LIZ = arrayList2;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(awemeDraft);
            return;
        }
        Intrinsics.checkNotNull(arrayList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            long jLIZLLL = awemeDraft.LIZLLL();
            ArrayList<AwemeDraft> arrayList3 = this.LIZ;
            Intrinsics.checkNotNull(arrayList3);
            AwemeDraft awemeDraft2 = arrayList3.get(i);
            Intrinsics.checkNotNull(awemeDraft2);
            if (jLIZLLL > awemeDraft2.LIZLLL()) {
                ArrayList<AwemeDraft> arrayList4 = this.LIZ;
                Intrinsics.checkNotNull(arrayList4);
                arrayList4.add(i, awemeDraft);
                return;
            }
        }
        ArrayList<AwemeDraft> arrayList5 = this.LIZ;
        Intrinsics.checkNotNull(arrayList5);
        arrayList5.add(awemeDraft);
    }
}
