package X;

import java.util.List;

/* renamed from: X.0XH9, reason: invalid class name */
/* loaded from: classes14.dex */
public interface C0XH9<T> extends InterfaceC2239708jI {
    void onLoadLatestResult(List<T> list, boolean z);

    void onLoadMoreResult(List<T> list, boolean z);

    void onRefreshResult(List<T> list, boolean z);

    void showLoadEmpty();

    void showLoadError(Exception exc);

    void showLoadLatestError(Exception exc);

    void showLoadLatestLoading();

    void showLoadMoreError(Exception exc);

    void showLoadMoreLoading();

    void showLoading();
}
