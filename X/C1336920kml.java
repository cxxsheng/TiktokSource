package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0kml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336920kml implements InterfaceC1341470ku6 {
    public final MusicDetailFragmentData a;
    public final MusicDetail b;
    public final List<InterfaceC1337020kmv> c;
    public final Lazy d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        Boolean boolValueOf;
        this.e = false;
        MDMusic mDMusicLJJLIIIJLJLI = this.b.LJJLIIIJLJLI();
        String mid = null;
        if (mDMusicLJJLIIIJLJLI != null) {
            boolValueOf = Boolean.valueOf(mDMusicLJJLIIIJLJLI.isCollected());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        if (this.h == zLIZLLL) {
            return;
        }
        this.h = zLIZLLL;
        MDMusic mDMusicLJJLIIIJLJLI2 = this.b.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI2 != null) {
            mid = mDMusicLJJLIIIJLJLI2.getMid();
        }
        C1336570kmC c1336570kmC = new C1336570kmC(mid, zLIZLLL, this.f, this.g);
        Iterator<InterfaceC1337020kmv> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(c1336570kmC);
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Pair pair;
        this.e = false;
        MDMusic mDMusicLJJLIIIJLJLI = this.b.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI == null) {
            return;
        }
        if (!mDMusicLJJLIIIJLJLI.isCollected()) {
            pair = TuplesKt.to(MusicModel.CollectionType.COLLECTED, 1);
        } else {
            pair = TuplesKt.to(MusicModel.CollectionType.NOT_COLLECTED, 0);
        }
        MusicModel.CollectionType collectionType = (MusicModel.CollectionType) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        mDMusicLJJLIIIJLJLI.setCollectStatus(iIntValue);
        C1336570kmC c1336570kmC = new C1336570kmC(mDMusicLJJLIIIJLJLI.getMid(), mDMusicLJJLIIIJLJLI.isCollected(), this.f, this.g);
        Iterator<InterfaceC1337020kmv> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJI(c1336570kmC);
        }
        MusicModel musicModelConvertToMusicModel = mDMusicLJJLIIIJLJLI.convertToMusicModel();
        if (musicModelConvertToMusicModel == null) {
            return;
        }
        musicModelConvertToMusicModel.setCollectionType(collectionType);
        C1335550kkY c1335550kkY = new C1335550kkY(iIntValue, musicModelConvertToMusicModel);
        c1335550kkY.LIZJ = "music_detail";
        c1335550kkY.LIZLLL = hashCode();
        EventBusWrapper.post(c1335550kkY);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(C1335550kkY c1335550kkY) {
        MDMusic mDMusicLJJLIIIJLJLI;
        MusicModel musicModel;
        String musicId;
        String mid;
        if (c1335550kkY == null || hashCode() == c1335550kkY.LIZLLL || (mDMusicLJJLIIIJLJLI = this.b.LJJLIIIJLJLI()) == null || (musicModel = c1335550kkY.LIZIZ) == null || (musicId = musicModel.getMusicId()) == null || (mid = mDMusicLJJLIIIJLJLI.getMid()) == null) {
            return;
        }
        int i = 1;
        if (mid.length() != 0 && Intrinsics.areEqual(mid, musicId)) {
            if (c1335550kkY.LIZIZ.getCollectionType() != MusicModel.CollectionType.COLLECTED) {
                i = 0;
            }
            if (mDMusicLJJLIIIJLJLI.getCollectStatus() == i) {
                return;
            }
            mDMusicLJJLIIIJLJLI.setCollectStatus(i);
            C1336570kmC c1336570kmC = new C1336570kmC(mDMusicLJJLIIIJLJLI.getMid(), mDMusicLJJLIIIJLJLI.isCollected(), false, 2);
            Iterator<InterfaceC1337020kmv> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().LJIIJJI(c1336570kmC);
            }
        }
    }

    public C1336920kml(MusicDetail musicDetail, MusicDetailFragmentData pageData) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(musicDetail, "musicDetail");
        this.a = pageData;
        this.b = musicDetail;
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 660));
        this.g = -1;
        MDMusic mDMusicLJJLIIIJLJLI = musicDetail.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI != null) {
            boolValueOf = Boolean.valueOf(mDMusicLJJLIIIJLJLI.isCollected());
        } else {
            boolValueOf = null;
        }
        this.h = C0G0D.LIZLLL(boolValueOf);
        EventBusWrapper.register(this);
    }

    public final void LIZ(int i, Context context, boolean z) {
        MDMusic mDMusicLJJLIIIJLJLI = this.b.LJJLIIIJLJLI();
        if (mDMusicLJJLIIIJLJLI == null) {
            return;
        }
        if (!MusicAbilityServiceImpl.LJ().LIZ(mDMusicLJJLIIIJLJLI.convertToMusicModel(), context, true)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("previous_page", "single_song");
            eventMapBuilderNewBuilder.appendParam("action_type", "save");
            String mid = mDMusicLJJLIIIJLJLI.getMid();
            if (mid == null) {
                mid = "";
            }
            eventMapBuilderNewBuilder.appendParam("music_id", mid);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getFrom());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_music_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.v2.presenter.MusicCollectPresenter", "com.ss.android.ugc.aweme.music.v2.presenter.MusicCollectPresenter", "sendCollectRequest", "(Landroid/content/Context;IZ)V", "0");
            return;
        }
        boolean zIsCollected = mDMusicLJJLIIIJLJLI.isCollected();
        C2244551CmQ c2244551CmQ = (C2244551CmQ) this.d.getValue();
        boolean z2 = !zIsCollected;
        C1085630eFS c1085630eFS = new C1085630eFS();
        c1085630eFS.LIZ = this.a.getAwemeId();
        c2244551CmQ.sendRequest(1, mDMusicLJJLIIIJLJLI.getMid(), Integer.valueOf(z2 ? 1 : 0), c1085630eFS);
        this.h = z2;
        C1336570kmC c1336570kmC = new C1336570kmC(mDMusicLJJLIIIJLJLI.getMid(), z2, z, i);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1337020kmv) it.next()).LJIIJJI(c1336570kmC);
        }
    }
}
