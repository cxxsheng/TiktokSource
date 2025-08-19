package X;

import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0T1Y, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T1Y {
    public static final List<TextStickerTextWrap> LIZ(C744360T1r c744360T1r) {
        ArrayList arrayList = new ArrayList();
        if (c744360T1r == null) {
            return arrayList;
        }
        Iterator<T> it = c744360T1r.getEditTextList().iterator();
        while (it.hasNext()) {
            arrayList.add(C744300T1l.LIZLLL(null, ((C0T1W) it.next()).LIZ));
        }
        return arrayList;
    }
}
