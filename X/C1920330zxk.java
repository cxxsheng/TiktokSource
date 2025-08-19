package X;

import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0zxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920330zxk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IdentityTagInfo identityTagInfo) {
        if (identityTagInfo == null) {
            return false;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 17, 13, 14, 19, 7, 6}).contains(Integer.valueOf(identityTagInfo.getTagInfoType()));
    }
}
