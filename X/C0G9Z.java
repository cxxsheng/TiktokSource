package X;

import com.ss.android.ugc.aweme.inspire.model.CollectScene;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0G9Z, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0G9Z {
    void collectEffect(C0GU1 c0gu1, String str, List<String> list, boolean z, Function1<? super List<String>, Unit> function1, Function1<? super ExceptionResult, Unit> function12);

    void collectPixelPlasticTemplate(String str, int i, boolean z, Function1<? super C423120Gbj, Unit> function1, Function1<? super Throwable, Unit> function12);

    Disposable collectTemplate(long j, int i, boolean z, Function1<? super C423120Gbj, Unit> function1, Function1<? super Throwable, Unit> function12);

    Object getCollectedList(long j, int i, CollectScene collectScene, String str, String str2, String str3, Continuation<? super InspireListResponse> continuation);

    String getEditGenericEffectPanelName();
}
