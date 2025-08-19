package X;

import com.ss.android.ugc.aweme.profile.api.CollectionType;

/* renamed from: X.10Kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19269910Kg {
    public static CollectionType LIZ(int i) {
        CollectionType collectionType = CollectionType.clientTypeMap.get(Integer.valueOf(i));
        if (collectionType == null) {
            return CollectionType.UnSupport;
        }
        return collectionType;
    }

    public static CollectionType LIZIZ(int i) {
        CollectionType collectionType = CollectionType.serverTypeMap.get(Integer.valueOf(i));
        if (collectionType == null) {
            return CollectionType.UnSupport;
        }
        return collectionType;
    }
}
