package com.bytedance.android.livesdk.chatroom.detail;

import X.C941030aUE;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes16.dex */
public abstract class BaseRoomFetcher {
    public Disposable LIZ;
    public final FetchListener LIZIZ;
    public IRoom LIZJ;
    public String LIZLLL;
    public boolean isVSEndType;
    public boolean mFetching;

    public interface FetchListener {
        void LIZ(IRoom iRoom);

        void onFetchFailed(int i, String str, String str2);
    }

    public abstract Observable<C941030aUE<Room>> fetchRoom();

    public boolean isRetried() {
        return false;
    }

    public void retry() {
    }

    public boolean isFetching() {
        return this.mFetching;
    }

    public void stop() {
        this.mFetching = false;
        this.isVSEndType = false;
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            this.LIZ.dispose();
        }
    }

    public void start() {
        if (this.mFetching) {
            return;
        }
        this.mFetching = true;
        this.LIZ = fetchRoom().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22(this, 45), new AConsumerS109S0100000_22(this, 46));
    }

    public BaseRoomFetcher(FetchListener fetchListener) {
        this.LIZIZ = fetchListener;
    }

    public void onFetchFailed(int i, String str, String str2) {
        this.mFetching = false;
        this.isVSEndType = false;
        this.LIZIZ.onFetchFailed(i, str, str2);
    }
}
