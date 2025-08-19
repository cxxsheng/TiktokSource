package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABCombineLogicExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575930Mbc {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final Integer LIZ(SessionInfo sessionInfo) {
        IMUser singleChatFromUser;
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            return Integer.valueOf(singleChatFromUser.getFollowStatus());
        }
        return null;
    }

    @JvmStatic
    public static final String LIZIZ(Message currentMessage) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        return LIZJ(Integer.valueOf(currentMessage.getMsgType()));
    }

    @JvmStatic
    public static final String LIZJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 8) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (num.intValue() == 77) {
                return "pic";
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final boolean LIZLLL(Message message) {
        if (message == null) {
            return false;
        }
        Boolean bool = (Boolean) ((LinkedHashMap) LIZ).get(message.getUuid());
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @JvmStatic
    public static final void LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.put(msg.getUuid(), Boolean.FALSE);
    }

    @JvmStatic
    public static final void LJFF(SessionInfo sessionInfo, View itemView, Observer<IMUser> userLiveDataObserver) {
        C1AK7<IMUser> updateUserRemoteLiveData;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(userLiveDataObserver, "userLiveDataObserver");
        if (sessionInfo instanceof GroupSessionInfo) {
            MutableLiveData<IMUser> groupOwner = ((GroupSessionInfo) sessionInfo).getGroupOwner();
            if (groupOwner != null) {
                groupOwner.removeObserver(userLiveDataObserver);
                return;
            }
            return;
        }
        if (!(sessionInfo instanceof SingleSessionInfo)) {
            return;
        }
        if (((Boolean) ABCombineLogicExp.LIZ.getValue()).booleanValue()) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AbsUserInfoServiceLogic absUserInfoServiceLogic = (AbsUserInfoServiceLogic) RipsDslKt.getRipsService(context, AbsUserInfoServiceLogic.class, RipsScene.ChatRoom);
            if (absUserInfoServiceLogic == null) {
                return;
            } else {
                updateUserRemoteLiveData = absUserInfoServiceLogic.LJIJ();
            }
        } else {
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            AbsSingleServiceCombineLogic absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context2, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom);
            if (absSingleServiceCombineLogic == null) {
                return;
            } else {
                updateUserRemoteLiveData = absSingleServiceCombineLogic.getUpdateUserRemoteLiveData();
            }
        }
        if (updateUserRemoteLiveData == null) {
            return;
        }
        updateUserRemoteLiveData.LJ(userLiveDataObserver);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r4, android.view.View r5, com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.im.service.model.IMUser> r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
        /*
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "userLiveDataObserver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            java.lang.String r3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            if (r0 == 0) goto L3c
            android.content.Context r0 = r5.getContext()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r4 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r4
            androidx.lifecycle.MutableLiveData r1 = r4.getGroupOwner()
            android.content.Context r0 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            androidx.lifecycle.LifecycleOwner r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIIIZ(r0)
            if (r1 == 0) goto L38
            if (r0 == 0) goto L38
            r1.observe(r0, r6)
            return
        L38:
            r7.invoke()
            return
        L3c:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo
            if (r0 == 0) goto La2
            android.content.Context r0 = r5.getContext()
            boolean r0 = r0 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La2
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABCombineLogicExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            java.lang.String r0 = "getContext(...)"
            if (r1 == 0) goto L84
            android.content.Context r2 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic> r1 = com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r0 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic r0 = (com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic) r0
            if (r0 == 0) goto L9c
            X.1AK7 r1 = r0.LJIJ()
        L6f:
            android.content.Context r0 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            androidx.lifecycle.LifecycleOwner r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIIIZ(r0)
            if (r1 == 0) goto L9e
            if (r0 == 0) goto L9e
            r1.LIZLLL(r0, r6)
            return
        L84:
            android.content.Context r2 = r5.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r0 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic) r0
            if (r0 == 0) goto L9c
            X.1AK7 r1 = r0.getUpdateUserRemoteLiveData()
            goto L6f
        L9c:
            r1 = 0
            goto L6f
        L9e:
            r7.invoke()
            return
        La2:
            r7.invoke()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575930Mbc.LJ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, android.view.View, com.ss.android.ugc.aweme.compat.nullable.Observer, kotlin.jvm.functions.Function0):void");
    }
}
