package Y;

import X.C1745020vOz;
import X.C1837350xnu;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.InterfaceC1836980xnJ;
import X.InterfaceC393790FPi;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite.LiveFansGroupOwnerInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ACListenerS23S1300000_8 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$2(ACListenerS23S1300000_8 aCListenerS23S1300000_8, DialogInterface dialogInterface, int i) {
        String conversationId;
        Conversation conversation = (Conversation) aCListenerS23S1300000_8.l1;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            Function0 function0 = (Function0) aCListenerS23S1300000_8.l2;
            if (function0 != null) {
                function0.invoke();
            }
            InterfaceC393790FPi interfaceC393790FPiQuit = C1838840xqJ.LIZIZ.quit();
            String conversationId2 = ((Conversation) aCListenerS23S1300000_8.l1).getConversationId();
            final Function0 function02 = (Function0) aCListenerS23S1300000_8.l3;
            final Conversation conversation2 = (Conversation) aCListenerS23S1300000_8.l1;
            final String str = aCListenerS23S1300000_8.s0;
            interfaceC393790FPiQuit.LIZJ(conversationId2, new IRequestListener<String>() { // from class: X.0FPe
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    ChatProfileLogger.LJI(conversation2, str, false);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(String str2) {
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    ChatProfileLogger.LJI(conversation2, str, true);
                }
            });
        }
    }

    public static final void onClick$0(ACListenerS23S1300000_8 aCListenerS23S1300000_8, DialogInterface dialogInterface, int i) {
        List<String> uidList = ((LiveFansGroupOwnerInviteCellUI) aCListenerS23S1300000_8.l1).getUidList((List) aCListenerS23S1300000_8.l2);
        String str = ((LiveFansGroupOwnerInviteCellUI) aCListenerS23S1300000_8.l1).mConversationId;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            str = null;
        }
        if (str.length() != 0 && uidList != null && !uidList.isEmpty()) {
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            String str3 = ((LiveFansGroupOwnerInviteCellUI) aCListenerS23S1300000_8.l1).mConversationId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                str3 = null;
            }
            interfaceC1836980xnJJoin.LJIIIZ(str3, uidList, false, 0, null, null);
            C1745020vOz.LIZLLL((Context) aCListenerS23S1300000_8.l3, R.string.__res_0x7f11412e);
            String str4 = aCListenerS23S1300000_8.s0;
            List<IMContact> list = (List) aCListenerS23S1300000_8.l2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IMContact iMContact : list) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                arrayList.add(iMContact);
            }
            String str5 = ((LiveFansGroupOwnerInviteCellUI) aCListenerS23S1300000_8.l1).mConversationId;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            } else {
                str2 = str5;
            }
            C1854550yFe.LJJLIIIJLJLI("add", str4, "confirm", str2, arrayList);
        }
    }

    public static final void onClick$1(ACListenerS23S1300000_8 aCListenerS23S1300000_8, DialogInterface dialogInterface, int i) {
        boolean z;
        ArrayList arrayList;
        C1837350xnu c1837350xnu = (C1837350xnu) aCListenerS23S1300000_8.l1;
        List<IMContact> list = (List) aCListenerS23S1300000_8.l2;
        c1837350xnu.getClass();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str = null;
        if (z) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (IMContact iMContact : list) {
                if (iMContact instanceof IMUser) {
                    String uid = ((IMUser) iMContact).getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    arrayList.add(uid);
                }
            }
        }
        String str2 = ((C1837350xnu) aCListenerS23S1300000_8.l1).M4;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            str2 = null;
        }
        if (str2.length() != 0 && arrayList != null && !arrayList.isEmpty()) {
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            String str3 = ((C1837350xnu) aCListenerS23S1300000_8.l1).M4;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                str3 = null;
            }
            interfaceC1836980xnJJoin.LJIIIZ(str3, arrayList, false, 0, null, null);
            C1745020vOz.LIZLLL((Context) aCListenerS23S1300000_8.l3, R.string.__res_0x7f11412e);
            String str4 = aCListenerS23S1300000_8.s0;
            List<IMContact> list2 = (List) aCListenerS23S1300000_8.l2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (IMContact iMContact2 : list2) {
                Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                arrayList2.add(iMContact2);
            }
            String str5 = ((C1837350xnu) aCListenerS23S1300000_8.l1).M4;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            } else {
                str = str5;
            }
            C1854550yFe.LJJLIIIJLJLI("add", str4, "confirm", str, arrayList2);
        }
    }

    public ACListenerS23S1300000_8(C1837350xnu c1837350xnu, List list, Context context, int i) {
        this.$t = i;
        this.l1 = c1837350xnu;
        this.l2 = list;
        this.l3 = context;
        this.s0 = "group_agree";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS23S1300000_8(Object obj, Conversation conversation, Function0<Unit> function0, Function0<Unit> function02, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = conversation;
        this.l3 = function0;
        this.s0 = function02;
    }
}
