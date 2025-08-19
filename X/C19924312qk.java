package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19924312qk implements InterfaceC19924912qq {
    public final String LIZ;
    public final ArrayList<C19924712qo> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;

    public C19924312qk() {
        this(null, 3);
    }

    @Override // X.InterfaceC19924912qq
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC19924912qq
    public final void onCancellation() {
    }

    @Override // X.InterfaceC19924912qq
    public final void onFailure() {
        LIZJ();
    }

    public final void LIZ() {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJ = "";
        Iterator<C19924712qo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.LIZIZ.clear();
    }

    public final void LIZJ() {
        if (this.LIZIZ.size() <= 0) {
            return;
        }
        for (int size = this.LIZIZ.size() - 1; -1 < size; size--) {
            if (this.LIZIZ.get(size).LIZ.get() == null) {
                this.LIZIZ.remove(size);
            }
        }
    }

    @Override // X.InterfaceC19924912qq
    public final void onFinish() {
        int i = this.LIZLLL;
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        this.LIZLLL = i2;
        if (i2 < this.LIZIZ.size()) {
            int i3 = (this.LIZLLL - this.LIZJ) + 1;
            VideoCoverPreloader.LJI.getClass();
            if (i3 <= VideoCoverPreloader.LJIIIIZZ.LIZJ()) {
                this.LIZIZ.get(this.LIZLLL).LIZIZ();
                return;
            }
        }
        LIZJ();
    }

    public final void LJFF() {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJ = "";
        Iterator<C19924712qo> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            C19924712qo next = it.next();
            DataSource<Void> dataSource = next.LIZLLL;
            if (dataSource != null) {
                dataSource.close();
            }
            String aid = null;
            next.LIZLLL = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop preload ");
            Aweme aweme = next.LIZ.get();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
        }
    }

    public final int LIZIZ(String sourceId) {
        String aid;
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        int size = this.LIZIZ.size();
        for (int i = 0; i < size; i++) {
            Aweme aweme = this.LIZIZ.get(i).LIZ.get();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(sourceId, aid)) {
                return i;
            }
        }
        return -1;
    }

    public final void LJ(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        int iLIZIZ = LIZIZ(sourceId);
        if (iLIZIZ < 0 || Intrinsics.areEqual(this.LJ, sourceId)) {
            return;
        }
        this.LJ = sourceId;
        int i = iLIZIZ;
        do {
            this.LIZIZ.get(i).LIZ();
            if (i < iLIZIZ) {
                this.LIZIZ.remove(i);
            }
            i--;
        } while (-1 < i);
        int i2 = iLIZIZ + 1;
        this.LIZJ = i2;
        this.LIZLLL = i2;
        if (i2 < this.LIZIZ.size()) {
            this.LIZIZ.get(this.LIZLLL).LIZIZ();
        }
    }

    public C19924312qk(String scene, int i) {
        ArrayList<C19924712qo> preloadTasks;
        scene = (i & 1) != 0 ? "" : scene;
        if ((i & 2) != 0) {
            preloadTasks = new ArrayList<>();
        } else {
            preloadTasks = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(preloadTasks, "preloadTasks");
        this.LIZ = scene;
        this.LIZIZ = preloadTasks;
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJ = "";
    }
}
