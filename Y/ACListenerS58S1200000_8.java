package Y;

import X.C1837350xnu;
import X.C1854550yFe;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite.LiveFansGroupOwnerInviteCellUI;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ACListenerS58S1200000_8 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS58S1200000_8(List list, C1837350xnu c1837350xnu, int i) {
        this.$t = i;
        this.s0 = "group_agree";
        this.l1 = list;
        this.l2 = c1837350xnu;
    }

    public static final void onClick$0(ACListenerS58S1200000_8 aCListenerS58S1200000_8, DialogInterface dialogInterface, int i) {
        String str = aCListenerS58S1200000_8.s0;
        List<IMContact> list = (List) aCListenerS58S1200000_8.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IMContact iMContact : list) {
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            arrayList.add(iMContact);
        }
        String str2 = ((LiveFansGroupOwnerInviteCellUI) aCListenerS58S1200000_8.l2).mConversationId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            str2 = null;
        }
        C1854550yFe.LJJLIIIJLJLI("add", str, "cancel", str2, arrayList);
    }

    public static final void onClick$1(ACListenerS58S1200000_8 aCListenerS58S1200000_8, DialogInterface dialogInterface, int i) {
        String str = aCListenerS58S1200000_8.s0;
        List<IMContact> list = (List) aCListenerS58S1200000_8.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IMContact iMContact : list) {
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            arrayList.add(iMContact);
        }
        String str2 = ((C1837350xnu) aCListenerS58S1200000_8.l2).M4;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            str2 = null;
        }
        C1854550yFe.LJJLIIIJLJLI("add", str, "cancel", str2, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS58S1200000_8(String str, String str2, List<? extends IMContact> list, LiveFansGroupOwnerInviteCellUI liveFansGroupOwnerInviteCellUI) {
        this.$t = liveFansGroupOwnerInviteCellUI;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = list;
    }
}
