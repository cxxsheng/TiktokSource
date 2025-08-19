package X;

import com.bd.im.model.share.ShareFunctionKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0eM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089730eM4 {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;

    static {
        ShareFunctionKey shareFunctionKey = ShareFunctionKey.CHAT_MERGE;
        ShareFunctionKey shareFunctionKey2 = ShareFunctionKey.COPY_LINK;
        ShareFunctionKey shareFunctionKey3 = ShareFunctionKey.QR_CODE;
        ShareFunctionKey shareFunctionKey4 = ShareFunctionKey.MORE;
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{shareFunctionKey.getFunctionKey(), shareFunctionKey2.getFunctionKey(), shareFunctionKey3.getFunctionKey(), shareFunctionKey4.getFunctionKey()});
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{shareFunctionKey.getFunctionKey(), ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), shareFunctionKey4.getFunctionKey()});
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{shareFunctionKey2.getFunctionKey(), shareFunctionKey3.getFunctionKey()});
    }
}
