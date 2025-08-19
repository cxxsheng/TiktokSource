package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533670Kpe extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneRecommendPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533670Kpe(CoroutineExceptionHandler.Key key, XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel) {
        super(key);
        this.a = xrRingToneRecommendPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel = this.a;
        xrRingToneRecommendPageViewModel.d = false;
        xrRingToneRecommendPageViewModel.f = true;
        List<? extends Music> listEmptyList = (List) xrRingToneRecommendPageViewModel.h.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        xrRingToneRecommendPageViewModel.Zk1(listEmptyList, false);
    }
}
