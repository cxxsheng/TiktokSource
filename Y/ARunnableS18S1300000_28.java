package Y;

import X.C1281390jLC;
import X.C1337840koF;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import java.util.List;

/* loaded from: classes22.dex */
public class ARunnableS18S1300000_28 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS18S1300000_28 aRunnableS18S1300000_28) {
        ((PublishVideoJumpActivity) aRunnableS18S1300000_28.l1).v4((List) aRunnableS18S1300000_28.l2, aRunnableS18S1300000_28.s0, (MusicBuzModel) aRunnableS18S1300000_28.l3);
    }

    public static final void run$0(ARunnableS18S1300000_28 aRunnableS18S1300000_28) {
        C1337840koF c1337840koF = (C1337840koF) aRunnableS18S1300000_28.l1;
        MusicModel musicModel = (MusicModel) aRunnableS18S1300000_28.l2;
        MusicWaveBean musicWaveBean = (MusicWaveBean) aRunnableS18S1300000_28.l3;
        String str = aRunnableS18S1300000_28.s0;
        c1337840koF.getClass();
        musicModel.setMusicWaveBean(musicWaveBean);
        c1337840koF.LIZIZ.LIZJ.LIZ(str, musicModel, new C1281390jLC("music_detail_page", "downloadMusicOnly", "音乐详情页"));
    }

    public ARunnableS18S1300000_28(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
    }
}
