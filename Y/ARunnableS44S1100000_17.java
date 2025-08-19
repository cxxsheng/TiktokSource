package Y;

import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;

/* loaded from: classes10.dex */
public class ARunnableS44S1100000_17 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final void run$0(ARunnableS44S1100000_17 aRunnableS44S1100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aRunnableS44S1100000_17.l1;
        String str = aRunnableS44S1100000_17.s0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        ((ExtensionDataRepo) ViewModelProviders.of(vEVideoPublishEditActivity).get(ExtensionDataRepo.class)).getZipUrl().setValue(str);
    }

    public static final void run$1(ARunnableS44S1100000_17 aRunnableS44S1100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aRunnableS44S1100000_17.l1;
        String str = aRunnableS44S1100000_17.s0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        ((ExtensionDataRepo) ViewModelProviders.of(vEVideoPublishEditActivity).get(ExtensionDataRepo.class)).getZipUrl().setValue(str);
    }

    public static final void run$2(ARunnableS44S1100000_17 aRunnableS44S1100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aRunnableS44S1100000_17.l1;
        String str = aRunnableS44S1100000_17.s0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        ((ExtensionDataRepo) ViewModelProviders.of(vEVideoPublishEditActivity).get(ExtensionDataRepo.class)).getEmbeddingUri().setValue(str);
    }

    public ARunnableS44S1100000_17(VEVideoPublishEditActivity vEVideoPublishEditActivity, String str, int i) {
        this.$t = i;
        this.l1 = vEVideoPublishEditActivity;
        this.s0 = str;
    }
}
