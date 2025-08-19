package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.luna.biz.playing.lyric.longlyrics.trackinfo.TrackInfoDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.IndicatorAndLyricsDelegate;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.load.LoadStateDelegate;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.playpause.PlayPauseDelegate;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193671AmY extends AbstractC2193681AmZ {
    public final InterfaceC1363350lTO p;
    public TrackPlayable q;

    @Override // X.AbstractC2193681AmZ, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/minilunaplayer/views/lyrics/longlyrics/LongLyricsCardFragment";
    }

    @Override // X.AbstractC2193681AmZ, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LongLyricsCardFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d240b;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void observeLiveData() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final C1363370lTQ uV() {
        return null;
    }

    public C2193671AmY() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void vV() {
        MDBaseFragment mDBaseFragment;
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof MDBaseFragment) && (mDBaseFragment = (MDBaseFragment) parentFragment) != null) {
            mDBaseFragment.vV();
        }
    }

    @Override // X.AbstractC2193681AmZ
    public final void HV() {
        GV(new TrackInfoDelegate(this, this.p, this.q));
        GV(new IndicatorAndLyricsDelegate(this, this.p));
        GV(new C2193691Ama(this, this.p, this.q));
        GV(new PlayPauseDelegate(this, this.p));
        GV(new LoadStateDelegate(this));
        GV(new C2193411Am8(this, this.p));
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final HashMap<String, String> xV() {
        C2194581Ao1 current;
        String id;
        String str;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC1363350lTO interfaceC1363350lTO = this.p;
        IPlayable lunaOriginData = null;
        if (interfaceC1363350lTO != null && (abstractC2194381AnhLJLLLL = interfaceC1363350lTO.LJLLLL()) != null) {
            current = abstractC2194381AnhLJLLLL.getCurrent();
        } else {
            current = null;
        }
        HashMap<String, String> map = new HashMap<>();
        if (current == null || (id = current.getId()) == null) {
            id = "";
        }
        map.put("group_id", id);
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if (lunaOriginData instanceof TrackPlayable) {
            str = "track";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        map.put("group_type", str);
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2193671AmY(InterfaceC1363350lTO interfaceC1363350lTO) {
        super(new Page(null, MiniLunaPage.LONG_LYRICS_CARD, null));
        MiniLunaPage.Companion.getClass();
        this.p = interfaceC1363350lTO;
    }
}
