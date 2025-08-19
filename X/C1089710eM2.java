package X;

import com.bd.im.model.share.ShareFunctionKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0eM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089710eM2 {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;

    static {
        ShareFunctionKey shareFunctionKey = ShareFunctionKey.RECOMMEND_FRIEND;
        ShareFunctionKey shareFunctionKey2 = ShareFunctionKey.SHARE_COPY_TOKEN;
        ShareFunctionKey shareFunctionKey3 = ShareFunctionKey.REPORT;
        ShareFunctionKey shareFunctionKey4 = ShareFunctionKey.CHAT_MERGE;
        ShareFunctionKey shareFunctionKey5 = ShareFunctionKey.CREATE_GROUP;
        ShareFunctionKey shareFunctionKey6 = ShareFunctionKey.DISLIKE;
        ShareFunctionKey shareFunctionKey7 = ShareFunctionKey.PERMISSION;
        ShareFunctionKey shareFunctionKey8 = ShareFunctionKey.DELETE;
        ShareFunctionKey shareFunctionKey9 = ShareFunctionKey.TOP;
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{shareFunctionKey.getFunctionKey(), shareFunctionKey2.getFunctionKey(), shareFunctionKey3.getFunctionKey(), shareFunctionKey4.getFunctionKey(), shareFunctionKey5.getFunctionKey(), shareFunctionKey6.getFunctionKey(), shareFunctionKey7.getFunctionKey(), shareFunctionKey8.getFunctionKey(), shareFunctionKey9.getFunctionKey()});
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{shareFunctionKey.getFunctionKey(), shareFunctionKey4.getFunctionKey(), shareFunctionKey5.getFunctionKey()});
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{shareFunctionKey2.getFunctionKey(), shareFunctionKey3.getFunctionKey(), shareFunctionKey6.getFunctionKey(), shareFunctionKey7.getFunctionKey(), shareFunctionKey8.getFunctionKey(), shareFunctionKey9.getFunctionKey()});
    }
}
