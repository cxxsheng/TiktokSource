package X;

import com.dragon.reader.lib.dispatcher.config.IConfigChangedListener;
import com.dragon.reader.lib.dispatcher.config.IConfigChangedObservable;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TypeCastException;

/* renamed from: X.1IPY, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IPY implements IConfigChangedObservable {
    public final Set<IConfigChangedListener> a = new LinkedHashSet();

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        synchronized (this.a) {
            this.a.clear();
        }
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onEyeProtectionChanged() {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onEyeProtectionChanged();
                }
            }
        });
    }

    public final IConfigChangedListener[] LJFF() {
        IConfigChangedListener[] iConfigChangedListenerArr;
        synchronized (this.a) {
            Object[] array = this.a.toArray(new IConfigChangedListener[0]);
            if (array != null) {
                iConfigChangedListenerArr = (IConfigChangedListener[]) array;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        return iConfigChangedListenerArr;
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onAutoPageSpeedChanged(final int i) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onAutoPageSpeedChanged(i);
                }
            }
        });
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onAutoPageStateChanged(final int i) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onAutoPageStateChanged(i);
                }
            }
        });
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onFontStyleChanged(final String str) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onFontStyleChanged(str);
                }
            }
        });
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onLineSpaceChanged(final int i) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onLineSpaceChanged(i);
                }
            }
        });
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onThemeChanged(final int i) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onThemeChanged(i);
                }
            }
        });
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedObservable
    public final void register(IConfigChangedListener iConfigChangedListener) {
        synchronized (this.a) {
            this.a.add(iConfigChangedListener);
        }
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedObservable
    public final void unregister(IConfigChangedListener iConfigChangedListener) {
        if (iConfigChangedListener != null) {
            synchronized (this.a) {
                this.a.remove(iConfigChangedListener);
            }
        }
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onPageTurnModeChanged(final int i, final int i2) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onPageTurnModeChanged(i, i2);
                }
            }
        });
    }

    @Override // com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
    public final void onTextSizeChanged(final int i, final int i2) {
        ReaderUtils.LJ(new Runnable() { // from class: X.1IPf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (IConfigChangedListener iConfigChangedListener : this.a.LJFF()) {
                    iConfigChangedListener.onTextSizeChanged(i, i2);
                }
            }
        });
    }
}
