package X;

import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.ActionBarCloneXNetFetcher;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740330vHQ {
    public static final C1740330vHQ LIZ = new C1740330vHQ();

    public final boolean LIZJ() {
        return C1734930v8i.LIZ();
    }

    public final boolean LIZLLL() {
        CloneXEmojiManager.a.getClass();
        return CloneXEmojiManager.b;
    }

    public final String LIZIZ() {
        CloneXEmojiManager.a.getClass();
        String value = CloneXEmojiManager.g.getValue();
        if (value == null) {
            String string = C1739920vGl.LIZ().LIZ.getString("key_clone_x_emoji_tab_icon_uri", "");
            Intrinsics.checkNotNullExpressionValue(string, "getCloneXTabIconUri(...)");
            return string;
        }
        return value;
    }

    public final void LJI(String str) {
        CloneXEmojiManager.a.getClass();
        CloneXEmojiManager.LIZLLL(str, false, true);
    }

    public final void LJFF(List<String> stickerId) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        CloneXEmojiManager.a.getClass();
        if (!stickerId.isEmpty()) {
            new ActionBarCloneXNetFetcher(CloneXEmojiManager.l, stickerId).LIZIZ();
        }
    }

    public final CloneXEmoji LIZ(String str, String str2) {
        List<CloneXEmoji> allXEmojis;
        List<CloneXEmoji> allXEmojis2;
        Object next;
        CloneXEmojiManager.a.getClass();
        Object obj = null;
        if (str != null) {
            if (str2 != null && str2.length() != 0) {
                C1740880vIJ c1740880vIJ = CloneXEmojiManager.k;
                if (c1740880vIJ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                    c1740880vIJ = null;
                }
                CloneXMultiEmojiRawData cloneXMultiEmojiRawDataLJ = c1740880vIJ.LJ(str2);
                if (cloneXMultiEmojiRawDataLJ != null && (allXEmojis2 = cloneXMultiEmojiRawDataLJ.getAllXEmojis()) != null) {
                    Iterator<T> it = allXEmojis2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((CloneXEmoji) next).getStickerId(), str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    CloneXEmoji cloneXEmoji = (CloneXEmoji) next;
                    if (cloneXEmoji != null) {
                        return cloneXEmoji;
                    }
                }
            }
            C1740900vIL c1740900vIL = CloneXEmojiManager.j;
            if (c1740900vIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selfPresenter");
                c1740900vIL = null;
            }
            CloneXEmojiRawData cloneXEmojiRawData = (CloneXEmojiRawData) c1740900vIL.LJ(null);
            if (cloneXEmojiRawData != null && (allXEmojis = cloneXEmojiRawData.getAllXEmojis()) != null) {
                Iterator<T> it2 = allXEmojis.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((CloneXEmoji) next2).getStickerId(), str)) {
                        obj = next2;
                        break;
                    }
                }
                CloneXEmoji cloneXEmoji2 = (CloneXEmoji) obj;
                if (cloneXEmoji2 != null) {
                    return cloneXEmoji2;
                }
            }
        }
        return (CloneXEmoji) ((LinkedHashMap) CloneXEmojiManager.h).get(str);
    }

    public final void LJ(User user, Boolean bool, String secUid) {
        boolean z;
        CloneXEmojiManager.a.getClass();
        if (user != null && user.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (secUid != null && secUid.length() != 0) {
            C1740880vIJ c1740880vIJ = CloneXEmojiManager.k;
            if (c1740880vIJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiPresenter");
                c1740880vIJ = null;
            }
            c1740880vIJ.getClass();
            Intrinsics.checkNotNullParameter(secUid, "secUid");
            boolean zLJII = c1740880vIJ.LJII(secUid);
            if (bool != null) {
                c1740880vIJ.LIZJ.put(secUid, Boolean.valueOf(bool.booleanValue()));
            }
            if (boolValueOf != null) {
                c1740880vIJ.LIZLLL.put(secUid, Boolean.valueOf(boolValueOf.booleanValue()));
            }
            if (zLJII != c1740880vIJ.LJII(secUid)) {
                EventBusWrapper.post(new C1740550vHm(secUid));
            }
        }
    }
}
