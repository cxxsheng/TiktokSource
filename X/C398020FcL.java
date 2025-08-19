package X;

import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter;
import com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter;
import com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter;
import com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.NonSocialGroupFilter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0FcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398020FcL {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static InterfaceC394340FRl LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt__StringsJVMKt.startsWith$default(key, "filter_source_", false, 2, null)) {
            String strSubstring = key.substring(14);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new ContactSourceFilter(strSubstring);
        }
        switch (key.hashCode()) {
            case -1834714874:
                if (key.equals("filter_block")) {
                    return new InterfaceC394340FRl() { // from class: X.0FRk
                        @Override // X.InterfaceC394340FRl
                        public final Object LIZ(IMContact iMContact, Continuation<? super Boolean> continuation) {
                            boolean zLIZIZ;
                            if (iMContact instanceof IMUser) {
                                zLIZIZ = ((IMUser) iMContact).isBlock();
                            } else {
                                if (iMContact instanceof IMConversation) {
                                    Long lBoxLong = Boxing.boxLong(C1754620veT.LJ(((IMConversation) iMContact).getConversationId()));
                                    if (lBoxLong.longValue() > 0) {
                                        Boolean boolBoxBoolean = null;
                                        if (1 != 0) {
                                            long jLongValue = lBoxLong.longValue();
                                            C0FF8 c0ff8 = new C0FF8();
                                            c0ff8.LIZ.LIZ = String.valueOf(jLongValue);
                                            UserRequestParam userRequestParam = c0ff8.LIZ;
                                            userRequestParam.LJ = "ContactBlockFilter";
                                            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                                            if (iMUserLJIILJJIL != null) {
                                                boolBoxBoolean = Boxing.boxBoolean(iMUserLJIILJJIL.isBlock());
                                            }
                                            zLIZIZ = C098S.LIZIZ(boolBoxBoolean);
                                        }
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                                zLIZIZ = false;
                            }
                            return Boxing.boxBoolean(zLIZIZ);
                        }
                    };
                }
                return null;
            case -1829917960:
                if (key.equals("filter_group")) {
                    return new InterfaceC394340FRl() { // from class: X.0FcK
                        @Override // X.InterfaceC394340FRl
                        public final Object LIZ(IMContact iMContact, Continuation<? super Boolean> continuation) {
                            boolean z;
                            if ((iMContact instanceof IMConversation) && ((IMConversation) iMContact).isGroupChat()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boxing.boxBoolean(z);
                        }
                    };
                }
                return null;
            case -1058479696:
                if (key.equals("filter_invalid_group")) {
                    return new InvalidGroupFilter();
                }
                return null;
            case -890346392:
                if (key.equals("filter_fold")) {
                    return new FoldConversationFilter();
                }
                return null;
            case -889968717:
                if (key.equals("filter_self")) {
                    return new InterfaceC394340FRl() { // from class: X.0FSR
                        @Override // X.InterfaceC394340FRl
                        public final Object LIZ(IMContact iMContact, Continuation<? super Boolean> continuation) {
                            if (iMContact instanceof IMUser) {
                                String uid = ((IMUser) iMContact).getUid();
                                if (uid == null) {
                                    uid = "";
                                }
                                return Boxing.boxBoolean(C568800MCl.LJII(uid));
                            }
                            if (iMContact instanceof IMConversation) {
                                return Boxing.boxBoolean(C568800MCl.LJII(String.valueOf(C1754620veT.LJ(((IMConversation) iMContact).getConversationId()))));
                            }
                            return Boxing.boxBoolean(false);
                        }
                    };
                }
                return null;
            case -25129216:
                if (key.equals("filter_not_social_group")) {
                    return new NonSocialGroupFilter();
                }
                return null;
            case 517046089:
                if (key.equals("filter_b_account")) {
                    return new InterfaceC394340FRl() { // from class: X.0FcM
                        @Override // X.InterfaceC394340FRl
                        public final Object LIZ(IMContact iMContact, Continuation<? super Boolean> continuation) {
                            boolean zIsNewBusinessAccount;
                            if (iMContact instanceof IMUser) {
                                zIsNewBusinessAccount = ((IMUser) iMContact).isNewBusinessAccount();
                            } else {
                                zIsNewBusinessAccount = false;
                            }
                            return Boxing.boxBoolean(zIsNewBusinessAccount);
                        }
                    };
                }
                return null;
            case 1517766833:
                if (key.equals("filter_not_friend")) {
                    return new InterfaceC394340FRl() { // from class: X.0FRm
                        @Override // X.InterfaceC394340FRl
                        public final Object LIZ(IMContact iMContact, Continuation<? super Boolean> continuation) {
                            boolean z;
                            if ((iMContact instanceof IMUser) && ((IMUser) iMContact).getFollowStatus() == 2) {
                                z = false;
                            } else {
                                z = true;
                            }
                            return Boxing.boxBoolean(z);
                        }
                    };
                }
                return null;
            case 1777508284:
                if (key.equals("filter_private")) {
                    return new InterfaceC394340FRl() { // from class: X.0FcA
                        @Override // X.InterfaceC394340FRl
                        public final Object LIZ(IMContact iMContact, Continuation<? super Boolean> continuation) {
                            boolean z;
                            if ((iMContact instanceof IMUser) || ((iMContact instanceof IMConversation) && !((IMConversation) iMContact).isGroupChat())) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boxing.boxBoolean(z);
                        }
                    };
                }
                return null;
            default:
                return null;
        }
    }
}
