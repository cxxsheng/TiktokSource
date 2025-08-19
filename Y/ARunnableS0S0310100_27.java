package Y;

import X.AbstractC1267890izQ;
import X.C1261400iox;
import X.C1261440ip1;
import X.C1261530ipA;
import X.C1261540ipB;
import X.C1261630ipK;
import X.C1261640ipL;
import X.C1261650ipM;
import X.C1267840izL;
import X.C1267850izM;
import X.C1267870izO;
import X.C1267880izP;
import X.C1267900izR;
import X.C1267910izS;
import X.C1267920izT;
import X.C1267940izV;
import android.app.Dialog;
import android.widget.PopupWindow;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.jarvis.experiencemap.constant.impl.sense.vision.Vision;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class ARunnableS0S0310100_27 implements Runnable {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS0S0310100_27 aRunnableS0S0310100_27) {
        Object obj;
        C1261440ip1 c1261440ip1 = (C1261440ip1) aRunnableS0S0310100_27.l0;
        long j = aRunnableS0S0310100_27.j4;
        WeakReference weakReference = (WeakReference) aRunnableS0S0310100_27.l1;
        boolean z = aRunnableS0S0310100_27.z3;
        c1261440ip1.getClass();
        Object obj2 = weakReference.get();
        if (obj2 != null) {
            String strValueOf = String.valueOf(System.identityHashCode(obj2));
            C1267880izP c1267880izP = C1267940izV.LIZ;
            C1267870izO<AbstractC1267890izQ<?>> c1267870izOLIZIZ = c1267880izP.LIZIZ(strValueOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Activity] visible changed=");
            sb.append(z);
            sb.append(": ");
            sb.append(strValueOf);
            sb.append(" -> ");
            if (c1267870izOLIZIZ != null) {
                obj = c1267870izOLIZIZ.LIZJ;
            } else {
                obj = "null";
            }
            sb.append(obj);
            StringBuilderCache.release(sb);
            if (z) {
                c1267880izP.LIZIZ = c1267870izOLIZIZ;
            }
            if (c1267870izOLIZIZ != null && (c1267870izOLIZIZ.LIZJ instanceof C1267850izM)) {
                c1267870izOLIZIZ.LIZJ.LIZJ(j, z, false);
                Iterator it = ((CopyOnWriteArrayList) c1267870izOLIZIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    C1267870izO c1267870izO = (C1267870izO) it.next();
                    T t2 = c1267870izO.LIZJ;
                    if (!(t2 instanceof C1267850izM) && !(t2 instanceof C1267840izL)) {
                        if (!z && !t2.LIZIZ()) {
                            ((CopyOnWriteArrayList) c1267870izOLIZIZ.LIZIZ).remove(c1267870izO);
                        }
                        t2.LIZJ(j, z, true);
                    }
                }
                if (z) {
                    C1261400iox.LIZ(Vision.ACTIVITY.getGroupId(), true);
                } else {
                    C1261400iox.LIZ(Vision.ACTIVITY.getGroupId(), false);
                }
            }
        }
    }

    public static final void run$1(ARunnableS0S0310100_27 aRunnableS0S0310100_27) {
        String strValueOf;
        C1267870izO c1267870izOLIZIZ;
        C1267870izO c1267870izOLIZ;
        C1261540ipB c1261540ipB = (C1261540ipB) aRunnableS0S0310100_27.l0;
        long j = aRunnableS0S0310100_27.j4;
        WeakReference weakReference = (WeakReference) aRunnableS0S0310100_27.l1;
        boolean z = aRunnableS0S0310100_27.z3;
        c1261540ipB.getClass();
        final Object obj = weakReference.get();
        if (obj != null) {
            final String strValueOf2 = String.valueOf(System.identityHashCode(obj));
            final String name = obj.getClass().getName();
            boolean z2 = obj instanceof DialogFragment;
            AbstractC1267890izQ<Object> abstractC1267890izQ = null;
            if (z2) {
                strValueOf = String.valueOf(System.identityHashCode(((Fragment) obj).getActivity()));
            } else {
                strValueOf = null;
            }
            C1267870izO c1267870izOLIZIZ2 = C1267940izV.LIZ.LIZIZ(strValueOf);
            if (z) {
                if (c1267870izOLIZIZ2 != null && (c1267870izOLIZ = c1267870izOLIZIZ2.LIZ(strValueOf2)) != null) {
                    abstractC1267890izQ = c1267870izOLIZ.LIZJ;
                }
                if (!(abstractC1267890izQ instanceof C1267900izR)) {
                    final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                    renamedArrayMap.put("hash", String.valueOf(System.identityHashCode(obj)));
                    if (z2) {
                        renamedArrayMap.put("aHash", String.valueOf(System.identityHashCode(((Fragment) obj).getActivity())));
                    }
                    abstractC1267890izQ = new AbstractC1267890izQ<Object>(obj, strValueOf2, name, renamedArrayMap) { // from class: X.0izR
                        @Override // X.AbstractC1267890izQ
                        public final boolean LIZIZ() {
                            Reference reference = this.LIZ;
                            if (reference != null) {
                                Object obj2 = reference.get();
                                if (obj2 instanceof DialogFragment) {
                                    Dialog dialog = ((DialogFragment) obj2).getDialog();
                                    if (dialog != null && dialog.isShowing()) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                            return this.LIZLLL;
                        }

                        @Override // X.AbstractC1267890izQ
                        public final void LIZJ(long j2, boolean z3, boolean z4) {
                            if (z3) {
                                if (!this.LIZLLL) {
                                    C1261570ipE.LJ(C1282220jMX.LJIILLIIL, j2, this.LIZJ, LIZ(z4));
                                }
                            } else if (this.LIZLLL) {
                                C1261570ipE.LJ(C1282220jMX.LJIIZILJ, j2, this.LIZJ, LIZ(z4));
                            }
                            this.LIZLLL = z3;
                        }
                    };
                    if (c1267870izOLIZIZ2 != null) {
                        C1267870izO c1267870izO = new C1267870izO(abstractC1267890izQ);
                        c1267870izO.LIZ = c1267870izOLIZIZ2;
                        ((CopyOnWriteArrayList) c1267870izOLIZIZ2.LIZIZ).add(c1267870izO);
                    }
                }
                abstractC1267890izQ.LIZJ(j, z, false);
            }
            if (c1267870izOLIZIZ2 == null || (c1267870izOLIZIZ = c1267870izOLIZIZ2.LIZIZ(strValueOf2)) == null || !(c1267870izOLIZIZ.LIZJ instanceof C1267900izR)) {
                return;
            } else {
                abstractC1267890izQ = c1267870izOLIZIZ.LIZJ;
            }
            if (abstractC1267890izQ == null) {
                return;
            }
            abstractC1267890izQ.LIZJ(j, z, false);
        }
    }

    public static final void run$2(ARunnableS0S0310100_27 aRunnableS0S0310100_27) {
        C1267870izO c1267870izOLIZIZ;
        C1267870izO c1267870izOLIZ;
        C1261630ipK c1261630ipK = (C1261630ipK) aRunnableS0S0310100_27.l0;
        long j = aRunnableS0S0310100_27.j4;
        WeakReference weakReference = (WeakReference) aRunnableS0S0310100_27.l1;
        boolean z = aRunnableS0S0310100_27.z3;
        c1261630ipK.getClass();
        final Dialog dialog = (Dialog) weakReference.get();
        if (dialog != null) {
            final String strValueOf = String.valueOf(System.identityHashCode(dialog));
            final String name = dialog.getClass().getName();
            C1267870izO c1267870izOLIZIZ2 = C1267940izV.LIZ.LIZIZ(String.valueOf(System.identityHashCode(dialog.getOwnerActivity())));
            AbstractC1267890izQ abstractC1267890izQ = null;
            if (z) {
                if (c1267870izOLIZIZ2 != null && (c1267870izOLIZ = c1267870izOLIZIZ2.LIZ(strValueOf)) != null) {
                    abstractC1267890izQ = c1267870izOLIZ.LIZJ;
                }
                if (!(abstractC1267890izQ instanceof C1267910izS)) {
                    final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                    renamedArrayMap.put("hash", String.valueOf(System.identityHashCode(dialog)));
                    renamedArrayMap.put("aHash", String.valueOf(System.identityHashCode(dialog.getOwnerActivity())));
                    abstractC1267890izQ = new AbstractC1267890izQ<Dialog>(dialog, strValueOf, name, renamedArrayMap) { // from class: X.0izS
                        @Override // X.AbstractC1267890izQ
                        public final boolean LIZIZ() {
                            Reference reference = this.LIZ;
                            if (reference != null) {
                                Dialog dialog2 = (Dialog) reference.get();
                                if (dialog2 != null && dialog2.isShowing()) {
                                    return true;
                                }
                                return false;
                            }
                            return this.LIZLLL;
                        }

                        @Override // X.AbstractC1267890izQ
                        public final void LIZJ(long j2, boolean z2, boolean z3) {
                            if (z2) {
                                if (!this.LIZLLL) {
                                    C1261570ipE.LJ(C1282220jMX.LJIJJLI, j2, this.LIZJ, LIZ(z3));
                                }
                            } else if (this.LIZLLL) {
                                C1261570ipE.LJ(C1282220jMX.LJIL, j2, this.LIZJ, LIZ(z3));
                            }
                            this.LIZLLL = z2;
                        }
                    };
                    if (c1267870izOLIZIZ2 != null) {
                        C1267870izO c1267870izO = new C1267870izO(abstractC1267890izQ);
                        c1267870izO.LIZ = c1267870izOLIZIZ2;
                        ((CopyOnWriteArrayList) c1267870izOLIZIZ2.LIZIZ).add(c1267870izO);
                    }
                }
                abstractC1267890izQ.LIZJ(j, z, false);
            }
            if (c1267870izOLIZIZ2 == null || (c1267870izOLIZIZ = c1267870izOLIZIZ2.LIZIZ(strValueOf)) == null || !(c1267870izOLIZIZ.LIZJ instanceof C1267910izS)) {
                return;
            } else {
                abstractC1267890izQ = c1267870izOLIZIZ.LIZJ;
            }
            if (abstractC1267890izQ == null) {
                return;
            }
            abstractC1267890izQ.LIZJ(j, z, false);
        }
    }

    public static final void run$3(ARunnableS0S0310100_27 aRunnableS0S0310100_27) {
        Object obj;
        C1267870izO<AbstractC1267890izQ<?>> c1267870izOLIZ;
        C1261640ipL c1261640ipL = (C1261640ipL) aRunnableS0S0310100_27.l0;
        long j = aRunnableS0S0310100_27.j4;
        WeakReference weakReference = (WeakReference) aRunnableS0S0310100_27.l1;
        boolean z = aRunnableS0S0310100_27.z3;
        c1261640ipL.getClass();
        Fragment fragment = (Fragment) weakReference.get();
        if (fragment != null) {
            String strValueOf = String.valueOf(System.identityHashCode(fragment));
            String strValueOf2 = String.valueOf(System.identityHashCode(fragment.getActivity()));
            String strValueOf3 = String.valueOf(System.identityHashCode(fragment.getParentFragment()));
            C1267880izP c1267880izP = C1267940izV.LIZ;
            C1267870izO<AbstractC1267890izQ<?>> c1267870izOLIZIZ = c1267880izP.LIZIZ(strValueOf2);
            C1267870izO<AbstractC1267890izQ<?>> c1267870izOLIZ2 = null;
            if (c1267870izOLIZIZ != null) {
                if (C1267880izP.LIZJ(strValueOf3) && (c1267870izOLIZ = C1267880izP.LIZ(c1267870izOLIZIZ, strValueOf3)) != null) {
                    c1267870izOLIZIZ = c1267870izOLIZ;
                }
                c1267870izOLIZ2 = c1267870izOLIZIZ.LIZ(strValueOf);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Fragment] visible changed=");
            sb.append(z);
            sb.append(": ");
            sb.append(strValueOf);
            sb.append(" -> ");
            if (c1267870izOLIZ2 != null) {
                obj = c1267870izOLIZ2.LIZJ;
            } else {
                obj = "null";
            }
            sb.append(obj);
            StringBuilderCache.release(sb);
            if (z) {
                c1267880izP.LIZJ = c1267870izOLIZ2;
            }
            if (c1267870izOLIZ2 != null && (c1267870izOLIZ2.LIZJ instanceof C1267840izL)) {
                c1267870izOLIZ2.LIZJ.LIZJ(j, z, false);
                Iterator it = ((CopyOnWriteArrayList) c1267870izOLIZ2.LIZIZ).iterator();
                while (it.hasNext()) {
                    C1267870izO c1267870izO = (C1267870izO) it.next();
                    T t2 = c1267870izO.LIZJ;
                    if (!(t2 instanceof C1267840izL)) {
                        if (!z && !t2.LIZIZ()) {
                            ((CopyOnWriteArrayList) c1267870izOLIZ2.LIZIZ).remove(c1267870izO);
                        }
                        t2.LIZJ(j, z, true);
                    }
                }
                if (z) {
                    C1261400iox.LIZ(Vision.FRAGMENT.getGroupId(), true);
                } else {
                    C1261400iox.LIZ(Vision.FRAGMENT.getGroupId(), false);
                }
            }
        }
    }

    public static final void run$4(ARunnableS0S0310100_27 aRunnableS0S0310100_27) {
        String str;
        C1267870izO c1267870izOLIZIZ;
        C1267870izO c1267870izOLIZ;
        C1261530ipA c1261530ipA = (C1261530ipA) aRunnableS0S0310100_27.l0;
        long j = aRunnableS0S0310100_27.j4;
        WeakReference weakReference = (WeakReference) aRunnableS0S0310100_27.l1;
        boolean z = aRunnableS0S0310100_27.z3;
        Map map = (Map) aRunnableS0S0310100_27.l2;
        c1261530ipA.getClass();
        final PopupWindow popupWindow = (PopupWindow) weakReference.get();
        if (popupWindow != null) {
            final String strValueOf = String.valueOf(System.identityHashCode(popupWindow));
            final String name = popupWindow.getClass().getName();
            AbstractC1267890izQ abstractC1267890izQ = null;
            if (map != null && map.containsKey("aHash")) {
                str = (String) map.get("aHash");
            } else {
                str = null;
            }
            C1267870izO c1267870izOLIZIZ2 = C1267940izV.LIZ.LIZIZ(str);
            if (z) {
                if (c1267870izOLIZIZ2 != null && (c1267870izOLIZ = c1267870izOLIZIZ2.LIZ(strValueOf)) != null) {
                    abstractC1267890izQ = c1267870izOLIZ.LIZJ;
                }
                if (!(abstractC1267890izQ instanceof C1267920izT)) {
                    final RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                    renamedArrayMap.put("hash", String.valueOf(System.identityHashCode(popupWindow)));
                    if (map != null) {
                        renamedArrayMap.putAll(map);
                    }
                    abstractC1267890izQ = new AbstractC1267890izQ<PopupWindow>(popupWindow, strValueOf, name, renamedArrayMap) { // from class: X.0izT
                        @Override // X.AbstractC1267890izQ
                        public final boolean LIZIZ() {
                            Reference reference = this.LIZ;
                            if (reference != null) {
                                PopupWindow popupWindow2 = (PopupWindow) reference.get();
                                if (popupWindow2 != null && popupWindow2.isShowing()) {
                                    return true;
                                }
                                return false;
                            }
                            return this.LIZLLL;
                        }

                        @Override // X.AbstractC1267890izQ
                        public final void LIZJ(long j2, boolean z2, boolean z3) {
                            if (z2) {
                                if (!this.LIZLLL) {
                                    C1261570ipE.LJ(C1282220jMX.LJIJI, j2, this.LIZJ, LIZ(z3));
                                }
                            } else if (this.LIZLLL) {
                                C1261570ipE.LJ(C1282220jMX.LJIJJ, j2, this.LIZJ, LIZ(z3));
                            }
                            this.LIZLLL = z2;
                        }
                    };
                    if (c1267870izOLIZIZ2 != null) {
                        C1267870izO c1267870izO = new C1267870izO(abstractC1267890izQ);
                        c1267870izO.LIZ = c1267870izOLIZIZ2;
                        ((CopyOnWriteArrayList) c1267870izOLIZIZ2.LIZIZ).add(c1267870izO);
                    }
                }
                abstractC1267890izQ.LIZJ(j, z, false);
            }
            if (c1267870izOLIZIZ2 == null || (c1267870izOLIZIZ = c1267870izOLIZIZ2.LIZIZ(strValueOf)) == null || !(c1267870izOLIZIZ.LIZJ instanceof C1267920izT)) {
                return;
            } else {
                abstractC1267890izQ = c1267870izOLIZIZ.LIZJ;
            }
            if (abstractC1267890izQ == null) {
                return;
            }
            abstractC1267890izQ.LIZJ(j, z, false);
        }
    }

    public ARunnableS0S0310100_27(long j, WeakReference weakReference, boolean z, int i) {
        this.$t = i;
        this.l0 = C1261650ipM.LIZ;
        this.j4 = j;
        this.l1 = weakReference;
        this.z3 = z;
        this.l2 = null;
    }

    public ARunnableS0S0310100_27(C1261630ipK c1261630ipK, long j, WeakReference weakReference, boolean z, int i) {
        this.$t = i;
        this.l0 = c1261630ipK;
        this.j4 = j;
        this.l1 = weakReference;
        this.z3 = z;
        this.l2 = null;
    }

    public ARunnableS0S0310100_27(C1261540ipB c1261540ipB, long j, WeakReference weakReference, boolean z, int i) {
        this.$t = i;
        this.l0 = c1261540ipB;
        this.j4 = j;
        this.l1 = weakReference;
        this.z3 = z;
        this.l2 = null;
    }

    public ARunnableS0S0310100_27(C1261440ip1 c1261440ip1, long j, WeakReference weakReference, boolean z, int i) {
        this.$t = i;
        this.l0 = c1261440ip1;
        this.j4 = j;
        this.l1 = weakReference;
        this.z3 = z;
        this.l2 = null;
    }

    public ARunnableS0S0310100_27(C1261530ipA c1261530ipA, long j, WeakReference weakReference, boolean z, RenamedArrayMap renamedArrayMap, int i) {
        this.$t = i;
        this.l0 = c1261530ipA;
        this.j4 = j;
        this.l1 = weakReference;
        this.z3 = z;
        this.l2 = renamedArrayMap;
    }
}
