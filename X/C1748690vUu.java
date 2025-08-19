package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0vUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748690vUu {
    public static final boolean LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LIZIZ(Collection<? extends Object> collection) {
        boolean z;
        if (collection != null && !collection.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final long LJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = -1;
        if (z) {
            return -1L;
        }
        try {
            j = Long.parseLong(str);
            return j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.ext2.ExtensionsKt", "toUidLong", "java/lang/Throwable", ProfileManager.VERSION);
            C20437814rN.LIZLLL();
            IMLog.e("iesimcore", th);
            return j;
        }
    }

    public static final List<Long> LJI(List<String> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(LJ(it.next())));
        }
        return arrayList;
    }

    public static final <T> long LJFF(String str, IRequestListener<T> iRequestListener) {
        long jLJ = LJ(str);
        if (jLJ <= 0) {
            IMError.Builder builderLIZIZ = IMError.LIZIZ();
            builderLIZIZ.LIZ.LIZIZ = -100000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uid invalid: ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            IMError iMError = builderLIZIZ.LIZ;
            iMError.LIZJ = strRelease;
            iRequestListener.onFailure(iMError);
        }
        return jLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Egj] */
    public static C375260Egj LIZJ(Function2 function2, Function2 function22, int i) {
        final Function2 function23 = function22;
        final Function2 function24 = function2;
        final Function2 function25 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if ((i & 1) != 0) {
            function24 = null;
        }
        if ((i & 2) != 0) {
            function23 = null;
        }
        final Object[] objArr4 = objArr3 == true ? 1 : 0;
        final Object[] objArr5 = objArr2 == true ? 1 : 0;
        final Object[] objArr6 = objArr == true ? 1 : 0;
        return new InterfaceC1709990uUU() { // from class: X.0Egj
            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                Function2<Conversation, Message, Unit> function26 = objArr4;
                if (function26 != null) {
                    function26.invoke(conversation, message);
                }
            }

            @Override // X.InterfaceC1754480veF
            public final void LIZJ(Conversation conversation, List<Message> list) {
                Function2<Conversation, List<Message>, Unit> function26 = function23;
                if (function26 != null) {
                    function26.invoke(conversation, list);
                }
            }

            @Override // X.InterfaceC1754480veF
            public final void LIZLLL(Conversation conversation, Message message) {
                Function2<Conversation, Message, Unit> function26 = function24;
                if (function26 != null) {
                    function26.invoke(conversation, message);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                Function3<Conversation, Message, IMError, Unit> function3 = objArr5;
                if (function3 != null) {
                    function3.invoke(conversation, message, iMError);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LJ(Conversation conversation, List<Message> list, Map<Message, IMError> map) {
                Function3<Conversation, List<Message>, Map<Message, ? extends IMError>, Unit> function3 = objArr6;
                if (function3 != null) {
                    function3.invoke(conversation, list, map);
                }
            }
        };
    }

    public static C1745310vPS LIZLLL(Function1 function1, Function1 function12, int i) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function12 = null;
        }
        return new C1745310vPS(function1, function12);
    }
}
