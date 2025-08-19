package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.PrivateRelationStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.100p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192188100p {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, User user) {
        List<PrivateRelationStruct> list;
        Object next;
        if (user == null || (list = user.privateRelationList) == null) {
            return 0;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((PrivateRelationStruct) next).relationType == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PrivateRelationStruct privateRelationStruct = (PrivateRelationStruct) next;
        if (privateRelationStruct == null) {
            return 0;
        }
        return privateRelationStruct.relationValue;
    }

    public static void LIZIZ(User user, int i, int i2) {
        Object obj = null;
        if (user != null) {
            List<PrivateRelationStruct> list = user.privateRelationList;
            if (list != null) {
                List<PrivateRelationStruct> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                if (mutableList == null) {
                    if (user == null) {
                        return;
                    }
                } else {
                    Iterator<T> it = mutableList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((PrivateRelationStruct) next).relationType == i) {
                            obj = next;
                            break;
                        }
                    }
                    PrivateRelationStruct privateRelationStruct = (PrivateRelationStruct) obj;
                    if (privateRelationStruct == null) {
                        PrivateRelationStruct privateRelationStruct2 = new PrivateRelationStruct();
                        privateRelationStruct2.relationType = i;
                        privateRelationStruct2.relationValue = i2;
                        mutableList.add(privateRelationStruct2);
                    } else {
                        privateRelationStruct.relationValue = i2;
                    }
                    if (user == null) {
                        return;
                    }
                    user.privateRelationList = mutableList;
                    return;
                }
            }
            PrivateRelationStruct privateRelationStruct3 = new PrivateRelationStruct();
            privateRelationStruct3.relationType = i;
            privateRelationStruct3.relationValue = i2;
            user.privateRelationList = CollectionsKt__CollectionsJVMKt.listOf(privateRelationStruct3);
        }
    }
}
