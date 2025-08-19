package X;

import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.base.model.feed.FeedItem;
import java.util.List;

/* renamed from: X.1ENj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2284521ENj<T extends FeedItem> extends LifecycleObserver {
    List<T> B2();

    T LK0(String str);

    InterfaceC2284461ENd<T> Mk();

    void clear();

    void deleteItem(String str);
}
