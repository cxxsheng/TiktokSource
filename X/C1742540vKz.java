package X;

import Y.AContinuationS61S0110000_34;
import bolts.Task;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceCreatorListResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: X.0vKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742540vKz extends ListViewModel<Resources> {
    public boolean e = true;
    public long f = Long.MAX_VALUE;

    public C1742540vKz() {
        if (Yk1().getValue() == null) {
            Yk1().setValue(new ArrayList());
        }
    }

    public final void dl1(final long j, final String str, boolean z) {
        if (str != null && str.length() != 0) {
            Task.call(new Callable() { // from class: X.0vKy
                @Override // java.util.concurrent.Callable
                public final Object call() throws ExecutionException, InterruptedException {
                    List<Resources> resourcesList;
                    ResourceCreatorListResponse resourceCreatorListResponse = EmojiApiUtil.LIZIZ.getCreatorEmojiList(str, j, 50L, false).get();
                    C1742540vKz c1742540vKz = this;
                    if (resourceCreatorListResponse != null) {
                        resourcesList = resourceCreatorListResponse.getResourcesList();
                    } else {
                        resourcesList = null;
                    }
                    c1742540vKz.getClass();
                    if (resourcesList != null) {
                        for (Resources resources : resourcesList) {
                            resources.setAdd(C1740810vIC.LIZIZ(resources.getId()));
                        }
                    }
                    return resourceCreatorListResponse;
                }
            }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS61S0110000_34(this, z, 2), Task.UI_THREAD_EXECUTOR);
        }
    }
}
