package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;

/* renamed from: X.0MPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572130MPg implements ByteXGenericLifecycleObserver {
    public final int a = C572150MPi.LIZ().LIZLLL() * 1000;
    public final Map<Message, Long> b = new LinkedHashMap();
    public final Set<Long> c = new LinkedHashSet();
    public final Set<Long> d = new LinkedHashSet();
    public LifecycleOwner e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            stopObserver();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopObserver() {
        Lifecycle lifecycle;
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            Lazy lazy = IMOnceViewMsgHelper.LIZ;
            IMOnceViewMsgHelper.LJII((Message) entry.getKey());
            if (C539450Kyy.LIZ((Message) entry.getKey())) {
                ((Message) entry.getKey()).addLocalExt("a:once_group_msg_can_show", ProfileManager.VERSION);
            }
        }
        LifecycleOwner lifecycleOwner = this.e;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }
}
