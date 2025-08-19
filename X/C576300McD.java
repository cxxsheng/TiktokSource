package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0McD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576300McD {
    public final C576540Mcb LIZ;

    public C576300McD(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = C576550Mcc.LIZ(context);
    }

    public final AbstractC576280McB LIZ(RefMsgHint msgRefHint, ViewGroup refSireContentContainer, AbstractC576280McB abstractC576280McB) throws Throwable {
        Object next;
        View view;
        Intrinsics.checkNotNullParameter(msgRefHint, "msgRefHint");
        Intrinsics.checkNotNullParameter(refSireContentContainer, "refSireContentContainer");
        SireCellType sireCellTypeProduce = C576390McM.LIZ(msgRefHint).produce(msgRefHint);
        int type = sireCellTypeProduce.getType();
        if (abstractC576280McB != null && type == abstractC576280McB.a && (view = abstractC576280McB.d) != null && refSireContentContainer.indexOfChild(view) != -1) {
            return abstractC576280McB;
        }
        C576540Mcb c576540Mcb = this.LIZ;
        C576490McW c576490McW = c576540Mcb.LIZ.get(type);
        if (c576490McW == null) {
            c576490McW = new C576490McW();
            c576540Mcb.LIZ.put(type, c576490McW);
        }
        ArrayList arrayList = (ArrayList) c576490McW.LIZ;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AbstractC576280McB) next).g == null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC576280McB abstractC576280McB2 = (AbstractC576280McB) next;
            if (abstractC576280McB2 != null) {
                arrayList.remove(abstractC576280McB2);
                return abstractC576280McB2;
            }
        }
        AbstractC576280McB abstractC576280McBGenerateSireCell = sireCellTypeProduce.generateSireCell(refSireContentContainer);
        abstractC576280McBGenerateSireCell.LJFF();
        return abstractC576280McBGenerateSireCell;
    }
}
