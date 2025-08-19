package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257601DHv {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(List<C1603020rhx> list) {
        Object next;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("X-ByteLink-Cursor", ((C1603020rhx) next).LIZ, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null) {
            return null;
        }
        return c1603020rhx.LIZIZ;
    }

    @JvmStatic
    public static final String LIZIZ(List<C1603020rhx> list) {
        Object next;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("X-ByteLink-InternalExt", ((C1603020rhx) next).LIZ, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null) {
            return null;
        }
        return c1603020rhx.LIZIZ;
    }

    @JvmStatic
    public static final String LIZJ(List<C1603020rhx> list) {
        Object next;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("im-internal_ext", ((C1603020rhx) next).LIZ, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null) {
            return null;
        }
        return c1603020rhx.LIZIZ;
    }

    @JvmStatic
    public static final String LIZLLL(List<UMGWCustomData> list) {
        Object next;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                UMGWCustomData uMGWCustomData = (UMGWCustomData) next;
                if (StringsKt__StringsJVMKt.equals("im-internal_ext", uMGWCustomData.key, true) || StringsKt__StringsJVMKt.equals("internal_ext", uMGWCustomData.key, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        UMGWCustomData uMGWCustomData2 = (UMGWCustomData) next;
        if (uMGWCustomData2 == null) {
            return null;
        }
        return uMGWCustomData2.value;
    }

    @JvmStatic
    public static final String LJ(PayloadItem payloadItem) {
        Object next;
        String str;
        List<C1603020rhx> headers = payloadItem.getHeaders();
        if (headers != null) {
            Iterator<T> it = headers.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals("im-logid", ((C1603020rhx) next).LIZ, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1603020rhx c1603020rhx = (C1603020rhx) next;
            if (c1603020rhx != null && (str = c1603020rhx.LIZIZ) != null) {
                return str;
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final String LJFF(C19867812hd c19867812hd) {
        List<C1603020rhx> list;
        Object next;
        String str;
        if (c19867812hd != null && (list = c19867812hd.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsJVMKt.equals("x-tt-logid", ((C1603020rhx) next).LIZ, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1603020rhx c1603020rhx = (C1603020rhx) next;
            if (c1603020rhx != null && (str = c1603020rhx.LIZIZ) != null) {
                return str;
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final Long LJII(List<C1603020rhx> list) {
        Object next;
        String str;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals("im-now", ((C1603020rhx) next).LIZ, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null || (str = c1603020rhx.LIZIZ) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    @JvmStatic
    public static final String LJI(SdkResponse sdkResponse) {
        ?? EmptyList;
        List<SdkMessage> list;
        if (sdkResponse != null && (list = sdkResponse.messages) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (SdkMessage sdkMessage : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sdkMessage.method);
                sb.append(':');
                sb.append(sdkMessage.msg_type);
                sb.append(':');
                sb.append(sdkMessage.msg_id);
                EmptyList.add(StringBuilderCache.release(sb));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (Iterable) EmptyList);
        Intrinsics.checkNotNullExpressionValue(strJoin, "TextUtils.join(\",\", resp…} ?: emptyList<String>())");
        return strJoin;
    }
}
