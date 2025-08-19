package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.AutoPlaylistDetailResponse;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1Afk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189451Afk {
    public ArrayList<MDMediaStruct> LIZ;
    public final HashMap<String, MusicCollectListResponse> LIZIZ = new HashMap<>();
    public final HashMap<String, MusicMixedCollectionsResponse> LIZJ = new HashMap<>();
    public String LIZLLL;
    public String LJ;
    public TabInfo LJFF;
    public BehaviorSubject<List<MDMediaStruct>> LJI;
    public BehaviorSubject<List<IPlayable>> LJII;
    public BehaviorSubject<AutoPlaylistDetailResponse> LJIIIIZZ;
}
