package X;

import com.ss.android.ecom.pigeon.base.api.IMMember;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ed1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100240ed1 {
    public static List LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMProxyMember iMProxyMember = (IMProxyMember) it.next();
            final long uid = iMProxyMember.getUid();
            final String alias = iMProxyMember.getAlias();
            final int roleId = iMProxyMember.getRoleId();
            final String bizRole = iMProxyMember.getBizRole();
            final String groupSymbol = iMProxyMember.getGroupSymbol();
            final int conversationType = iMProxyMember.getConversationType();
            final String conversationId = iMProxyMember.getConversationId();
            arrayList.add(new IMMember(roleId, alias, bizRole, uid, groupSymbol, conversationId, conversationType) { // from class: X.0ed5
                public static final /* synthetic */ int LJII = 0;
                public final long LIZ;
                public final String LIZIZ;
                public final int LIZJ;
                public final String LIZLLL;
                public final String LJ;
                public final int LJFF;
                public final String LJI;

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final String getAlias() {
                    return this.LIZIZ;
                }

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final String getBizRole() {
                    return this.LIZLLL;
                }

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final String getConversationId() {
                    return this.LJI;
                }

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final int getConversationType() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final String getGroupSymbol() {
                    return this.LJ;
                }

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final int getRoleId() {
                    return this.LIZJ;
                }

                @Override // com.ss.android.ecom.pigeon.base.api.IMMember
                public final long getUid() {
                    return this.LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(alias, "alias");
                    Intrinsics.checkNotNullParameter(bizRole, "bizRole");
                    Intrinsics.checkNotNullParameter(groupSymbol, "groupSymbol");
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    this.LIZ = uid;
                    this.LIZIZ = alias;
                    this.LIZJ = roleId;
                    this.LIZLLL = bizRole;
                    this.LJ = groupSymbol;
                    this.LJFF = conversationType;
                    this.LJI = conversationId;
                }
            });
        }
        return arrayList;
    }
}
