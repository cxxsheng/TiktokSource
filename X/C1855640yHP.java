package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIMIncentiveGroupConfig;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatGroupEstablishSettings;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855640yHP {
    public static final boolean LIZ(ChatRelation chatRelation) {
        if (chatRelation != null) {
            if (LJ(chatRelation) || LIZLLL(chatRelation)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZIZ(ChatRelation chatRelation) {
        if (chatRelation != null) {
            if (chatRelation.getRelationStatus() == 1 || chatRelation.getRelationStatus() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJFF(ChatRelation chatRelation) {
        Intrinsics.checkNotNullParameter(chatRelation, "<this>");
        return Intrinsics.areEqual(chatRelation.getInviterIdentityId(), PlatformAbility.LIZIZ.getAccount().getCurUserId());
    }

    public static final boolean LIZLLL(ChatRelation chatRelation) {
        boolean z;
        Integer numValueOf;
        int size;
        if (chatRelation == null) {
            return false;
        }
        if (chatRelation.isGroupChat()) {
            if (chatRelation.getRelationStatus() != 2) {
                return false;
            }
            if (chatRelation.isColdStart()) {
                IMLog.i("isColdStart");
                List<RelationIdentity> identityList = chatRelation.getIdentityList();
                if ((identityList == null || identityList.isEmpty()) && ((Boolean) IncentiveChatGroupEstablishSettings.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                List<RelationIdentity> identityList2 = chatRelation.getIdentityList();
                if (identityList2 == null) {
                    return false;
                }
                for (RelationIdentity relationIdentity : identityList2) {
                    if (Intrinsics.areEqual(relationIdentity.getIdentityId(), curUserId)) {
                        if (relationIdentity.getInteractionType() != 2) {
                            return false;
                        }
                        return true;
                    }
                }
                return false;
            }
            String curUserId2 = PlatformAbility.LIZIZ.getAccount().getCurUserId();
            List<RelationIdentity> identityList3 = chatRelation.getIdentityList();
            if (identityList3 != null) {
                loop1: while (true) {
                    z = false;
                    for (RelationIdentity relationIdentity2 : identityList3) {
                        if (Intrinsics.areEqual(relationIdentity2.getIdentityId(), curUserId2)) {
                            if (relationIdentity2.getInteractionType() == 2) {
                                z = true;
                            }
                        }
                    }
                }
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Not isColdStart receive=");
            sb.append(z);
            sb.append(" size=");
            List<RelationIdentity> identityList4 = chatRelation.getIdentityList();
            if (identityList4 != null) {
                numValueOf = Integer.valueOf(identityList4.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb));
            if (!z) {
                return false;
            }
            List<RelationIdentity> identityList5 = chatRelation.getIdentityList();
            if (identityList5 != null) {
                size = identityList5.size();
            } else {
                size = 0;
            }
            if (size < ABIMIncentiveGroupConfig.LIZ().LIZIZ()) {
                return false;
            }
            return true;
        }
        if (chatRelation.getRelationStatus() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(ChatRelation chatRelation) {
        Integer numValueOf;
        boolean z = false;
        if (chatRelation == null) {
            return false;
        }
        if (chatRelation.isGroupChat() && chatRelation.getRelationStatus() == 1) {
            if (chatRelation.isColdStart()) {
                IMLog.i("isColdStart");
                List<RelationIdentity> identityList = chatRelation.getIdentityList();
                if ((identityList == null || identityList.isEmpty()) && ((Boolean) IncentiveChatGroupEstablishSettings.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                List<RelationIdentity> identityList2 = chatRelation.getIdentityList();
                if (identityList2 != null) {
                    for (RelationIdentity relationIdentity : identityList2) {
                        if (Intrinsics.areEqual(relationIdentity.getIdentityId(), curUserId)) {
                            if (relationIdentity.getInteractionType() != 2) {
                                return false;
                            }
                            return true;
                        }
                    }
                }
            } else {
                String curUserId2 = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                List<RelationIdentity> identityList3 = chatRelation.getIdentityList();
                if (identityList3 != null) {
                    loop1: while (true) {
                        z = false;
                        for (RelationIdentity relationIdentity2 : identityList3) {
                            if (Intrinsics.areEqual(relationIdentity2.getIdentityId(), curUserId2)) {
                                if (relationIdentity2.getInteractionType() == 2) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not isColdStart receive=");
                sb.append(z);
                sb.append(" size=");
                List<RelationIdentity> identityList4 = chatRelation.getIdentityList();
                if (identityList4 != null) {
                    numValueOf = Integer.valueOf(identityList4.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog.i(StringBuilderCache.release(sb));
            }
        }
        return z;
    }

    public static final boolean LIZJ(ChatRelation chatRelation, boolean z) {
        if (chatRelation == null) {
            return false;
        }
        if (z) {
            if ((chatRelation.getRelationStatus() != 1 && chatRelation.getRelationStatus() != 2) || chatRelation.getQuota() <= chatRelation.getUsedQuota()) {
                return false;
            }
        } else if (chatRelation.getRelationStatus() != 1) {
            return false;
        }
        return true;
    }
}
