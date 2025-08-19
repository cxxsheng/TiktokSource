package X;

import Y.ACallableS392S0100000_4;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0LsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560910LsU extends AbstractC560930LsW {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.AbstractC560930LsW
    public final HashSet<String> LIZIZ() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("1-互关");
        hashSet.add("1-仅我关注对方");
        hashSet.add("1-仅对方关注我");
        hashSet.add("1-无关注");
        hashSet.add("1-无需处理");
        return hashSet;
    }

    public static String LIZLLL(IMUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        int iLIZ = C0FEC.LIZ(user);
        if (iLIZ != 0) {
            if (iLIZ != 1) {
                if (iLIZ != 2) {
                    return "1-无关注";
                }
                return "1-仅我关注对方";
            }
            return "1-仅对方关注我";
        }
        return "1-互关";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    @Override // X.AbstractC560930LsW
    public final HashSet<Conversation> LIZJ(List<? extends Conversation> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        HashSet<Conversation> hashSet = new HashSet<>();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        HashMap map = new HashMap();
        for (Conversation conversation : conversations) {
            if (conversation.isSingleChat()) {
                String strLJIL = ConversationExtKt.LJIL(conversation);
                String strLJIJ = ConversationExtKt.LJIJ(conversation);
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = strLJIL;
                userRequestParam.LIZIZ = strLJIJ;
                UserRequestParam userRequestParam2 = c0ff8.LIZ;
                userRequestParam2.LJ = "syncSingleLabel";
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam2);
                if (iMUserLJJ != null) {
                    String strLIZLLL = LIZLLL(iMUserLJJ);
                    if (!ConversationExtKt.LJIIIZ(conversation, strLIZLLL)) {
                        LIZ(conversation, strLIZLLL);
                        hashSet.add(conversation);
                    }
                } else {
                    ((List) objectRef.element).add(strLJIJ);
                    if (strLJIJ != null) {
                        map.put(strLJIJ, conversation);
                    }
                }
            } else if (!ConversationExtKt.LJIIIZ(conversation, "1-无需处理")) {
                LIZ(conversation, "1-无需处理");
                hashSet.add(conversation);
            }
        }
        if (!((List) objectRef.element).isEmpty()) {
            Task.call(new ACallableS392S0100000_4(new ALambdaS287S0300000_13(objectRef, (Ref.ObjectRef<List<String>>) this, (C560910LsU) map, (HashMap<String, Conversation>) 13), 35), ImThreadManager.LJFF());
        }
        return hashSet;
    }
}
