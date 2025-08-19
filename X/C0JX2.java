package X;

import android.content.Intent;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0JX2, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0JX2 {
    Disposable calculateProgress(String str, Function1<? super Integer, Unit> function1);

    void dispose();

    String getAIGCDraftId(String str);

    String getAIGCTaskIdBy(String str);

    int getAIGCTaskProgress(String str);

    int getAIGCTaskStatus(String str);

    InterfaceC21600519Yq getAigcStickerMobService();

    String getCurrentAIGCTaskId();

    InterfaceC535770Kt2 getLoadingActivityService();

    void initConnection();

    void queryAIGCTask(String str, Function1<? super Boolean, Unit> function1);

    void setAIGCTaskStatus(String str, int i);

    void startAIGCTask(String str, Intent intent, String str2, String str3);
}
