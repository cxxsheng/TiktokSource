package X;

import android.content.res.Resources;
import android.util.SparseIntArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.02gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C695702gq {
    public static Field LIZ;
    public static Field LIZIZ;
    public static Field LIZJ;

    public static void LIZ() throws NoSuchFieldException, SecurityException {
        Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesImplExt").getDeclaredField("mCookies");
        LIZ = declaredField;
        declaredField.setAccessible(true);
        Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.ResourcesImpl").getDeclaredField("mResourcesImplExt");
        LIZIZ = declaredField2;
        declaredField2.setAccessible(true);
        Field declaredField3 = Resources.class.getDeclaredField("mResourcesImpl");
        LIZJ = declaredField3;
        declaredField3.setAccessible(true);
    }

    public static void LIZIZ(Resources resources) {
        try {
            Object obj = LIZIZ.get(LIZJ.get(resources));
            final SparseIntArray sparseIntArray = (SparseIntArray) LIZ.get(obj);
            if (!(sparseIntArray instanceof C2289581Ecr)) {
                LIZ.set(obj, new SparseIntArray(sparseIntArray) { // from class: X.1Ecr
                    public final SparseIntArray a;

                    @Override // android.util.SparseIntArray
                    public final synchronized void clear() {
                        this.a.clear();
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized SparseIntArray clone() {
                        return this.a.clone();
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int size() {
                        return this.a.size();
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized String toString() {
                        return this.a.toString();
                    }

                    {
                        this.a = sparseIntArray;
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized void delete(int i) {
                        this.a.delete(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int get(int i) {
                        return this.a.get(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int indexOfKey(int i) {
                        return this.a.indexOfKey(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int indexOfValue(int i) {
                        return this.a.indexOfValue(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int keyAt(int i) {
                        return this.a.keyAt(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized void removeAt(int i) {
                        this.a.removeAt(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int valueAt(int i) {
                        return this.a.valueAt(i);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized void append(int i, int i2) {
                        this.a.append(i, i2);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized void put(int i, int i2) {
                        this.a.put(i, i2);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized void setValueAt(int i, int i2) {
                        this.a.setValueAt(i, i2);
                    }

                    @Override // android.util.SparseIntArray
                    public final synchronized int get(int i, int i2) {
                        return this.a.get(i, i2);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf4.opp1", "repspa5ar", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
