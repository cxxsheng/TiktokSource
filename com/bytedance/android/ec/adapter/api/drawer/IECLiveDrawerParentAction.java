package com.bytedance.android.ec.adapter.api.drawer;

import android.content.Context;
import android.os.Bundle;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public interface IECLiveDrawerParentAction {
    void closeLoading();

    IECLiveDoubleBallSwipeRefreshLayout createRefreshLayout(Context context);

    Disposable dislikeCard(long j, long j2, String str, String str2, Function1<? super Boolean, Unit> function1);

    void enterRoom(String str, Bundle bundle);

    void logEvent(String str, String str2, Map<String, String> map);

    void showLoading();
}
