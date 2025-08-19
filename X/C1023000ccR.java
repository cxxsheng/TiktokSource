package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0ccR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023000ccR extends ViewModel {
    public String a;
    public boolean b;
    public final MutableLiveData<List<Aweme>> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Integer> g;

    public C1023000ccR() {
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            eventBus.register(this);
        }
        this.a = "";
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
    }

    @Subscribe
    public final void onSubscribeAndBlockEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Aweme> value = this.c.getValue();
        if (value != null) {
            for (Aweme aweme : value) {
                if (Intrinsics.areEqual(aweme.getAuthorUid(), event.getUid())) {
                    User author = aweme.getAuthor();
                    if (author == null) {
                        return;
                    }
                    author.setMinorBlockStatus(event.getBlock() ? 1 : 0);
                    author.setMinorSubscribeStatus(event.getSubscribe() ? 1 : 0);
                }
            }
        }
    }

    public static void Yk1(String eventName, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Event event = new Event(eventName, System.currentTimeMillis(), null);
        event.setMapParams(params);
        EventCenter.enqueueEvent(event);
    }
}
