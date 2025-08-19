package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833800xiB implements WeakHandler.IHandler {
    public static final C1833800xiB a = new C1833800xiB();
    public static Conversation b;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String str;
        if (!C1261804px.LIZIZ && message != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleMsg ");
            sb.append(message);
            IMLog.LIZ(StringBuilderCache.release(sb));
            Object obj = message.obj;
            if (obj instanceof Exception) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
                IMLog.e("onAvatarUploadFailed error", (Throwable) obj);
                EventBusWrapper.post(new C1833820xiD());
                C1261804px.LIZ();
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
                return;
            }
            if (!(obj instanceof AvatarUri)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            AvatarUri avatarUri = (AvatarUri) obj;
            if (!C0G0D.LIZIZ(avatarUri.getUrlList()).isEmpty()) {
                C1835430xko c1835430xko = C1838770xqC.LIZ;
                Conversation conversation = b;
                List<String> urlList = avatarUri.getUrlList();
                if (urlList != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xiA
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFailure: ");
                        sb2.append(iMError);
                        IMLog.i(StringBuilderCache.release(sb2));
                        C1833800xiB.a.getClass();
                        EventBusWrapper.post(new C1833820xiD());
                        C1261804px.LIZ();
                        C398470Fd4.LIZJ(null, iMError, true);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj2) {
                        String conversationId;
                        Conversation conversation2 = (Conversation) obj2;
                        IMLog.i("updateGroupAvatarUrl onSuccess");
                        String value = RefreshFrom.CHANGE_AVATAR.getValue();
                        if (conversation2 != null) {
                            conversationId = conversation2.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114236, 0, 12);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(Conversation conversation2, IMError iMError) {
                        String conversationId;
                        Conversation conversation3 = conversation2;
                        IMLog.i("updateGroupAvatarUrl onSuccess");
                        String value = RefreshFrom.CHANGE_AVATAR.getValue();
                        if (conversation3 != null) {
                            conversationId = conversation3.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                        EventBusWrapper.post(new Object() { // from class: X.0xiC
                        });
                        C1261804px.LIZ();
                        C1833180xhB.LIZ(conversation3, "change_group_profile_pic_success");
                    }
                };
                c1835430xko.getClass();
                C1835430xko.LIZJ(conversation, str, null, iRequestListener2);
                return;
            }
            EventBusWrapper.post(new C1833820xiD());
            C1261804px.LIZ();
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
        }
    }
}
