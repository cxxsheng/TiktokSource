package X;

import androidx.lifecycle.LifecycleObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.14Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20289714Km {
    public static final WeakHashMap<InterfaceC20290314Ks, C20290114Kq> LIZ = new WeakHashMap<>();
    public static final C1383970m0e LIZIZ = new Object() { // from class: X.0m0e
        @Subscribe
        public final void onVideoEvent(C21629419e5 c21629419e5) {
            int i;
            String str;
            if (c21629419e5 != null && (i = c21629419e5.LIZ) == 14) {
                Object obj = c21629419e5.LIZIZ;
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    C20289714Km.LIZ(str, new AbstractC1355850lHI(i) { // from class: X.0lHH
                        public final int LIZ;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ)};
                        }

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (obj2 instanceof C1355840lHH) {
                                return CheckNpe.checkEqual(((C1355840lHH) obj2).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CommentEventType$OVideoEvent:%s", LIZ());
                        }

                        {
                            this.LIZ = i;
                        }
                    });
                }
            }
        }

        @Subscribe
        public final void onCommentEvent(C1051100dLl c1051100dLl) {
            Object[] objArr;
            String str;
            if (c1051100dLl == null) {
                return;
            }
            int i = c1051100dLl.LIZ;
            if (i == 3 || i == 4 || i == 8) {
                Object obj = c1051100dLl.LIZIZ;
                if ((obj instanceof Object[]) && (objArr = (Object[]) obj) != null && objArr.length == 2) {
                    Object obj2 = objArr[0];
                    if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                        C20289714Km.LIZ(str, new AbstractC1355850lHI(i) { // from class: X.0lHG
                            public final int LIZ;

                            public final Object[] LIZ() {
                                return new Object[]{Integer.valueOf(this.LIZ)};
                            }

                            public final boolean equals(Object obj3) {
                                if (this == obj3) {
                                    return true;
                                }
                                if (obj3 instanceof C1355830lHG) {
                                    return CheckNpe.checkEqual(((C1355830lHG) obj3).LIZ(), LIZ());
                                }
                                return false;
                            }

                            public final int hashCode() {
                                return Objects.hash(LIZ());
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("CommentEventType$OCommentEvent:%s", LIZ());
                            }

                            {
                                this.LIZ = i;
                            }
                        });
                    }
                }
            }
        }
    };

    public static void LIZIZ(InterfaceC20290314Ks interfaceC20290314Ks) {
        LifecycleObserver lifecycleObserver;
        if (interfaceC20290314Ks == null) {
            return;
        }
        WeakHashMap<InterfaceC20290314Ks, C20290114Kq> weakHashMap = LIZ;
        if (weakHashMap.containsKey(interfaceC20290314Ks)) {
            C20290114Kq c20290114KqRemove = weakHashMap.remove(interfaceC20290314Ks);
            if (c20290114KqRemove != null && c20290114KqRemove.LIZIZ != null && (lifecycleObserver = c20290114KqRemove.LIZJ) != null) {
                c20290114KqRemove.LIZIZ.removeObserver(lifecycleObserver);
            }
            if (weakHashMap.isEmpty()) {
                C1383970m0e c1383970m0e = LIZIZ;
                if (EventBusWrapper.isRegistered(c1383970m0e)) {
                    EventBusWrapper.unregister(c1383970m0e);
                }
            }
        }
    }

    public static void LIZ(String str, AbstractC1355850lHI abstractC1355850lHI) {
        try {
            Collection<C20290114Kq> collectionValues = LIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((C20290114Kq) it.next()).LIZ.LIZ(str, abstractC1355850lHI);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com4.co.com332.glo20", "nocom1coucha", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("TAGCommentCountManager", "notifyCommentCountChange but error!", e);
        }
    }
}
