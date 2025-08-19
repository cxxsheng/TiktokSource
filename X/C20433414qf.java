package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.cache.ConversationMemoryCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.CommonDependImpl$getBusinessDepend$1;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20433414qf extends AbstractC1723460uqD {
    public static final C20433414qf LIZIZ = new C20433414qf();

    public final List<Conversation> LJFF() {
        List<Conversation> listS2 = C20433614qh.LJ().S2();
        Intrinsics.checkNotNullExpressionValue(listS2, "getGroupConversationSync(...)");
        return listS2;
    }

    public final InterfaceC1866510yYw<String, Conversation> LJIILIIL() {
        ConversationMemoryCache conversationMemoryCacheLLZLI = C20433614qh.LJ().LLZLI();
        Intrinsics.checkNotNullExpressionValue(conversationMemoryCacheLLZLI, "getConversationMemoryCache(...)");
        return conversationMemoryCacheLLZLI;
    }

    public final InterfaceC1481305kG LJIIZILJ() {
        InterfaceC1481305kG interfaceC1481305kGT = C20433614qh.LJ().T();
        Intrinsics.checkNotNullExpressionValue(interfaceC1481305kGT, "getIMCleanOrRestore(...)");
        return interfaceC1481305kGT;
    }

    public final Map<String, UnReadCountInfo> LJIJ() {
        Map<String, UnReadCountInfo> mapLLJJJJ = C20433614qh.LJ().LLJJJJ();
        Intrinsics.checkNotNullExpressionValue(mapLLJJJJ, "getImUnreadMap(...)");
        return mapLLJJJJ;
    }

    public final boolean LJIJJ() {
        return C20433614qh.LJ().c0();
    }

    public final void LIZ(InterfaceC1710080uUd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C20433614qh.LJ().addObserver(observer);
    }

    public final Conversation LJII(String str) {
        if (str == null) {
            return null;
        }
        return C20433614qh.LJ().getConversation(str);
    }

    public final Conversation LJIILJJIL(long j) {
        return C20433614qh.LJ().Q0(j);
    }

    public final long LJIJI(String str) {
        return C20433614qh.LJ().G0(str);
    }

    public final void LJJI(InterfaceC1710080uUd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C20433614qh.LJ().removeObserver(observer);
    }

    public final Conversation LJI(Long l) {
        if (l != null) {
            l.longValue();
            return C20433614qh.LJ().getConversation(l.longValue());
        }
        return null;
    }

    public final void LIZLLL(String conversationId, IRequestListener<String> iRequestListener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20433614qh.LJ().deleteConversation(conversationId, iRequestListener);
    }

    public final void LJ(String conversationId, IRequestListener<String> iRequestListener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20433614qh.LJ().D(conversationId);
    }

    public final Conversation LJIILL(String str, boolean z) {
        return C20433614qh.LJ().LJLILLLLZI(str, z);
    }

    public final void LJJIFFI(InterfaceC20413214nP observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C20433614qh.LJ().LLFII(observer, z);
    }

    public final void LIZIZ(String from, ArrayList<Conversation> conversions) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(conversions, "conversions");
        C20433614qh.LJ().j(from, conversions);
    }

    public final void LIZJ(String uid, IRequestListener<Conversation> iRequestListener) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        long jLJFF = C1748690vUu.LJFF(uid, iRequestListener);
        if (jLJFF <= 0) {
            return;
        }
        C20433614qh.LJ().LLLZZIL(jLJFF, iRequestListener);
    }

    public final void LJIIIIZZ(String str, IRequestListener<Conversation> iRequestListener) {
        if (str != null && str.length() != 0) {
            C20433614qh.LJ().getConversation(str, iRequestListener);
        } else if (iRequestListener != null) {
            iRequestListener.onSuccess(null);
        }
    }

    public final void LJIJJLI(List<String> convIdList, IRequestListener<Boolean> callback) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20433614qh.LJ().LLLIZZ(convIdList, callback);
    }

    public final void LJIIIZ(String str, boolean z, IRequestListener<Conversation> iRequestListener) {
        if (str != null && str.length() != 0) {
            C20433614qh.LJ().LLJJL(str, z, iRequestListener);
        } else {
            iRequestListener.onSuccess(null);
        }
    }

    public final void LJIIJJI(final long j, final IRequestListener iRequestListener, final String str) {
        if (str != null && str.length() != 0) {
            LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.14r6
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    C20433414qf.LIZIZ.LJJ(j, iRequestListener, str);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Conversation conversation2 = conversation;
                    if (conversation2 != null && !conversation2.isTemp() && !conversation2.isLocal()) {
                        IRequestListener<Conversation> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(conversation2);
                            return;
                        }
                        return;
                    }
                    C20433414qf.LIZIZ.LJJ(j, iRequestListener, str);
                }
            });
        } else if (iRequestListener != null) {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "Conversation ID invalid";
            iRequestListener.onFailure(iMError);
        }
    }

    public final void LJJ(long j, IRequestListener iRequestListener, String str) {
        long uidFromConversationId;
        int i;
        if (str != null && str.length() != 0 && j > 0) {
            try {
                uidFromConversationId = C20433614qh.LJFF().getUidFromConversationId(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.i.co.cli.con115", "pulcon3i", "java/lang/Throwable", ProfileManager.VERSION);
                uidFromConversationId = -1;
            }
            if (uidFromConversationId <= 0) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                    C20437714rM.LJII("ConversationListModelImpl", "Single conversation but conversation id does not contain the current user", null);
                    C20437814rN.LIZJ();
                    new CommonDependImpl$getBusinessDepend$1().LIZ("conversation_list_model_impl", "pullConversationInfo");
                    return;
                }
                i = IMEnum.ConversationType.GROUP_CHAT;
            } else {
                i = IMEnum.ConversationType.SINGLE_CHAT;
            }
            C20433614qh.LJIIL().getConversationInfoByConvIdAndShortId(0, str, j, i, iRequestListener);
            return;
        }
        if (iRequestListener != null) {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "Conversation ID invalid";
            iRequestListener.onFailure(iMError);
        }
    }

    public final List LJIILLIIL(long j, long j2, int i, int i2) {
        return C20433614qh.LJ().getGroupConversationList(j, 0L, j2, i, i2);
    }

    public final void LJIL(long j, int i, String str, IRequestListener iRequestListener) {
        if (str != null && str.length() != 0 && j > 0) {
            if (i != IMEnum.ConversationType.SINGLE_CHAT && i != IMEnum.ConversationType.GROUP_CHAT) {
                C20433614qh.LJIIL().getConversationInfoByConvIdAndShortId(0, str, j, i, iRequestListener);
                return;
            } else {
                LJJ(j, iRequestListener, str);
                return;
            }
        }
        if (iRequestListener != null) {
            IMError iMError = IMError.LIZIZ().LIZ;
            iMError.LIZJ = "Conversation ID invalid";
            iRequestListener.onFailure(iMError);
        }
    }

    public final void LJIIL(int[] iArr, long j, int i, boolean z, InterfaceC20414914ng observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C20433614qh.LJ().LLJLLIL(iArr, j, i, z, observer);
    }

    public final void LJIIJ(final int i, final long j, final IRequestListener iRequestListener, final String str, final boolean z) {
        if (str != null && str.length() != 0) {
            LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.14qY
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    C20433414qf.LIZIZ.LJIL(j, i, str, iRequestListener);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Boolean boolValueOf;
                    Boolean boolValueOf2;
                    ConversationCoreInfo coreInfo;
                    Conversation conversation2 = conversation;
                    if (conversation2 != null && !conversation2.isTemp() && !conversation2.isLocal() && (!z || conversation2.getCoreInfo() != null)) {
                        IRequestListener<Conversation> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(conversation2);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pullConversationInfo result: ");
                    sb.append(conversation2);
                    sb.append(", isTemp:");
                    if (conversation2 != null) {
                        boolValueOf = Boolean.valueOf(conversation2.isTemp());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(", isLocal:");
                    if (conversation2 != null) {
                        boolValueOf2 = Boolean.valueOf(conversation2.isLocal());
                    } else {
                        boolValueOf2 = null;
                    }
                    sb.append(boolValueOf2);
                    sb.append(", needCoreInfo:");
                    sb.append(z);
                    sb.append(", coreInfo:");
                    if (conversation2 != null) {
                        coreInfo = conversation2.getCoreInfo();
                    } else {
                        coreInfo = null;
                    }
                    sb.append(coreInfo);
                    C20437714rM.LJII("ConversationListModelImpl", StringBuilderCache.release(sb), null);
                    C20433414qf.LIZIZ.LJIL(j, i, str, iRequestListener);
                }
            });
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "Conversation ID invalid";
        iRequestListener.onFailure(iMError);
    }
}
