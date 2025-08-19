package X;

import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* renamed from: X.1EA7, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EA7 extends AbstractC2280941E9p {
    public final LifecycleOwner LIZ;
    public final C567490M7k LIZIZ;

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C1262260iqL.LIZ(sb, this.LIZ);
        sb.append("}}");
        return sb.toString();
    }

    public final void LIZJ(int i) {
        if (!this.LIZIZ.b) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                C1EA8 c1ea8 = this.LIZIZ.a.get(i);
                if (c1ea8 != null) {
                    c1ea8.LIZ(true);
                    this.LIZIZ.a.remove(i);
                    return;
                }
                return;
            }
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public C1EA7(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.LIZ = lifecycleOwner;
        this.LIZIZ = (C567490M7k) new ViewModelProvider(viewModelStore, C567490M7k.c).get(C567490M7k.class);
    }

    public final void LIZLLL(String str, PrintWriter printWriter) {
        C567490M7k c567490M7k = this.LIZIZ;
        if (c567490M7k.a.size() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("    ");
            String strRelease = StringBuilderCache.release(sb);
            for (int i = 0; i < c567490M7k.a.size(); i++) {
                C1EA8 c1ea8ValueAt = c567490M7k.a.valueAt(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(c567490M7k.a.keyAt(i));
                printWriter.print(": ");
                printWriter.println(c1ea8ValueAt.toString());
                printWriter.print(strRelease);
                printWriter.print("mId=");
                printWriter.print(c1ea8ValueAt.a);
                printWriter.print(" mArgs=");
                printWriter.println(c1ea8ValueAt.b);
                printWriter.print(strRelease);
                printWriter.print("mLoader=");
                printWriter.println(c1ea8ValueAt.c);
                Object obj = c1ea8ValueAt.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("  ");
                String strRelease2 = StringBuilderCache.release(sb2);
                C1EA9 c1ea9 = (C1EA9) obj;
                c1ea9.getClass();
                printWriter.print(strRelease2);
                printWriter.print("mId=");
                printWriter.print(c1ea9.LIZ);
                printWriter.print(" mListener=");
                printWriter.println(c1ea9.LIZIZ);
                if (c1ea9.LIZLLL || c1ea9.LJI || c1ea9.LJII) {
                    printWriter.print(strRelease2);
                    printWriter.print("mStarted=");
                    printWriter.print(c1ea9.LIZLLL);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(c1ea9.LJI);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(c1ea9.LJII);
                }
                if (c1ea9.LJ || c1ea9.LJFF) {
                    printWriter.print(strRelease2);
                    printWriter.print("mAbandoned=");
                    printWriter.print(c1ea9.LJ);
                    printWriter.print(" mReset=");
                    printWriter.println(c1ea9.LJFF);
                }
                if (c1ea9.LJIIIZ != null) {
                    printWriter.print(strRelease2);
                    printWriter.print("mTask=");
                    printWriter.print(c1ea9.LJIIIZ);
                    printWriter.print(" waiting=");
                    c1ea9.LJIIIZ.getClass();
                    printWriter.println(false);
                }
                if (c1ea9.LJIIJ != null) {
                    printWriter.print(strRelease2);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(c1ea9.LJIIJ);
                    printWriter.print(" waiting=");
                    c1ea9.LJIIJ.getClass();
                    printWriter.println(false);
                }
                printWriter.print(strRelease2);
                printWriter.print("mUri=");
                printWriter.println(c1ea9.LJIIL);
                printWriter.print(strRelease2);
                printWriter.print("mProjection=");
                printWriter.println(Arrays.toString(c1ea9.LJIILIIL));
                printWriter.print(strRelease2);
                printWriter.print("mSelection=");
                printWriter.println(c1ea9.LJIILJJIL);
                printWriter.print(strRelease2);
                printWriter.print("mSelectionArgs=");
                printWriter.println(Arrays.toString(c1ea9.LJIILL));
                printWriter.print(strRelease2);
                printWriter.print("mSortOrder=");
                printWriter.println(c1ea9.LJIILLIIL);
                printWriter.print(strRelease2);
                printWriter.print("mCursor=");
                printWriter.println(c1ea9.LJIIZILJ);
                printWriter.print(strRelease2);
                printWriter.print("mContentChanged=");
                printWriter.println(c1ea9.LJI);
                if (c1ea8ValueAt.e != null) {
                    printWriter.print(strRelease);
                    printWriter.print("mCallbacks=");
                    printWriter.println(c1ea8ValueAt.e);
                    C1EAC<D> c1eac = c1ea8ValueAt.e;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("  ");
                    String strRelease3 = StringBuilderCache.release(sb3);
                    c1eac.getClass();
                    printWriter.print(strRelease3);
                    printWriter.print("mDeliveredData=");
                    printWriter.println(c1eac.c);
                }
                printWriter.print(strRelease);
                printWriter.print("mData=");
                Object obj2 = c1ea8ValueAt.c;
                D value = c1ea8ValueAt.getValue();
                obj2.getClass();
                StringBuilder sb4 = new StringBuilder(64);
                C1262260iqL.LIZ(sb4, value);
                sb4.append("}");
                printWriter.println(sb4.toString());
                printWriter.print(strRelease);
                printWriter.print("mStarted=");
                printWriter.println(c1ea8ValueAt.hasActiveObservers());
            }
        }
    }

    public final <D> C1EAA<D> LJ(int i, Bundle bundle, C1EAD<D> c1ead) {
        if (!this.LIZIZ.b) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                C1EA8 c1ea8 = this.LIZIZ.a.get(i);
                if (c1ea8 == null) {
                    return LIZIZ(i, bundle, c1ead, null);
                }
                LifecycleOwner lifecycleOwner = this.LIZ;
                C1EAC<D> c1eac = new C1EAC<>(c1ea8.c, c1ead);
                c1ea8.observe(lifecycleOwner, c1eac);
                C1EAC<D> c1eac2 = c1ea8.e;
                if (c1eac2 != null) {
                    c1ea8.removeObserver(c1eac2);
                }
                c1ea8.d = lifecycleOwner;
                c1ea8.e = c1eac;
                return c1ea8.c;
            }
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public final <D> C1EAA<D> LIZIZ(int i, Bundle bundle, C1EAD<D> c1ead, C1EAA<D> c1eaa) {
        try {
            this.LIZIZ.b = true;
            C1EAA c1eaaLIZIZ = c1ead.LIZIZ(bundle);
            if (c1eaaLIZIZ != null) {
                if (c1eaaLIZIZ.getClass().isMemberClass() && !Modifier.isStatic(c1eaaLIZIZ.getClass().getModifiers())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Object returned from onCreateLoader must not be a non-static inner member class: ");
                    sb.append(c1eaaLIZIZ);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                C1EA8 c1ea8 = new C1EA8(i, bundle, c1eaaLIZIZ, c1eaa);
                this.LIZIZ.a.put(i, c1ea8);
                this.LIZIZ.b = false;
                LifecycleOwner lifecycleOwner = this.LIZ;
                C1EAC<D> c1eac = new C1EAC<>(c1ea8.c, c1ead);
                c1ea8.observe(lifecycleOwner, c1eac);
                C1EAC<D> c1eac2 = c1ea8.e;
                if (c1eac2 != null) {
                    c1ea8.removeObserver(c1eac2);
                }
                c1ea8.d = lifecycleOwner;
                c1ea8.e = c1eac;
                return c1ea8.c;
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th) {
            this.LIZIZ.b = false;
            throw th;
        }
    }
}
