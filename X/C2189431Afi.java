package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.event.StayDspPlayerEvent;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Afi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189431Afi {
    public static final Activity LIZJ(View view) {
        if (view != null) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            EnsureManager.ensureNotReachHere("The View's Context is not an Activity.");
        }
        return null;
    }

    public static final PlayMode LJ(int i) {
        PlayMode playMode = PlayMode.SEQUENCE;
        if (i != playMode.ordinal()) {
            playMode = PlayMode.LIST_LOOP;
            if (i != playMode.ordinal()) {
                PlayMode playMode2 = PlayMode.SINGLE_LOOP;
                if (i != playMode2.ordinal()) {
                    playMode2 = PlayMode.SHUFFLE;
                    if (i == playMode2.ordinal()) {
                    }
                }
                return playMode2;
            }
        }
        return playMode;
    }

    public static final List<SongListInfo> LJFF(List<MixCollectionInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<MixCollectionInfo> it = list.iterator();
        while (it.hasNext()) {
            SongListInfo realPlayListInfo = it.next().getRealPlayListInfo();
            if (realPlayListInfo == null) {
                realPlayListInfo = new SongListInfo(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null);
            }
            arrayList.add(realPlayListInfo);
        }
        return arrayList;
    }

    public static final void LJI(Bundle bundle, StayDspPlayerEvent stayDspPlayerEvent) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        bundle.putSerializable("stay_dsp_player", stayDspPlayerEvent);
    }

    public static final void LIZ(Disposable disposable, C1363370lTQ viewModel) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.getClass();
        viewModel.a.add(disposable);
    }

    public static final void LIZLLL(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setBackgroundTintList(view, ColorStateList.valueOf(ResourcesCompat.getColor(view.getResources(), i, view.getContext().getTheme())));
    }

    public static final void LJII(Bundle bundle, String key, Parcelable parcelable) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        bundle.putParcelable(key, parcelable);
    }

    public static final void LJIIIIZZ(Bundle bundle, String key, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        bundle.putString(key, str);
    }

    public static final void LIZIZ(DspPlaylist dspPlaylist, int i, List<C2194521Anv> infoList, boolean z) {
        Intrinsics.checkNotNullParameter(dspPlaylist, "<this>");
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        if (i == 4) {
            dspPlaylist.LJFF(infoList);
        } else {
            dspPlaylist.filter2AddPlayListSong(infoList, z);
        }
    }
}
