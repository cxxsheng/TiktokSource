package Y;

import X.C2182331AMi;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.ttvideoengine.log.VideoEventManager;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ARunnableS22S0110000_46 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final void run$1(ARunnableS22S0110000_46 aRunnableS22S0110000_46) {
        VideoEventManager.instance.addEvent(aRunnableS22S0110000_46.z1, (JSONObject) aRunnableS22S0110000_46.l0);
    }

    public static final void run$2(ARunnableS22S0110000_46 aRunnableS22S0110000_46) {
        VideoEventManager.instance.addEventV2(aRunnableS22S0110000_46.z1, (JSONObject) aRunnableS22S0110000_46.l0, "videoplayer_oneevent");
    }

    public static final void run$0(ARunnableS22S0110000_46 aRunnableS22S0110000_46) {
        VideoEditView videoEditView = (VideoEditView) aRunnableS22S0110000_46.l0;
        if (aRunnableS22S0110000_46.z1) {
            videoEditView.setCurPointerContainerStartX(videoEditView.j.getStartX() + C2182331AMi.LIZJ);
        }
        videoEditView.LJIILIIL();
        videoEditView.LJIIJJI();
        videoEditView.LJIIJ();
    }

    public ARunnableS22S0110000_46(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
