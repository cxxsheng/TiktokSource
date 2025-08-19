package X;

import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XG6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XG6 extends LiteComponentManager<BaseSideBarCellComponent> {
    public final void LJI() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue();
                if (baseSideBarCellComponent != null) {
                    baseSideBarCellComponent.LJJJI();
                }
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void LJIIIIZZ() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue();
                if (baseSideBarCellComponent != null) {
                    baseSideBarCellComponent.LJJJ();
                }
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void LJIIJ() {
        this.a = 2;
        this.b.lock();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                ((BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue()).LJJJIL();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void LJIILJJIL() {
        C849800XFf c849800XFf;
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue();
                if (baseSideBarCellComponent != null && (c849800XFf = baseSideBarCellComponent.f) != null) {
                    c849800XFf.LIZIZ = false;
                    c849800XFf.LJFF = false;
                }
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void LJ() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            for (Map.Entry entry : this.d.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "more_function_page")) {
                    ((BaseSideBarCellComponent) entry.getValue()).LJIIJJI();
                }
            }
            this.b.unlock();
            this.a = 4;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final void LJFF() {
        if (this.a < 1) {
            return;
        }
        this.b.lock();
        try {
            for (Map.Entry entry : this.d.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "more_function_page")) {
                    ((BaseSideBarCellComponent) entry.getValue()).LJIJ();
                }
            }
            this.b.unlock();
            this.a = 3;
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final void LJIIL() {
        C849800XFf c849800XFf;
        int i = this.a;
        if (i >= 1 && i < 5) {
            this.b.lock();
            try {
                Iterator it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue();
                    if (baseSideBarCellComponent != null && (c849800XFf = baseSideBarCellComponent.f) != null) {
                        c849800XFf.LIZIZ();
                    }
                }
            } finally {
                this.b.unlock();
            }
        }
    }
}
