package Y;

import X.C0QMR;
import X.C0QXO;
import X.C703870RcU;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ARunnableS37S0201000_16 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS37S0201000_16 aRunnableS37S0201000_16) {
        ((C703870RcU) aRunnableS37S0201000_16.l0).o1(aRunnableS37S0201000_16.i2, (File) aRunnableS37S0201000_16.l1);
    }

    public static final void run$0(ARunnableS37S0201000_16 aRunnableS37S0201000_16) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aRunnableS37S0201000_16.l0;
        C0QXO c0qxo = (C0QXO) aRunnableS37S0201000_16.l1;
        final int i = aRunnableS37S0201000_16.i2;
        mvImageChooseAdapter.getClass();
        final MyMediaModel myMediaModel = c0qxo.g;
        if (myMediaModel != null) {
            final String strLJIIIZ = AlbumExtensionKt.LJIIIZ(myMediaModel);
            if (!new File(strLJIIIZ).exists() && !FileUtils.LIZJ(myMediaModel.getFileLocalUriPath())) {
                new AObjectS79S1200000_16(mvImageChooseAdapter, myMediaModel, strLJIIIZ, i, 0);
                CreativeMonitorExperiment.LJII("event_album_render_file_not_exist_hit", new Function1() { // from class: X.0M8b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String str;
                        MyMediaModel myMediaModel2 = myMediaModel;
                        int i2 = i;
                        String str2 = strLJIIIZ;
                        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                        if (myMediaModel2.isVideoType()) {
                            str = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str = "image";
                        }
                        eventMapBuilder.appendParam("mediaType", str);
                        eventMapBuilder.appendParam("bindPosition", i2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(myMediaModel2.getFileLocalUriPath());
                        sb.append(" : ");
                        sb.append(str2);
                        eventMapBuilder.appendParam("mediaPath", StringBuilderCache.release(sb));
                        return null;
                    }
                });
            }
        }
    }

    public static final void run$1(ARunnableS37S0201000_16 aRunnableS37S0201000_16) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aRunnableS37S0201000_16.l0;
        C0QXO c0qxo = (C0QXO) aRunnableS37S0201000_16.l1;
        int i = aRunnableS37S0201000_16.i2;
        mvImageChooseAdapter.getClass();
        c0qxo.r = SystemClock.uptimeMillis();
        C0QMR.LIZIZ(true, c0qxo.g.getType(), c0qxo.q, c0qxo.r, c0qxo.s, c0qxo.f2029t, mvImageChooseAdapter.f.d, i);
    }

    public ARunnableS37S0201000_16(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
