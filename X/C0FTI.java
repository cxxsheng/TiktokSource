package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTI {
    @JvmStatic
    public static final void LIZ(List<Message> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list);
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Message message = (Message) next;
                if (message != null && (Intrinsics.areEqual("true", message.getLocalExt().get("delete_after_quit")) || Intrinsics.areEqual(ProfileManager.VERSION, message.getLocalExt().get("delete_after_quit")))) {
                    arrayList2.add(next);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("noticeDebug, real delete size = ");
            sb.append(arrayList2.size());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            CommonExtKt.LIZIZ(new IRequestListener<Boolean>() { // from class: X.0FTG
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Boolean bool) {
                    IMLog.LIZJ("noticeDebug, real delete success...");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onEnterChat deletion succeeded, messages: ");
                    sb2.append(arrayList2);
                    IMLog.i("SystemNoticeDeleteManager", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onEnterChat deletion failed, error: ");
                    sb2.append(iMError);
                    sb2.append(", messages: ");
                    sb2.append(arrayList2);
                    C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb2)), false, true, 4);
                }
            }, arrayList2);
        }
    }

    @JvmStatic
    public static final void LIZIZ(List<Message> list) {
        if (list != null && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                if (message != null && (Intrinsics.areEqual("true", message.getLocalExt().get("delete_after_reply")) || Intrinsics.areEqual("2", message.getLocalExt().get("delete_after_reply")))) {
                    arrayList.add(obj);
                }
            }
            CommonExtKt.LIZIZ(new IRequestListener<Boolean>() { // from class: X.0FTH
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Boolean bool) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceiveNewMessage deletion succeeded, messages: ");
                    sb.append(arrayList);
                    IMLog.i("SystemNoticeDeleteManager", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceiveNewMessage deletion failed, error: ");
                    sb.append(iMError);
                    sb.append(", messages: ");
                    sb.append(arrayList);
                    C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, true, 4);
                }
            }, arrayList);
        }
    }
}
