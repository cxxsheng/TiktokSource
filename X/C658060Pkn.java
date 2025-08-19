package X;

import X.C658060Pkn;
import android.content.Context;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;

/* renamed from: X.0Pkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C658060Pkn<T extends C658060Pkn> implements InterfaceC2354601GzX<C658060Pkn<T>> {
    public final C658060Pkn<T> a;
    public Context b;
    public InterfaceC657960Pkd<C658060Pkn<T>> c;
    public InterfaceC657990Pkg<C658060Pkn<T>> d;
    public InterfaceC657970Pke<C658060Pkn<T>> e;
    public InterfaceC657980Pkf<C658060Pkn<T>> f;

    @Override // X.InterfaceC2354601GzX
    public void LIZIZ() {
    }

    @Override // X.InterfaceC2354601GzX
    public void LIZLLL() {
    }

    @Override // X.InterfaceC2354601GzX
    public int getCurrentPosition() {
        return 0;
    }

    @Override // X.InterfaceC2354601GzX
    public VideoInfo getVideoInfo() {
        return null;
    }

    @Override // X.InterfaceC2354601GzX
    public boolean isPlaying() {
        return false;
    }

    @Override // X.InterfaceC2354601GzX
    public void pause() {
    }

    @Override // X.InterfaceC2354601GzX
    public void prepareAsync() {
    }

    @Override // X.InterfaceC2354601GzX
    public void release() {
    }

    @Override // X.InterfaceC2354601GzX
    public void reset() {
    }

    @Override // X.InterfaceC2354601GzX
    public void seekTo(int i) {
    }

    @Override // X.InterfaceC2354601GzX
    public void setDataSource(String str) {
    }

    @Override // X.InterfaceC2354601GzX
    public void setLooping(boolean z) {
    }

    @Override // X.InterfaceC2354601GzX
    public void setSurface(Surface surface) {
    }

    @Override // X.InterfaceC2354601GzX
    public void start() {
    }

    @Override // X.InterfaceC2354601GzX
    public void stop() {
    }

    public C658060Pkn() {
        this(null);
    }

    @Override // X.InterfaceC2354601GzX
    public String LJI() {
        return C658060Pkn.class.getSimpleName();
    }

    @Override // X.InterfaceC2354601GzX
    public final void LIZ(InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke) {
        this.e = interfaceC657970Pke;
    }

    @Override // X.InterfaceC2354601GzX
    public final void LIZJ(InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf) {
        this.f = interfaceC657980Pkf;
    }

    @Override // X.InterfaceC2354601GzX
    public final void LJ(InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg) {
        this.d = interfaceC657990Pkg;
    }

    @Override // X.InterfaceC2354601GzX
    public final void LJFF(InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd) {
        this.c = interfaceC657960Pkd;
    }

    public C658060Pkn(Context context) {
        this.a = this;
        this.b = context;
    }
}
