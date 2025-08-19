package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.discovery.api.AlbumFeedApi;
import com.ss.android.ugc.aweme.teen.discovery.model.AlbumProfileResponse;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307250k0u extends AbstractC1307110k0g {
    public boolean f;
    public long g;
    public String h;
    public int i;
    public final MutableLiveData<AlbumProfileResponse> e = new MutableLiveData<>();
    public final MutableLiveData<Float> j = new MutableLiveData<>();
    public final MutableLiveData<Float> k = new MutableLiveData<>();
    public final MutableLiveData<Integer> l = new MutableLiveData<>();

    public final void Yk1(String resourceId) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.a.setValue(Boolean.TRUE);
        AlbumFeedApi.LIZ().getAlbumProfile(resourceId, 0L, 20, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AlbumProfileResponse>() { // from class: X.0k0w
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.a.setValue(Boolean.FALSE);
                this.a.c.setValue(-2);
                this.a.i = 0;
            }

            @Override // io.reactivex.Observer
            public final void onNext(AlbumProfileResponse albumProfileResponse) {
                AlbumProfileResponse albumResponse = albumProfileResponse;
                Intrinsics.checkNotNullParameter(albumResponse, "albumResponse");
                this.a.i = 0;
                boolean z = true;
                if (3022005 != albumResponse.getStatusCode() && 3022001 != albumResponse.getStatusCode() && !albumResponse.getAlbums().isEmpty()) {
                    if (albumResponse.getStatusCode() != 0) {
                        this.a.c.setValue(-2);
                        return;
                    }
                    this.a.e.setValue(albumResponse);
                    this.a.g = albumResponse.getCursor();
                    this.a.h = albumResponse.getNextPageToken();
                    C1307250k0u c1307250k0u = this.a;
                    if (albumResponse.getHasMore() != 1) {
                        z = false;
                    }
                    c1307250k0u.f = z;
                    this.a.c.setValue(0);
                    this.a.a.setValue(Boolean.FALSE);
                    return;
                }
                this.a.c.setValue(-1);
            }
        });
    }
}
