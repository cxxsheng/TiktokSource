package X;

import android.graphics.Rect;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.alligator.tools.now.camera.enums.DualPosition;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336931GSy extends ViewModel {
    public final MutableLiveData<C2335051GLs> a;
    public final MutableLiveData b;
    public final QArchLiveData<AbstractC782070UfK> c;
    public final MutableLiveData<C20299014Ob> d;

    public C2336931GSy() {
        MutableLiveData<C2335051GLs> mutableLiveData = new MutableLiveData<>(new C2335051GLs(0));
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.c = new QArchLiveData<>();
        this.d = new MutableLiveData<>(new C20299014Ob(0));
    }

    public final void Yk1(boolean z) {
        C2335051GLs c2335051GLsLIZ;
        C2335051GLs value = this.a.getValue();
        if (value != null) {
            c2335051GLsLIZ = C2335051GLs.LIZ(value);
            c2335051GLsLIZ.LIZLLL.LIZ(Boolean.valueOf(z));
        } else {
            c2335051GLsLIZ = null;
        }
        this.a.setValue(c2335051GLsLIZ);
    }

    public final void al1(boolean z) {
        C2335051GLs c2335051GLsLIZ;
        C2335051GLs value = this.a.getValue();
        if (value != null) {
            c2335051GLsLIZ = C2335051GLs.LIZ(value);
            c2335051GLsLIZ.LJ.LIZ(Boolean.valueOf(z));
        } else {
            c2335051GLsLIZ = null;
        }
        this.a.setValue(c2335051GLsLIZ);
    }

    public final void Zk1(AbstractC2336941GSz action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.b.getValue();
        if (action instanceof C0CUS) {
            this.c.setValue(new AbstractC782070UfK() { // from class: X.0UfI
                public final Pair<DualPosition, DualPosition> LIZ = null;
                public final Pair<Boolean, Boolean> LIZIZ = null;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C782050UfI)) {
                        return false;
                    }
                    C782050UfI c782050UfI = (C782050UfI) obj;
                    return Intrinsics.areEqual(this.LIZ, c782050UfI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c782050UfI.LIZIZ);
                }

                public final int hashCode() {
                    Pair<DualPosition, DualPosition> pair = this.LIZ;
                    int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
                    Pair<Boolean, Boolean> pair2 = this.LIZIZ;
                    return iHashCode + (pair2 != null ? pair2.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ClickEvent(position=");
                    sb.append(this.LIZ);
                    sb.append(", showFrontView=");
                    sb.append(this.LIZIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        if (action instanceof C0CUT) {
            this.c.setValue(new AbstractC782070UfK() { // from class: X.0UfJ
                public final Pair<DualPosition, DualPosition> LIZ = null;
                public final Pair<Boolean, Boolean> LIZIZ = null;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C782060UfJ)) {
                        return false;
                    }
                    C782060UfJ c782060UfJ = (C782060UfJ) obj;
                    return Intrinsics.areEqual(this.LIZ, c782060UfJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c782060UfJ.LIZIZ);
                }

                public final int hashCode() {
                    Pair<DualPosition, DualPosition> pair = this.LIZ;
                    int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
                    Pair<Boolean, Boolean> pair2 = this.LIZIZ;
                    return iHashCode + (pair2 != null ? pair2.hashCode() : 0);
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DragFinishEvent(position=");
                    sb.append(this.LIZ);
                    sb.append(", showFrontView=");
                    sb.append(this.LIZIZ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
            });
            return;
        }
        C2335051GLs c2335051GLsLIZ = null;
        if (action instanceof C320960CbL) {
            C2335051GLs value = this.a.getValue();
            if (value != null) {
                c2335051GLsLIZ = C2335051GLs.LIZ(value);
                c2335051GLsLIZ.LIZ.LIZ(0);
            }
            this.a.setValue(c2335051GLsLIZ);
            return;
        }
        if (action instanceof C320980CbN) {
            C20299014Ob value2 = this.d.getValue();
            if (value2 != null) {
                Intrinsics.checkNotNullParameter(null, "<set-?>");
                value2.LIZ = null;
                return;
            } else {
                new C20299014Ob((Function0<Boolean>) null);
                throw null;
            }
        }
        if (action instanceof C1GT0) {
            Rect rect = ((C1GT0) action).LIZ;
            C2335051GLs value3 = this.a.getValue();
            if (value3 != null) {
                c2335051GLsLIZ = C2335051GLs.LIZ(value3);
                c2335051GLsLIZ.LIZIZ.LIZ(rect);
            }
            this.a.setValue(c2335051GLsLIZ);
            return;
        }
        if (action instanceof C320970CbM) {
            action.getClass();
            C2335051GLs value4 = this.a.getValue();
            if (value4 != null) {
                c2335051GLsLIZ = C2335051GLs.LIZ(value4);
                c2335051GLsLIZ.LIZJ.LIZ(null);
            }
            this.a.setValue(c2335051GLsLIZ);
            return;
        }
        if (Intrinsics.areEqual(action, new AbstractC2336941GSz() { // from class: X.1GT5
        })) {
            al1(true);
            return;
        }
        if (Intrinsics.areEqual(action, new AbstractC2336941GSz() { // from class: X.1GT4
        })) {
            al1(false);
        } else if (Intrinsics.areEqual(action, new AbstractC2336941GSz() { // from class: X.1GT2
        })) {
            Yk1(true);
        } else {
            if (Intrinsics.areEqual(action, new AbstractC2336941GSz() { // from class: X.1GT1
            })) {
                Yk1(false);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
