package Y;

import X.C0FF8;
import X.C1723450uqC;
import X.C1849320y7D;
import X.C1850580y9F;
import X.C1850590y9G;
import X.C1866710yZG;
import X.C571090MLg;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS26S2300000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACallableS9S2100000_36 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS9S2100000_36 aCallableS9S2100000_36) {
        C1850580y9F.LIZIZ((RecommendFriendsInfo) aCallableS9S2100000_36.l2, aCallableS9S2100000_36.s0, aCallableS9S2100000_36.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS9S2100000_36 aCallableS9S2100000_36) {
        C1850580y9F.LIZIZ(((C1850590y9G) aCallableS9S2100000_36.l2).f10837t, aCallableS9S2100000_36.s0, aCallableS9S2100000_36.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS9S2100000_36 aCallableS9S2100000_36) {
        Map<String, String> map = ChatMilestoneUIManager.LIZ;
        final String level = aCallableS9S2100000_36.s0;
        final String url = aCallableS9S2100000_36.s1;
        final Function1 function1 = (Function1) aCallableS9S2100000_36.l2;
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(url, "url");
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(url));
        ConsumerC consumerC = new ConsumerC() { // from class: X.0yXl
            @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
            public final void accept(Object obj) {
                CloseableReference closeableReferenceLJIIIIZZ;
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    String str = url;
                    String str2 = level;
                    Function1<Drawable, Unit> function12 = function1;
                    if (!C00F3.LIZ) {
                        closeableReferenceLJIIIIZZ = ChatMilestoneUIManager.LJIIIIZZ(bitmap, str);
                    } else {
                        closeableReferenceLJIIIIZZ = null;
                    }
                    TransmitHandler transmitHandler = C503630JiI.LIZ;
                    final ALambdaS26S2300000_36 aLambdaS26S2300000_36 = new ALambdaS26S2300000_36(bitmap, (Bitmap) str2, (String) function12, (Function1<? super Drawable, Unit>) str, (String) closeableReferenceLJIIIIZZ, (CloseableReference<CloseableImage>) 4);
                    Task.call(new Callable() { // from class: X.01nZ
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            aLambdaS26S2300000_36.invoke();
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return;
                }
                String str3 = level;
                Function1<Drawable, Unit> function13 = function1;
                TransmitHandler transmitHandler2 = C503630JiI.LIZ;
                final ALambdaS201S1100000_25 aLambdaS201S1100000_25 = new ALambdaS201S1100000_25(str3, (String) function13, (Function1<? super Drawable, Unit>) 3);
                Task.call(new Callable() { // from class: X.01nZ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        aLambdaS201S1100000_25.invoke();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        };
        imFrescoUtils.getClass();
        ImFrescoUtils.LIZLLL(0, 0, consumerC, urlModel, "BaseContinuesChatIconHandler");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS9S2100000_36 aCallableS9S2100000_36) {
        Map<String, String> map;
        Message lastMessage;
        String eRoleKey;
        String str;
        Object objValueOf;
        String str2;
        EnterpriseUserInfo enterpriseUserInfo;
        Set<Integer> set = C571090MLg.LIZ;
        SessionInfo sessionInfo = (SessionInfo) aCallableS9S2100000_36.l2;
        String pageName = aCallableS9S2100000_36.s0;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(lastMessage.getSender());
            String secSender = lastMessage.getSecSender();
            secSender.toString();
            c0ff8.LIZ.LIZIZ = secSender;
            c0ff8.LIZ.LJ = "IMEnterpriseMobHelper-buildEnterpriseMessageBaseData-1";
            UserRequestParam.Scene scene = UserRequestParam.Scene.CACHE_DB;
            c0ff8.LIZIZ(scene);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            C0FF8 c0ff82 = new C0FF8();
            c0ff82.LIZ.LIZ = String.valueOf(conversationLJII.getCoreInfo().getOwner());
            String secOwner = conversationLJII.getCoreInfo().getSecOwner();
            secOwner.toString();
            c0ff82.LIZ.LIZIZ = secOwner;
            c0ff82.LIZ.LJ = "IMEnterpriseMobHelper-buildEnterpriseMessageBaseData-2";
            c0ff82.LIZIZ(scene);
            IMUser iMUserLJJIFFI2 = IMUserRepository.LJJIFFI(c0ff82.LIZ);
            if (iMUserLJJIFFI != null && iMUserLJJIFFI2 != null) {
                IMUser.Companion.getClass();
                User userLIZLLL = IMUser.Companion.LIZLLL(iMUserLJJIFFI);
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("user_id", sessionInfo.getSingleChatFromUserId());
                c1849320y7D.LJJIFFI("author_id", iMUserLJJIFFI2.getUid());
                c1849320y7D.LJIL(iMUserLJJIFFI.isEnterprise() ? 1 : 0, "is_enterprise");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                c1849320y7D.LJIL(platformAbility.getEnterprise().LIZ(userLIZLLL, "Employee") ? 1 : 0, "is_employee");
                c1849320y7D.LJIL(iMUserLJJIFFI.getFollowStatus(), "is_fans");
                if (userLIZLLL != null && (enterpriseUserInfo = userLIZLLL.getEnterpriseUserInfo()) != null) {
                    eRoleKey = enterpriseUserInfo.getERoleKey();
                } else {
                    eRoleKey = null;
                }
                c1849320y7D.LJJIFFI("role_id", eRoleKey);
                c1849320y7D.LJIL(platformAbility.getAccount().LJIIIZ(userLIZLLL) ? 1 : 0, "is_self");
                c1849320y7D.LJJIFFI("page_name", pageName);
                if (conversationLJII.isGroupChat()) {
                    str = "chat";
                } else {
                    str = "message";
                }
                c1849320y7D.LJJIFFI("enter_source", str);
                if (conversationLJII.isGroupChat()) {
                    objValueOf = sessionInfo.getConversationId();
                } else {
                    objValueOf = Long.valueOf(lastMessage.getMsgId());
                }
                c1849320y7D.LJI(objValueOf, "enter_source_id");
                if (conversationLJII.isGroupChat()) {
                    str2 = "group_chat";
                } else {
                    str2 = "private_chat";
                }
                c1849320y7D.LJJIFFI("chat_type", str2);
                c1849320y7D.LJIJJLI(System.currentTimeMillis(), "current_time");
                c1849320y7D.LJJIFFI("from_user_id", sessionInfo.getSingleChatFromUserId());
                map = c1849320y7D.builder();
            } else {
                map = new HashMap<>();
            }
        } else {
            map = new HashMap<>();
        }
        if (!map.isEmpty()) {
            C1866710yZG.LJFF(aCallableS9S2100000_36.s1, map);
        }
        return Unit.INSTANCE;
    }

    public ACallableS9S2100000_36(SessionInfo sessionInfo, String str, int i) {
        this.$t = i;
        this.l2 = sessionInfo;
        this.s0 = "chat_compontent_page";
        this.s1 = str;
    }

    public ACallableS9S2100000_36(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
