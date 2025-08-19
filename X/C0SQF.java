package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.SetNleFrom;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQF, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SQF {
    public final SetNleFrom LIZ;
    public final NLEModel LIZIZ;
    public final Pair<List<C0SKR>, List<C0SKR>> LIZJ;
    public final Map<EditMode, List<C0SKR>> LIZLLL;
    public final EditMode LJ;
    public final boolean LJFF;

    public /* synthetic */ C0SQF(SetNleFrom setNleFrom, NLEModel nLEModel, Pair pair, Map map, EditMode editMode) {
        this(setNleFrom, nLEModel, pair, map, editMode, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0SQF(SetNleFrom setNleFrom, NLEModel nleModel, Pair<? extends List<C0SKR>, ? extends List<C0SKR>> trackListCompressedTrackList, Map<EditMode, ? extends List<C0SKR>> trackListExpandedOnPanel, EditMode editMode, boolean z) {
        Intrinsics.checkNotNullParameter(setNleFrom, "setNleFrom");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(trackListCompressedTrackList, "trackListCompressedTrackList");
        Intrinsics.checkNotNullParameter(trackListExpandedOnPanel, "trackListExpandedOnPanel");
        Intrinsics.checkNotNullParameter(editMode, "editMode");
        this.LIZ = setNleFrom;
        this.LIZIZ = nleModel;
        this.LIZJ = trackListCompressedTrackList;
        this.LIZLLL = trackListExpandedOnPanel;
        this.LJ = editMode;
        this.LJFF = z;
    }
}
