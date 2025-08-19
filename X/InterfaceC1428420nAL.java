package X;

import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.google.gson.JsonElement;
import io.reactivex.Observable;
import kotlin.Pair;

/* renamed from: X.0nAL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1428420nAL<T> extends IDataProvider<T> {
    Pair<String, Observable<JsonElement>> LJ(String str);

    void onRelease();
}
