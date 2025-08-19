package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.CutMusicParams;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1DQE, reason: invalid class name */
/* loaded from: classes44.dex */
public final /* synthetic */ class C1DQE implements Function1 {
    public final /* synthetic */ C1DQL a;
    public final /* synthetic */ MusicBuzModel b;
    public final /* synthetic */ int c;
    public final /* synthetic */ CutMusicParams d = null;

    public /* synthetic */ C1DQE(C1DQL c1dql, MusicBuzModel musicBuzModel, int i) {
        this.a = c1dql;
        this.b = musicBuzModel;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C1DQL c1dql = this.a;
        MusicBuzModel musicBuzModel = this.b;
        int i = this.c;
        CutMusicParams cutMusicParams = this.d;
        c1dql.getClass();
        if (((Integer) obj).intValue() == 0) {
            c1dql.LJI(musicBuzModel.getLocalPath(), musicBuzModel, C1DQL.LIZLLL(i), cutMusicParams);
            String strLIZJ = C1DQL.LIZJ(i);
            C1AI2 c1ai2 = new C1AI2();
            c1ai2.LJ("enter_from", strLIZJ);
            c1ai2.LJ("music_id", musicBuzModel.getMusic().getMid());
            String str = "";
            c1ai2.LJ("category_id", "");
            c1ai2.LJ("category_name", "");
            c1ai2.LIZ(c1dql.LJFF + 1, "order");
            if (!TextUtils.equals("personal_homepage", strLIZJ)) {
                str = "video_edit_page";
            }
            c1ai2.LIZLLL("previous_page", str);
            if (C1DPX.LIZ()) {
                c1ai2.LIZLLL("is_commercial", ProfileManager.VERSION);
            }
            IMusicExternalServiceKt.LIZ().LJIIJ().onEventV3("add_music", C01ZH.LIZ(c1ai2.LIZ));
            return null;
        }
        Activity curActivity = c1dql.LIZ.getCurActivity();
        if (curActivity == null) {
            return null;
        }
        DmtToast.makeNeutralToast(curActivity, R.string.__res_0x7f115436).show();
        return null;
    }
}
