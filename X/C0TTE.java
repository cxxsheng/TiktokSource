package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTE, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TTE {
    public static final C0TTE LIZ = new C0TTE();
    public static final List<C0TTS> LIZIZ = Collections.synchronizedList(new ArrayList());

    public final synchronized int LIZJ() {
        return LIZIZ.size();
    }

    public final synchronized C0TTS LIZLLL() {
        List<C0TTS> list = LIZIZ;
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    public final synchronized boolean LJFF() {
        List<C0TTS> mPublishRecordList = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
        Iterator<T> it = mPublishRecordList.iterator();
        while (it.hasNext()) {
            if (((C0TTS) it.next()).LJ instanceof C0TTQ) {
                return true;
            }
        }
        return false;
    }

    public final synchronized ArrayList<String> LIZIZ() {
        ArrayList<String> arrayList;
        String strLJJIJIIJI;
        arrayList = new ArrayList<>();
        List<C0TTS> mPublishRecordList = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
        Iterator<T> it = mPublishRecordList.iterator();
        while (it.hasNext()) {
            AwemeDraft draft = ((C0TTS) it.next()).LIZIZ.getDraft();
            if (draft == null || (strLJJIJIIJI = draft.LJJIJIIJI()) == null) {
                strLJJIJIIJI = "";
            }
            arrayList.add(strLJJIJIIJI);
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTaskList getPublishingDraftKey ");
        sb.append(arrayList);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        return arrayList;
    }

    public final synchronized void LIZ(C0TTS record) {
        Intrinsics.checkNotNullParameter(record, "record");
        LIZIZ.add(record);
    }

    public final synchronized boolean LJ(C0TTS record) {
        Intrinsics.checkNotNullParameter(record, "record");
        return LIZIZ.remove(record);
    }
}
