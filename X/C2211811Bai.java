package X;

import Y.ARunnableS383S0100000_47;
import Y.ARunnableS46S1200000_47;
import Y.ARunnableS96S0300000_47;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ServiceInfo;

/* renamed from: X.1Bai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211811Bai implements IPlayerListener {
    public final /* synthetic */ IPlayerListener LIZ;

    @Override // com.byted.cast.common.source.IPlayerListener
    public final /* synthetic */ void onError(int i, int i2) {
        IPlayerListener.CC.$default$onError(this, i, i2);
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final /* synthetic */ void onError(int i, String str) {
        IPlayerListener.CC.$default$onError(this, i, str);
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final /* synthetic */ void onError(ServiceInfo serviceInfo, int i, String str) {
        IPlayerListener.CC.$default$onError(this, serviceInfo, i, str);
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final /* synthetic */ void onInfo(int i, int i2) {
        IPlayerListener.CC.$default$onInfo(this, i, i2);
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final /* synthetic */ void onInfo(int i, int i2, String str) {
        IPlayerListener.CC.$default$onInfo(this, i, i2, str);
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onCompletion() {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZ, 25));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onLoading() {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZ, 26));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onPause() {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZ, 22));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onPlayCommandSuccess() {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZ, 23));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onStart() {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZ, 24));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onStop() {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZ, 27));
    }

    public C2211811Bai(IPlayerListener iPlayerListener) {
        this.LIZ = iPlayerListener;
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onSeekComplete(final long j) {
        Dispatcher dispatcher = Dispatcher.getInstance();
        final IPlayerListener iPlayerListener = this.LIZ;
        dispatcher.runOnMainThread(new Runnable() { // from class: X.1Bak
            @Override // java.lang.Runnable
            public final void run() {
                IPlayerListener iPlayerListener2 = iPlayerListener;
                long j2 = j;
                if (iPlayerListener2 != null) {
                    iPlayerListener2.onSeekComplete(j2);
                }
            }
        });
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onVolumeChanged(final float f) {
        Dispatcher dispatcher = Dispatcher.getInstance();
        final IPlayerListener iPlayerListener = this.LIZ;
        dispatcher.runOnMainThread(new Runnable() { // from class: X.1Baj
            @Override // java.lang.Runnable
            public final void run() {
                IPlayerListener iPlayerListener2 = iPlayerListener;
                float f2 = f;
                if (iPlayerListener2 != null) {
                    iPlayerListener2.onVolumeChanged(f2);
                }
            }
        });
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onDramaId(ServiceInfo serviceInfo, String str) {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS46S1200000_47(this.LIZ, serviceInfo, str, 3));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
        Dispatcher.getInstance().runOnMainThread(new ARunnableS96S0300000_47(this.LIZ, serviceInfo, dramaBeanArr, 4));
    }

    @Override // com.byted.cast.common.source.IPlayerListener
    public final void onPositionUpdate(final long j, final long j2) {
        Dispatcher dispatcher = Dispatcher.getInstance();
        final IPlayerListener iPlayerListener = this.LIZ;
        dispatcher.runOnMainThread(new Runnable() { // from class: X.1Bal
            @Override // java.lang.Runnable
            public final void run() {
                IPlayerListener iPlayerListener2 = iPlayerListener;
                long j3 = j;
                long j4 = j2;
                if (iPlayerListener2 != null) {
                    iPlayerListener2.onPositionUpdate(j3, j4);
                }
            }
        });
    }
}
