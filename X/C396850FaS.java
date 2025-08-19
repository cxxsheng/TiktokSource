package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.join.util.InvitationDialogHelper;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396850FaS {
    public static final List<InterfaceC396910FaY> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new InterfaceC396910FaY() { // from class: X.0FaR
            @Override // X.InterfaceC396910FaY
            public final boolean LIZ(CheckMsgInfo checkMsg) {
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Integer statusCode = checkMsg.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 7508) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC396910FaY
            public final void LIZIZ(String str, Context context, List contactList, CheckMsgInfo checkMsg, Function1 callback) {
                String string;
                Resources resources;
                Intrinsics.checkNotNullParameter(contactList, "contactList");
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (context == null || (resources = context.getResources()) == null || (string = resources.getString(R.string.__res_0x7f11433a)) == null) {
                    string = "";
                }
                InvitationDialogHelper.LIZ(str, context, string, contactList, "member_agree", callback);
            }
        });
        arrayList.add(new InterfaceC396910FaY() { // from class: X.0FaQ
            @Override // X.InterfaceC396910FaY
            public final boolean LIZ(CheckMsgInfo checkMsg) {
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Integer statusCode = checkMsg.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 7534) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC396910FaY
            public final void LIZIZ(String str, Context context, List contactList, CheckMsgInfo checkMsg, Function1 callback) {
                Resources resources;
                Intrinsics.checkNotNullParameter(contactList, "contactList");
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String statusMsg = checkMsg.getStatusMsg();
                if (statusMsg == null && (context == null || (resources = context.getResources()) == null || (statusMsg = resources.getString(R.string.__res_0x7f114102)) == null)) {
                    statusMsg = "";
                }
                InvitationDialogHelper.LIZ(str, context, statusMsg, contactList, "member_threshold", callback);
            }
        });
        arrayList.add(new InterfaceC396910FaY() { // from class: X.0FaP
            @Override // X.InterfaceC396910FaY
            public final boolean LIZ(CheckMsgInfo checkMsg) {
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Integer statusCode = checkMsg.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 7602) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC396910FaY
            public final void LIZIZ(String str, Context context, List contactList, CheckMsgInfo checkMsg, Function1 callback) {
                Resources resources;
                Intrinsics.checkNotNullParameter(contactList, "contactList");
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String statusMsg = checkMsg.getStatusMsg();
                if (statusMsg == null && (context == null || (resources = context.getResources()) == null || (statusMsg = resources.getString(R.string.__res_0x7f114103)) == null)) {
                    statusMsg = "";
                }
                InvitationDialogHelper.LIZ(str, context, statusMsg, contactList, "member_threshold", callback);
            }
        });
        arrayList.add(new InterfaceC396910FaY() { // from class: X.0FaO
            @Override // X.InterfaceC396910FaY
            public final boolean LIZ(CheckMsgInfo checkMsg) {
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Integer statusCode = checkMsg.getStatusCode();
                if (statusCode == null || statusCode.intValue() != 7511) {
                    Integer statusCode2 = checkMsg.getStatusCode();
                    if (statusCode2 != null && statusCode2.intValue() == 7504) {
                        return true;
                    }
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC396910FaY
            public final void LIZIZ(String str, Context context, List contactList, CheckMsgInfo checkMsg, Function1 callback) throws Resources.NotFoundException {
                String string;
                Intrinsics.checkNotNullParameter(contactList, "contactList");
                Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
                Intrinsics.checkNotNullParameter(callback, "callback");
                List<IMUser> invalidMembers = checkMsg.getInvalidMembers();
                if (invalidMembers != null) {
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(invalidMembers, "、", null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(360), 30, null);
                    if (invalidMembers.size() > 1) {
                        string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, strJoinToString$default, Integer.valueOf(invalidMembers.size()));
                    } else {
                        string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, strJoinToString$default);
                    }
                    Intrinsics.checkNotNull(string);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(invalidMembers, 10));
                    Iterator<T> it = invalidMembers.iterator();
                    while (it.hasNext()) {
                        String uid = ((IMUser) it.next()).getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        arrayList2.add(uid);
                    }
                    InvitationDialogHelper.LIZ(str, context, string, arrayList2, "group_agree", callback);
                }
            }
        });
    }
}
