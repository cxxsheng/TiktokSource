package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C582130Mlc implements ByteXGenericLifecycleObserver {
    public static boolean g;
    public static int h = -1;
    public static final Map<Long, Long> i = new LinkedHashMap();
    public final Set<Message> a;
    public final Set<Message> b;
    public long c;
    public long d;
    public String e;
    public final LifecycleOwner f;

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        g = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws NumberFormatException {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            stopObserver();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopObserver() throws NumberFormatException {
        Lifecycle lifecycle;
        Conversation conversationLJII;
        long j;
        String str;
        String str2;
        this.a.clear();
        this.b.clear();
        Object obj = C581660Mkr.LIZ;
        String str3 = this.e;
        long j2 = this.c;
        long j3 = this.d;
        if (str3 != null && (conversationLJII = C1723450uqC.LIZ().LJII(str3)) != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            long j4 = 0;
            if (localExt != null && (str2 = localExt.get("a:pic_for_pic_index")) != null) {
                j = Long.parseLong(str2);
            } else {
                j = 0;
            }
            if (j2 > j) {
                C1720620uld.LIZJ(conversationLJII, "a:pic_for_pic_index", String.valueOf(j2));
            }
            Map<String, String> localExt2 = conversationLJII.getLocalExt();
            if (localExt2 != null && (str = localExt2.get("a:pic_for_pic_other_index")) != null) {
                j4 = Long.parseLong(str);
            }
            if (j3 > j4) {
                C1720620uld.LIZJ(conversationLJII, "a:pic_for_pic_other_index", String.valueOf(j3));
            }
        }
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        g = false;
        ((LinkedHashMap) i).clear();
        h = -1;
    }

    public final void LIZIZ(Message message) {
        if (message != null && !message.isDeleted() && !message.isRecalled() && !C20456814uR.LIZJ(message) && C20456814uR.LIZIZ(message)) {
            if (message.isSelf()) {
                LIZLLL(message);
                LIZ(message);
                if (message.isSelf()) {
                    LJ(this.b, true, this.c);
                    return;
                } else {
                    LJ(this.a, false, this.d);
                    return;
                }
            }
            LIZLLL(message);
            LIZ(message);
            if (message.isSelf()) {
                LJ(this.b, true, this.c);
            } else {
                LJ(this.a, false, this.d);
            }
        }
    }

    public final void LIZJ(Long l) {
        if (l != null) {
            l.longValue();
            Iterator<Message> it = this.a.iterator();
            while (it.hasNext()) {
                if (it.next().getMsgId() == l.longValue()) {
                    it.remove();
                }
            }
            Iterator<Message> it2 = this.b.iterator();
            while (it2.hasNext()) {
                if (it2.next().getMsgId() == l.longValue()) {
                    it2.remove();
                }
            }
        }
    }

    public final void LIZLLL(Message message) {
        if (this.e == null) {
            this.e = message.getConversationId();
        }
        if (message.isSelf()) {
            if (message.getOrderIndex() > this.c) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StoryChangePictureHelper set self ");
                sb.append(message.getOrderIndex());
                sb.append(" index ");
                sb.append(this.c);
                IMLog.LIZ(StringBuilderCache.release(sb));
                this.c = message.getOrderIndex();
                return;
            }
            return;
        }
        if (message.getOrderIndex() <= this.d) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StoryChangePictureHelper set other ");
        sb2.append(message.getOrderIndex());
        sb2.append(" index ");
        sb2.append(this.d);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        this.d = message.getOrderIndex();
    }

    public final void LIZ(Message message) {
        if (message != null && !CommonExtKt.LJIILIIL(message) && message.getMsgId() != 0) {
            Object obj = C581660Mkr.LIZ;
            if ((message.isSelf() && this.d > message.getOrderIndex()) || (!message.isSelf() && this.c > message.getOrderIndex())) {
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("a:pic_for_pic", ProfileManager.VERSION);
                C581660Mkr.LIZIZ.put(Long.valueOf(message.getMsgId()), C581660Mkr.LIZ);
                UpdateMessageParam.LJIIIIZZ.getClass();
                CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
                return;
            }
            if (message.isSelf()) {
                if (!this.a.contains(message)) {
                    this.a.add(message);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("StoryChangePictureHelper add  self ");
                    sb.append(message.getOrderIndex());
                    sb.append(' ');
                    sb.append(this.a.size());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            if (this.b.contains(message)) {
                return;
            }
            this.b.add(message);
            g = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("StoryChangePictureHelper add  other ");
            sb2.append(message.getOrderIndex());
            sb2.append(' ');
            sb2.append(this.b.size());
            IMLog.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public C582130Mlc(int i2, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = new LinkedHashSet();
        this.b = new LinkedHashSet();
        this.f = lifecycleOwner;
        h = i2;
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }

    public static void LJ(Set set, boolean z, long j) {
        String str;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        if (z) {
            str = "self";
        } else {
            str = "other";
        }
        while (it.hasNext()) {
            Message message = (Message) it.next();
            if (message.getOrderIndex() < j && !message.isRecalled() && !message.isDeleted()) {
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("a:pic_for_pic", ProfileManager.VERSION);
                Object obj = C581660Mkr.LIZ;
                C581660Mkr.LIZIZ.put(Long.valueOf(message.getMsgId()), C581660Mkr.LIZ);
                C0K4W.LIZ(message, true, false);
                UpdateMessageParam.LJIIIIZZ.getClass();
                CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StoryChangePictureHelper update ");
                sb.append(str);
                sb.append(message.getOrderIndex());
                sb.append(" index ");
                sb.append(j);
                IMLog.LIZ(StringBuilderCache.release(sb));
                it.remove();
                if (z) {
                    g = false;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("StoryChangePictureHelper update fail");
                sb2.append(str);
                sb2.append(message.getOrderIndex());
                sb2.append(" index ");
                sb2.append(j);
                IMLog.LIZ(StringBuilderCache.release(sb2));
            }
        }
    }
}
