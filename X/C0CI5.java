package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CI5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CI5 {
    public static final boolean LIZ(C0CI6 c0ci6) {
        Intrinsics.checkNotNullParameter(c0ci6, "<this>");
        C0CI3 c0ci3 = c0ci6.LIZIZ;
        if (c0ci3 != null && c0ci3.LJI == 1) {
            if (c0ci3.LJ) {
                return true;
            }
            return false;
        }
        C315640CIt c315640CIt = c0ci6.LIZJ;
        if (c315640CIt != null && c315640CIt.LIZIZ) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(C0CI6 c0ci6) {
        Intrinsics.checkNotNullParameter(c0ci6, "<this>");
        if (LIZLLL(c0ci6) && LIZJ(c0ci6)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(C0CI6 c0ci6) {
        Intrinsics.checkNotNullParameter(c0ci6, "<this>");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c0ci6.LIZ;
        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getLinkType() == 1) {
            return true;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = c0ci6.LIZ;
        if (iLinkPlayerInfoBridge2 != null && iLinkPlayerInfoBridge2.getLinkType() == 3) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(C0CI6 c0ci6) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(c0ci6, "<this>");
        C0CI3 c0ci3 = c0ci6.LIZIZ;
        if (c0ci3 != null && c0ci3.LJI == 1) {
            if (c0ci3.LIZJ) {
                return false;
            }
        } else {
            C315640CIt c315640CIt = c0ci6.LIZJ;
            if (c315640CIt != null && (numValueOf = Integer.valueOf(c315640CIt.LIZJ)) != null) {
                if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static final String LJ(C0CI6 c0ci6) {
        String idString;
        String nickName;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(c0ci6, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{uid: ");
        IBaseUser user = c0ci6.LIZ.getUser();
        Long lValueOf = null;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        sb.append(", nickName:");
        IBaseUser user2 = c0ci6.LIZ.getUser();
        if (user2 != null) {
            nickName = user2.getNickName();
        } else {
            nickName = null;
        }
        sb.append(nickName);
        sb.append(", isUnSilence: ");
        sb.append(ILinkPlayerInfoBridgeKt.isUnSilence(c0ci6.LIZ));
        sb.append(", isTalking: ");
        C0CI3 c0ci3 = c0ci6.LIZIZ;
        if (c0ci3 != null) {
            boolValueOf = Boolean.valueOf(c0ci3.LJ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", lastTalkingTime: ");
        C0CI3 c0ci32 = c0ci6.LIZIZ;
        if (c0ci32 != null) {
            lValueOf = Long.valueOf(c0ci32.LJFF);
        }
        sb.append(lValueOf);
        sb.append(", joinChannelTime: ");
        sb.append(c0ci6.LIZ.getJoinChannelTime());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
